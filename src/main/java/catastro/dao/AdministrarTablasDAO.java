package catastro.dao;

import comercial.dao.entity.TbCicloFacadeLocal;
import comercial.dao.entity.TbCicloMedicionFacadeLocal;
import comercial.dao.entity.TbCiiuFacadeLocal;
import comercial.dao.entity.TbClienteDireccionFacadeLocal;
import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.dao.entity.TbManzanaFacadeLocal;
import comercial.dao.entity.TbObjetoFacadeLocal;
import comercial.dao.entity.TbRutaRepartoFacadeLocal;
import comercial.dao.entity.TbSectorAguaFacadeLocal;
import comercial.dao.entity.TbSectorCalidadAguaFacadeLocal;
import comercial.dao.entity.TbSectorComercialFacadeLocal;
import comercial.dao.entity.TbSectorDesagueFacadeLocal;
import comercial.dao.entity.TbSectorOperacionalFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCiiuPK;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.sql.DataSource;
import mac.business.BussinessSolicitudesLocal;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import pojo.Grupo;
import pojo.entity.ca_TableBeanBinding_ObjetoTipo;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;
import to.TO_Ciclos;
import to.TO_Consulta;

@Repository("administrarTablasDAOCatastro")
public class AdministrarTablasDAO implements AdministrarTablasDAOLocal {

