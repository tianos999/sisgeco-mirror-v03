package calidad.dao;

import comercial.dao.entity.calidad.TbControlCalidadParametrosFacadeLocal;
import comercial.dao.entity.calidad.TbControlCalidadProgramaFacadeLocal;
import comercial.dao.entity.calidad.TbControlCalidadProgramaPuntosFacadeLocal;
import comercial.dao.entity.calidad.TbControlCalidadProgramaPuntosPruebaFacadeLocal;
import comercial.dao.entity.calidad.TbControlCalidadProgramacionAnualFacadeLocal;
import comercial.dao.entity.calidad.TbControlCalidadPuntosFacadeLocal;
import comercial.entity.TbControlCalidadParametros;
import comercial.entity.TbControlCalidadPrograma;
import comercial.entity.TbControlCalidadProgramaPuntos;
import comercial.entity.TbControlCalidadProgramaPuntosPrueba;
import comercial.entity.TbControlCalidadProgramacionAnual;
import comercial.entity.TbControlCalidadPuntos;
import comercial.entity.TbDistrito;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbProvincia;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import helper.Fecha;
import helper.Ses;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import to.TO_ControlCalidadPuntos;
import to.TO_Respuesta;
import to.TO_SuministroInspeccionCloroResidual;

@Repository
public class CalidadDAO {
	
	private TbControlCalidadParametrosFacadeLocal tbControlCalidadParametrosFacadeLocal;
	
	private TbControlCalidadProgramaFacadeLocal tbControlCalidadProgramaFacadeLocal;
	
	private TbControlCalidadProgramaPuntosFacadeLocal tbControlCalidadProgramaPuntosFacadeLocal;
	
	private TbControlCalidadProgramaPuntosPruebaFacadeLocal tbControlCalidadProgramaPuntosPruebaFacadeLocal;
	
	private TbControlCalidadProgramacionAnualFacadeLocal tbControlCalidadProgramacionAnualFacadeLocal;
	
	private TbControlCalidadPuntosFacadeLocal tbControlCalidadPuntosFacadeLocal;
	
	private ServicioListas servicioListas;
	
	private ServicioUsuario servicioUsuario;
	
	@Autowired
	public void setTbControlCalidadParametrosFacadeLocal(@Lazy
	TbControlCalidadParametrosFacadeLocal tbControlCalidadParametrosFacadeLocal) {
		this.tbControlCalidadParametrosFacadeLocal = tbControlCalidadParametrosFacadeLocal;
	}
	
	@Autowired
	public void setTbControlCalidadProgramaFacadeLocal(@Lazy
	TbControlCalidadProgramaFacadeLocal tbControlCalidadProgramaFacadeLocal) {
		this.tbControlCalidadProgramaFacadeLocal = tbControlCalidadProgramaFacadeLocal;
	}
	
	@Autowired
	public void setTbControlCalidadProgramaPuntosFacadeLocal(@Lazy
	TbControlCalidadProgramaPuntosFacadeLocal tbControlCalidadProgramaPuntosFacadeLocal) {
		this.tbControlCalidadProgramaPuntosFacadeLocal = tbControlCalidadProgramaPuntosFacadeLocal;
	}
	
	@Autowired
	public void setTbControlCalidadProgramaPuntosPruebaFacadeLocal(@Lazy
	TbControlCalidadProgramaPuntosPruebaFacadeLocal tbControlCalidadProgramaPuntosPruebaFacadeLocal) {
		this.tbControlCalidadProgramaPuntosPruebaFacadeLocal = tbControlCalidadProgramaPuntosPruebaFacadeLocal;
	}
	
	@Autowired
	public void setTbControlCalidadProgramacionAnualFacadeLocal(@Lazy
	TbControlCalidadProgramacionAnualFacadeLocal tbControlCalidadProgramacionAnualFacadeLocal) {
		this.tbControlCalidadProgramacionAnualFacadeLocal = tbControlCalidadProgramacionAnualFacadeLocal;
	}
	
	@Autowired
	public void setTbControlCalidadPuntosFacadeLocal(
	@Lazy TbControlCalidadPuntosFacadeLocal tbControlCalidadPuntosFacadeLocal) {
		this.tbControlCalidadPuntosFacadeLocal = tbControlCalidadPuntosFacadeLocal;
	}
	
