package calidad.business;

import calidad.dao.CalidadDAO;
import comercial.entity.TbControlCalidadParametros;
import comercial.entity.TbControlCalidadPrograma;
import comercial.entity.TbControlCalidadProgramaPuntos;
import comercial.entity.TbControlCalidadProgramaPuntosPrueba;
import comercial.entity.TbControlCalidadPuntos;
import comercial.entity.TbDistrito;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import to.TO_Respuesta;

@Service
public class CalidadBusiness {

	private static final Logger verlog = LoggerFactory.getLogger(CalidadBusiness.class);
	
	private final ServicioUsuario servicioUsuario;
	private final CalidadDAO calidadDAO;
	private ServicioListas servicioListas;
	
	@Autowired
	public CalidadBusiness(ServicioUsuario servicioUsuario, CalidadDAO calidadDAO) {
		this.servicioUsuario = servicioUsuario;
		this.calidadDAO = calidadDAO;
	}
	
	@Autowired
	public void setServicioListas(@Lazy ServicioListas servicioListas) {
		this.servicioListas = servicioListas;
	}
	
  public TO_Respuesta guardarSuministroEnMuestreo(TbSuministro tbSuministro, Date fecha)
      throws Exception {
    TO_Respuesta rpta = new TO_Respuesta();
    Session s = null;
    Fecha fecha_actual = new Fecha();
    Transaction tx = null;
    try {
      s = Sesion.getSesionComercial();
      tx = s.beginTransaction();
      tx.begin();
      TbDistrito tbDistrito = servicioListas.buscarDistrito(tbSuministro.getIdProvincia(),
          tbSuministro.getIdDistrito());
      Integer idZonal = Integer.parseInt(tbDistrito.getIdCorrZonal().toString());
      Integer idLocalidad = Integer.parseInt(tbDistrito.getIdCorrLocalidad().toString());

      TbControlCalidadPrograma tbControlCalidadPrograma;
      TbControlCalidadPuntos tbControlCalidadPunto;
      tbControlCalidadPrograma = new TbControlCalidadPrograma();
      tbControlCalidadPrograma.setIdProvincia(tbSuministro.getIdProvincia());
      tbControlCalidadPrograma.setIdDistrito(tbSuministro.getIdDistrito());
      tbControlCalidadPrograma.setIdZonal(idZonal);
      tbControlCalidadPrograma.setIdLocalidad(idLocalidad);
      tbControlCalidadPrograma.setCantidad(1);
      tbControlCalidadPrograma.setFlagCierre(false);
      tbControlCalidadPrograma.setIdTipoProgramaSiccalT("2");
      tbControlCalidadPrograma.setFechaGeneracion(fecha_actual.getDate());
      tbControlCalidadPrograma.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
      tbControlCalidadPrograma.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
      tbControlCalidadPrograma.setIdTipoIngresoProgramaT(
          Parametro.idTipoIngresoPrograma_INGRESO_MANUAL.getVal());
      s.persist(tbControlCalidadPrograma);
      s.flush();
      String hql = "FROM TbControlCalidadPuntos WHERE idCodigoPunto = :codigoPunto";
      tbControlCalidadPunto = s.createQuery(hql, TbControlCalidadPuntos.class)
          .setParameter("codigoPunto", "RDN" + tbSuministro.getNumInscripcion())
          .uniqueResult();
      if (tbControlCalidadPunto == null) {
        tbControlCalidadPunto = new TbControlCalidadPuntos();
        tbControlCalidadPunto.setIdCodigoPunto("RDN" + tbSuministro.getNumInscripcion());
        tbControlCalidadPunto.setIdCategoriaPuntoT("3");//redes de distribucion
        tbControlCalidadPunto.setIdZonal(idZonal);
        tbControlCalidadPunto.setIdLocalidad(idLocalidad);
        tbControlCalidadPunto.setIdProvincia(tbSuministro.getIdProvincia());
        tbControlCalidadPunto.setIdDistrito(tbSuministro.getIdDistrito());
        String hqlTbZona = "FROM TbZona WHERE numZona = :numZona";
        TbZona tbZona = s.createQuery(hqlTbZona, TbZona.class)
            .setParameter("numZona", tbSuministro.getNumZona())
            .uniqueResult();
        if (tbZona.getNumSectorAgua() == null) {
          throw new ExceptionComercial(
              "EL SUMINISTRO " + tbSuministro.getNumInscripcion() + " PERTENECE A ZONA ["
                  + tbZona.getNumZona() + "]  " + tbZona.getDescripcionZona()
                  + ", QUE NO TIENE ASOCIADO UN SECTOR DE AGUA");
        }
        String hqlTbSectorAgua = "FROM TbSectorAgua WHERE tbSectorAguaPK = :pk";
        TbSectorAguaPK pk = new TbSectorAguaPK(
            tbZona.getNumSectorAgua(),
            tbSuministro.getIdProvincia(),
            tbSuministro.getIdDistrito()
        );
        TbSectorAgua tbSectorAgua = s.createQuery(hqlTbSectorAgua, TbSectorAgua.class)
            .setParameter("pk", pk)
            .uniqueResult();
        if (tbSectorAgua == null) {
          throw new ExceptionComercial(
              "NO SE ENCONTRÓ SECTOR DE AGUA PARA NUM ZONA = " + tbZona.getNumZona()
                  + ", ID PROVINCIA = " + tbSuministro.getIdProvincia() + " Y DISTRITO = "
                  + tbSuministro.getIdDistrito());
        }
        tbControlCalidadPunto.setNumSectorComercial(tbSuministro.getIdSector());
        tbControlCalidadPunto.setNumSectorAgua(tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
        tbControlCalidadPunto.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbControlCalidadPunto.setDescripcion(tbSuministro.getNombreTitularSuministro());
        tbControlCalidadPunto.setDireccion(tbSuministro.getDireccionPredio());
        tbControlCalidadPunto.setCodigoSiccal("");
        tbControlCalidadPunto.setCodigoMinsa("");
        tbControlCalidadPunto.setCodigoSunass("");
        tbControlCalidadPunto.setFechaRegistro(fecha_actual.getDate());
        tbControlCalidadPunto.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        tbControlCalidadPunto.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
        s.persist(tbControlCalidadPunto);
        s.flush();
      }
      TbControlCalidadProgramaPuntos tbControlCalidadProgramaPuntos = new TbControlCalidadProgramaPuntos();
      tbControlCalidadProgramaPuntos.setIdCodigoPunto(tbControlCalidadPunto);
      tbControlCalidadProgramaPuntos.setNumeroPrograma(tbControlCalidadPrograma);
      s.persist(tbControlCalidadProgramaPuntos);
      s.flush();

      TbControlCalidadProgramaPuntosPrueba tbControlCalidadProgramaPuntosPrueba;
      for (int i = 1; i <= 3; i++) {
        tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
        tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
            tbControlCalidadProgramaPuntos);
        tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
            new TbControlCalidadParametros((long) i));
        tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(fecha);
        s.persist(tbControlCalidadProgramaPuntosPrueba);
        s.flush();
      }
      rpta.setId(1);
      rpta.setMensaje("Guardado correctamente");
      rpta.setData("");
      tx.commit();
    } catch (Exception e) {
      verlog.warn("ERROR: ", e);
      //System.out.println("ERROR");
      if (tx != null) {
        tx.rollback();
      }
      e.printStackTrace();
      throw e;
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;

  }