  private static final Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);

  private Transaction transaccion;

  private DataSourceTransactionManager traComercial;

  private DataSource dsComercial;

  private final TbSectorAguaFacadeLocal tbSectorAguaFacadeLocal;

  private final TbSectorCalidadAguaFacadeLocal tbSectorCalidadAguaFacadeLocal;

  private final TbSectorDesagueFacadeLocal tbSectorDesagueFacadeLocal;

  private final TbObjetoFacadeLocal tbObjetoFacadeLocal;

  private final ServicioUsuario servicioUsuario;

  private final TbClienteDireccionFacadeLocal tbClienteDireccionFacadeLocal;

  private final TbCicloFacadeLocal tbCicloFacadeLocal;

  private final TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal;

  private final TbSectorComercialFacadeLocal tbSectorComercialFacadeLocal;

  private final TbSectorOperacionalFacadeLocal tbSectorOperacionalFacadeLocal;

  private final TbGrupoFacadeLocal tbGrupoFacadeLocal;

  private final TbServicioFacadeLocal tbServicioFacadeLocal;

  private final TbManzanaFacadeLocal tbManzanaFacadeLocal;

  private final TbViaFacadeLocal tbViaFacadeLocal;

  private final TbZonaFacadeLocal tbZonaFacadeLocal;

  private final TbCiiuFacadeLocal tbCiiuFacadeLocal;

  private final TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;

  private final ServicioParametros servicioParametros;

  private final BussinessSolicitudesLocal bussinessSolicitudesLocal;

  @Autowired
  public AdministrarTablasDAO(TbSectorAguaFacadeLocal tbSectorAguaFacadeLocal,
      TbSectorCalidadAguaFacadeLocal tbSectorCalidadAguaFacadeLocal,
      TbSectorDesagueFacadeLocal tbSectorDesagueFacadeLocal,
      TbObjetoFacadeLocal tbObjetoFacadeLocal, ServicioUsuario servicioUsuario,
      TbClienteDireccionFacadeLocal tbClienteDireccionFacadeLocal,
      TbCicloFacadeLocal tbCicloFacadeLocal, TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal,
      TbSectorComercialFacadeLocal tbSectorComercialFacadeLocal,
      TbSectorOperacionalFacadeLocal tbSectorOperacionalFacadeLocal,
      TbGrupoFacadeLocal tbGrupoFacadeLocal, TbServicioFacadeLocal tbServicioFacadeLocal,
      TbManzanaFacadeLocal tbManzanaFacadeLocal, TbViaFacadeLocal tbViaFacadeLocal,
      TbZonaFacadeLocal tbZonaFacadeLocal, TbCiiuFacadeLocal tbCiiuFacadeLocal,
      TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal, ServicioParametros servicioParametros,
      BussinessSolicitudesLocal bussinessSolicitudesLocal) {
    this.tbSectorAguaFacadeLocal = tbSectorAguaFacadeLocal;
    this.tbSectorCalidadAguaFacadeLocal = tbSectorCalidadAguaFacadeLocal;
    this.tbSectorDesagueFacadeLocal = tbSectorDesagueFacadeLocal;
    this.tbObjetoFacadeLocal = tbObjetoFacadeLocal;
    this.servicioUsuario = servicioUsuario;
    this.tbClienteDireccionFacadeLocal = tbClienteDireccionFacadeLocal;
    this.tbCicloFacadeLocal = tbCicloFacadeLocal;
    this.tbCicloMedicionFacadeLocal = tbCicloMedicionFacadeLocal;
    this.tbSectorComercialFacadeLocal = tbSectorComercialFacadeLocal;
    this.tbSectorOperacionalFacadeLocal = tbSectorOperacionalFacadeLocal;
    this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
    this.tbServicioFacadeLocal = tbServicioFacadeLocal;
    this.tbManzanaFacadeLocal = tbManzanaFacadeLocal;
    this.tbViaFacadeLocal = tbViaFacadeLocal;
    this.tbZonaFacadeLocal = tbZonaFacadeLocal;
    this.tbCiiuFacadeLocal = tbCiiuFacadeLocal;
    this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
    this.servicioParametros = servicioParametros;
    this.bussinessSolicitudesLocal = bussinessSolicitudesLocal;
  }

  @Override
  public String guardarCliente(Session sesion, TbCliente tbCliente,
      TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception {
    String mensaje = "";
    try {
      transaccion = sesion.beginTransaction();
      if (tbClienteDireccion != null) {
        sesion.persist(tbClienteDireccion);
        sesion.flush();

      }
      if (tbCliente != null) {
        Long idCorrCliente =
            sesion.createNativeQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')", Long.class)
                .getSingleResult();

        tbCliente.setIdCorrCliente(idCorrCliente);
        tbCliente.setFechaRegistro(new Fecha().getDate());
        tbCliente.setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
        tbCliente
            .setNombreUsuarioRegistro(servicioUsuario.getUsuarioPlataforma().getNombreCalculado());
        tbCliente.setTbClienteDireccion(tbClienteDireccion);

        sesion.persist(tbCliente);
        sesion.flush();

        if (tbSuministro != null) {
          tbSuministro.setIdCorrClienteReceptorNotificacion(idCorrCliente);
          sesion.merge(tbSuministro);
          sesion.flush();
        }
      }
      transaccion.commit();
      mensaje = "Se guard&oacute; suministro correctamente";

    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw e;
    }
    return mensaje;
  }

  @Override
  public void actualizarCliente(Session sesion, TbCliente tbCliente,
      TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception {
    try {
      transaccion = sesion.beginTransaction();
      if (tbClienteDireccion != null) {
        sesion.merge(tbClienteDireccion);
        sesion.flush();

      }
      if (tbCliente != null) {
        Long idCorrCliente = tbCliente.getIdCorrCliente() == null
            ? sesion.createQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')", Long.class)
                .uniqueResult()
            : tbCliente.getIdCorrCliente();
        tbCliente.setIdCorrCliente(idCorrCliente);
        tbCliente.setTbClienteDireccion(tbClienteDireccion);
        tbCliente.setFechaActualizacion(Calendar.getInstance().getTime());
        /* Actualizar el nombre del cliente en tbsuministro */
        Collection<TbSuministroTitular> listSumTit = tbCliente.getTbSuministroTitularCollection();
        if (listSumTit != null && !listSumTit.isEmpty()) {
          for (TbSuministroTitular st : listSumTit) {
            if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(st.getIdTipoResponsableT())
                && st.getHabilitado()) {
              TbSuministro tbSuministro2 = st.getTbSuministro();
              tbSuministro2.setNombreTitularSuministro(tbCliente.getNombreCompleto());
              registrarComportamientoComercial(sesion, st, tbCliente);
              if (tbSuministro != null
                  && tbSuministro2.getNumInscripcion().equals(tbSuministro.getNumInscripcion())) { // para
                                                                                                   // evitar
                                                                                                   // el:
                                                                                                   // a
                                                                                                   // different
                                                                                                   // object
                                                                                                   // with
                                                                                                   // the
                                                                                                   // same
                                                                                                   // identifier
                                                                                                   // value
                                                                                                   // was
                                                                                                   // already
                                                                                                   // associated
                                                                                                   // with
                                                                                                   // the
                                                                                                   // session:
                                                                                                   // [comercial.entity.TbSuministro#10002898]
                System.out.println("AA");
                tbSuministro2
                    .setIdTipoActividadNoDomesticaT(tbSuministro.getIdTipoActividadNoDomesticaT());
                tbSuministro2
                    .setNombreActividadNoDomestica(tbSuministro.getNombreActividadNoDomestica());
                tbSuministro = tbSuministro2;
              }
            }
          }
        }
        sesion.merge(tbCliente);
        sesion.flush();
        if (tbSuministro != null) {
          tbSuministro.setIdCorrClienteReceptorNotificacion(idCorrCliente);
          sesion.merge(tbSuministro);
          sesion.flush();
        }
      }
      transaccion.commit();


    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      if (transaccion != null) {
        transaccion.rollback();
      }
      verlog.warn(e.toString(), e);
      throw e;
    }
  }

  @Override
  public TbCliente buscarCliente(Session sesion, TbClientePK tbClientePK) throws RuntimeException {
    try {
      String hql = "FROM TbCliente c JOIN FETCH c.tbClienteDireccion WHERE c.tbClientePK = :pk";
      return sesion.createQuery(hql, TbCliente.class).setParameter("pk", tbClientePK)
          .uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage(), e);
      throw e;
    }
  }

  @Override
  public TbClienteDireccion buscarClienteDireccion(Session s, Long idDireccionCliente) {
    return tbClienteDireccionFacadeLocal.find(s, idDireccionCliente);
  }

  @Override
  public TbClienteDireccion guardarClienteDireccion(Session s,
      TbClienteDireccion tbClienteDireccion) throws Exception {
    tbClienteDireccionFacadeLocal.create(s, tbClienteDireccion);
    return tbClienteDireccion;
  }

  @Override
  public TbClienteDireccion actualizaClienteDireccion(Session s,
      TbClienteDireccion tbClienteDireccion) throws Exception {
    tbClienteDireccionFacadeLocal.edit(s, tbClienteDireccion);
    return tbClienteDireccion;
  }

  @Override
  public List<TbCliente> buscarClientes(Session sesion, String nombre_cliente,
      String id_tipo_documento_t, String id_cliente) throws Exception {
    List<TbCliente> lista;
    try {
      if (!nombre_cliente.isEmpty()) {
        
        String hql01 = """
          FROM TbCliente as o 
          join fetch o.tbClienteDireccion as d 
          where 
          CONCAT(o.nombreCliente,' ', case when o.apellidoPaterno is null then '' else o.apellidoPaterno end,' ',case when o.apellidoMaterno is null then '' else o.apellidoMaterno end) 
          like UPPER(:nombre_cliente)""";
        
        lista = sesion.createQuery(hql01, TbCliente.class)
            .setParameter("nombre_cliente", "%" + nombre_cliente.trim() + "%")
            .getResultList();
      } else {
        
        String hql02 = """
                FROM TbCliente as o 
                join fetch o.tbClienteDireccion as d 
                where o.tbClientePK.idCliente like :id_cliente 
                and o.tbClientePK.idTipoDocumentoT = :id_tipo_documento_t""";
        
        lista = sesion.createQuery(hql02, TbCliente.class)
            .setParameter("id_cliente", id_cliente)
            .setParameter("id_tipo_documento_t", id_tipo_documento_t)
            .getResultList();
      }
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      throw e;
    }
    return lista;
  }

  @Override
  public void guardarServicio(Session s, TbServicio tbServicio) throws Exception {
    tbServicioFacadeLocal.create(s, tbServicio);
  }

  @Override
  public void actualizarServicio(Session s, TbServicio tbServicio) throws Exception {
    tbServicioFacadeLocal.edit(s, tbServicio);
  }

  @Override
  public TbServicio buscarServicio(Session s, int num_servicio) {
    return tbServicioFacadeLocal.find(s, num_servicio);
  }

  @Override
  public void eliminarServicio(Session s, TbServicio tbServicio) throws Exception {
    tbServicioFacadeLocal.remove(s, tbServicio);
  }

  @Override
  public List<TbServicio> obtenerTodosServicios(Session s) {
    return tbServicioFacadeLocal.findAll(s);
  }

  @Override
  public int buscarSiguienteIdCiclo(Session s, TbCicloPK tbCicloPK) throws Exception {
    String hql = """
        SELECT MAX(c.tbCicloPK.idCiclo) FROM TbCiclo c
        WHERE c.tbCicloPK.idProvinciaCiclo = :provincia
        AND c.tbCicloPK.idDistritoCiclo = :distrito
        """;
    Integer maxId =
        s.createQuery(hql, Integer.class).setParameter("provincia", tbCicloPK.getIdProvinciaCiclo())
            .setParameter("distrito", tbCicloPK.getIdDistritoCiclo()).uniqueResult();
    return (maxId != null ? maxId + 1 : 1);
  }

  @Override
  public boolean guardarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
    boolean ban = false;
    try {
      this.tbCicloFacadeLocal.create(s, tbCiclo);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public boolean actualizarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
    boolean ban = false;
    try {
      this.tbCicloFacadeLocal.edit(s, tbCiclo);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public boolean eliminarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
    boolean ban = false;
    try {
      this.tbCicloFacadeLocal.remove(s, tbCiclo);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public List<TbCiclo> listarCiclos(Session s) {
    return this.tbCicloFacadeLocal.findAll(s);
  }

  @Override
  public List<TbCiclo> listarCiclos(Session s, int provincia, int distrito) throws Exception {
    return this.tbCicloFacadeLocal.buscarCiclosVigentes(s, provincia, distrito);
  }

  @Override
  public List<TO_Ciclos> getCiclos(Session s, int provincia, int distrito) throws Exception {
    try {
      String sql = "select * from sp_cat_get_ciclos(:provincia, :distrito)";
      List<Object[]> resultados = s.createNativeQuery(sql, Object[].class)
          .setParameter("provincia", provincia).setParameter("distrito", distrito).getResultList();
      List<TO_Ciclos> lista = new ArrayList<>(resultados.size());
      for (Object[] fila : resultados) {
        TO_Ciclos ciclo = new TO_Ciclos();
        ciclo.setDescripcion((String) fila[0]);
        ciclo.setP_id_ciclo((Integer) fila[1]);
        lista.add(ciclo);
      }
      return lista;
    } catch (Exception e) {
      verlog.warn("getCiclosDAO--------> {}", e.getMessage(), e);
      throw e;
    }
  }

  @Override
  public List<TbCicloMedicion> listarCiclosMedicion(Session s) {
    return this.tbCicloMedicionFacadeLocal.listarCiclosMedicion(s);
  }

  @Override
  public boolean guardarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion)
      throws Exception {
    boolean ban;
    try {
      this.tbCicloMedicionFacadeLocal.create(s, tbCicloMedicion);
      ban = true;
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      throw e;
    }
    return ban;
  }

  @Override
  public boolean actualizarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion)
      throws Exception {
    boolean ban = false;
    try {
      this.tbCicloMedicionFacadeLocal.edit(s, tbCicloMedicion);
      ban = true;
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      throw e;
    }
    return ban;
  }

  @Override
  public boolean eliminarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion)
      throws Exception {
    boolean ban = false;
    try {
      this.tbCicloMedicionFacadeLocal.remove(s, tbCicloMedicion);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(Session sesion,
      TbPeriodoPK tbPeriodoPK, int id_provincia, int id_distrito, int idCiclo) {
    try {
      String hql = """
              from TbCicloMedicion t
              join fetch t.tbCiclo
              join fetch t.tbPeriodo
              where t.tbCicloMedicionPK.idProvinciaCiclo = :idProvincia
                and t.tbCicloMedicionPK.idDistritoCiclo = :idDistrito
                and t.tbCicloMedicionPK.idCiclo = :idCiclo
                and t.tbCicloMedicionPK.idPeriodoAnio = :anio
                and t.tbCicloMedicionPK.idPeriodoMes = :mes
          """;

      return sesion.createQuery(hql, TbCicloMedicion.class)
          .setParameter("idProvincia", id_provincia).setParameter("idDistrito", id_distrito)
          .setParameter("idCiclo", idCiclo).setParameter("anio", tbPeriodoPK.getIdPeriodoAnio())
          .setParameter("mes", tbPeriodoPK.getIdPeriodoMes()).getResultList();

    } catch (Exception e) {
      verlog.warn("Error al buscar ciclos de medición: {}", e.getMessage(), e);
      throw e;
    }
  }

  @Override
  public TbCiclo buscarTbCiclo(Session s, TbCicloPK tbCicloPK) {
    return this.tbCicloFacadeLocal.find(s, tbCicloPK);
  }

  @Override
  public TbCicloMedicion buscarTbCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) {
    return this.tbCicloMedicionFacadeLocal.find(s, tbCicloMedicionPK);
  }

  /***************/
  @Override
  public List<TbGrupo> listarTbGrupos(Session s) {
    String hql = """
            from TbGrupo
            where flagHabilitado = true
        """;
    return s.createQuery(hql, TbGrupo.class).getResultList();
  }

  @Override
  public List<Grupo> listarGrupos(Session sesion) {
    String sql = """
            SELECT
                t.num_grupo,
                t.descripcion_grupo,
                t.num_grupo_antes
            FROM tb_grupo t
        """;
    List<Object[]> resultados = sesion.createNativeQuery(sql, Object[].class).getResultList();
    List<Grupo> grupos = new ArrayList<>();
    for (Object[] row : resultados) {
      Grupo grupo = new Grupo();
      grupo.setNumGrupo((Integer) row[0]);
      grupo.setDescripcionGrupo((String) row[1]);
      grupo.setNumGrupoAntes((Integer) row[2]);
      grupos.add(grupo);
    }
    return grupos;
  }

  @Override
  public boolean guardarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
    try {
      tbGrupoFacadeLocal.create(s, tbGrupo);
      return true;
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      throw new ExceptionAdministrarTablas(e.getMessage());
    }
  }

  @Override
  public TbGrupo buscarTbGrupo(Session s, int numGrupo) {
    return tbGrupoFacadeLocal.find(s, numGrupo);
  }

  @Override
  public boolean actualizarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
    try {
      tbGrupoFacadeLocal.edit(s, tbGrupo);
      return true;
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
      throw new ExceptionAdministrarTablas(e.getMessage());
    }
  }

  @Override
  public boolean eliminarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
    try {
      tbGrupoFacadeLocal.remove(s, tbGrupo);
      return true;
    } catch (Exception ex) {
      throw new ExceptionAdministrarTablas(ex.getMessage());
    }
  }

  @Override
  public String consultaDirectaSQL(Session sesion, String consulta, List<TO_Consulta> parametros) {
    try {
      Query<String> query = sesion.createQuery(consulta, String.class);
      for (int i = 0; i < parametros.size(); i++) {
        String paramName = "param" + (i + 1);
        query.setParameter(paramName, parametros.get(i).getValor());
      }
      return query.uniqueResult();
    } catch (Exception e) {
      verlog.warn("AdministrarTablasDAO-------->" + e.getMessage(), e);
      throw e;
    }
  }


  @Override
  public void guardarTbManzana(Session s, TbManzana tbManzana) throws Exception {
    tbManzanaFacadeLocal.create(s, tbManzana);
  }

  @Override
  public void actualizarTbManzana(Session s, TbManzana tbManzana) throws Exception {
    tbManzanaFacadeLocal.edit(s, tbManzana);
  }

  @Override
  public TbManzana buscarTbManzana(Session s, TbManzanaPK tbManzanaPK) {
    return tbManzanaFacadeLocal.find(s, tbManzanaPK);
  }

  @Override
  public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProvincia,
      int idDistrito) throws Exception {
    return this.tbSectorComercialFacadeLocal.buscaSectoresComerciales(s, idProvincia, idDistrito);

  }

  @Override
  public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProvincia,
      int idDistrito) throws Exception {
    return this.tbSectorOperacionalFacadeLocal.buscaSectoresOperacionales(s, idProvincia,
        idDistrito);

  }

  @Override
  public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s,
      String nombreColumna) throws Exception {
    return this.tbObjetoFacadeLocal.buscaSituacionConexion(s, nombreColumna);

  }

  @Override
  public TbSectorComercial buscaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK)
      throws Exception {
    return this.tbSectorComercialFacadeLocal.find(s, tbSectorComercialPK);
  }

  @Override
  public boolean eliminaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK)
      throws Exception {
    boolean ban = false;
    try {
      TbSectorComercial tbSectorComercial = new TbSectorComercial(tbSectorComercialPK);
      tbSectorComercial.setDescripcionSector("");
      this.tbSectorComercialFacadeLocal.remove(s, tbSectorComercial);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public boolean guardaSectorComercial(Session s, TbSectorComercial tbSectorComercial)
      throws Exception {
    boolean ban;
    try {
      if (tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial() == 0) {
        Integer maxSector = tbSectorComercialFacadeLocal.getMaxSector(s,
            tbSectorComercial.getTbSectorComercialPK().getIdProvincia(),
            tbSectorComercial.getTbSectorComercialPK().getIdDistrito());
        if (maxSector == null) {
          maxSector = 1;
        } else {
          maxSector++;
        }
        tbSectorComercial.getTbSectorComercialPK().setIdSectorComercial(maxSector);
        TbDistrito tbDistrito = new TbDistrito(
            new TbDistritoPK(tbSectorComercial.getTbSectorComercialPK().getIdProvincia(),
                tbSectorComercial.getTbSectorComercialPK().getIdDistrito()));
        tbSectorComercial.setTbDistrito(tbDistrito);
        tbSectorComercial.setHabilitado(Boolean.TRUE);
        tbSectorComercialFacadeLocal.create(s, tbSectorComercial);
      } else {
        tbSectorComercialFacadeLocal.edit(s, tbSectorComercial);
      }
      ban = true;
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      throw e;
    }
    return ban;
  }

  @Override
  public void guardarTbVia(Session s, TbVia tbVia) throws Exception {
    tbViaFacadeLocal.create(s, tbVia);
  }

  @Override
  public void actualizarTbVia(Session s, TbVia tbVia) throws Exception {
    tbViaFacadeLocal.edit(s, tbVia);
  }

  @Override
  public void guardarTbZona(Session s, TbZona tbZona) throws Exception {
    tbZonaFacadeLocal.create(s, tbZona);
  }

  @Override
  public void actualizarTbZona(Session s, TbZona tbZona) throws Exception {
    tbZonaFacadeLocal.edit(s, tbZona);
  }

  @Override
  public TbSectorAgua buscarSectorAgua(Session session, int id_provincia, int id_distrito,
      int numSectorAgua) throws RuntimeException {
    return tbSectorAguaFacadeLocal.buscarSectorAgua(session, id_provincia, id_distrito,
        numSectorAgua);
  }

  @Override
  public List<TbSectorAgua> buscarTodosSectorAgua(Session session) throws RuntimeException {
    return tbSectorAguaFacadeLocal.buscarSectorAgua(session);
  }

  @Override
  public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int idProvincia)
      throws RuntimeException {
    return tbSectorAguaFacadeLocal.buscarSectorAgua(session, idProvincia);
  }

  @Override
  public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int id_provincia,
      int id_distrito) throws RuntimeException {
    return tbSectorAguaFacadeLocal.buscarSectorAgua(session, id_provincia, id_distrito);
  }
  
  @Override
  public boolean existeTbZona(Session s, TbZona tbZona) {
	  boolean resultado = tbZonaFacadeLocal.findExiste(s, tbZona);
	  return resultado;
  }

  @Override
  public TbSectorDesague buscarSectorDesague(Session session, int id_provincia, int id_distrito,
      int numSectorDesague) throws RuntimeException {
    return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, id_provincia, id_distrito,
        numSectorDesague);
  }

  @Override
  public void registrarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
    tbSectorAguaFacadeLocal.create(s, tbSectorAgua);
  }

  @Override
  public void actualizarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
    tbSectorAguaFacadeLocal.edit(s, tbSectorAgua);
  }

  @Override
  public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua)
      throws RuntimeException {
    tbSectorCalidadAguaFacadeLocal.guardarSectorCalidadAgua(s, tbSectorCalidadAgua);
  }

  @Override
  public void eliminarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
    tbSectorAgua.setHabilitado(false);
    tbSectorAguaFacadeLocal.edit(s, tbSectorAgua);
  }

  @Override
  public List<TbSectorDesague> buscarTodosSectorDesague(Session session) throws RuntimeException {
    return tbSectorDesagueFacadeLocal.buscarSectorDesague(session);
  }

  @Override
  public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int idProvincia)
      throws RuntimeException {
    return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, idProvincia);
  }

  @Override
  public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int id_provincia,
      int id_distrito) throws RuntimeException {
    return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, id_provincia, id_distrito);
  }

  @Override
  public void registrarSectorDesague(Session session, TbSectorDesague tbSectorDesague)
      throws RuntimeException {
    tbSectorDesagueFacadeLocal.create(session, tbSectorDesague);
  }

  @Override
  public void actualizarSectorDesague(Session session, TbSectorDesague tbSectorDesague)
      throws RuntimeException {
    tbSectorDesagueFacadeLocal.edit(session, tbSectorDesague);
  }

  @Override
  public void eliminarSectorDesague(Session session, TbSectorDesague tbSectorDesague)
      throws RuntimeException {
    tbSectorDesague.setHabilitado(false);
    tbSectorDesagueFacadeLocal.edit(session, tbSectorDesague);
  }

  @Override
  public List<TbCiiu> listarTbCiius(Session s) {
    return tbCiiuFacadeLocal.findAll(s);
  }

  @Override
  public TbCiiu buscarTbCiiu(Session s, TbCiiuPK tbCiiuPK) throws Exception {
    return tbCiiuFacadeLocal.find(s, tbCiiuPK);
  }

  @Override
  public void registrarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
    tbCiiuFacadeLocal.create(session, tbCiiu);
  }

  @Override
  public void actualizarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
    tbCiiuFacadeLocal.edit(session, tbCiiu);
  }

  @Override
  public void eliminarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
    tbCiiu.setFlagMostrarLista(false);
    tbCiiuFacadeLocal.edit(session, tbCiiu);
  }

  @Override
  public int numeroCiclosPorProvinciaDistrito(Session s, int idProvincia, int idDistrito)
      throws Exception {
    return this.tbCicloFacadeLocal.count(s, idProvincia, idDistrito);
  }

  public DataSource getDsComercial() {
    return dsComercial;
  }

  public void setDsComercial(DataSource dsComercial) {
    this.dsComercial = dsComercial;
  }

  public DataSourceTransactionManager getTraComercial() {
    return traComercial;
  }

  public void setTraComercial(DataSourceTransactionManager traComercial) {
    this.traComercial = traComercial;
    dsComercial = traComercial.getDataSource();
  }

  @Override
  public void guardarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
    this.tbRutaRepartoFacadeLocal.create(s, tbRutaReparto);
  }

  @Override
  public void editarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
    this.tbRutaRepartoFacadeLocal.edit(s, tbRutaReparto);
  }

  @Override
  public void eliminarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
    this.tbRutaRepartoFacadeLocal.remove(s, tbRutaReparto);
  }

  @Override
  public Integer cantSecuencia_RutaReparto(Session s, int numCorreRutaReparto) throws Exception {
    Integer cant = 0;
    try {
      
      String sql = """
              select count(*) 
              from tb_secuencia_reparto 
              where id_corr_ruta_reparto = :numCorreRutaReparto""";
      
      cant = s.createNativeQuery(sql, Integer.class)
          .setParameter("numCorreRutaReparto", numCorreRutaReparto).getSingleResult();
    } catch (Exception e) {
      verlog.warn("EXCEPTION", e);
      throw e;
    }
    return cant;
  }

  @Override
  public boolean veriProvDisSec(Session s, int id_provincia, int id_distrito,
      int id_sector_comercial) {
    int num = 0;
    
    String sql = """
            select count(*) 
            from tb_sector_comercial 
            where id_provincia = :id_provincia 
            and id_distrito = :id_distrito 
            and id_sector_comercial = :id_sector_comercial""";
    
    num = s.createNativeQuery(sql, Integer.class)
        .setParameter("id_provincia", id_provincia)
        .setParameter("id_distrito", id_distrito)
        .setParameter("id_sector_comercial", id_sector_comercial)
        .getSingleResult();
    
    verlog.debug("sec encontrados{}", num);
    return (num > 0);// significa que no existe combinacion provincia,distrito,sector,mzn
  }

  @Override
  public boolean veriProvDisSecMzn(Session s, int id_provincia, int id_distrito,
      int id_sector_comercial, int id_manzana) {
    int num = 0;
    
    String sql = """
            select count(*) 
            from tb_manzana 
            where id_provincia = :id_provincia 
            and id_distrito = :id_distrito 
            and id_sector_comercial = :id_sector_comercial 
            and id_manzana = :id_manzana""";
    
    num = s.createNativeQuery(sql, Integer.class)
        .setParameter("id_provincia", id_provincia)
        .setParameter("id_distrito", id_distrito)
        .setParameter("id_sector_comercial", id_sector_comercial)
        .setParameter("id_manzana", id_manzana)
        .getSingleResult();
    
    verlog.debug("mzn encontrados{}", num);
    return (num > 0);
  }

  @Override
  public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session session,
      int idSectorCalidadAgua) throws RuntimeException {
    return tbSectorAguaFacadeLocal.buscarSectorAguaBySectorCalidad(session, idSectorCalidadAgua);
  }

  @Override
  public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session)
      throws RuntimeException {
    return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session);
  }

  @Override
  public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int idProvincia)
      throws RuntimeException {
    return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session, idProvincia);
  }

  @Override
  public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int id_provincia,
      int id_distrito) throws RuntimeException {
    return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session, id_provincia,
        id_distrito);
  }

  @Override
  public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session session,
      int numSectorCalidadAgua) throws RuntimeException {
    return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAguaByNumSector(session,
        numSectorCalidadAgua);
  }

  private void registrarComportamientoComercial(Session s, TbSuministroTitular tbSuministroTitular,
      TbCliente tbCliente) {
    Parametro parametro =
        Parametro.getTipoDocumento(tbCliente.getTbClientePK().getIdTipoDocumentoT());
    boolean clienteIngresadoPorOficinaVirtual =
        Boolean.TRUE.equals(tbCliente.getFlagActualizadoPorOv());
    System.out.println("clienteIngresadoPorOficinaVirtual: " + clienteIngresadoPorOficinaVirtual);
    String dniUsuario = servicioUsuario.getDniUsuarioPlataforma();
    String descripcion = clienteIngresadoPorOficinaVirtual
        ? "SE ACTUALIZÓ DATOS DEL " + parametro.getDescripcion() + " Nro "
            + tbCliente.getTbClientePK().getIdCliente() + ", MEDIANTE LA OFICINA VIRTUAL"
        : "SE ACTUALIZÓ DATOS DEL " + parametro.getDescripcion() + " Nro "
            + tbCliente.getTbClientePK().getIdCliente() + ", POR USUARIO " + dniUsuario + " - "
            + servicioUsuario.getUsuarioLogueadoPlataforma();
    if (parametro == null) {
      throw new ExceptionComercial("TIPO DE DOCUMENTO NO ENCONTRADO");
    }
    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
    comportamientoComercial.setDescripcion(descripcion);
    comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
    comportamientoComercial.setIdTipoAnexo(clienteIngresadoPorOficinaVirtual
        ? Parametro.IdAnexo_CAMBIO_DATOS_TITULAR_SUMINISTRO_POR_ACTUALIZACION_OFICINA_VIRTUAL
            .getVal()
        : Parametro.IdAnexo_CAMBIO_DATOS_TITULAR_SUMINISTRO_OCURRENCIA.getVal());
    comportamientoComercial.setNumAnexo(dniUsuario);
    comportamientoComercial.setTbSuministro(tbSuministroTitular.getTbSuministro());
    s.persist(comportamientoComercial);
  }

  @Override
  public void registrarClienteOficinaVirtual(Session s,
      TbClienteOficinaVirtual tbClienteOficinaVirtual) throws Exception {
    try {
      transaccion = s.beginTransaction();
      Long idCorrClienteOficinaVirtual = Funciones.getSiguienteCorrelativoTabla(s,
          "TbClienteOficinaVirtual", "idCorrClienteOficinaVirtual");
      tbClienteOficinaVirtual.setIdCorrClienteOficinaVirtual(idCorrClienteOficinaVirtual);
      s.persist(tbClienteOficinaVirtual);
      s.flush();
      long tiempoEsperaConfirmar = Long.parseLong(servicioParametros
          .getParametro("MAX_MINUTOS_CONFIRMAR_REGISTRO_CLIENTE_OFICINA_VIRTUAL"));
      System.out.println("===========================");
      System.out.println("tiempoEsperaConfirmar: " + tiempoEsperaConfirmar);
      anularRegistroClienteOficinaVirtualNoSeConfirmo(idCorrClienteOficinaVirtual,
          tiempoEsperaConfirmar);
      transaccion.commit();

    } catch (Exception e) {
      verlog.warn("registrarClienteOficinaVirtual-------->" + e.getMessage());
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw e;
    }
  }

  public void anularRegistroClienteOficinaVirtualNoSeConfirmo(
      final Long idCorrClienteOficinaVirtual, final long tiempo) {
    ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
    ses.schedule(new Runnable() {
      @Override
      public void run() {
        System.out.println("fecha_programada_anulacion_regisro_cliente_oficina_virtual: "
            + new Date() + " / id_registro_cliente_a_anular: " + idCorrClienteOficinaVirtual);
        bussinessSolicitudesLocal
            .anularRegistroClienteOficinaVirtualNoConfirmado(idCorrClienteOficinaVirtual);
      }
    }, (tiempo), TimeUnit.MINUTES);
    ses.shutdown();
  }
}