	@Autowired
	public void setServicioListas(@Lazy ServicioListas servicioListas) {
		this.servicioListas = servicioListas;
	}
	
	@Autowired
	public void setServicioUsuario(@Lazy ServicioUsuario servicioUsuario) {
		this.servicioUsuario = servicioUsuario;
	}
	
  public void crearControlCalidadParametros(TbControlCalidadParametros tbControlCalidadParametros)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadParametrosFacadeLocal.create(sesion, tbControlCalidadParametros);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void actualizarControlCalidadParametros(
      TbControlCalidadParametros tbControlCalidadParametros) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadParametrosFacadeLocal.edit(sesion, tbControlCalidadParametros);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void eliminarControlCalidadParametros(Session s,
      TbControlCalidadParametros tbControlCalidadParametros) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadParametrosFacadeLocal.remove(sesion, tbControlCalidadParametros);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public TbControlCalidadParametros buscarControlCalidadParametrosByCodigoParametro(
      Long codigo_parametro) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      return tbControlCalidadParametrosFacadeLocal.find(sesion, codigo_parametro);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public List<TbControlCalidadParametros> obtenerListaParametrosControlCalidad() throws Exception {
    Session sesion = null;
    List<TbControlCalidadParametros> lista = null;
    try {
      sesion = Sesion.getSesionComercial();
      //lista = tbControlCalidadParametrosFacadeLocal.findAll(sesion);
      lista = tbControlCalidadParametrosFacadeLocal.listarTodosTbControlCalidadParametrosFacade(
          sesion);
      return lista;
    } catch (Exception e) {
      System.out.println("error en obtenerListaParametrosControlCalidad" + e);
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public List<TbControlCalidadParametros> obtenerListaParametrosControlCalidadOrderDescripcion()
      throws Exception {
    Session sesion = null;
    List<TbControlCalidadParametros> lista = null;
    try {
      sesion = Sesion.getSesionComercial();
      //lista = tbControlCalidadParametrosFacadeLocal.findAll(sesion);
      lista = tbControlCalidadParametrosFacadeLocal.listarTodosTbControlCalidadParametrosFacadeOrderDescripcion(
          sesion);
      return lista;
    } catch (Exception e) {
      System.out.println("error en obtenerListaParametrosControlCalidad" + e);
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  public List<TbControlCalidadParametros> obtenerListaParametrosControlCalidadSinAleatorios()
      throws Exception {
    Session sesion = null;
    List<TbControlCalidadParametros> lista = null;
    try {
      sesion = Sesion.getSesionComercial();
      //lista = tbControlCalidadParametrosFacadeLocal.findAll(sesion);
      //lista = tbControlCalidadParametrosFacadeLocal.listarTodosTbControlCalidadParametrosFacade(sesion);
      return lista;
    } catch (Exception e) {
      System.out.println("error en obtenerListaParametrosControlCalidad" + e);
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  //para TbControlCalidadPrograma
  public void crearControlCalidadPrograma(TbControlCalidadPrograma tbControlCalidadPrograma)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaFacadeLocal.create(sesion, tbControlCalidadPrograma);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void actualizarControlCalidadPrograma(TbControlCalidadPrograma tbControlCalidadPrograma)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaFacadeLocal.edit(sesion, tbControlCalidadPrograma);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public int actualizarCantidadControlCalidadPrograma(Session s, Integer cantidad,
      Long idPrograma) {
    String sql = """
      UPDATE control_calidad.tb_control_calidad_programa 
      SET cantidad = :cantidad 
      WHERE numero_programa = :idPrograma""";

    MutationQuery query = s.createMutationQuery(sql);
    query.setParameter("cantidad", cantidad);
    query.setParameter("idPrograma", idPrograma);

    return query.executeUpdate();
  }

  public void eliminarControlCalidadPrograma(Session s,
      TbControlCalidadPrograma tbControlCalidadPrograma) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaFacadeLocal.remove(sesion, tbControlCalidadPrograma);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public TbControlCalidadPrograma buscarControlCalidadProgramaByNumeroPrograma(Session s,
      Long numero_programa) throws Exception {
    return tbControlCalidadProgramaFacadeLocal.find(s, numero_programa);
  }
//para TbControlCalidadProgramaPuntos

  public void crearControlCalidadProgramaPuntos(
      TbControlCalidadProgramaPuntos tbControlCalidadProgramaPuntos) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosFacadeLocal.create(sesion, tbControlCalidadProgramaPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void actualizarControlCalidadProgramaPuntos(Session s,
      TbControlCalidadProgramaPuntos tbControlCalidadProgramaPuntos) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosFacadeLocal.edit(sesion, tbControlCalidadProgramaPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void eliminarControlCalidadProgramaPuntos(Session s,
      TbControlCalidadProgramaPuntos tbControlCalidadProgramaPuntos) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosFacadeLocal.remove(sesion, tbControlCalidadProgramaPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public TbControlCalidadProgramaPuntos buscarControlCalidadProgramaPuntosByNumeroProgramaDetalle(
      Session s, Long numero_programa_detalle) throws Exception {
    return tbControlCalidadProgramaPuntosFacadeLocal.find(s, numero_programa_detalle);
  }
//para TbControlCalidadProgramaPuntosPrueba

  public void crearControlCalidadProgramaPuntosPrueba(
      TbControlCalidadProgramaPuntosPrueba tbControlCalidadProgramaPuntosPrueba) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosPruebaFacadeLocal.create(sesion,
          tbControlCalidadProgramaPuntosPrueba);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void actualizarControlCalidadProgramaPuntosPrueba(Session s,
      TbControlCalidadProgramaPuntosPrueba tbControlCalidadProgramaPuntosPrueba) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosPruebaFacadeLocal.edit(sesion,
          tbControlCalidadProgramaPuntosPrueba);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void eliminarControlCalidadProgramaPuntosPrueba(Session s,
      TbControlCalidadProgramaPuntosPrueba tbControlCalidadProgramaPuntosPrueba) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramaPuntosPruebaFacadeLocal.remove(sesion,
          tbControlCalidadProgramaPuntosPrueba);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public TbControlCalidadProgramaPuntosPrueba buscarControlCalidadProgramaPuntosPruebaById(
      Session s, Long id_corr_control_calidad_programa_puntos_prueba) throws Exception {
    return tbControlCalidadProgramaPuntosPruebaFacadeLocal.find(s,
        id_corr_control_calidad_programa_puntos_prueba);
  }
//para TbControlCalidadProgramacionAnual

  public void crearControlCalidadProgramacionAnual(
      TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramacionAnualFacadeLocal.create(sesion,
          tbControlCalidadProgramacionAnual);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void actualizarControlCalidadProgramacionAnual(Session s,
      TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramacionAnualFacadeLocal.edit(sesion,
          tbControlCalidadProgramacionAnual);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public void eliminarControlCalidadProgramacionAnual(Session s,
      TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual) throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadProgramacionAnualFacadeLocal.remove(sesion,
          tbControlCalidadProgramacionAnual);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  public TbControlCalidadProgramacionAnual buscarControlCalidadProgramacionAnualByAnio(Session s,
      Integer anio) throws Exception {
    return tbControlCalidadProgramacionAnualFacadeLocal.find(s, anio);
  }

  public TbControlCalidadProgramacionAnual buscarControlCalidadProgramacionAnualByAnioPunto(
      Integer anio, TbControlCalidadPuntos tbControlCalidadPuntos) throws Exception {

    Session sesion = null;
    TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual = null;
    try {
      sesion = Sesion.getSesionComercial();
      tbControlCalidadProgramacionAnual = sesion.createQuery(
              "from TbControlCalidadProgramacionAnual o where o.anio = :anio and o.idCodigoPunto = :punto",
              TbControlCalidadProgramacionAnual.class)
          .setParameter("anio", anio)
          .setParameter("punto", tbControlCalidadPuntos)
          .uniqueResult();
      return tbControlCalidadProgramacionAnual;
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  //para TbControlCalidadPuntos
  public void crearControlCalidadPuntos(TbControlCalidadPuntos tbControlCalidadPuntos)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadPuntosFacadeLocal.create(sesion, tbControlCalidadPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  public void actualizarControlCalidadPuntos(TbControlCalidadPuntos tbControlCalidadPuntos)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadPuntosFacadeLocal.edit(sesion, tbControlCalidadPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  public void eliminarControlCalidadPuntos(Session s, TbControlCalidadPuntos tbControlCalidadPuntos)
      throws Exception {
    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      this.tbControlCalidadPuntosFacadeLocal.remove(sesion, tbControlCalidadPuntos);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public TbControlCalidadPuntos buscarControlCalidadPuntosByIdCodigoPunto(String id_codigo_punto)
      throws Exception {

    Session sesion = null;
    try {
      sesion = Sesion.getSesionComercial();
      return tbControlCalidadPuntosFacadeLocal.find(sesion, id_codigo_punto);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }
  }

  public List<TO_ControlCalidadPuntos> obtenerListaPuntosControlCalidad() throws Exception {
    Session sesion = null;
    int cantidad = 0;
    List<TbControlCalidadPuntos> lista = null;
    List<TO_ControlCalidadPuntos> listaTo = new ArrayList<TO_ControlCalidadPuntos>();
    try {
      sesion = Sesion.getSesionComercial();
      lista = tbControlCalidadPuntosFacadeLocal.listarTodosTbControlCalidadPuntosFacade(sesion);
      for (TbControlCalidadPuntos punto : lista) {
        TO_ControlCalidadPuntos o = new TO_ControlCalidadPuntos();
        o.setIdCodigoPunto(punto.getIdCodigoPunto());
        o.setIdCategoriaPuntoT(punto.getIdCategoriaPuntoT());
        o.setIdZonal(punto.getIdZonal());
        o.setIdLocalidad(punto.getIdLocalidad());
        o.setIdProvincia(punto.getIdProvincia());
        o.setIdDistrito(punto.getIdDistrito());
        o.setNumSectorComercial(punto.getNumSectorComercial());
        o.setNumSectorAgua(punto.getNumSectorAgua());
        o.setNumInscripcion(punto.getNumInscripcion());
        o.setDescripcion(punto.getDescripcion());
        o.setDireccion(punto.getDireccion());
        o.setCodigoSiccal(punto.getCodigoSiccal());
        o.setCodigoSunass(punto.getCodigoSunass());
        TbDistrito distrito = servicioListas.buscarDistrito(punto.getIdProvincia(),
            punto.getIdDistrito());
        o.setDescDistrito(distrito.getDescripcionDistrito());
        TbProvincia provincia = servicioListas.buscarProvincia(punto.getIdProvincia());
        o.setDescProvincia(provincia.getDescripcionProvincia());

        listaTo.add(o);
      }
      return listaTo;
    } catch (Exception e) {
      System.out.println("error en obtenerListaPuntosControlCalidad " + e);
      throw e;
    } finally {
      Sesion.cerrarSession(sesion);
    }

  }

  public Integer obtenerNumeroDeDias(Integer codigoFrecuencia) {
    Integer numeroDias = -1;
    switch (codigoFrecuencia) {
      case 1:
        numeroDias = 1;
        break;
      case 2:
        numeroDias = 7;
        break;
      case 3:
        numeroDias = 15;
        break;
      case 4:
        numeroDias = 30;
        break;
      case 5:
        numeroDias = 60;
        break;
      case 6:
        numeroDias = 90;
        break;
      case 7:
        numeroDias = 180;
        break;
      case 8:
        numeroDias = 365;
        break;
      default:
        numeroDias = -1;
        break;
    }
    return numeroDias;
  }

  public TbObjetoTipo obtenerObjeto(TbObjetoTipo t) {
    return t;
  }

  // no esta em uso
  public TO_Respuesta obtenerListadoPuntosProgramados(Integer idProvincia, Integer idDistrito,
      String fechaProgramada) throws ParseException {
    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();
    List<TbControlCalidadPuntos> listaBD;
    try {
      s = Sesion.getSesionComercial();
      //
      listaBD = s.createNativeQuery(
              "SELECT * FROM control_calidad.sp_cal_puntos_programados_distrito_fecha(:idProvincia, :idDistrito, :fechaProgramada)",
              TbControlCalidadPuntos.class)
          .setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito)
          .setParameter("fechaProgramada", new Fecha(fechaProgramada).getDate())
          .getResultList();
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

  public TO_Respuesta obtenerListadoPuntosTodos() {
    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();
    // List<TbControlCalidadPuntos> listaBD;
    List<TO_ControlCalidadPuntos> listaPuntosTO;
    try {
      s = Sesion.getSesionComercial();
      //
//            listaBD = s.createSQLQuery("SELECT * FROM control_calidad.tb_control_calidad_puntos")
//                    .addEntity(TbControlCalidadPuntos.class)
//                    // .setResultTransformer(Transformers.aliasToBean(TbControlCalidadPuntos.class))
//                    .list();
      listaPuntosTO = obtenerListaPuntosControlCalidad();
      JSONArray array = new JSONArray();
      for (TO_ControlCalidadPuntos o : listaPuntosTO) {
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

  //para registrar inspecciones en puntos fijos
  public TO_Respuesta obtenerParametrosPruebasProgramados(String fechaProgramada,
      String idCodigoPunto) {

    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      s = Sesion.getSesionComercial();
      List<TbControlCalidadParametros> listaBD = s
          .createNativeQuery(
              "SELECT * FROM control_calidad.sp_cal_parametros_programados_by_fecha_punto(:fecha, :codigoPunto)",
              TbControlCalidadParametros.class
          )
          .setParameter("fecha", new Fecha(fechaProgramada).getDate())
          .setParameter("codigoPunto", idCodigoPunto)
          .getResultList();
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
            jsono.put("idanalisis", "HIDROBIOLOGICO");
            break;
          }
          default: {
            jsono.put("idanalisis", "DESCONOCIDO");
            break;
          }
        }
        jsono.put("codigoparametro", o.getCodigoParametro());
        jsono.put("descripcion", o.getDescripcion());
        jsono.put("unidad", o.getUnidad());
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

  //para registrar inspecciones en redes de distribucion, esta funcion busca todos los puntos
  public TO_Respuesta obtenerSuministrosParaInspeccionCloroResidual(String fechaProgramada,
      Integer idProvincia, Integer idDistrito) {

    Session s = null;
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      s = Sesion.getSesionComercial();
      List<TO_SuministroInspeccionCloroResidual> listaBD = s.createNativeQuery(
              "SELECT * FROM control_calidad.sp_cal_getsuministros_para_inspeccion_cloro_residual(:fecha, :provincia, :distrito)",
              TO_SuministroInspeccionCloroResidual.class)
          .setParameter("fecha", new Fecha(fechaProgramada).getDate())
          .setParameter("provincia", idProvincia)
          .setParameter("distrito", idDistrito)
          .getResultList();
      JSONArray array = new JSONArray();
      if (!listaBD.isEmpty()) {
        for (TO_SuministroInspeccionCloroResidual o : listaBD) {
          JSONObject jsono = new JSONObject();
          jsono.put("sector", o.getSector());
          jsono.put("suministro", o.getSuministro());
          jsono.put("usuario", o.getUsuario());
          jsono.put("direccion", o.getDireccion());
          jsono.put("valor", ((o.getValor() != null) ? (o.getValor()) : ("")));
          if (o.getFecha() != null) {
            Fecha fecha_nueva = new Fecha(o.getFecha(), Fecha.DATE_FORMAT_DEFAULT);
            jsono.put("fecha", fecha_nueva.getFecha());
          } else {
            jsono.put("fecha", o.getFecha());
          }
          jsono.put("hora", o.getHora());
          array.add(jsono);
        }
      }

      rpta.setData(array.toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("Listado de Suministros para inspeccion Cloro Residual");
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;
  }

  public Boolean ingresaronDatosInpeccionEnPuntoFechaProgramada(String fechaProgramada,
      String idCodigoPunto) {
    //devuleve true si ya se han ingresado datos en ese punto para esa fecha programada
    Session s = null;
    Boolean rpta = false;
    try {
      s = Sesion.getSesionComercial();
      //devuelve datos si no han ingresado datos en ese punto -ll- si devuele datos=no han ingresado datos (debe retornar false) --si devuleve vacio==ya ingresaron datos(debe retorna true)
      List<TbControlCalidadParametros> listaBD = s
          .createNativeQuery(
              "SELECT * FROM control_calidad.sp_cal_prueba_ya_ingresada_en_punto_by_fecha_programada(:fecha, :codigoPunto)",
              TbControlCalidadParametros.class
          )
          .setParameter("fecha", new Fecha(fechaProgramada).getDate())
          .setParameter("codigoPunto", idCodigoPunto)
          .getResultList();

      if (listaBD.isEmpty()) {
        rpta = true;
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;
  }

  public Integer guardarDatosDeInspeccionParametroEnPuntoFechaProgramada(String fechaProgramada,
      String idCodigoPunto, Long codigoParametro, BigDecimal valor, Date fecha, String hora,
      String observacion) throws ParseException {
    System.out.println("hora= " + hora + " Fecha con hora=" + (Fecha.getTimeFromHourString(hora)));
    Session s = null;
    Integer retorno = 0;

    try {
      s = Sesion.getSesionComercial();
      
      String sql = """
  		SELECT * FROM control_calidad.sp_cal_guardar_parametro_de_inspeccion_en_punto_fijo(
      		:fechaProgramada,
      		:idCodigoPunto,
      		:codigoParametro,
      		:fecha01,
      		:valor,
      		:hora,
      		:fecha02,
      		:dniUsuario,
      		:usuarioLogueado,
      		:observacion
      		)""";
      
      retorno = s.createNativeQuery(sql, Integer.class)
          .setParameter("fechaProgramada", new Fecha(fechaProgramada).getDate())
          .setParameter("idCodigoPunto", idCodigoPunto)//String(1, idCodigoPunto)
          .setParameter("codigoParametro", codigoParametro)
          .setParameter("fecha01", fecha)
          .setParameter("valor", valor)
          .setParameter("hora", hora.toUpperCase())
          .setParameter("fecha02", new Fecha().getDate())
          .setParameter("dniUsuario", servicioUsuario.getDniUsuario())
          .setParameter("usuarioLogueado", servicioUsuario.getUsuarioLogueado())
          .setParameter("observacion", observacion)
          .uniqueResult();
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      Sesion.cerrarSession(s);
    }
    return retorno;
  }

  public TO_Respuesta guardarProgramaControlCalidad(Integer idProvincia, Integer idDistrito,
      String idPunto, String parametros) throws Exception {
    Fecha fecha_actual = new Fecha();
    TO_Respuesta respuesta = new TO_Respuesta();
    Session s = null;
    Transaction tx = null;
    try {
      s = Sesion.getSesionComercial();
      tx = Ses.beginTransaction(s);
      
      JSONArray jsona = JSONArray.fromObject(parametros);
      TbControlCalidadPrograma tbControlCalidadPrograma = null;
      tbControlCalidadPrograma = new TbControlCalidadPrograma();
      tbControlCalidadPrograma.setIdProvincia(idProvincia);
      tbControlCalidadPrograma.setIdDistrito(idDistrito);
      TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
      Integer idZonal = Integer.parseInt(tbDistrito.getIdCorrZonal().toString());
      Integer idLocalidad = Integer.parseInt(tbDistrito.getIdCorrLocalidad().toString());
      tbControlCalidadPrograma.setIdZonal(idZonal);
      tbControlCalidadPrograma.setIdLocalidad(idLocalidad);
      tbControlCalidadPrograma.setCantidad(1);
      tbControlCalidadPrograma.setFlagCierre(false);
      tbControlCalidadPrograma.setIdTipoProgramaSiccalT("1");// 1 = PUNTO FIJO | 2 = ALEATORIo
      //tbControlCalidadPrograma.setFecha(fecha_actual.getDate());//debe ser nulla
      tbControlCalidadPrograma.setFechaGeneracion(fecha_actual.getDate());
      tbControlCalidadPrograma.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
      tbControlCalidadPrograma.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
      tbControlCalidadPrograma.setIdTipoIngresoProgramaT(
          Parametro.idTipoIngresoPrograma_INGRESO_AUTOMATICO.getVal());
      s.save(tbControlCalidadPrograma);
      s.flush();
      Long id_generado = tbControlCalidadPrograma.getNumeroPrograma();
      TbControlCalidadProgramaPuntos tbControlCalidadProgramaPuntos = null;
      if (id_generado != null) {
        //guardamos tbControlCalidadProgramaPuntos
        tbControlCalidadProgramaPuntos = new TbControlCalidadProgramaPuntos();
        tbControlCalidadProgramaPuntos.setNumeroPrograma(tbControlCalidadPrograma);
        TbControlCalidadPuntos tbControlCalidadPuntos = null;
        tbControlCalidadPuntos = tbControlCalidadPuntosFacadeLocal.find(s, idPunto);
        tbControlCalidadProgramaPuntos.setIdCodigoPunto(tbControlCalidadPuntos);
        s.save(tbControlCalidadProgramaPuntos);
        s.flush();
        Long id_numero_programa_detalle = tbControlCalidadProgramaPuntos.getNumeroProgramaDetalle();
        if (id_numero_programa_detalle != null) {
          //guardamos todos los tbControlCalidadProgramaPuntosPruebas
          TbControlCalidadProgramaPuntosPrueba tbControlCalidadProgramaPuntosPrueba = null;
          Integer anio_actual = fecha_actual.getAnio();
          Fecha fecha_maxima = new Fecha("31/12/" + anio_actual);
          for (int i = 0; i < jsona.size(); i++) {
            JSONObject jSONObject = jsona.getJSONObject(i);
            Long codigoParametro = jSONObject.getLong("codigoparametro");
            Integer frecuencia = jSONObject.getInt("frecuencia");
            String fechaini = jSONObject.getString("fechaini");

            TbControlCalidadParametros tbControlCalidadParametros = tbControlCalidadParametrosFacadeLocal.find(
                s, codigoParametro);
            //Fecha fecha_inicial = new Fecha(fechaini);
            //Date date_inicial = fecha_inicial.getDate();
            //analizamos los casos

            Fecha fecha_temp = new Fecha(fechaini);
            Date date_temp = fecha_temp.getDate();
            switch (frecuencia) {
              case 1:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarDiasFecha(date_temp, 1));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 7:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarDiasFecha(date_temp, 7));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 15:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarDiasFecha(date_temp, 15));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 30:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarMesesFecha(date_temp, 1));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 60:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarMesesFecha(date_temp, 2));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 90:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarMesesFecha(date_temp, 3));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 180:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarMesesFecha(date_temp, 6));
                  date_temp = fecha_temp.getDate();
                }
                break;
              case 365:
                while (date_temp.compareTo(fecha_maxima.getDate()) <= 0) {
                  //agregamos fechas
                  tbControlCalidadProgramaPuntosPrueba = new TbControlCalidadProgramaPuntosPrueba();
                  tbControlCalidadProgramaPuntosPrueba.setCodigoParametro(
                      tbControlCalidadParametros);
                  tbControlCalidadProgramaPuntosPrueba.setNumeroProgramaDetalle(
                      tbControlCalidadProgramaPuntos);
                  tbControlCalidadProgramaPuntosPrueba.setFechaProgramada(date_temp);
                  s.save(tbControlCalidadProgramaPuntosPrueba);
                  s.flush();
                  fecha_temp = new Fecha(fecha_temp.sumarMesesFecha(date_temp, 12));
                  date_temp = fecha_temp.getDate();
                }
                break;
              default:
                System.out.println("Días incorrectos");
                break;
            }
          }
          TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual = new TbControlCalidadProgramacionAnual();
          tbControlCalidadProgramacionAnual.setAnio(anio_actual);
          tbControlCalidadProgramacionAnual.setFechaGeneracion(fecha_actual.getDate());
          tbControlCalidadProgramacionAnual.setIdCodigoPunto(tbControlCalidadPuntos);
          s.save(tbControlCalidadProgramacionAnual);
          s.flush();
        }
      }
      respuesta.setMensaje(
          "SE GENER&Oacute; SATISFACTORIAMENTE EL PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS");
      respuesta.setId(TO_Respuesta.EXITO);
      tx.commit();
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("Excepcion:" + e.getMessage());
      respuesta.setData("");
      if (tx != null) {
        tx.rollback();
      }
    } finally {
      Sesion.cerrarSession(s);
    }
    return respuesta;
  }
}