  //tipo_generado 1 = solo generado, tipo_generado 2 = generado y guardado --, String array_suministros
  public TO_Respuesta generarMuestraAleatoriaCloroResidualRedesDeDistribucion(Long idProvincia,
      Long idDistrito, Date inicio, Integer cantidadMuestras, Integer tipo_generado,
      String array_suministros) throws Exception {
    TO_Respuesta rpta = new TO_Respuesta();
    java.util.Random rnd = new java.util.Random(Calendar.getInstance().getTimeInMillis());
    Set<String> suministros = new TreeSet<String>();

    JSONArray jsonsuministros;
    Session s = null;
    Fecha fecha_actual = new Fecha();
    Transaction tx = null;
    try {
      s = Sesion.getSesionComercial();
      tx = s.beginTransaction();
      tx.begin();
      //obtenemos idZonal e idLocalidad
      TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia.intValue(),
          idDistrito.intValue());
      Integer idZonal = Integer.parseInt(tbDistrito.getIdCorrZonal().toString());
      Integer idLocalidad = Integer.parseInt(tbDistrito.getIdCorrLocalidad().toString());
      ///guardamos programa
      TbControlCalidadPrograma tbControlCalidadPrograma;
      tbControlCalidadPrograma = new TbControlCalidadPrograma();
      tbControlCalidadPrograma.setIdProvincia(idProvincia.intValue());
      tbControlCalidadPrograma.setIdDistrito(idDistrito.intValue());
      tbControlCalidadPrograma.setIdZonal(idZonal);
      tbControlCalidadPrograma.setIdLocalidad(idLocalidad);
      tbControlCalidadPrograma.setCantidad(cantidadMuestras);
      tbControlCalidadPrograma.setFlagCierre(false);
      tbControlCalidadPrograma.setIdTipoProgramaSiccalT("2");
      tbControlCalidadPrograma.setFechaGeneracion(fecha_actual.getDate());
      tbControlCalidadPrograma.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
      tbControlCalidadPrograma.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
      tbControlCalidadPrograma.setIdTipoIngresoProgramaT(
          Parametro.idTipoIngresoPrograma_INGRESO_AUTOMATICO.getVal());
      if (tipo_generado == 2) {
        s.persist(tbControlCalidadPrograma);
        s.flush();
        System.out.println(
            "tbControlCalidadPrograma numero = " + tbControlCalidadPrograma.getNumeroPrograma());
//                calidadDAO.crearControlCalidadPrograma(tbControlCalidadPrograma);
      }
      Long id_generado = tbControlCalidadPrograma.getNumeroPrograma();
      JSONArray listado = new JSONArray();
      if (id_generado != null
          || tipo_generado == 1) {//se creo correctamente programa //se inicia generacion

        Object[] sumis = null;
        System.out.println(
            "TRABAJANDO CON FECHA: " + new SimpleDateFormat("dd/MM/yyyy").format(inicio));
        if (array_suministros.equals("")) {
          String sql = "SELECT * FROM f_get_suministros_aleatorios_by_provincia_distrito(:cantidad, :provincia, :distrito)";
          List<String> lista = s.createNativeQuery(sql, String.class)
              .setParameter("cantidad", cantidadMuestras)
              .setParameter("provincia", idProvincia.intValue())
              .setParameter("distrito", idDistrito.intValue())
              .getResultList();
          if (lista.size() <= 1 && lista.get(0) == null) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS EN SECTORES DE AGUA DE PROVINCIA "
                + tbDistrito.getTbProvincia().getDescripcionProvincia() + " DISTRITO "
                + tbDistrito.getDescripcionDistrito());
            rpta.setData("");
          } else {
            suministros.addAll(lista);
          }

        } else {
          jsonsuministros = JSONArray.fromObject(array_suministros);
          for (int i = 0; i < jsonsuministros.size(); i++) {
            JSONObject jSONObject = jsonsuministros.getJSONObject(i);
            String ni = jSONObject.getString("ni") + "=" + jSONObject.getString("nombre") + "="
                + jSONObject.getString("direccion") + "=" + jSONObject.getString("idSectorAgua")
                + "=" + jSONObject.getString("sectorAgua") + "=" + jSONObject.getString(
                "idSectorComercial");
            suministros.add(ni);
          }
        }

        if (suministros.size() > 0) {//hay suministros
          sumis = suministros.toArray();
          for (Object sumi : sumis) {
            String valor = (String) sumi;
            if (!valor.equals("")) {
              String valores[] = valor.split("=");
              JSONObject jsono = new JSONObject();
              jsono.put("ni", valores[0]);
              jsono.put("nombre", valores[1]);
              jsono.put("direccion", valores[2]);
              jsono.put("idSectorAgua", valores[3]);
              jsono.put("sectorAgua", valores[4]);
              jsono.put("idSectorComercial", valores[5]);
              listado.add(jsono);
              //System.out.println("INSCRIPCION =" + valores[0] + " FECHA = " + new SimpleDateFormat("dd/MM/yyyy").format(inicio) + "sector" + valores[3] + " nombre" + valores[1] + " DIR=" + valores[2]);
              //buscamos punto
              if (tipo_generado == 2) {
                String sql = "SELECT * FROM control_calidad.tb_control_calidad_puntos WHERE id_codigo_punto = :codigoPunto";
                TbControlCalidadPuntos tbControlCalidadPuntos = s
                    .createNativeQuery(sql, TbControlCalidadPuntos.class)
                    .setParameter("codigoPunto", "RDN" + valores[0].trim())
                    .getSingleResult();
                //Integer num_sector_agua = -1; // se considero que ya no se usa el sector operacional 06/09/2016 4:08 pm
                if (tbControlCalidadPuntos != null) {
                  //System.out.println("punto = " + tbControlCalidadPuntos.getDescripcion());
                } else {/*
                                     num_sector_agua = Integer.parseInt(s.createSQLQuery("SELECT num_sector_agua from tb_conexion_agua WHERE num_inscripcion=" + valores[0].trim() + ";")
                                     .uniqueResult()
                                     .toString());*/

                  //System.out.println(">>>>>> SUMINISTRO = " + valores[0].trim() + " num_sector_agua" + num_sector_agua);

                  String hql = """
                          insert into TbControlCalidadPuntos (
                              idCodigoPunto, idTipoPunto, idZonal, idLocalidad, idProvincia,
                              idDistrito, idSector, idManzana, numInscripcion, descripcion, ubicacion,
                              campo1, campo2, fechaRegistro, dniUsuarioReg, usuarioReg, observaciones,
                              idCategoriaPuntoT, codigoSunass, numSectorAgua, numSectorComercial, direccion, codigoSiccal
                          )
                          values (
                              :codigoPunto, 3, :idZonal, :idLocalidad, :idProvincia,
                              :idDistrito, :valor5, :valor3, :valor0, :valor1, :valor2,
                              '', '', :fecha, :dniUsuario, :usuarioLogueado, '',
                              '', '', -1, -1, '', ''
                          )
                      """;

                  Integer agregadoPunto = s.createNativeQuery(sql, Integer.class)
                      .setParameter("codigoPunto", "RDN" + valores[0].trim())
                      .setParameter("idZonal", idZonal)
                      .setParameter("idLocalidad", idLocalidad)
                      .setParameter("idProvincia", idProvincia.intValue())
                      .setParameter("idDistrito", idDistrito.intValue())
                      .setParameter("valor5", Integer.parseInt(valores[5].trim()))
                      .setParameter("valor3", Integer.parseInt(valores[3].trim()))
                      .setParameter("valor0", Integer.parseInt(valores[0].trim()))
                      .setParameter("valor1", valores[1])
                      .setParameter("valor2", valores[2])
                      .setParameter("fecha", fecha_actual.getDate())
                      .setParameter("dniUsuario", servicioUsuario.getDniUsuario())
                      .setParameter("usuarioLogueado", servicioUsuario.getUsuarioLogueado())
                      .executeUpdate();

                  // System.out.println(">>>>>> PRUEBA GUARDADA EN SUMINISTRO = " + valores[0].trim() + " agregado_punto" + agregado_punto);
                }
                //hasta aqui ya se existe el punto
                //agregamos programa punto
                String sqlAgregado_programa_punto =
                    "INSERT INTO control_calidad.tb_control_calidad_programa_puntos " +
                        "(numero_programa, id_codigo_punto) " +
                        "VALUES (:numeroPrograma, :idCodigoPunto) RETURNING numero_programa_detalle";

                Long agregado_programa_punto = s.createNativeQuery(sqlAgregado_programa_punto,
                        Long.class)
                    .setParameter("numeroPrograma", tbControlCalidadPrograma.getNumeroPrograma())
                    .setParameter("idCodigoPunto", "RDN" + valores[0].trim())
                    .getSingleResult();

                //agregamos programa punto prueba para los parametros cloro residual, turbiedad, ph
                for (int i = 1; i <= 3; i++) {
                  String hql = """
                              INSERT INTO control_calidad.tb_control_calidad_programa_puntos_prueba 
                              (numero_programa_detalle, codigo_parametro, fecha_programada)
                              VALUES (:numeroProgramaDetalle, :codigoParametro, :fechaProgramada)
                          """;

                  s.createNativeQuery(hql,  Object.class)
                      .setParameter("numeroProgramaDetalle", agregado_programa_punto)
                      .setParameter("codigoParametro", i)
                      .setParameter("fechaProgramada", inicio)
                      .executeUpdate();
                }
              }
            }
          }
          if (tipo_generado == 2) {
            System.out.println("Actualizado cantidad de puntos en programa ...  "
                + calidadDAO.actualizarCantidadControlCalidadPrograma(s, listado.size(),
                id_generado));
            System.out.println("FIN EXITO GUARDADO");
            rpta.setId(1);
            rpta.setMensaje("GUARDADO CORRECTAMENTE");
            rpta.setData(listado.toString());
          } else if (tipo_generado == 1) {
            System.out.println("FIN EXITO GENERADO");
            rpta.setId(1);
            rpta.setMensaje("GENERADO CORRECTAMENTE");
            rpta.setData(listado.toString());
          }
        }
      } else {
        rpta.setId(0);
        rpta.setMensaje("ERROR AL CREAR PROGRAMA");
        rpta.setData(listado.toString());
        System.out.println("FIN ERROR");
      }
      //fin de creacion de programa
      tx.commit();
    } catch (Exception e) {
      rpta.setId(3);
      rpta.setMensaje("Excepcion:" + e.getMessage());
      rpta.setData("");
      System.out.println("ERROR");
      if (tx != null) {
        tx.rollback();
      }
      verlog.warn("ERROR: ", e);
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;
  }

  public TO_Respuesta obtenerListadoPuntosPorDistrito(Integer tipoBusquedad, Integer idProvincia,
      Integer idDistrito, Integer idZonal, Integer categoriaPunto) {
    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();

    try {
      s = Sesion.getSesionComercial();

      Map<String, Object> condiciones = new HashMap<>();

      switch (tipoBusquedad) {
        case 1: // POR PROVINCIA Y DISTRITO
          if (idProvincia > 0) {
            condiciones.put("idProvincia", idProvincia);
            condiciones.put("idDistrito", idDistrito);
          }
          break;
        case 2: // POR ZONAL
          condiciones.put("idZonal", idZonal);
          break;
      }

      condiciones.put("idCategoriaPuntoT", String.valueOf(categoriaPunto));

      StringBuilder hql = new StringBuilder("from TbControlCalidadPuntos where 1=1");

      for (String key : condiciones.keySet()) {
        hql.append(" and ").append(key).append(" = :").append(key);
      }

      Query<TbControlCalidadPuntos> query = s.createQuery(hql.toString(), TbControlCalidadPuntos.class);

      for (Map.Entry<String, Object> entry : condiciones.entrySet()) {
        query.setParameter(entry.getKey(), entry.getValue());
      }

      List<TbControlCalidadPuntos> listaBD = query.getResultList();
      JSONArray array = new JSONArray();

      for (TbControlCalidadPuntos o : listaBD) {
        JSONObject jsono = new JSONObject();
        jsono.put("id", o.getIdCodigoPunto());
        jsono.put("punto", o.getIdCodigoPunto());
        jsono.put("descripcion", o.getDescripcion());
        array.add(jsono);
      }

      rpta.setData(array.toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("Listado de Puntos");

    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      Sesion.cerrarSession(s);
    }

    return rpta;
  }

  public TO_Respuesta obtenerParametrosPruebas() {
    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();

    try {
      s = Sesion.getSesionComercial();
      List<TbControlCalidadParametros> listaBD = s.createQuery(
          "from TbControlCalidadParametros order by idAnalisis",
          TbControlCalidadParametros.class
      ).getResultList();
      JSONArray array = new JSONArray();

      for (TbControlCalidadParametros o : listaBD) {
        JSONObject jsono = new JSONObject();
        switch (o.getIdAnalisis()) {
          case 1: {
            jsono.put("idanalisis", "CLORO RESIDUAL");
            break;
          }
          case 2: {
            jsono.put("idanalisis", "FISICO QUIMICO");
            break;
          }
          case 3: {
            jsono.put("idanalisis", "MICROBIOLOGICO");
            break;
          }
          case 4: {
            jsono.put("idanalisis", "HIDROBIOLÓGICO");
            break;
          }
          default: {
            jsono.put("idanalisis", "DESCONOCIDO");
            break;
          }
        }
        jsono.put("codigoparametro", o.getCodigoParametro());
        jsono.put("descripcion", o.getDescripcion());
        jsono.put("frecuencia", o.getFrecuenciaDefecto());
        array.add(jsono);
      }
      rpta.setData(array.toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("Listado de Parametros");
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;
  }

}
