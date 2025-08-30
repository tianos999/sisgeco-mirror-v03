package medicion.dao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.lang.SerializationUtils;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.jdbc.Work;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import alertas.dao.AdministrarAlertasDAO;
import comercial.dao.entity.TbCicloMedicionFacadeLocal;
import comercial.dao.entity.TbFileExcelPadronLecturasFacadeLocal;
import comercial.dao.entity.TbHistoricoLecturasTFacadeLocal;
import comercial.dao.entity.TbParametrosCriticasDefaultFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbRutaAvanceMedicionFacadeLocal;
import comercial.dao.entity.TbRutaLecturaFacadeLocal;
import comercial.dao.entity.TbRutaRepartoFacadeLocal;
import comercial.dao.entity.TbSecuenciaLecturaFacadeLocal;
import comercial.dao.entity.TbTipoObservacionFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbEvidenciaAcciones;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbHistoricoConsumos;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbHistoricoPreconsumos;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbNotificacionInspeccion;
import comercial.entity.TbParametrosCriticasDefault;
import comercial.entity.TbParametrosCriticasDefaultPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbResultados;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaLecturaPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministrosTomaLecturaPadron;
import comercial.entity.TbSuministrosTomaLecturaPadronDetalle;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoObservacion;
import comercial.entity.TbUnidadUso;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.PropiedadesSistema;
import helper.Ses;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.CriticaTbHistoricoLecturas;
import pojo.DataHistoricoConsumoAtipico;
import pojo.DataInformeConsumoAtipico;
import pojo.entity.TablaTemporal;
import pojo.entity.TableBeanBinding_Excel_Suministros;
import pojo.entity.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.entity.me_TableBeanBinding_ConsultarConsumos;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.entity.me_TableBeanBinding_DataPadronLecturas;
import pojo.entity.me_TableBeanBinding_DataPadronLecturasWS;
import pojo.entity.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_PadronLecturas;
import pojo.entity.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_Rutas_Lectura;
import pojo.entity.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.entity.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import pojo.entity.me_TableBeanBinding_Suministros_para_Consumos;
import pojo.entity.me_TableBeanBinding_lecturas_para_criticar_por_ruta;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import to.TO_CategoriasACriticar;

@Repository
public class AdministrarPadronLecturasDAO implements AdministrarPadronLecturasDAOLocal {

  private static Logger verlog = LoggerFactory.getLogger(AdministrarPadronLecturasDAO.class);

  @Autowired
  @Qualifier("comercialDs")
  private DataSource dsComercial;

  private DataSourceTransactionManager traComercial;
  @Autowired
  private TbSecuenciaLecturaFacadeLocal tbSecuenciaLecturaFacadeLocal;
  @Autowired
  private TbRutaLecturaFacadeLocal tbRutaLecturaFacadeLocal;
  @Autowired
  private TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;
  @Autowired
  private TbHistoricoLecturasTFacadeLocal tbHistoricoLecturasTFacadeLocal;
  @Autowired
  private TbPeriodoFacadeLocal periodoFacadeLocal;
  @Autowired
  private TbTipoObservacionFacadeLocal tbTipoObservacionFacadeLocal;
  @Autowired
  private TbRutaAvanceMedicionFacadeLocal tbRutaAvanceMedicionFacadeLocal;
  @Autowired
  private TbFileExcelPadronLecturasFacadeLocal tbFileExcelPadronLecturasFacadeLocal;
  @Autowired
  private TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal;
  @Autowired
  private AdministrarAlertasDAO administrarAlertasDAO;
  @Autowired
  private ServicioUsuario servicioUsuario;
  @Autowired
  private TbParametrosCriticasDefaultFacadeLocal tbParametrosCriticasDefaultFacadeLocal;
  @Autowired
  private SeguridadDelegate seguridadDelegate;

  public AdministrarAlertasDAO getAdministrarAlertasDAO() {
    return administrarAlertasDAO;
  }

  public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
    this.administrarAlertasDAO = administrarAlertasDAO;
  }

  @Override
  public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(Session s,
      int id_provincia, int id_distrito, int id_ciclo, int id_ruta) throws HibernateException {
    List<me_TableBeanBinding_PadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_PadronLecturas.getPrevioPadronLect",
              me_TableBeanBinding_PadronLecturas.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).setParameter("id_ruta", id_ruta).list();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(
      Session s, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    List<me_TableBeanBinding_PrevioRutasPadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_DataPadronLecturas.getPrevioRutasPadronLect",
              me_TableBeanBinding_PrevioRutasPadronLecturas.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).setParameter("id_sector", id_sector).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(
      Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
    List<me_TableBeanBinding_SuministrosSinSecuenciaLect> lista = null;
    try {

      lista = s
          .createNamedQuery("me_TableBeanBinding_SuministrosSinSecuenciaLect.getSuminSinSecLect",
              me_TableBeanBinding_SuministrosSinSecuenciaLect.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(
      Session s, int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {
    List<me_TableBeanBinding_EmitirRutasPadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery(
              "me_TableBeanBinding_EmitirRutasPadronLecturas.getPrevioRutasPadronLect",
              me_TableBeanBinding_EmitirRutasPadronLecturas.class)
          .setParameter("periodoAnio", periodoAnio).setParameter("periodoMes", periodoMes)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(Session s,
      int id_provincia, int id_distrito, int anio, int mes, int id_sector, int id_ruta,
      int id_ciclo) throws HibernateException {
    List<me_TableBeanBinding_EmitirPadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_EmitirPadronLecturas.getEmisionPadronLecturas",
              me_TableBeanBinding_EmitirPadronLecturas.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("anio", anio).setParameter("mes", mes).setParameter("id_sector", id_sector)
          .setParameter("id_ruta", id_ruta).setParameter("id_ciclo", id_ciclo).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public boolean actualizaAvanceLecturas(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws RuntimeException {
    boolean bandera = false;
    try {
      this.tbHistoricoLecturasTFacadeLocal.edit(s, tbHistoricoLecturasT);
      bandera = true;
    } catch (RuntimeException e) {
      bandera = false;
      throw e;
    }
    return bandera;
  }

  @Override
  public TbHistoricoLecturas buscaAvanceLecturas(Session s, long numHistoricoLecturas,
      String idMedidor) throws RuntimeException {

    TbHistoricoLecturas historico = null;
    try {
      
      String hql = """
        FROM TbHistoricoLecturas t 
        WHERE t.numHistoricoLectura = :numHistoricoLecturas 
        AND t.idMedidor = :idMedidor""";
      
      historico = s.createNativeQuery(hql, TbHistoricoLecturas.class)
          .setParameter("numHistoricoLecturas", numHistoricoLecturas)
          .setParameter("idMedidor", idMedidor)
          .uniqueResultOptional()
          .orElse(null);

    } catch (HibernateException e) {
      throw e;
    }

    return historico;

  }

  @Override
  public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(
      Session s, int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio,
      int periodoMes, int num_ruta) throws Exception {

    List<me_TableBeanBinding_SuministrosConsumos_Ruta> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_SuministrosConsumos_Ruta.getSuminConsumRuta",
              me_TableBeanBinding_SuministrosConsumos_Ruta.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_sector", id_sector).setParameter("id_ciclo", id_ciclo)
          .setParameter("periodoAnio", periodoAnio).setParameter("periodoMes", periodoMes)
          .setParameter("num_ruta", num_ruta).getResultList();
    } catch (Exception e) {
      throw e;
    }

    return lista;
  }

  @Override
  public List<me_TableBeanBinding_DataPadronLecturas> obtenerDataPadronLect(Session s,
      int id_provincia, int id_distrito, int id_ciclo) throws Exception {
    List<me_TableBeanBinding_DataPadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_DataPadronLecturas.getDataPadronLect",
              me_TableBeanBinding_DataPadronLecturas.class)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).getResultList();
    } catch (Exception e) {
      throw e;
    }

    return lista;
  }

  @Override
  public String generarPadronLecturasByStoredProcedure(Session s, int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo) throws Exception {
    String msg = "";
    Connection cn = null;
    CallableStatement cs = null;
    try {

      String sql = """
          { call sp_me_generarPadronLecturas(
          :anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:dni,:param01) }""";

      cn = this.dsComercial.getConnection();
      cs = cn.prepareCall(sql);
      cs.setInt("anio", anio);
      cs.setInt("mes", mes);
      cs.setInt("id_provincia", id_provincia);
      cs.setInt("id_distrito", id_distrito);
      cs.setInt("id_ciclo", id_ciclo);
      cs.setString("dni", this.servicioUsuario.getDniUsuario());
      cs.registerOutParameter("param01", java.sql.Types.VARCHAR);
      cs.execute();
      msg = cs.getString(7);
      cs.close();
    } catch (Exception ex) {
      verlog.warn("generarPadronLecturasByStoredProcedure ---", ex);
      throw ex;
    } finally {
      if (cn != null && !cn.isClosed()) {
        cn.close();
      }
    }
    return msg;
  }

  @Override
  public Long getCantidadSuministrosConMedidor(Session s, int id_provincia, int id_distrito,
      int id_ciclo) throws Exception {
    Long msg = null;
    Connection cn = null;
    CallableStatement cs = null;
    try {

      String sql = """
          { call sp_cmed_getcantidadsuministrosconmedidores(
          :id_provincia,:id_distrito,:id_ciclo,:param01) }""";

      cn = this.dsComercial.getConnection();
      cs = cn.prepareCall(sql);
      cs.setInt("id_provincia", id_provincia);
      cs.setInt("id_distrito", id_distrito);
      cs.setInt("id_ciclo", id_ciclo);
      cs.registerOutParameter("param01", java.sql.Types.BIGINT);
      cs.execute();
      msg = cs.getLong(4);
      cs.close();
    } catch (Exception ex) {
      throw ex;
    } finally {
      if (cn != null && !cn.isClosed()) {
        cn.close();
      }
    }
    return msg;
  }

  @Override
  public String generarPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {

    String msg = "";
    List<me_TableBeanBinding_DataPadronLecturas> lista = null;

    String periodo = Fecha.getPeriodoActual();
    int periodoMes = Integer.parseInt(periodo.substring(0, 2));
    int periodoAnio = Integer.parseInt(periodo.substring(2, periodo.length()));
    Transaction tx = Ses.beginTransaction(s);
    Date now = Calendar.getInstance().getTime();

    try {

      String hql01 = """
          from TbCicloMedicion as o
          where o.tbCicloMedicionPK.idPeriodoMes = :periodoMes
          and o.tbCicloMedicionPK.idPeriodoAnio = :periodoAnio
          and o.tbCicloMedicionPK.idProvinciaCiclo = :id_provincia
          and o.tbCicloMedicionPK.idDistritoCiclo = :id_distrito
          and o.tbCicloMedicionPK.idCiclo = :id_ciclo""";

      Query<Object> q = s.createQuery(hql01, Object.class).setParameter("periodoMes", periodoMes)
          .setParameter("periodoAnio", periodoAnio).setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito).setParameter("id_ciclo", id_ciclo);

      if (q.list() != null) {
        if (q.list().size() > 0) {
          msg =
              "***ERROR:El padr&oacute;n de lecturas en este periodo, para este distrito ya ha sido generado";
        } else {

          lista = s
              .createNamedQuery("me_TableBeanBinding_DataPadronLecturas.getDataPadronLect",
                  me_TableBeanBinding_DataPadronLecturas.class)
              .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
              .setParameter("id_ciclo", id_ciclo).getResultList();

          TbCicloMedicion cMed =
              new TbCicloMedicion(periodoAnio, periodoMes, id_provincia, id_distrito, id_ciclo);
          cMed.setFecApertura(now);
          cMed.setFlagCierre(false);
          s.persist(cMed);
          List<me_TableBeanBinding_PrevioRutasPadronLecturas> lista_rutas = s
              .createNamedQuery("me_TableBeanBinding_DataPadronLecturas.getPrevioRutasPadronLect",
                  me_TableBeanBinding_PrevioRutasPadronLecturas.class)
              .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
              .setParameter("id_ciclo", id_ciclo).setParameter("id_sector", -1).getResultList();

          for (me_TableBeanBinding_PrevioRutasPadronLecturas tbRutaLectura : lista_rutas) {
            TbRutaAvanceMedicion obj =
                new TbRutaAvanceMedicion(tbRutaLectura.getNum_corr_ruta_lectura(), periodoAnio,
                    periodoMes, id_provincia, id_distrito, id_ciclo);
            obj.setIdGrupo(tbRutaLectura.getId_grupo());
            obj.setIdSector(tbRutaLectura.getId_sector());
            obj.setNroSuministrosRegistrados(tbRutaLectura.getCant_suministros());
            obj.setIdEstadoRutaLecturaT("1");
            obj.setFlagCerrada(false);
            obj.setNroSuministrosLeidos(0);
            obj.setNroSuministrosAtipicas(0);
            obj.setNroSuministrosCriticados(0);
            obj.setNroSuministrosAprobados(0);

            s.persist(obj);
          }

          //AGREGADO POR ADRIAN DELGADO -- SE COMENTO PARA VALIDAR FUNCIONALIDAD
          /**String hql02 = """
           from TbTipoClasificacionAccionArea as o
           where o.tbTipoClasificacionAccionAreaPK.codSistema = 5
           and o.tbTipoClasificacionAccionAreaPK.codTipoAccion = 1280
           and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='GR'""";*/

          String hql02 = """
              from TbTipoClasificacionAccionArea as o
              where o.tbTipoClasificacionAccionAreaPK.codTipoAccion = 1280
              and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='GR'""";

          TbTipoClasificacionAccionArea cla =
              s.createQuery(hql02, TbTipoClasificacionAccionArea.class).uniqueResult();

          if (lista.size() > 0) {
            for (me_TableBeanBinding_DataPadronLecturas obj : lista) {
              TbHistoricoLecturas hist = new TbHistoricoLecturas();
              hist.setTbPeriodo(new TbPeriodo(periodoAnio, periodoMes));
              hist.setIdMedidor(obj.getId_medidor());
              hist.setLecturaDiametroMayor(-1);
              hist.setLecturaFlagCriticada(false);
              hist.setLecturaFlagFinal(false);
              hist.setFechaLectura(now);
              hist.setTbSuministro(new TbSuministro(obj.getNum_inscripcion()));
              hist.setFlagAplicaGradualidad(
                  obj.getTieneConsumoAsignado() != null ? obj.getTieneConsumoAsignado() : false);
              s.persist(hist);

              String sql = """
                  select cast(count(*) as int)
                  from tb_suministro_impedimento
                  where num_inscripcion = :num_inscripcion
                  and subsanado = false""";

              int cant = s.createNativeQuery(sql, Integer.class)
                  .setParameter("num_inscripcion", obj.getNum_inscripcion()).uniqueResultOptional()
                  .orElse(null);
            }
          }
          s.flush();
          s.clear();
          tx.commit();
          msg = "&Eacute;XITO: SE GENER&Oacute; PADR&Oacute;N DE LECTURAS SATISFACTORIAMENTE.\n "
              + lista.size() + " Afectados ";

        }
      }

    } catch (RuntimeException e) {
      tx.rollback();
      msg = "***ERROR:No se pudo generar El PADR&Oacute;N de Lecturas \n" + e.getMessage();
      throw e;

    } catch (Exception ex) {
      verlog.debug(ex.getMessage());
    }

    return msg;
  }

  @Override
  public boolean registrarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception {
    boolean bandera = false;
    try {
      this.tbHistoricoLecturasTFacadeLocal.edit(s, tbHistoricoLecturasT);
      bandera = true;
    } catch (Exception e) {
      bandera = false;
      throw e;
    }
    return bandera;
  }

  @Override
  public boolean guardarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception {
    boolean bandera = false;
    try {
      this.tbHistoricoLecturasTFacadeLocal.create(s, tbHistoricoLecturasT);
      bandera = true;
    } catch (Exception e) {
      bandera = false;
      throw e;
    }
    return bandera;
  }

  @Override
  public boolean levantarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT,
      TbRutaAvanceMedicion tbRutaAvanceMedicion, List<String> listaUrls) throws HibernateException {
    boolean bandera = false;
    Transaction tx = null;

    try {
      tx = Ses.beginTransaction(s);
      
      s.merge(tbRutaAvanceMedicion);
      s.flush();

      s.persist(tbHistoricoLecturasT);
      s.flush();
      if (listaUrls != null && !listaUrls.isEmpty()) {
        Long numHistoricoLectura = tbHistoricoLecturasT.getNumHistoricoLectura();
        for (String url : listaUrls) {
          TbEvidenciaAcciones tbEvidenciaAcciones = new TbEvidenciaAcciones();
          tbEvidenciaAcciones.setUrlEvidencia(url);
          tbEvidenciaAcciones.setNumHistoricoLectura(numHistoricoLectura);
          tbEvidenciaAcciones.setEsLevantamientoCritica(Boolean.TRUE);
          s.persist(tbEvidenciaAcciones);
        }
      }
      
      tx.commit();
      bandera = true;
    } catch (HibernateException he) {
      if (tx != null) {
        tx.rollback();
      }
      bandera = false;
      verlog.warn("levantarLecturaIndividual ---" + he.getMessage(), he);
      throw he;
    }

    return bandera;
  }

  @Override
  public boolean corregirLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws HibernateException {
    boolean bandera = false;
    Transaction tx = null;
    try {
      tx = Ses.beginTransaction(s);
      s.merge(tbHistoricoLecturasT);
      s.flush();

      tx.commit();
      bandera = true;
    } catch (HibernateException he) {
      if (tx != null) {
        tx.rollback();
      }
      bandera = false;
      verlog.warn("corregirLecturaIndividual ---" + he.getMessage(), he);
      throw he;
    }

    return bandera;
  }

  @Override
  public boolean registrarLecturasMasivo(Session s,
      List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception {
    boolean mensaje = false;
    Transaction tx = null;
    
    try {

      String username = SecurityContextHolder.getContext().getAuthentication() != null
          ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername()
          : "TestPrueba";

      tx = Ses.beginTransaction(s);
      
      TablaTemporal tablaTemporal = s
          .createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
          .setParameter("username", username).setParameter("ip", PropiedadesSistema.getIp())
          .setParameter("host", PropiedadesSistema.getHost()).uniqueResultOptional().orElse(null);

      if (listaTbHistoricoLecturasT != null) {
        for (TbHistoricoLecturas temp : listaTbHistoricoLecturasT) {
          s.merge(temp);
        }
        s.flush();
        tx.commit();
        mensaje = true;
      }
    } catch (Exception e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
    return mensaje;
  }

  @Override
  public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(Session s,
      int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_Rutas_para_Criticar.getRutas_para_Criticar",
              me_TableBeanBinding_Rutas_para_Criticar.class)
          .setParameter("anio_per", anio_per).setParameter("mes_per", mes_per)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).setParameter("id_sector", id_sector).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(
      Session s, int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo,
      int id_sector) throws HibernateException {
    List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_Rutas_para_Criticar.ConsultarRutasAvanceMedicion",
              me_TableBeanBinding_Rutas_para_Criticar.class)
          .setParameter("anio_per", anio_per).setParameter("mes_per", mes_per)
          .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo).setParameter("id_sector", id_sector).getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public boolean darByCriticadoIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturas)
      throws Exception {
    boolean flag = false;
    try {
      this.tbHistoricoLecturasTFacadeLocal.create(s, tbHistoricoLecturas);
      flag = true;
    } catch (Exception e) {
      throw e;
    }
    return flag;
  }

  private int getProcentajeCritica(me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb,
      List<TO_CategoriasACriticar> lista_categorias_criticar) {
    int porcentaje = 0;
    for (TO_CategoriasACriticar categoriasACriticar : lista_categorias_criticar) {
      if (categoriasACriticar.getCod_categoria() == tbb.getCategoria().intValue()) {
        porcentaje = categoriasACriticar.getPorcentaje();
        break;
      }
    }
    return porcentaje;
  }

  private void criticarRuta(Session s,
      List<me_TableBeanBinding_lecturas_para_criticar_por_ruta> lista,
      TbRutaAvanceMedicion rutaAvanceMedicion, List<TbHistoricoLecturas> listaCriticados,
      List<String> lista_Observaciones, List<TO_CategoriasACriticar> lista_categorias_criticar,
      Boolean consumoCero, Boolean consumoNegativo, Boolean considerarLecturasConImpedimento,
      Integer diferenciaConsumo) {
    int cantidadCriticas = rutaAvanceMedicion.getNroSuministrosCriticados();
    int cantidadAtipicas = rutaAvanceMedicion.getNroSuministrosAtipicas();
    int cantidadAprobadas = rutaAvanceMedicion.getNroSuministrosAprobados();
    for (me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb : lista) {
      TbHistoricoLecturas tbHistoricoLecturas =
          (TbHistoricoLecturas) s.get(TbHistoricoLecturas.class, tbb.getNum_historico());
      int porcentaje = getProcentajeCritica(tbb, lista_categorias_criticar);
      CriticaTbHistoricoLecturas cc =
          new CriticaTbHistoricoLecturas(tbb, tbHistoricoLecturas, lista_Observaciones);
      cc.asignarParametros(porcentaje, consumoCero, consumoNegativo,
          considerarLecturasConImpedimento, diferenciaConsumo);
      cc.asignarCantidades(cantidadAprobadas, cantidadAtipicas, cantidadCriticas);
      cc.criticar();
      cantidadCriticas = cc.getCantidadCriticas();
      cantidadAtipicas = cc.getCantidadAtipicas();
      cantidadAprobadas = cc.getCantidadAprobadas();
      tbHistoricoLecturas = cc.getTbHistoricoLecturas();
      tbHistoricoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_EVALUADA.getInt());
      s.merge(tbHistoricoLecturas);
      s.flush();
      if (!tbHistoricoLecturas.getIdLecturaTipoCriticaT()
          .equals(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal())) {
        cantidadCriticas++;
        listaCriticados.add(tbHistoricoLecturas);
      }
    }
    rutaAvanceMedicion.setNroSuministrosAtipicas(cantidadAtipicas);
    rutaAvanceMedicion.setNroSuministrosCriticados(cantidadCriticas);
    rutaAvanceMedicion.setNroSuministrosAprobados(cantidadAprobadas);
  }

  @Override
  public List<TbHistoricoLecturas> generarCritica_Ruta(Session s, int anio, int mes,
      int idProvincia, int idDistrito, int idSector, int idCiclo, int numRuta,
      List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones,
      Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento,
      Integer diferenciaConsumo) throws Exception {
    List<TbHistoricoLecturas> listaCriticados = new ArrayList<TbHistoricoLecturas>(1);
    
    Transaction tx = Ses.beginTransaction(s);
    
    try {
      List<me_TableBeanBinding_lecturas_para_criticar_por_ruta> lista = s
          .createNamedQuery(
              "me_TableBeanBinding_lecturas_para_criticar_por_ruta.get_Lecturas_paraCriticar",
              me_TableBeanBinding_lecturas_para_criticar_por_ruta.class)
          .setParameter("idProvincia", idProvincia).setParameter("idDistrito", idDistrito)
          .setParameter("idSector", idSector).setParameter("idCiclo", idCiclo)
          .setParameter("anio", anio).setParameter("mes", mes).setParameter("numRuta", numRuta)
          .getResultList();

      if (lista != null && !lista.isEmpty()) {
        verlog.info("CRITICANDO LECTURAS DE PROVINCIA: " + idProvincia + " DISTRITO: " + idDistrito
            + " CICLO: " + idCiclo + " SECTOR: " + idSector + " RUTA : " + numRuta);
        TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK =
            new TbRutaAvanceMedicionPK(numRuta, anio, mes, idProvincia, idDistrito, idCiclo);
        TbRutaAvanceMedicion rutaAvanceMedicion =
            (TbRutaAvanceMedicion) s.get(TbRutaAvanceMedicion.class, tbRutaAvanceMedicionPK);
        criticarRuta(s, lista, rutaAvanceMedicion, listaCriticados, lista_Observaciones,
            lista_categorias_criticar, consumo_cero, consumo_negativo,
            considerarLecturasConImpedimento, diferenciaConsumo);
        s.merge(rutaAvanceMedicion);
        tx.commit();
      }
    } catch (Exception e) {
      verlog.warn("EXCEPCI&Oacute;N=>", e);
      if (tx != null) {
        tx.rollback();
      }
      verlog.warn("EXCEPCI&Oacute;N=>", e);
      throw e;
    }

    return listaCriticados;
  }

  @Override
  public List<TbHistoricoLecturas> buscarLecturaSuministroPeriodo(Session s, Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws HibernateException {
    // CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI
    // ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO

    String hql = """
        from TbHistoricoLecturas as o
        where o.tbSuministro.numInscripcion = :numInscripcion
        and o.tbPeriodo.tbPeriodoPK.idPeriodoAnio = :idPeriodoAnio
        and o.tbPeriodo.tbPeriodoPK.idPeriodoMes = :idPeriodoMes
        and o.idOrigenLectura = :idOrigenLectura
        order by o.numHistoricoLectura desc""";

    return s.createQuery(hql, TbHistoricoLecturas.class)
        .setParameter("numInscripcion", numInscripcion)
        .setParameter("idPeriodoAnio", tbPeriodoPK.getIdPeriodoAnio())
        .setParameter("idPeriodoMes", tbPeriodoPK.getIdPeriodoMes())
        .setParameter("idOrigenLectura", Parametro.IdOrigenLectura_PADRONLECTURAS.getInt())
        .getResultList();
  }

  @Override
  public boolean darByCriticadoMasivo(Session s,
      List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception {
    boolean flag = false;
    Transaction tx = null;
    try {

      String username = SecurityContextHolder.getContext().getAuthentication() != null
          ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername()
          : "TestPrueba";

      tx = Ses.beginTransaction(s);
      
      TablaTemporal tablaTemporal = s
          .createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
          .setParameter("username", username).setParameter("ip", PropiedadesSistema.getIp())
          .setParameter("host", PropiedadesSistema.getHost()).uniqueResultOptional().orElse(null);

      if (listaTbHistoricoLecturasT != null && !listaTbHistoricoLecturasT.isEmpty()) {
        for (TbHistoricoLecturas temp : listaTbHistoricoLecturasT) {
          s.persist(temp);
        }
        s.flush();
        tx.commit();
        flag = true;
      }
    } catch (Exception e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }

    return flag;
  }

  @Override
	public boolean generacionConsumos(Session s, final int id_provincia, final int id_distrito, final int id_ciclo,
			final int anio, final int mes, int id_ruta, String usuario_responsable) throws Exception {
		boolean exito = true;
		Transaction tx = Ses.beginTransaction(s);
		TbPeriodo periodo = periodoFacadeLocal.buscarPeriodo(s, anio, mes, false);
		
		int cantidad_avance_registros = 0;
		int cantidad_total_registros = 0;
		String Nombre_Distrito = "";
		String Nombre_Provincia = "";
		int consumo_redondeado = 0;
		final String[] cadenaGeneraVolumen = { null };
		Double num;
		Double exceso;
		TbPeriodoEstadoDistrito estadoDistrito = null;
		Date fechaGeneracionConsumos = Calendar.getInstance().getTime();
		// ---------------------------Proc Negocio-----------------------------
		// 1.Dif Lect,2 Prom Cons,3.Cons Asignad,4.Consu Minimo,
		// --------------------------------------------------------
		try {
			estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class,
					new TbPeriodoEstadoDistritoPK(periodo.getTbPeriodoPK().getIdPeriodoAnio(),
							periodo.getTbPeriodoPK().getIdPeriodoMes(), id_provincia, id_distrito, id_ciclo));
			estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_GENERANDO_CONSUMOS.getInt()); // 2);
			estadoDistrito.setPorcentajeAvanceProceso(1);
			s.merge(estadoDistrito);
			s.flush();
			tx.commit();
			
			int bloques = 0;
			verlog.debug("GENERANDO VOLÚMENES PROMEDIO AUTOMÁTICO");
			s.doWork(new Work() {
				@Override
				public void execute(Connection cn) throws SQLException {
					
				  String sql = """
				          { call sp_med_actualizar_vol_promedio_suministros(
				          :id_provincia,:id_distrito,:id_ciclo,:anio,:mes,:param01) }""";
				  
				  CallableStatement cs = cn.prepareCall(sql);
					cs.setInt("id_provincia", id_provincia);
					cs.setInt("id_distrito", id_distrito);
					cs.setInt("id_ciclo", id_ciclo);
					cs.setInt("anio", anio);
					cs.setInt("mes", mes);
					cs.registerOutParameter("param01", java.sql.Types.VARCHAR);
					cs.execute();
					cadenaGeneraVolumen[0] = cs.getString(6);
					cs.close();
				}
			});

			if (!cadenaGeneraVolumen[0].equalsIgnoreCase("EXITO")) {
				throw new Exception("ACTUALIZACION DE DURACION  DE VOLUMEN PROMEDIO ASIGNADO A SUMINISTROS: "
						+ cadenaGeneraVolumen);
			}
			verlog.info("CARGANDO DATOS PREVIOS DE CONSUMOS");
			List<me_TableBeanBinding_Suministros_para_Consumos> lista = s
					.createNamedQuery("me_TableBeanBinding_Suministros_para_Consumos.getDataSuministrosConsumos",
							me_TableBeanBinding_Suministros_para_Consumos.class)
					.setParameter("id_provincia", id_provincia)
					.setParameter("id_distrito", id_distrito)
					.setParameter("id_ciclo", id_ciclo)
					.setParameter("anio", anio)
					.setParameter("mes", mes)
					.setParameter("id_ruta", id_ruta)
					.getResultList();
			
			cantidad_total_registros = lista.size();
			int cantidadUnidadesUsoAux = 1;
			int consumoRestante = 0;
			Long numInscripcionAnte = 0L;
			Long numInscripcionAEvaluar = 0L;
			BigDecimal miBigDecimal;
			verlog.info("EMPEZO LA GENERACION DE CONSUMOS");
			for (me_TableBeanBinding_Suministros_para_Consumos lectura : lista) {
				TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, lectura.getNum_inscrip());
				cantidad_avance_registros++;
				verlog.debug("suministro.getNumInscripcion(): " + suministro.getNumInscripcion());
				numInscripcionAEvaluar = suministro.getNumInscripcion();
				Integer cantidadUnidadesUsoDelsuministro = lectura.getCantidadUnidadesUsoSuministro();
				TbHistoricoConsumos tbConsumo = new TbHistoricoConsumos();
				switch (lectura.getId_origen_lect()) {
				case 10: {
					if (lectura.getLect_anterior() == null) { // NO TIENE LECTURA ANTERIOR........
						tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
						tbConsumo.setConsumoAguaReal(
								lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
						tbConsumo.setIdPuntoQuiebre(28);
					} else {
						int dif_lecturas = lectura.getLect_actual() - lectura.getLect_anterior();
						System.out.println("dif_lecturas: " + dif_lecturas);
						if (dif_lecturas >= 0) {
							if (lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt()
									|| lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL
											.getInt()) {// ke tenga medicion normal o medicion inicial
								if (lectura.getId_servicio_generado() >= Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
										.getInt()
										&& lectura.getId_servicio_generado() <= Parametro.IdTipoServicioT_AGUA
												.getInt()) { // TIENE SERVICIO DE AGUA Y DESAGÚE O SÓLO AGUA
									if (lectura.getDias() == null) {
										tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
										tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
												.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
										tbConsumo.setIdPuntoQuiebre(27);
									} else if (lectura.getDias() >= Parametro.idDiaLecturaMedidor_MINIMO.getInt()
											&& lectura.getDias() <= Parametro.idDiaLecturaMedidor_MAXIMO.getInt()) {// Si
																													// Cumple
																													// los
																													// No
																													// de
																													// Dias
																													// establecidos
																													// por
																													// Norma
										if (lectura.getId_medidor_act().equals(lectura.getId_medidor_ant())) {
											if (lectura.getNum_unid_uso() != null) {// tipos diferentes de multifamiliar
												if (lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_I
														.getInt()
														|| lectura
																.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_II
																		.getInt()
														|| lectura.getSubcategoria() == Parametro.IdCategoria_SOCIAL
																.getInt()) {// Dom I,Dom II,Social
													if (!lectura.getSuministroEsClaseResidencial()) {// SI LA CLASE DEL
																										// SUMINISTRO ES
																										// NO
																										// RESIDENCIAL A
																										// PESAR QUE LA
																										// CATEGORÍA DE
																										// LA UNIDAD DE
																										// USO LO SEA NO
																										// SE APLICA
																										// GRADUALIDAD
														tbConsumo.setIdOrigenConsumoT(
																Parametro.IdOrigenConsumo_DifLecturas.getVal());
														tbConsumo.setConsumoAguaReal(dif_lecturas);
														tbConsumo.setIdPuntoQuiebre(36);
													} else if (!lectura.getFlag_gradualidad()) {
														// Si no cumple con Gradualidad
														tbConsumo.setIdOrigenConsumoT(
																Parametro.IdOrigenConsumo_DifLecturas.getVal());
														tbConsumo.setConsumoAguaReal(dif_lecturas);
														tbConsumo.setIdPuntoQuiebre(1);
													} else {// Aplica el Mes de Gradualidad
														switch (lectura.getMeses_instalacion()) {
														case 0:
															if (dif_lecturas > lectura.getVol_asig()) {// cumple con la
																										// norma
																tbConsumo.setIdOrigenConsumoT(
																		Parametro.IdOrigenConsumo_Asignado.getVal());
																tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
																tbConsumo.setIdPuntoQuiebre(2);
															} else {
																tbConsumo.setIdOrigenConsumoT(
																		Parametro.IdOrigenConsumo_DifLecturas.getVal());
																tbConsumo.setConsumoAguaReal(dif_lecturas);
																tbConsumo.setIdPuntoQuiebre(3);
															}
															tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
															break;
														case 1:
															if (dif_lecturas > lectura.getVol_asig()) {// cumple con la
																										// norma
																tbConsumo.setIdOrigenConsumoT(
																		Parametro.IdOrigenConsumo_Asignado.getVal());
																tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
																tbConsumo.setIdPuntoQuiebre(33);
															} else {
																tbConsumo.setIdOrigenConsumoT(
																		Parametro.IdOrigenConsumo_DifLecturas.getVal());
																tbConsumo.setConsumoAguaReal(dif_lecturas);
																tbConsumo.setIdPuntoQuiebre(34);
															}
															tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
															/*
															 * int consumoAsignadoYMedio = lectura.getVol_asig() +
															 * Math.round((float)lectura.getVol_asig()/2); if
															 * (dif_lecturas > consumoAsignadoYMedio) {//cumple con la
															 * norma tbConsumo.setIdOrigenConsumoT(Parametro.
															 * IdOrigenConsumo_Asignado.getVal());
															 * tbConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
															 * tbConsumo.setIdPuntoQuiebre(33); } else {
															 * tbConsumo.setIdOrigenConsumoT(Parametro.
															 * IdOrigenConsumo_Gradualidad.getVal());
															 * tbConsumo.setConsumoAguaReal(dif_lecturas);
															 * tbConsumo.setIdPuntoQuiebre(34); }
															 */
															break;
														default:
															tbConsumo.setIdOrigenConsumoT(
																	Parametro.IdOrigenConsumo_DifLecturas.getVal());
															tbConsumo.setConsumoAguaReal(dif_lecturas);
															tbConsumo.setIdPuntoQuiebre(4);
															break;
														}
													}
												} else {// Categorias No Residenciales
													tbConsumo.setIdOrigenConsumoT(
															Parametro.IdOrigenConsumo_DifLecturas.getVal());
													tbConsumo.setConsumoAguaReal(dif_lecturas);
													tbConsumo.setIdPuntoQuiebre(5);
												}
											} else {
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_DifLecturas.getVal());
												tbConsumo.setConsumoAguaReal(dif_lecturas);
												tbConsumo.setIdPuntoQuiebre(6);

											}
											// VER SI LECTURA ANTERIOR TIENE IMPEDIMENTO
											if (lectura.getId_impedimento_mes_anterior() > -1) {
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_Promedio.getVal());
												tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
														.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
												tbConsumo.setIdPuntoQuiebre(26);
											}

										} else { // MEDIDOR ACTUAL ES DIFERENTE AL ANTERIOR
											/*
											 * En caso se diera el retiro y la instalacion de nuevo medidor de una mes a
											 * otro. y se hayan registrado por toma de lecturas cada una de las lecturas
											 * de cada medidor y marcadas como lecturas finales.====>Se impondra como
											 * consumo el consumo promedio
											 */
											// agrege esto por ke en un caso de prueba , la instalacion inicial cumplia
										  
										  String sql = """
										          select f_med_gen_consumos_decision_por_dias_no_validos(
										          :num_inscrip,:dias,:id_medidor_act,:id_medidor_ant);""";
										  
											Integer decision = s.createNativeQuery(sql, Integer.class)
											        .setParameter("num_inscrip", lectura.getNum_inscrip())
													.setParameter("dias", lectura.getDias())
													.setParameter("id_medidor_act", lectura.getId_medidor_act())
													.setParameter("id_medidor_ant", lectura.getId_medidor_ant())
													.uniqueResultOptional()
													.orElse(null);
											switch (decision) {
											case 1: {
												tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
												tbConsumo.setConsumoAguaReal(dif_lecturas);
												tbConsumo.setIdPuntoQuiebre(7);
											}
												break;
											case 2: {
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_Asignado.getVal());
												tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
												tbConsumo.setIdPuntoQuiebre(8);
											}
												break;
											case 3: {
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_Promedio.getVal());
												tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
														.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
												tbConsumo.setIdPuntoQuiebre(9);
											}
												break;
											}
										}

										// abajo
									} else // NO ESTA EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
									/*
									 * 1:si es usuario nuevo con medidor nuevo;el consumo es lo medido 2:si ya es
									 * usuario y recien se le pone medidor y nunka a tenido medidor o ya tiene con
									 * mas de 12 meses con consumo igual a promedio , el consumo es igual al
									 * asignado , 3:Si en caso no hayan pasado los 12 meses sin medidor (con Retiro
									 * Definitivo)el consumo es igual a promedio
									 */
									if (lectura.getId_impedimento_mes_anterior() > -1) { // TIENE IMPEDIMENTO
										tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
										tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
												.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
										tbConsumo.setIdPuntoQuiebre(29);
									} else {
										
										String sql = """
											select f_med_gen_consumos_decision_por_dias_no_validos(
												:numInscrip,
												:dias,
												:idMedidorAct,
												:idMedidorAnt
												);
											""";
										
										Integer decision = s.createNativeQuery(
												"", Integer.class)
												.setParameter("numInscrip", lectura.getNum_inscrip())
												.setParameter("dias", lectura.getDias())
												.setParameter("idMedidorAct", lectura.getId_medidor_act())
												.setParameter("idMedidorAnt", lectura.getId_medidor_ant()).uniqueResultOptional()
												.orElse(null);

										switch (decision) {
										case 1: {
											if (!lectura.getSuministroEsClaseResidencial()) {// SI LA CLASE DEL
																								// SUMINISTRO ES NO
																								// RESIDENCIAL A PESAR
																								// QUE LA CATEGORÍA DE
																								// LA UNIDAD DE USO LO
																								// SEA NO SE APLICA
																								// GRADUALIDAD
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_DifLecturas.getVal());
												tbConsumo.setConsumoAguaReal(dif_lecturas);
												tbConsumo.setIdPuntoQuiebre(37);
											} else if (!lectura.getFlag_gradualidad()) {
												// Si no cumple con Gradualidad
												tbConsumo.setIdOrigenConsumoT(
														Parametro.IdOrigenConsumo_DifLecturas.getVal());
												tbConsumo.setConsumoAguaReal(dif_lecturas);
												tbConsumo.setIdPuntoQuiebre(10);
											} else {// Aplica el Mes de Gradualidad
												switch (lectura.getMeses_instalacion()) {
												case 0:
													tbConsumo.setIdOrigenConsumoT(
															Parametro.IdOrigenConsumo_Asignado.getVal());
													tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
													tbConsumo.setIdPuntoQuiebre(30);
													tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
													break;
												case 1:
													tbConsumo.setIdOrigenConsumoT(
															Parametro.IdOrigenConsumo_Asignado.getVal());
													tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
													tbConsumo.setIdPuntoQuiebre(35);
													tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
													break;
												default:
													tbConsumo.setIdOrigenConsumoT(
															Parametro.IdOrigenConsumo_DifLecturas.getVal());
													tbConsumo.setConsumoAguaReal(dif_lecturas);
													tbConsumo.setIdPuntoQuiebre(32);
													break;
												}
											}
										}
											break;
										case 2: {
											tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
											tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
											tbConsumo.setIdPuntoQuiebre(11);
										}
											break;
										case 3: {
											tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
											tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
													.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
											tbConsumo.setIdPuntoQuiebre(12);
										}
											break;
										}
									} // FIN DE NO ESTA EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
								} // FIN TIENE SERVICIO DE AGUA Y DESAGÚE O SÓLO AGUA
								if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_DESAGUE.getInt()) {
									tbConsumo.setConsumoAguaFacturable(0);
									tbConsumo.setConsumoAguaDiferencial(0);
									tbConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
									tbConsumo.setConsumoAguaReal(0);
									tbConsumo.setConsumoDesague(lectura.getConsumo_solo_desague());
									tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
									tbConsumo.setIdPuntoQuiebre(13);

								}
								
								if (lectura.getNum_inspeccion() != null) {// SI lectura fue enviada a inspeccion.
									if (lectura.getFlag_insp_ejecutada()) {
										if (lectura.getFlag_exite_fugas()) {
											tbConsumo.setIdOrigenConsumoT(
													Parametro.IdOrigenConsumo_DifLecturas.getVal());
											tbConsumo.setConsumoAguaReal(
													lectura.getLect_actual() - lectura.getLect_anterior());
											tbConsumo.setIdPuntoQuiebre(14);
										} else {
											tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
											tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
													.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
											tbConsumo.setIdPuntoQuiebre(15);
										}

									} else if (lectura.getFlag_eps_culpable()) {
										tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
										tbConsumo.setConsumoAguaReal(lectura.getPromedio_con()
												.setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
										tbConsumo.setIdPuntoQuiebre(16);
									} else {
										tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
										tbConsumo.setConsumoAguaReal(
												lectura.getLect_actual() - lectura.getLect_anterior());
										tbConsumo.setIdPuntoQuiebre(17);
									}

								}

							} else { // NO ES MEDICION INICIAL O NORMAL
							  
							  String sql = """
							    select f_med_gen_consumos_nro_meses_con_impedimento(
							    :num_inscrip,:anio,:mes)""";
							  
								Integer nro_meses_con_impedimento = s.createNativeQuery(sql, Integer.class)
										.setParameter("num_inscrip", lectura.getNum_inscrip())
										.setParameter("anio", anio)
										.setParameter("mes", mes)
										.uniqueResultOptional()
										.orElse(null);

								if (nro_meses_con_impedimento > 12) {
									tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
									tbConsumo.setConsumoAguaReal(
											lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());// ya
																														// no
																														// se
																														// divide
																														// entre
																														// 2:
																														// setScale(0,
																														// BigDecimal.ROUND_HALF_UP).intValue()/
																														// 2);
																														// el
																														// volumen
																														// promedio
																														// ya
																														// viene
																														// dividido
																														// entre
																														// 2
																														// si
																														// fuera
																														// el
																														// caso.
									tbConsumo.setIdPuntoQuiebre(18);
								} else {
									tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
									tbConsumo.setConsumoAguaReal(
											lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
									tbConsumo.setIdPuntoQuiebre(19);
								}

								if (lectura.getId_impedimento_mes_anterior() > -1) {// Supuestamente deberia mandarme
																					// una notificacion a la Service
									verlog.debug("***ALERTA***:para Nro_Inscripcion" + lectura.getNum_inscrip());
									tbConsumo.setIdPuntoQuiebre(20);
								}

							}
						} else { // DIFERENCIA DE LECTURAS < 0
							tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
							tbConsumo.setConsumoAguaReal(
									lectura.getPromedio_con().setScale(0, RoundingMode.HALF_UP).intValue());
							tbConsumo.setIdPuntoQuiebre(21);
						}
					}

				}
					break;
				case 20: {
				}
					break;
				case 30: {
				}
					break;
				case 40: {
				}
					break;
				case 50: {
				}
					break;
				case 60: {
				}
					break;

				}

//--------- 
				if (tbConsumo.getConsumoAguaReal() > -1) {
					System.out.println("Suministro: " + lectura.getNum_inscrip()
							+ "****tbConsumo.getIdOrigenConsumoT()-tbConsumo.getIdPuntoQuiebre(): "
							+ tbConsumo.getIdOrigenConsumoT() + "-" + tbConsumo.getIdPuntoQuiebre());
					if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {
						tbConsumo.setIdTipoVolumenPromedioT(suministro.getIdTipoVolumenPromedioT());
					}
				} else if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {// -1
																													// se
																													// daria
																													// ke
																													// el
																													// consumo
																													// es
																													// el
																													// promedio;pero
																													// no
																													// tiene
																													// promedio
					if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt()
							&& lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN
									.getInt()) {// SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO
						tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
						tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
						tbConsumo.setIdPuntoQuiebre(tbConsumo.getIdPuntoQuiebre() * 10);
					}

				}

				if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt()
						&& lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN
								.getInt()) {// SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO

					if (suministro.getVolumenPendiente() > 0) {
						tbConsumo.setConsumoAguaReal(tbConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente());
					}

					if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Asignado.getVal())) { // NO SE
																												// CONSIDERA
																												// PRORRATEO
																												// DE LA
																												// UNIDAD
																												// DE
																												// USO,
																												// TIENE
																												// QUE
																												// SER
																												// EL
																												// 100%
						double prorrateoTotal = 100.0;
						if (lectura.getId_tipo_suministro() == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt()) {
							prorrateoTotal = lectura.getProrrateo();
						}
						num = ((double) tbConsumo.getConsumoAguaReal() * prorrateoTotal) / 100;
						miBigDecimal = new BigDecimal(num);
						consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
//                        exceso = (((double) tbConsumo.getConsumoAguaReal() * prorrateoTotal) * 100 / 100) % 100;
						if (!numInscripcionAnte.equals(numInscripcionAEvaluar)) {
							cantidadUnidadesUsoAux = 1;
						}
					} else {
						num = tbConsumo.getConsumoAguaReal() * lectura.getProrrateo() / 100;
						miBigDecimal = new BigDecimal(num);
						consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
						if (!numInscripcionAnte.equals(numInscripcionAEvaluar)) {// SON DIFERENTES SUMINISTRO ANTERIOR
																					// CON SUMINISTRO A EVALUAR
							consumoRestante = tbConsumo.getConsumoAguaReal();
							cantidadUnidadesUsoAux = 1;
						} else {
							if (consumoRestante >= 0) {
								if (cantidadUnidadesUsoAux == cantidadUnidadesUsoDelsuministro) {// ULTIMA UNIDAD DE USO
																									// DEL SUMINISTRO A
																									// EVALUAR
									consumo_redondeado = consumoRestante;
								} else {
									if (consumoRestante < consumo_redondeado) {
										consumo_redondeado = consumoRestante;
									}
								}
							}
						}
					}

					if (suministro.getVolumenPendiente() > 0) {
						if (num < 0) {
							suministro.setVolumenPendiente(-tbConsumo.getConsumoAguaReal());
							tbConsumo.setConsumoAguaReal(consumo_redondeado);
							tbConsumo.setConsumoAguaFacturable(0);
							tbConsumo.setConsumoAguaDiferencial(-tbConsumo.getConsumoAguaReal());
							tbConsumo.setConsumoDesague(0);
						} else {
							suministro.setVolumenPendiente(0);
							tbConsumo.setConsumoAguaReal(consumo_redondeado);
							tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
							tbConsumo.setConsumoAguaDiferencial(
									tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
							if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
									.getInt()) {
								tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
							}
						}
						s.merge(suministro);
						tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
						tbConsumo.setIdPuntoQuiebre(23);
					} else {
						tbConsumo.setConsumoAguaReal(consumo_redondeado);
						tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
						tbConsumo.setConsumoAguaDiferencial(
								tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
						if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
							tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
						}
					}

					tbConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
					tbConsumo.setConsumoAguaPorAreaComunFlag(Boolean.FALSE);
					tbConsumo.setLecturaActual(lectura.getLect_actual().longValue());
					tbConsumo.setLecturaAnterior(lectura.getLect_anterior().longValue());
					tbConsumo.setNumHistoricoLecturaAnterior(lectura.getNum_hist_lect_ant());

					tbConsumo.setFlagAnulado(Boolean.FALSE);

					tbConsumo.setIdServicioConsumoGeneradoT("" + lectura.getId_servicio_generado());
					tbConsumo.setIdServicioContratadoT("" + lectura.getId_servicio_contratado());
					if (lectura.getNum_hist_lect() > -1) {
						tbConsumo.setTbHistoricoLecturas(new TbHistoricoLecturas(lectura.getNum_hist_lect()));
					}
					tbConsumo.setTbPeriodo(periodo);
					tbConsumo.setTbSuministro(new TbSuministro(lectura.getNum_inscrip()));
					tbConsumo.setTbUnidadUso(new TbUnidadUso(lectura.getNum_unid_uso()));
					tbConsumo.setUnidadUsoSubcategoria("" + lectura.getSubcategoria());
					BigDecimal prorrateoBigDecimal = new BigDecimal(String.valueOf(lectura.getProrrateo()));
					tbConsumo.setProrrateoUu(prorrateoBigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP));
					if (tbConsumo.getIdOrigenConsumoT() == null) {
						tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_SIN_CONSUMO.getVal()); // "-1");
					}
					tbConsumo.setFechaGeneracion(fechaGeneracionConsumos);
					s.persist(tbConsumo);

				}
				/*
				 * SE HA COMENTADO PORQUE YA NO SE GENERA DE ESTA FORMA LOS SUMINISTROS
				 * SECUNDARIOS SIN MEDICIÓN SE LES GENERA CONSUMO EN FUNCION
				 * sp_med_gene_consu_sumi_no_presentes_padron_lecturas LUEGO SE RECALCULA SEGÚN
				 * EL MEDIDOR DEL MULTIFAMILIAR PRINCIPAL EN FUNCION
				 * f_med_gen_consumos_por_area_comun ATTE................... JACOSTA :D else {
				 * //SOLO SE TOMARA EN CUENTA LOS SUMINISTRO MULTIFAMILIARES DONDE TODOS LOS
				 * SUMINISTROS HIJOS NO TENGAN MEDICION Integer nro_suministro_unidad_HIJOS 
				 */

				bloques++;
				if (bloques > 800) {

					int porc = (cantidad_avance_registros * 100) / cantidad_total_registros;
					estadoDistrito.setPorcentajeAvanceProceso(porc);
					s.merge(estadoDistrito);
					verlog.info("Porc:" + porc);
					s.flush();
					s.clear();
					bloques = 0;

					tx.commit();
				}
				// VARIABLES DE AYUDA PARA CONSUMO RESTANTE, GUARDAR SUMINISTRO EVALUADO Y
				// CANTIDAD UNIDADES DE USO AUX
				consumoRestante = consumoRestante - consumo_redondeado;
				numInscripcionAnte = numInscripcionAEvaluar;
				cantidadUnidadesUsoAux++;
			} // ********************************FIN FOR**************************
				// **************************************INSERTANDO LOS RESTANTES CONSUMOS
				// GENERADOS**************************
			if (bloques > 0) {
				s.flush();
				s.clear();
				tx.commit();
			}

			s.doWork(new Work() {
				@Override
				public void execute(Connection cn) throws SQLException {
					System.out.println("antes *********call f_med_gen_consumos_mes_anterior_con_impedimento");
					CallableStatement cs = cn
							.prepareCall("{ call f_med_gen_consumos_mes_anterior_con_impedimento(?,?,?,?,?)}");
					cs.setInt(1, id_provincia);
					cs.setInt(2, id_distrito);
					cs.setInt(3, id_ciclo);
					cs.setInt(4, anio);
					cs.setInt(5, mes);
					cs.execute();
					cs.close();
					System.out.println("antes *********call sp_med_gene_consu_sumi_no_presentes_padron_lecturas");
					cs = cn.prepareCall("{ call sp_med_gene_consu_sumi_no_presentes_padron_lecturas(?,?,?,?,?)}");
					cs.setInt(1, anio);
					cs.setInt(2, mes);
					cs.setInt(3, id_provincia);
					cs.setInt(4, id_distrito);
					cs.setInt(5, id_ciclo);
					cs.execute();
					cs.close();
					// System.out.println("antes *********call f_med_gen_consumos_por_area_comun");
					cs = cn.prepareCall("{ call f_med_gen_consumos_por_area_comun(?,?,?,?,?)}");
					cs.setInt(1, id_provincia);
					cs.setInt(2, id_distrito);
					cs.setInt(3, id_ciclo);
					cs.setInt(4, anio);
					cs.setInt(5, mes);
					cs.execute();
					cs.close();
				}
			});

			estadoDistrito.setPorcentajeAvanceProceso(100);
			estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()); // 3);
			estadoDistrito.setFechaGeneracionConsumos(fechaGeneracionConsumos);
			s.merge(estadoDistrito);
			TbDistrito distrito = (TbDistrito) s.get(TbDistrito.class, new TbDistritoPK(id_provincia, id_distrito));
			Nombre_Distrito = distrito.getDescripcionDistrito();
			Nombre_Provincia = distrito.getTbProvincia().getDescripcionProvincia();
			s.flush();
			s.clear();
			tx.commit();

			verlog.info("TERMINO LA GENERACION DE CONSUMOS");
			notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_MEDICION.getInt(), usuario_responsable,
					"<strong>CONSUMOS GENERADOS PARA LA PROVINCIA DE " + Nombre_Provincia + ", DISTRITO :"
							+ Nombre_Distrito + " CICLO:" + id_ciclo + "</strong>");

		} catch (Exception e) {
			verlog.warn("EXCEPCTION", e);
			if (tx != null) {
				tx.rollback();
				exito = false;

			}
			s.close();
			s = Sesion.getSesionComercial();
			estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_SIN_GENERAR_CONSUMOS.getInt()); // 1);
			estadoDistrito.setPorcentajeAvanceProceso(-1);
			s.merge(estadoDistrito);
			s.flush();
			s.close();
			notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_MEDICION.getInt(), usuario_responsable,
					"<span class='lbFracaso'>  SE PRODUJO UN ERROR EN LA GENERACION DE CONSUMOS .<BR/>" + e.getMessage()
							+ "</span>");

			throw e;
		}
		return exito;
	}

  private void notificarUsuariosSistema(int id_provincia, int id_distrito, int area,
      String usuario_responsable, String mensaje) throws Exception {
    List<se_TableBeanBinding_UsuariosPorSistema> listaUsu =
        seguridadDelegate.listaUsuariosPorSistema(area);
    for (se_TableBeanBinding_UsuariosPorSistema usuarioMed : listaUsu) {
      int idProvinciaUsuario = usuarioMed.getProvincia();
      int idDistritoUsuario = usuarioMed.getDistrito();
      if (idProvinciaUsuario == 0 || (idProvinciaUsuario == id_provincia
          && (idDistritoUsuario == 0 || idDistritoUsuario == id_distrito))) {
        administrarAlertasDAO.guardarNotificacion(usuario_responsable, usuarioMed.getId_usuario(),
            mensaje);
      }
    }
  }

  @Override
  public boolean cerrarRutasAvanceMedicion(Session s, int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo) throws Exception {
    boolean exito = true;

    Transaction tx = Ses.beginTransaction(s);
    
    try {
      
      String hql01 = """
              from TbRutaAvanceMedicion as o 
              where o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio = :anio 
              and o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes = :mes 
              and o.tbCicloMedicion.tbCicloMedicionPK.idProvinciaCiclo = :id_provincia 
              and o.tbCicloMedicion.tbCicloMedicionPK.idDistritoCiclo = :id_distrito 
              and o.tbCicloMedicion.tbCicloMedicionPK.idCiclo = :id_ciclo""";

      List<TbRutaAvanceMedicion> lista = s.createQuery(hql01, TbRutaAvanceMedicion.class)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .list();

      for (TbRutaAvanceMedicion tbRutaAvanceMedicion : lista) {
        tbRutaAvanceMedicion.setFlagCerrada(true);
        s.merge(tbRutaAvanceMedicion);
      }
      
      String hql02 = """
              from TbCicloMedicion as o 
              where o.tbCicloMedicionPK.idPeriodoAnio = :anio 
              and o.tbCicloMedicionPK.idPeriodoMes = :mes 
              and o.tbCicloMedicionPK.idProvinciaCiclo = :id_provincia 
              and o.tbCicloMedicionPK.idDistritoCiclo = :id_distrito 
              and o.tbCicloMedicionPK.idCiclo = :id_ciclo""";

      List<TbCicloMedicion> lista2 = s.createQuery(hql02, TbCicloMedicion.class)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .list();
      for (TbCicloMedicion tbCicloMedicion : lista2) {

        tbCicloMedicion.setFlagCierre(true);
        tbCicloMedicion.setFlagConsumosGenerados(true);
        s.merge(tbCicloMedicion);
      }
      tx.commit();
    } catch (Exception e) {
      if (tx != null) {
        tx.rollback();
      }
      exito = false;
      throw e;
    }

    return exito;
  }

  @Override
  public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Session s, Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws Exception {
    boolean flag = false;

    try {
      CriteriaBuilder cb = s.getCriteriaBuilder();
      CriteriaQuery<TbHistoricoLecturas> cq = cb.createQuery(TbHistoricoLecturas.class);
      Root<TbHistoricoLecturas> root = cq.from(TbHistoricoLecturas.class);

      cq.select(root)
          .where(cb.equal(root.get("tbSuministro").get("numInscripcion"), numInscripcion),
              cb.equal(root.get("tbPeriodo").get("tbPeriodoPK").get("idPeriodoAnio"),
                  tbPeriodoPK.getIdPeriodoAnio()),
              cb.equal(root.get("tbPeriodo").get("tbPeriodoPK").get("idPeriodoMes"),
                  tbPeriodoPK.getIdPeriodoMes()))
          .orderBy(cb.desc(root.get("numHistoricoLectura")));

      List<TbHistoricoLecturas> lista = s.createQuery(cq).getResultList();

      if (lista != null && !lista.isEmpty()) {
        TbHistoricoLecturas temp = lista.get(0);
        if (lista.size() == 1 && !temp.getLecturaFlagFinal() && temp.getLecturaFlagCriticada()) {
          flag = true;
        }
      }
    } catch (Exception ex) {
      throw ex;
    }

    return flag;
  }

  @Override
  public List<TbMedicionCodigos> buscarCodigosLectura(Session s) throws RuntimeException {
    try {
      CriteriaBuilder cb = s.getCriteriaBuilder();
      CriteriaQuery<TbMedicionCodigos> cq = cb.createQuery(TbMedicionCodigos.class);
      Root<TbMedicionCodigos> root = cq.from(TbMedicionCodigos.class);
      cq.select(root).orderBy(cb.asc(root.get("id")));
      return s.createQuery(cq).getResultList();
    } catch (RuntimeException ex) {
      throw ex;
    }
  }

  private TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLecturaCiclo(Session s,
      Integer numRuta, Integer ciclo) throws HibernateException {
    TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
    try {
      
      String hql = """
              from TbRutaAvanceMedicion as o 
              where o.tbRutaAvanceMedicionPK.numCorrRutaLectura = :numRuta 
              and o.tbRutaAvanceMedicionPK.idCiclo = :ciclo 
              and o.flagCerrada = :param01 
              order by o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio desc, o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes desc
              """;
      
      List<TbRutaAvanceMedicion> listRutas = s.createNativeQuery(hql, TbRutaAvanceMedicion.class)
          .setParameter("numRuta", numRuta)
          .setParameter("ciclo", ciclo)
          .setParameter("param01", Boolean.FALSE)
          .getResultList();
      
      if (listRutas != null && !listRutas.isEmpty()) {
        tbRutaAvanceMedicion = (TbRutaAvanceMedicion) listRutas.get(0);
      }
    } catch (HibernateException he) {
      throw he;
    }
    return tbRutaAvanceMedicion;
  }

  @Override
  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Session s, Integer numRuta)
      throws HibernateException {
    // CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI
    // ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO
    TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
    try {
      
      String hql = """
              from TbRutaAvanceMedicion as o 
              where o.tbRutaAvanceMedicionPK.numCorrRutaLectura = :numRuta 
              and o.flagCerrada = :flagCerrada 
              order by o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio, o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes desc
              """;
      
      List<TbRutaAvanceMedicion> listRutas = s.createQuery(hql, TbRutaAvanceMedicion.class)
          .setParameter("numRuta", numRuta)
          .setParameter("flagCerrada", false)
          .getResultList();
      if (listRutas != null && !listRutas.isEmpty()) {
        tbRutaAvanceMedicion = (TbRutaAvanceMedicion) listRutas.get(0);
      }
    } catch (HibernateException he) {
      throw he;
    }
    return tbRutaAvanceMedicion;
  }

  @Override
  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Session s,
      Long numInscripcion) throws HibernateException {
    // CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI
    // ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO
    TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
    TbSuministro tbSuministro = null;
    Object object = null;
    try {
      tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
          .setParameter("numInscripcion", numInscripcion).uniqueResultOptional().orElse(null);

      String sql = """
              select rl.num_corr_ruta_lectura 
              from tb_ruta_lectura rl, 
              (select sl.num_corr_ruta_lectura 
              from tb_secuencia_lectura sl 
              where sl.num_inscripcion = :numInscripcion) c 
              where rl.num_corr_ruta_lectura = c.num_corr_ruta_lectura 
              and rl.flag_habilitado = true 
              order by num_corr_ruta_lectura desc 
              limit 1""";
      
      Query<Object> query = s.createNativeQuery(sql, Object.class);
      Query<Object> setParameter = query.setParameter("numInscripcion", numInscripcion);
      object = query.uniqueResultOptional().orElse(null);
      
      verlog.debug(setParameter.getQueryString());
    } catch (HibernateException he) {
      throw he;
    }

    if (object != null) {
      tbRutaAvanceMedicion =
          buscarRutaAvanceMedicionByRutaLecturaCiclo(s, Integer.parseInt(object.toString()),
              tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
    }
    return tbRutaAvanceMedicion;
  }

  @Override
  public void updateRutaAvanceMedicion(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion)
      throws Exception {
    tbRutaAvanceMedicionFacadeLocal.edit(s, tbRutaAvanceMedicion);
  }

  @Override
  public TbPeriodo buscarPeriodoActual(Session s) throws Exception {
    return periodoFacadeLocal.buscarPeriodoActual(s);
  }

  @Override
  public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia,
      String obs) throws Exception {
    boolean ban = false;
    Connection cn = null;
    CallableStatement cs = null;

    try {
      cn = this.dsComercial.getConnection();
      cs = cn.prepareCall("{ call f_secuenciar_lecturas(?, ?, ?, ?, ?)}");
      cs.setInt(1, numCorrRuta);
      cs.setLong(2, inscripcion);
      cs.setInt(3, secuencia);
      cs.setString(4, obs);
      cs.registerOutParameter(5, java.sql.Types.BOOLEAN);
      cs.execute();
      ban = cs.getBoolean(5);
      cs.close();
    } catch (Exception ex) {
      throw ex;
    } finally {
      if (cn != null && !cn.isClosed()) {
        cn.close();
      }
    }
    return ban;
  }

  @Override
  public List<TbRutaLectura> buscaRutaLectura(Session s, Integer prov, Integer dist)
      throws RuntimeException {
    return this.tbRutaLecturaFacadeLocal.buscaRutasLectura(s, prov, dist);
  }

  @Override
  public void registrarRutaLectura(Session s, TbRutaLectura rutaLectura) throws Exception {
    this.tbRutaLecturaFacadeLocal.create(s, rutaLectura);
  }

  @Override
  public void actualizarRutaLectura(Session s, TbRutaLectura rutaLectura) throws RuntimeException {
    
    String hql = """
        UPDATE TbRutaLectura 
        SET 
        descripcion = :descripcion, 
        flagHabilitado = :flagHabilitado,
        idGrupo = :idGrupo,
        idRutaLectura = :idRutaLectura,
        idSectorComercial = :idSectorComercial,
        numRutaAntes = :numRutaAntes 
        WHERE numCorrRutaLectura = :numCorrRutaLectura""";
    
    MutationQuery mutationQuery = s.createMutationQuery(hql)
	    .setParameter("descripcion", rutaLectura.getDescripcion(), String.class)
	    .setParameter("flagHabilitado", rutaLectura.getFlagHabilitado(), Boolean.class)
	    .setParameter("idGrupo", rutaLectura.getIdGrupo(), Integer.class)
	    .setParameter("idRutaLectura", rutaLectura.getIdRutaLectura(), Integer.class)
	    .setParameter("idSectorComercial", rutaLectura.getIdSectorComercial(), Integer.class)
	    .setParameter("numRutaAntes", rutaLectura.getNumRutaAntes(), Integer.class)
	    .setParameter("numCorrRutaLectura", rutaLectura.getNumCorrRutaLectura(), Integer.class);
    
    Transaction tx = Ses.beginTransaction(s);
    int updateCount = mutationQuery.executeUpdate();
    tx.commit();
    
    String hhh = "";
  }

  @Override
  public void cerrarRuta(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion)
      throws RuntimeException {
    Transaction transaccion = null;
    try {
      String idUsuarioCierre = this.servicioUsuario.getDniUsuario();
      TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK =
          tbRutaAvanceMedicion.getTbRutaAvanceMedicionPK();
      
      String sql = """
              UPDATE TbRutaAvanceMedicion 
              SET flagCerrada = true, 
              idUsuarioCierre = :idUsuarioCierre 
              WHERE tbRutaAvanceMedicionPK.idPeriodoAnio = :anio 
              AND tbRutaAvanceMedicionPK.idPeriodoMes = :mes 
              AND tbRutaAvanceMedicionPK.numCorrRutaLectura = :ruta 
              AND tbRutaAvanceMedicionPK.idProvinciaCiclo = :prov 
              AND tbRutaAvanceMedicionPK.idDistritoCiclo = :dist 
              AND tbRutaAvanceMedicionPK.idCiclo = :idCiclo""";
      
      Query createQuery = s
          .createNativeQuery(sql, TbRutaAvanceMedicionPK.class)
          .setParameter("anio", tbRutaAvanceMedicionPK.getIdPeriodoAnio())
          .setParameter("mes", tbRutaAvanceMedicionPK.getIdPeriodoMes())
          .setParameter("ruta", tbRutaAvanceMedicionPK.getNumCorrRutaLectura())
          .setParameter("prov", tbRutaAvanceMedicionPK.getIdProvinciaCiclo())
          .setParameter("dist", tbRutaAvanceMedicionPK.getIdDistritoCiclo())
          .setParameter("idCiclo", tbRutaAvanceMedicionPK.getIdCiclo())
          .setParameter("idUsuarioCierre", idUsuarioCierre);
      createQuery.executeUpdate();
    } catch (RuntimeException re) {
      verlog.warn(re.getMessage(), re);
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw re;
    }
  }

  @Override
  public boolean editaSecuenciaLectura(Session s, TbSecuenciaLectura tbSecuenciaLectura)
      throws Exception {
    boolean ban = false;
    try {
      this.tbSecuenciaLecturaFacadeLocal.edit(s, tbSecuenciaLectura);
      ban = true;
    } catch (Exception e) {
      throw e;
    }
    return ban;
  }

  @Override
  public TbSecuenciaLectura buscaSecuenciaLectura(Session s,
      TbSecuenciaLecturaPK tbSecuenciaLecturaPK) throws Exception {
    TbSecuenciaLectura secuencia = null;
    try {
      secuencia = this.tbSecuenciaLecturaFacadeLocal.find(s, tbSecuenciaLecturaPK);
    } catch (Exception e) {
      throw e;
    }
    return secuencia;
  }

  @Override
  public TbSecuenciaLectura buscaSecuenciaLectura(Session s, long numInscripcion) throws Exception {
    TbSecuenciaLectura tbSecuenciaLectura = null;
    try {
      CriteriaBuilder cb = s.getCriteriaBuilder();
      CriteriaQuery<TbSecuenciaLectura> cq = cb.createQuery(TbSecuenciaLectura.class);
      Root<TbSecuenciaLectura> root = cq.from(TbSecuenciaLectura.class);
      cq.select(root).where(
          cb.equal(root.get("tbSecuenciaLecturaPK").get("numInscripcion"), numInscripcion),
          cb.equal(root.get("habilitada"), true));
      tbSecuenciaLectura = s.createQuery(cq).uniqueResult();
    } catch (Exception e) {
      throw e;
    }
    return tbSecuenciaLectura;
  }

  @Override
  public List<TbRutaLectura> obtenerRutasLectura(Session s, Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException {
    return tbRutaLecturaFacadeLocal.buscaRutasLectura(s, idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public List<TbRutaReparto> obtenerRutasReparto(Session s, Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException {
    return tbRutaRepartoFacadeLocal.buscaRutasReparto(s, idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia,
      Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
    return tbRutaLecturaFacadeLocal.buscaRutasLecturaRutaIniRutaFinal(s, idProvincia, idDistrito,
        idCorrRutaIni, idCorrRutaFin);
  }

  public TbRutaRepartoFacadeLocal getTbRutaRepartoFacadeLocal() {
    return tbRutaRepartoFacadeLocal;
  }

  public void setTbRutaRepartoFacadeLocal(TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal) {
    this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
  }

  public void setTbSecuenciaLecturaFacadeLocal(
      TbSecuenciaLecturaFacadeLocal tbSecuenciaLecturaFacadeLocal) {
    this.tbSecuenciaLecturaFacadeLocal = tbSecuenciaLecturaFacadeLocal;
  }

  public TbSecuenciaLecturaFacadeLocal getTbSecuenciaLecturaFacadeLocal() {
    return tbSecuenciaLecturaFacadeLocal;
  }

  public void setTbRutaLecturaFacadeLocal(TbRutaLecturaFacadeLocal tbRutaLecturaFacade) {
    this.tbRutaLecturaFacadeLocal = tbRutaLecturaFacade;
  }

  public TbRutaLecturaFacadeLocal getTbRutaLecturaFacadeLocal() {
    return tbRutaLecturaFacadeLocal;
  }

  public TbHistoricoLecturasTFacadeLocal getTbHistoricoLecturasTFacadeLocal() {
    return tbHistoricoLecturasTFacadeLocal;
  }

  public void setTbHistoricoLecturasTFacadeLocal(
      TbHistoricoLecturasTFacadeLocal tbHistoricoLecturasTFacadeLocal) {
    this.tbHistoricoLecturasTFacadeLocal = tbHistoricoLecturasTFacadeLocal;
  }

  public TbPeriodoFacadeLocal getPeriodoFacadeLocal() {
    return periodoFacadeLocal;
  }

  public void setPeriodoFacadeLocal(TbPeriodoFacadeLocal periodoFacadeLocal) {
    this.periodoFacadeLocal = periodoFacadeLocal;
  }

  public TbTipoObservacionFacadeLocal getTbTipoObservacionFacadeLocal() {
    return tbTipoObservacionFacadeLocal;
  }

  public void setTbTipoObservacionFacadeLocal(
      TbTipoObservacionFacadeLocal tbTipoObservacionFacadeLocal) {
    this.tbTipoObservacionFacadeLocal = tbTipoObservacionFacadeLocal;
  }

  public TbRutaAvanceMedicionFacadeLocal getTbRutaAvanceMedicionFacadeLocal() {
    return tbRutaAvanceMedicionFacadeLocal;
  }

  public void setTbRutaAvanceMedicionFacadeLocal(
      TbRutaAvanceMedicionFacadeLocal tbRutaAvanceMedicionFacadeLocal) {
    this.tbRutaAvanceMedicionFacadeLocal = tbRutaAvanceMedicionFacadeLocal;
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

  public TbFileExcelPadronLecturasFacadeLocal getTbFileExcelPadronLecturasFacadeLocal() {
    return tbFileExcelPadronLecturasFacadeLocal;
  }

  public void setTbFileExcelPadronLecturasFacadeLocal(
      TbFileExcelPadronLecturasFacadeLocal tbFileExcelPadronLecturasFacadeLocal) {
    this.tbFileExcelPadronLecturasFacadeLocal = tbFileExcelPadronLecturasFacadeLocal;
  }

  @Override
  public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s,
      TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
    return tbRutaAvanceMedicionFacadeLocal.buscarTbRutaAvanceMedicion(s, tbRutaAvanceMedicionPK);
  }

  @Override
  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s,
      TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
    return tbRutaAvanceMedicionFacadeLocal.buscarTbRutasAvanceMedicion(s, tbRutaAvanceMedicionPK);
  }

  @Override
  public void cerrarCicloAvanceMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) {
    Transaction transaccion = null;
    try {
      Date now = Calendar.getInstance().getTime();
      TbCicloMedicion cicloMedicion =
          (TbCicloMedicion) s.get(TbCicloMedicion.class, tbCicloMedicionPK);
      cicloMedicion.setFlagCierre(Boolean.TRUE);
      cicloMedicion.setIdUsuarioCierre(this.servicioUsuario.getDniUsuario());
      cicloMedicion.setFecCierre(now);
      s.merge(cicloMedicion);
      TbPeriodoEstadoDistritoPK pk =
          new TbPeriodoEstadoDistritoPK(tbCicloMedicionPK.getIdPeriodoAnio(),
              tbCicloMedicionPK.getIdPeriodoMes(), tbCicloMedicionPK.getIdProvinciaCiclo(),
              tbCicloMedicionPK.getIdDistritoCiclo(), tbCicloMedicionPK.getIdCiclo());
      TbPeriodoEstadoDistrito estadoDistrito =
          (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, pk);
      if (estadoDistrito == null) {
        TbPeriodoEstadoDistrito obj = new TbPeriodoEstadoDistrito(pk);
        s.persist(obj);
        s.flush();
        estadoDistrito = obj;
      }
      estadoDistrito
          .setIdEstadoTomaLecturas(Parametro.idEstadoTomaLecturas_PADRON_GENERADO.getInt()); // 3);
      estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_SIN_GENERAR_CONSUMOS.getInt()); // 1);
      estadoDistrito.setIdEstadoCortes(Parametro.idEstadoCortes_SIN_INICIO_CORTES.getInt()); // 1);
      estadoDistrito
          .setIdEstadoFacturacion(Parametro.idEstadoFacturacion_SIN_GENERAR_FACTURACION.getInt()); // 1);
      estadoDistrito.setIdEstadoPrefacturacion(
          Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()); // 1);
      estadoDistrito.setPorcentajeAvanceProceso(0);
      s.merge(estadoDistrito);
      s.flush();
    } catch (RuntimeException re) {
      verlog.warn(re.getMessage(), re);
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw re;
    }
  }

  @Override
  public TbCicloMedicion buscarTbCicloMedicion(Session s, int periodoAnio, int periodoMes,
      int idProvincia, int idDistrito, int idCiclo) throws Exception {
    TbCicloMedicion tbCicloMedicion = null;
    tbCicloMedicion = tbCicloMedicionFacadeLocal.buscarTbCicloMedicion(s, periodoAnio, periodoMes,
        idProvincia, idDistrito, idCiclo);
    return tbCicloMedicion;
  }

  @Override
  public int buscarCantidadPadronLecturas(Session s, int idProvincia, int idDistrito,
      int periodoAnio, int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception {
    
    String sql = """
            select count(*) 
            from sp_me_getemisionpadronlecturas(
            :idProvincia,:idDistrito,:periodoAnio,
            :periodoMes,:idSector,:numRuta,:id_ciclo)""";
    
    return s
        .createNativeQuery(sql, Integer.class)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .setParameter("periodoAnio", periodoAnio)
        .setParameter("periodoMes", periodoMes)
        .setParameter("idSector", idSector)
        .setParameter("numRuta", numRuta)
        .setParameter("id_ciclo", id_ciclo)
        .uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(Session s, int anio,
      int mes, int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception {
    List<me_TableBeanBinding_ConsultarConsumos> lista = null;
    lista = s
        .createNamedQuery("me_TableBeanBinding_ConsultarConsumos.getConsumos",
            me_TableBeanBinding_ConsultarConsumos.class)
        .setParameter("anio", anio)
        .setParameter("mes", mes)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .setParameter("idSector", idSector)
        .setParameter("idCiclo", idCiclo)
        .getResultList();
    return lista;
  }

  @Override
  public boolean guardarTbFileExcelPadronLecturas(Session s,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    boolean bandera = false;
    try {
      this.tbFileExcelPadronLecturasFacadeLocal.create(s, tbFileExcelPadronLecturas);
      bandera = true;
    } catch (Exception e) {
      bandera = false;
      throw e;
    }
    return bandera;
  }

  @Override
  public boolean registrarTbFileExcelPadronLecturas(Session s,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    boolean bandera = false;
    try {
      this.tbFileExcelPadronLecturasFacadeLocal.edit(s, tbFileExcelPadronLecturas);
      bandera = true;
    } catch (Exception e) {
      bandera = false;
      throw e;
    }
    return bandera;
  }

  @Override
  public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Session s, Long idArchivo)
      throws RuntimeException {
    TbFileExcelPadronLecturas tbFileExcelPadronLecturas = null;
    tbFileExcelPadronLecturas = this.tbFileExcelPadronLecturasFacadeLocal.find(s, idArchivo);
    return tbFileExcelPadronLecturas;
  }

  @Override
  public void guardarTbNotificacionInspeccion(Session s,
      TbNotificacionInspeccion notificacionInspeccion) throws Exception {
    String usuario = servicioUsuario.getDniUsuario();
    notificacionInspeccion.setIdUsuario(usuario);
    s.persist(notificacionInspeccion);
    s.flush();
  }

  @Override
  public TbNotificacionInspeccion buscarTbNotificacion(Session s, Long num_notificacion)
      throws Exception {
    return (TbNotificacionInspeccion) s.get(TbNotificacionInspeccion.class, num_notificacion);

  }

  @Override
  public void actualizarTbNotificacionInspeccion(Session s,
      TbNotificacionInspeccion notificacionInspeccion) throws Exception {
    s.merge(notificacionInspeccion);
    s.flush();
  }

  @Override
  public TbHistoricoLecturas buscarHistoricoLecturas(Session s, Long idHistorico)
      throws RuntimeException {
    TbHistoricoLecturas tbHistoricoLecturas = null;
    tbHistoricoLecturas = this.tbHistoricoLecturasTFacadeLocal.find(s, idHistorico);
    return tbHistoricoLecturas;
  }

  @Override
  public void actualizarAvanceRutasPorPadron(Session s, List<TbHistoricoLecturas> historicos,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws RuntimeException {
    Transaction tx = Ses.beginTransaction(s);
    
    try {
      for (TbHistoricoLecturas tbHistoricoLecturas : historicos) {
        s.merge(tbHistoricoLecturas);

        TbAccion tbAccion = new TbAccion();
        tbAccion.setFechaRegistro(tbHistoricoLecturas.getFechaLectura());
        tbAccion.setIdProvincia(tbHistoricoLecturas.getTbSuministro().getIdProvincia());
        tbAccion.setIdDistrito(tbHistoricoLecturas.getTbSuministro().getIdDistrito());
        tbAccion.setIdCiclo(
            tbHistoricoLecturas.getTbSuministro().getTbCiclo().getTbCicloPK().getIdCiclo());
        tbAccion.setIdPeriodoAnio(
            tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio());
        tbAccion
            .setIdPeriodoMes(tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes());
        tbAccion.setIdUsuario(servicioUsuario.getDniUsuario());
        tbAccion.setFechaEnvio(tbHistoricoLecturas.getFechaLectura());
        tbAccion.setCantidad(1);
        tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
        tbAccion.setIdTipoServiceT(Parametro.IdTipoServiceT_CONTRATISTA.getVal());

        TbAccionCliente tbAccionCliente = new TbAccionCliente();
        tbAccionCliente.setTbSuministro(tbHistoricoLecturas.getTbSuministro());
        tbAccionCliente.setDireccion(tbHistoricoLecturas.getTbSuministro().getDireccionPredio());
        tbAccionCliente
            .setNombreCliente(tbHistoricoLecturas.getTbSuministro().getNombreTitularSuministro());
        tbAccionCliente.setIdMedidor(tbHistoricoLecturas.getIdMedidor());
        tbAccionCliente.setTbAccion(tbAccion);
        
        String hql = """
          from TbTipoClasificacionAccionArea as o 
          where o.tbTipoClasificacionAccionAreaPK.idAreaT = :idArea 
          and o.tbTipoClasificacionAccionAreaPK.codTipoAccion = :codTipoAccion 
          and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT = 'GR'
          """;

        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = s.createNativeQuery(hql, TbTipoClasificacionAccionArea.class)
            .setParameter("idArea", Parametro.IdAreaCas_Medicion.getInt())
            .setParameter("codTipoAccion", Parametro.IdTipoAccion_LecturaMedidor.getInt())
            .uniqueResultOptional()
            .orElse(null);

        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);

        s.persist(tbAccion);
        tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
        tbAccionCliente.setTbAccion(tbAccion);
        s.persist(tbAccionCliente);

        TbResultados tbResultados = new TbResultados();
        tbResultados.setFechaRegistro(tbHistoricoLecturas.getFechaLectura());
        tbResultados.setFechaEjecucion(tbHistoricoLecturas.getFechaLectura());
        tbResultados.setIdUsuario(servicioUsuario.getDniUsuario());
        tbResultados.setFlagEjecutada(Boolean.TRUE);
        
        // Tiene observacion
        TbMedicionCodigos tbMedicionCodigos = null;
        if (tbHistoricoLecturas.getIdTipoObservacionT() != null && !tbHistoricoLecturas
            .getIdTipoObservacionT().equals(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal())) { // "-1"))
                                                                                                     // {
          tbMedicionCodigos =
              s.createNamedQuery("TbMedicionCodigos.findById", TbMedicionCodigos.class)
                  .setParameter("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoObservacionT()))
                  .uniqueResultOptional().orElse(null);
          if (tbMedicionCodigos != null) {
            if (!tbMedicionCodigos.getFlagHabilitado()) {
              throw new RuntimeException("OBSERVACIÓN Nro " + tbMedicionCodigos.getId() + " - "
                  + tbMedicionCodigos.getDescripcion().toUpperCase()
                  + " SE ENCUENTRA DESHABILITADA");
            }
            if (tbMedicionCodigos.getCodigoCas() != null) {
              TbTipoObservacion tbTipoObservacion = (TbTipoObservacion) s
                  .createNamedQuery("TbTipoObservacion.findByCodTipoObservacion",
                      TbTipoObservacion.class)
                  .setParameter("codTipoObservacion", tbMedicionCodigos.getCodigoCas())
                  .uniqueResultOptional().orElse(null);
              tbResultados.setTbTipoObservacion(tbTipoObservacion);
            }
          }
        }
        tbMedicionCodigos = null;
        // Tiene Impedimento
        if (tbHistoricoLecturas.getIdTipoImpedimentoT() != null && !tbHistoricoLecturas
            .getIdTipoImpedimentoT().equals(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal())) { // "-1"))
                                                                                                     // {
          tbMedicionCodigos =
              s.createNamedQuery("TbMedicionCodigos.findById", TbMedicionCodigos.class)
                  .setParameter("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoImpedimentoT()))
                  .uniqueResultOptional().orElse(null);
          
          if (tbMedicionCodigos != null) {
            if (!tbMedicionCodigos.getFlagHabilitado()) {
              throw new RuntimeException("IMPEDIMENTO Nro " + tbMedicionCodigos.getId() + " - "
                  + tbMedicionCodigos.getDescripcion().toUpperCase()
                  + " SE ENCUENTRA DESHABILITADO");
            }
            if (tbMedicionCodigos.getCodigoCas() != null) {
              TbTipoObservacion tbTipoObservacion = s
                  .createNamedQuery("TbTipoObservacion.findByCodTipoObservacion",
                      TbTipoObservacion.class)
                  .setParameter("codTipoObservacion", tbMedicionCodigos.getCodigoCas())
                  .uniqueResultOptional().orElse(null);
              
              tbResultados.setTbTipoObservacion(tbTipoObservacion);
              tbResultados.setFlagEjecutada(Boolean.FALSE);
            }
          }
        }
        tbResultados.setIdAccion(tbAccion.getIdAccion());
        tbResultados.setTbAccion(tbAccion);
        s.persist(tbResultados);
      }
      s.merge(tbFileExcelPadronLecturas);
      tx.commit();
    } catch (RuntimeException e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
  }

  @Override
  public void actualizarRutaAvanceMedicion(Session s, TbRutaAvanceMedicion rutaAvanceMedicion)
      throws RuntimeException {
    Transaction tx = Ses.beginTransaction(s);
    
    try {
      s.merge(rutaAvanceMedicion);
      tx.commit();
    } catch (RuntimeException e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
  }

  @Override
  public void eliminarTemporalesPadronLecturas(Session s, int id_provincia, int id_distrito,
      int id_ciclo, int id_sector, int anio, int mes) throws RuntimeException {
    Transaction tx = Ses.beginTransaction(s);
    
    try {
      
      String hql = """
          from TbFileExcelPadronLecturas as o 
          where o.idProvincia = :id_provincia 
          and o.idDistrito = :id_distrito 
          and o.idCiclo = :id_ciclo 
          and o.idSector = :id_sector 
          and o.anio = :anio 
          and o.mes = :mes 
          and o.flagProcesado = false""";
      
      List<TbFileExcelPadronLecturas> lista = s.createNativeQuery(hql, TbFileExcelPadronLecturas.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .setParameter("id_sector", id_sector)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .getResultList();
      
      for (TbFileExcelPadronLecturas tbFileExcelPadronLecturas : lista) {
        s.remove(tbFileExcelPadronLecturas);
      }
      s.flush();
      tx.commit();
    } catch (RuntimeException e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
  }

  @Override
  public TbRutaLectura buscarRutaLecturaAsignadaSuministro(Session s, Long num_inscripcion)
      throws RuntimeException {
    TbRutaLectura rutaLectura = null;
    TbSecuenciaLectura secuenciaLectura = s
        .createQuery("from TbSecuenciaLectura as o where o.tbSecuenciaLecturaPK.numInscripcion = :num_inscripcion",
            TbSecuenciaLectura.class)
        .setParameter("num_inscripcion", num_inscripcion).uniqueResultOptional().orElse(null);
    rutaLectura = secuenciaLectura.getTbRutaLectura();
    return rutaLectura;
  }

  @Override
  public List<TbRutaLectura> buscaRutaLecturaHabilitadas(Session s, int idProvincia, int idDistrito)
      throws RuntimeException {
    return this.tbRutaLecturaFacadeLocal.buscaRutasLecturaHabilitadas(s, idProvincia, idDistrito);
  }

  @Override
  public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(
      Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo,
      int id_sector, int idTipoListaCriticas) throws HibernateException {
    List<me_TableBeanBinding_EmitirCriticasPadronLecturas> lista = null;
    try {
      lista = s
          .createNamedQuery(
              "me_TableBeanBinding_EmitirCriticasPadronLecturas.getEmisionCriticasPadronLecturas",
              me_TableBeanBinding_EmitirCriticasPadronLecturas.class)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .setParameter("id_sector", id_sector)
          .setParameter("id_ruta", id_ruta)
          .setParameter("idTipoListaCriticas", idTipoListaCriticas)
          .list();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public Integer obtenerCantidadSuministros_SinSecuenciaLectura(Session s, int id_provincia,
      int id_distrito, int id_ciclo) throws HibernateException {
    Integer numSuministrosSinSecuenciaLectura = null;
    try {
      
      String sql = """
        select cast(count(*) as int) from sp_me_suministros_sinSecuencia_lectura(
        :id_provincia,:id_distrito,:id_ciclo);""";
      
      numSuministrosSinSecuenciaLectura = s
          .createNativeQuery(sql, Integer.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .uniqueResultOptional()
          .orElse(null);
    } catch (HibernateException e) {
      throw e;
    }
    return numSuministrosSinSecuenciaLectura;
  }

  @Override
  public Integer obtenerCantidadSuministros_SinSecuenciaReparto(Session s, int id_provincia,
      int id_distrito, int id_ciclo) throws HibernateException {
    Integer numSuministrosSinSecuenciaLectura = null;
    try {
      
      String sql = """
              select cast(count(*)as int) from sp_fa_suministros_sinSecuencia_reparto(
              :id_provincia,:id_distrito,:id_ciclo);""";
      
      numSuministrosSinSecuenciaLectura = s
          .createNativeQuery(sql, Integer.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .uniqueResultOptional()
          .orElse(null);
    } catch (HibernateException e) {
      throw e;
    }
    return numSuministrosSinSecuenciaLectura;
  }

  @Override
  public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(
      Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {

    List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> lista = null;
    try {

      lista = s
          .createNamedQuery(
              "me_TableBeanBinding_SuministrosSinSecuenciaReparto.getSuminSinSecReparto",
              me_TableBeanBinding_SuministrosSinSecuenciaReparto.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public TbParametrosCriticasDefault buscarParametrosCriticasDefault(Session s,
      TbParametrosCriticasDefaultPK tpcdpk) throws Exception {
    TbParametrosCriticasDefault tbParametrosCriticasDefault = null;
    try {
      tbParametrosCriticasDefault = tbParametrosCriticasDefaultFacadeLocal.find(s, tpcdpk);

    } catch (Exception ex) {
      throw ex;
    }
    return tbParametrosCriticasDefault;
  }

  @Override
  public boolean eliminarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception {
    boolean eliminado = false;
    try {
      tbParametrosCriticasDefaultFacadeLocal.remove(s, tpcd);
      eliminado = true;
    } catch (Exception ex) {
      throw ex;
    }
    return eliminado;
  }

  @Override
  public boolean actualizarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception {
    boolean actualizado = false;
    try {
      tbParametrosCriticasDefaultFacadeLocal.edit(s, tpcd);
      actualizado = true;
    } catch (Exception ex) {
      throw ex;
    }
    return actualizado;
  }

  @Override
  public boolean guardarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception {
    boolean guardado = false;
    try {
      tbParametrosCriticasDefaultFacadeLocal.create(s, tpcd);
      guardado = true;
    } catch (Exception ex) {
      throw ex;
    }
    return guardado;
  }

  @Override
  public String generarVolumenPromedioSuministro(Session session, long num_inscripcion, int anio,
      int mes) throws Exception {
    final String[] ban = {""}; // Usamos array para modificar dentro de la lambda
    try {
      session.doWork(connection -> {
        try (CallableStatement cs = connection
            .prepareCall("{ call sp_med_actualizar_vol_promedio_a_suministro(:num_inscripcion,:anio,:mes,:param01) }")) {
          cs.setLong("num_inscripcion", num_inscripcion);
          cs.setInt("anio", anio);
          cs.setInt("mes", mes);
          cs.registerOutParameter("param01", java.sql.Types.VARCHAR);
          cs.execute();
          ban[0] = cs.getString(4);
        }
      });
    } catch (Exception ex) {
      throw ex;
    }
    return ban[0];
  }

  @Override
  public boolean generacionPreConsumosUsuariosConMedicion(Session s, final int id_provincia,
      final int id_distrito, final int id_ciclo, final int anio, final int mes, int id_ruta,
      String usuario_responsable) throws Exception {
    boolean exito = Boolean.TRUE;
    Transaction tx = Ses.beginTransaction(s);
    TbPeriodo periodo = periodoFacadeLocal.buscarPeriodo(s, anio, mes, false);
    int cantidad_avance_registros = 0;
    int cantidad_total_registros = 0;
    String Nombre_Distrito = "";
    String Nombre_Provincia = "";
    int consumo_redondeado = 0;
    Double num;
    Double exceso;
    TbPeriodoEstadoDistrito estadoDistrito = null;
    // ---------------------------Proc Negocio-----------------------------
    // 1.Dif Lect,2 Prom Cons,3.Cons Asignad,4.Consu Minimo,
    try {
      estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class,
          new TbPeriodoEstadoDistritoPK(periodo.getTbPeriodoPK().getIdPeriodoAnio(),
              periodo.getTbPeriodoPK().getIdPeriodoMes(), id_provincia, id_distrito, id_ciclo));
      estadoDistrito.setPorcentajeAvanceProceso(1);
      s.merge(estadoDistrito);
      s.flush();
      tx.commit();
      
      verlog.info("CARGANDO DATOS PREVIOS DE PRECONSUMOS");
      List<me_TableBeanBinding_Suministros_para_Consumos> lista = s
          .createNamedQuery(
              "me_TableBeanBinding_Suministros_para_Consumos.getDataSuministrosConsumos",
              me_TableBeanBinding_Suministros_para_Consumos.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .setParameter("id_ruta", id_ruta)
          .getResultList();
      
      cantidad_total_registros = lista.size();
      int bloques = 0;
      String dniUsuarioGeneracionPreConsumos = usuario_responsable;
      Date fechaGeneracionPreconsumos = Calendar.getInstance().getTime();
      int cantidadUnidadesUsoAux = 1;
      int consumoRestante = 0;
      Long numInscripcionAnte = 0L;
      Long numInscripcionAEvaluar = 0L;
      BigDecimal miBigDecimal;
      verlog.info("EMPEZO LA GENERACION DE PRECONSUMOS");
      
      for (me_TableBeanBinding_Suministros_para_Consumos lectura : lista) {
        TbSuministro suministro =
            (TbSuministro) s.get(TbSuministro.class, lectura.getNum_inscrip());
        cantidad_avance_registros++;
        verlog.debug("suministro.getNumInscripcion(): " + suministro.getNumInscripcion());
        numInscripcionAEvaluar = suministro.getNumInscripcion();
        Integer cantidadUnidadesUsoDelsuministro = lectura.getCantidadUnidadesUsoSuministro();
        TbHistoricoPreconsumos tbPreConsumo = new TbHistoricoPreconsumos();
        switch (lectura.getId_origen_lect()) {
          case 10: {
            if (lectura.getLect_anterior() == null) { // NO TIENE LECTURA ANTERIOR........
              tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
              tbPreConsumo.setConsumoAguaReal(
                  lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
              tbPreConsumo.setIdPuntoQuiebre(28);
            } else {
              int dif_lecturas = lectura.getLect_actual() - lectura.getLect_anterior();
              System.out.println("dif_lecturas: " + dif_lecturas);
              if (dif_lecturas >= 0) {
                if (lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt()
                    || lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL
                        .getInt()) {// ke tenga medicion normal o medicion inicial
                  if (lectura.getId_servicio_generado() >= Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
                      .getInt()
                      && lectura.getId_servicio_generado() <= Parametro.IdTipoServicioT_AGUA
                          .getInt()) { // TIENE SERVICIO DE AGUA Y DESAGÚE O SÓLO AGUA
                    if (lectura.getDias() == null) {
                      tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                      tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                          .setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                      tbPreConsumo.setIdPuntoQuiebre(27);
                    } else if (lectura.getDias() >= Parametro.idDiaLecturaMedidor_MINIMO.getInt()
                        && lectura.getDias() <= Parametro.idDiaLecturaMedidor_MAXIMO.getInt()) {// Si
                                                                                                // Cumple
                                                                                                // los
                                                                                                // No
                                                                                                // de
                                                                                                // Dias
                                                                                                // establecidos
                                                                                                // por
                                                                                                // Norma
                      if (lectura.getId_medidor_act().equals(lectura.getId_medidor_ant())) {
                        if (lectura.getNum_unid_uso() != null) {// tipos diferentes de multifamiliar
                          if (lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_I
                              .getInt()
                              || lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_II
                                  .getInt()
                              || lectura.getSubcategoria() == Parametro.IdCategoria_SOCIAL
                                  .getInt()) {// Dom I,Dom II,Social
                            if (!lectura.getSuministroEsClaseResidencial()) {// SI LA CLASE DEL
                                                                             // SUMINISTRO ES
                                                                             // NO
                                                                             // RESIDENCIAL A
                                                                             // PESAR QUE LA
                                                                             // CATEGORÍA DE
                                                                             // LA UNIDAD DE
                                                                             // USO LO SEA NO
                                                                             // SE APLICA
                                                                             // GRADUALIDAD
                              tbPreConsumo.setIdOrigenConsumoT(
                                  Parametro.IdOrigenConsumo_DifLecturas.getVal());
                              tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                              tbPreConsumo.setIdPuntoQuiebre(36);
                            } else if (!lectura.getFlag_gradualidad()) {
                              // Si no cumple con Gradualidad
                              tbPreConsumo.setIdOrigenConsumoT(
                                  Parametro.IdOrigenConsumo_DifLecturas.getVal());
                              tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                              tbPreConsumo.setIdPuntoQuiebre(1);
                            } else {// Aplica el Mes de Gradualidad
                              switch (lectura.getMeses_instalacion()) {
                                case 0:
                                  if (dif_lecturas > lectura.getVol_asig()) {// cumple con la
                                                                             // norma
                                    tbPreConsumo.setIdOrigenConsumoT(
                                        Parametro.IdOrigenConsumo_Asignado.getVal());
                                    tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                    tbPreConsumo.setIdPuntoQuiebre(2);
                                  } else {
                                    tbPreConsumo.setIdOrigenConsumoT(
                                        Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                    tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                    tbPreConsumo.setIdPuntoQuiebre(3);
                                  }
                                  tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                  break;
                                case 1:
                                  if (dif_lecturas > lectura.getVol_asig()) {// cumple con la
                                                                             // norma
                                    tbPreConsumo.setIdOrigenConsumoT(
                                        Parametro.IdOrigenConsumo_Asignado.getVal());
                                    tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                    tbPreConsumo.setIdPuntoQuiebre(33);
                                  } else {
                                    tbPreConsumo.setIdOrigenConsumoT(
                                        Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                    tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                    tbPreConsumo.setIdPuntoQuiebre(34);
                                  }
                                  tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                  break;
                                default:
                                  tbPreConsumo.setIdOrigenConsumoT(
                                      Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                  tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                  tbPreConsumo.setIdPuntoQuiebre(4);
                                  break;
                              }
                            }
                          } else {// Categorias No Residenciales
                            tbPreConsumo.setIdOrigenConsumoT(
                                Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                            tbPreConsumo.setIdPuntoQuiebre(5);
                          }
                        } else {
                          tbPreConsumo
                              .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                          tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                          tbPreConsumo.setIdPuntoQuiebre(6);

                        }
                        // VER SI LECTURA ANTERIOR TIENE IMPEDIMENTO
                        if (lectura.getId_impedimento_mes_anterior() > -1) {
                          tbPreConsumo
                              .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                          tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                              .setScale(0, RoundingMode.HALF_UP).intValue());
                          tbPreConsumo.setIdPuntoQuiebre(26);
                        }

                      } else {// MEDIDOR ACTUAL ES DIFERENTE AL ANTERIOR
                        /*
                         * En caso se diera el retiro y la instalacion de nuevo medidor de una mes a
                         * otro. y se hayan registrado por toma de lecturas cada una de las lecturas
                         * de cada medidor y marcadas como lecturas finales.====>Se impondra como
                         * consumo el consumo promedio
                         */
                        
                        String sql = """
                                select f_med_gen_consumos_decision_por_dias_no_validos(
                                :num_inscrip,:dias,:id_medidor_act,:id_medidor_ant);""";
                        
                        // agrege esto por ke en un caso de prueba , la instalacion inicial cumplia
                        Integer decision = s
                            .createNativeQuery(sql, Integer.class)
                            .setParameter("num_inscrip", lectura.getNum_inscrip())
                            .setParameter("dias", lectura.getDias())
                            .setParameter("id_medidor_act", lectura.getId_medidor_act())
                            .setParameter("id_medidor_ant", lectura.getId_medidor_ant())
                            .uniqueResultOptional()
                            .orElse(null);
                        switch (decision) {
                          case 1: {
                            tbPreConsumo.setIdOrigenConsumoT(
                                Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                            tbPreConsumo.setIdPuntoQuiebre(7);
                          }
                            break;
                          case 2: {
                            tbPreConsumo
                                .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                            tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                            tbPreConsumo.setIdPuntoQuiebre(8);
                          }
                            break;
                          case 3: {
                            tbPreConsumo
                                .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                            tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                                .setScale(0, RoundingMode.HALF_UP).intValue());
                            tbPreConsumo.setIdPuntoQuiebre(9);
                          }
                            break;
                        }
                      }

                      // abajo
                    } else // NO ESTA EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                    /*
                     * 1:si es usuario nuevo con medidor nuevo;el consumo es lo medido 2:si ya es
                     * usuario y recien se le pone medidor y nunka a tenido medidor o ya tiene con
                     * mas de 12 meses con consumo igual a promedio , el consumo es igual al
                     * asignado , 3:Si en caso no hayan pasado los 12 meses sin medidor (con Retiro
                     * Definitivo)el consumo es igual a promedio
                     */
                    if (lectura.getId_impedimento_mes_anterior() > -1) { // TIENE IMPEDIMENTO
                      tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                      tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                          .setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                      tbPreConsumo.setIdPuntoQuiebre(29);
                    } else {
                      
                      String sql = """
                              select f_med_gen_consumos_decision_por_dias_no_validos(
                              :num_inscrip,:dias,:id_medidor_act,:id_medidor_ant);""";
                      
                      Integer decision = s
                          .createNativeQuery(sql, Integer.class)
                          .setParameter("num_inscrip", lectura.getNum_inscrip())
                          .setParameter("dias", lectura.getDias())
                          .setParameter("id_medidor_act", lectura.getId_medidor_act())
                          .setParameter("id_medidor_ant", lectura.getId_medidor_ant())
                          .uniqueResultOptional()
                          .orElse(null);

                      switch (decision) {
                        case 1: {
                          if (!lectura.getSuministroEsClaseResidencial()) {// SI LA CLASE DEL
                                                                           // SUMINISTRO ES NO
                                                                           // RESIDENCIAL A PESAR
                                                                           // QUE LA CATEGORÍA DE
                                                                           // LA UNIDAD DE USO LO
                                                                           // SEA NO SE APLICA
                                                                           // GRADUALIDAD
                            tbPreConsumo.setIdOrigenConsumoT(
                                Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                            tbPreConsumo.setIdPuntoQuiebre(37);
                          } else if (!lectura.getFlag_gradualidad()) {
                            // Si no cumple con Gradualidad
                            tbPreConsumo.setIdOrigenConsumoT(
                                Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                            tbPreConsumo.setIdPuntoQuiebre(10);
                          } else {// Aplica el Mes de Gradualidad
                            switch (lectura.getMeses_instalacion()) {
                              case 0:
                                tbPreConsumo.setIdOrigenConsumoT(
                                    Parametro.IdOrigenConsumo_Asignado.getVal());
                                tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                tbPreConsumo.setIdPuntoQuiebre(30);
                                tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                break;
                              case 1:
                                tbPreConsumo.setIdOrigenConsumoT(
                                    Parametro.IdOrigenConsumo_Asignado.getVal());
                                tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                tbPreConsumo.setIdPuntoQuiebre(35);
                                tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                break;
                              default:
                                tbPreConsumo.setIdOrigenConsumoT(
                                    Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                tbPreConsumo.setIdPuntoQuiebre(32);
                                break;
                            }
                          }
                        }
                          break;
                        case 2: {
                          tbPreConsumo
                              .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                          tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                          tbPreConsumo.setIdPuntoQuiebre(11);
                        }
                          break;
                        case 3: {
                          tbPreConsumo
                              .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                          tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                              .setScale(0, RoundingMode.HALF_UP).intValue());
                          tbPreConsumo.setIdPuntoQuiebre(12);
                        }
                          break;
                      }
                    } // FIN DE NO ESTA EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                  } // FIN TIENE SERVICIO DE AGUA Y DESAGÚE O SÓLO AGUA
                  if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_DESAGUE
                      .getInt()) {
                    tbPreConsumo.setConsumoAguaFacturable(0);
                    tbPreConsumo.setConsumoAguaDiferencial(0);
                    tbPreConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
                    tbPreConsumo.setConsumoAguaReal(0);
                    tbPreConsumo.setConsumoDesague(lectura.getConsumo_solo_desague());
                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                    tbPreConsumo.setIdPuntoQuiebre(13);
                  }

                  if (lectura.getNum_inspeccion() != null) {// SI lectura fue enviada a inspeccion.
                    if (lectura.getFlag_insp_ejecutada()) {
                      if (lectura.getFlag_exite_fugas()) {
                        tbPreConsumo
                            .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                        tbPreConsumo.setConsumoAguaReal(
                            lectura.getLect_actual() - lectura.getLect_anterior());
                        tbPreConsumo.setIdPuntoQuiebre(14);
                      } else {
                        tbPreConsumo
                            .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                        tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con()
                            .setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                        tbPreConsumo.setIdPuntoQuiebre(15);
                      }

                    } else if (lectura.getFlag_eps_culpable()) {
                      tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                      tbPreConsumo.setConsumoAguaReal(
                          lectura.getPromedio_con().setScale(0, RoundingMode.HALF_UP).intValue());
                      tbPreConsumo.setIdPuntoQuiebre(16);
                    } else {
                      tbPreConsumo
                          .setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                      tbPreConsumo.setConsumoAguaReal(
                          lectura.getLect_actual() - lectura.getLect_anterior());
                      tbPreConsumo.setIdPuntoQuiebre(17);
                    }

                  }

                } else { // NO ES MEDICION INICIAL O NORMAL
                  
                  String sql = """
                    select f_med_gen_consumos_nro_meses_con_impedimento(
                    :num_inscrip,:anio,:mes)""";
                  
                  Integer nro_meses_con_impedimento = s
                      .createNativeQuery(sql, Integer.class)
                      .setParameter("num_inscrip", lectura.getNum_inscrip())
                      .setParameter("anio", anio)
                      .setParameter("mes", mes)
                      .uniqueResult();
                  
                  if (nro_meses_con_impedimento > 12) {
                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                    tbPreConsumo.setConsumoAguaReal(
                        lectura.getPromedio_con().setScale(0, RoundingMode.HALF_UP).intValue());// ya
                                                                                                // no
                                                                                                // se
                                                                                                // divide
                                                                                                // entre
                                                                                                // 2:
                                                                                                // setScale(0,
                                                                                                // BigDecimal.ROUND_HALF_UP).intValue()/
                                                                                                // 2);
                                                                                                // el
                                                                                                // volumen
                                                                                                // promedio
                                                                                                // ya
                                                                                                // viene
                                                                                                // dividido
                                                                                                // entre
                                                                                                // 2
                                                                                                // si
                                                                                                // fuera
                                                                                                // el
                                                                                                // caso.
                    tbPreConsumo.setIdPuntoQuiebre(18);
                  } else {
                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                    tbPreConsumo.setConsumoAguaReal(
                        lectura.getPromedio_con().setScale(0, RoundingMode.HALF_UP).intValue());
                    tbPreConsumo.setIdPuntoQuiebre(19);
                  }

                  if (lectura.getId_impedimento_mes_anterior() > -1) {// Supuestamente deberia
                                                                      // mandarme
                                                                      // una notificacion a la
                                                                      // Service
                    verlog.debug("***ALERTA***:para Nro_Inscripcion" + lectura.getNum_inscrip());
                    tbPreConsumo.setIdPuntoQuiebre(20);
                  }

                }
              } else { // DIFERENCIA DE LECTURAS < 0
                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                tbPreConsumo.setConsumoAguaReal(
                    lectura.getPromedio_con().setScale(0, RoundingMode.HALF_UP).intValue());
                tbPreConsumo.setIdPuntoQuiebre(21);
              }
            }

          }
            break;
          case 20: {
          }
            break;
          case 30: {
          }
            break;
          case 40: {
          }
            break;
          case 50: {
          }
            break;
          case 60: {
          }
            break;

        }

        // ---------
        if (tbPreConsumo.getConsumoAguaReal() > -1) {
          System.out.println("Suministro: " + lectura.getNum_inscrip()
              + "****tbPreConsumo.getIdOrigenConsumoT()-tbPreConsumo.getIdPuntoQuiebre(): "
              + tbPreConsumo.getIdOrigenConsumoT() + "-" + tbPreConsumo.getIdPuntoQuiebre());
          if (tbPreConsumo.getIdOrigenConsumoT()
              .equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {
            tbPreConsumo.setIdTipoVolumenPromedioT(suministro.getIdTipoVolumenPromedioT());
          }
        } else if (tbPreConsumo.getIdOrigenConsumoT()
            .equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {// -1
                                                                   // se
                                                                   // daria
                                                                   // ke
                                                                   // el
                                                                   // consumo
                                                                   // es
                                                                   // el
                                                                   // promedio;pero
                                                                   // no
                                                                   // tiene
                                                                   // promedio
          if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL
              .getInt()
              && lectura
                  .getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN
                      .getInt()) {// SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO
            tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
            tbPreConsumo.setIdPuntoQuiebre(tbPreConsumo.getIdPuntoQuiebre() * 10);
          }

        }

        if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL
            .getInt()
            && lectura
                .getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN
                    .getInt()) {// SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO

          if (suministro.getVolumenPendiente() > 0) {
            tbPreConsumo.setConsumoAguaReal(
                tbPreConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente());
          }

          if (tbPreConsumo.getIdOrigenConsumoT()
              .equals(Parametro.IdOrigenConsumo_Asignado.getVal())) { // NO
                                                                      // SE
                                                                      // CONSIDERA
                                                                      // PRORRATEO
                                                                      // DE
                                                                      // LA
                                                                      // UNIDAD
                                                                      // DE
                                                                      // USO,
                                                                      // TIENE
                                                                      // QUE
                                                                      // SER
                                                                      // EL
                                                                      // 100%
            double prorrateoTotal = 100.0;
            if (lectura.getId_tipo_suministro() == Parametro.IdTipoSuministroT_UNIFAMILIAR
                .getInt()) {
              prorrateoTotal = lectura.getProrrateo();
            }
            num = ((double) tbPreConsumo.getConsumoAguaReal() * prorrateoTotal) / 100;
            miBigDecimal = new BigDecimal(num);
            consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
            
            if (!numInscripcionAnte.equals(numInscripcionAEvaluar)) {
              cantidadUnidadesUsoAux = 1;
            }
          } else {
            num = tbPreConsumo.getConsumoAguaReal() * lectura.getProrrateo() / 100;
            miBigDecimal = new BigDecimal(num);
            consumo_redondeado = miBigDecimal.setScale(0, RoundingMode.HALF_UP).intValue();
            if (!numInscripcionAnte.equals(numInscripcionAEvaluar)) {// SON DIFERENTES SUMINISTRO
                                                                     // ANTERIOR
                                                                     // CON SUMINISTRO A EVALUAR
              consumoRestante = tbPreConsumo.getConsumoAguaReal();
              cantidadUnidadesUsoAux = 1;
            } else {
              if (consumoRestante >= 0) {
                if (cantidadUnidadesUsoAux == cantidadUnidadesUsoDelsuministro) {// ULTIMA UNIDAD DE
                                                                                 // USO
                                                                                 // DEL SUMINISTRO A
                                                                                 // EVALUAR
                  consumo_redondeado = consumoRestante;
                } else {
                  if (consumoRestante < consumo_redondeado) {
                    consumo_redondeado = consumoRestante;
                  }
                }
              }
            }
          }

          if (suministro.getVolumenPendiente() > 0) {
            if (num < 0) {
              tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
              tbPreConsumo.setConsumoAguaFacturable(0);
              tbPreConsumo.setConsumoAguaDiferencial(-tbPreConsumo.getConsumoAguaReal());
              tbPreConsumo.setConsumoDesague(0);
            } else {
              tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
              tbPreConsumo.setConsumoAguaFacturable(tbPreConsumo.getConsumoAguaReal());
              tbPreConsumo.setConsumoAguaDiferencial(
                  tbPreConsumo.getConsumoAguaFacturable() - tbPreConsumo.getConsumoAguaReal());
              if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
                  .getInt()) {
                tbPreConsumo.setConsumoDesague(tbPreConsumo.getConsumoAguaReal());
              }
            }
            
            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
            tbPreConsumo.setIdPuntoQuiebre(23);
          } else {
            tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
            tbPreConsumo.setConsumoAguaFacturable(tbPreConsumo.getConsumoAguaReal());
            tbPreConsumo.setConsumoAguaDiferencial(
                tbPreConsumo.getConsumoAguaFacturable() - tbPreConsumo.getConsumoAguaReal());
            if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
                .getInt()) {
              tbPreConsumo.setConsumoDesague(tbPreConsumo.getConsumoAguaReal());
            }
          }

          tbPreConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
          tbPreConsumo.setConsumoAguaPorAreaComunFlag(Boolean.FALSE);
          tbPreConsumo.setLecturaActual(lectura.getLect_actual().longValue());
          tbPreConsumo.setLecturaAnterior(lectura.getLect_anterior().longValue());
          tbPreConsumo.setNumHistoricoLecturaAnterior(lectura.getNum_hist_lect_ant());

          tbPreConsumo.setFlagAnulado(Boolean.FALSE);

          tbPreConsumo.setIdServicioConsumoGeneradoT("" + lectura.getId_servicio_generado());
          tbPreConsumo.setIdServicioContratadoT("" + lectura.getId_servicio_contratado());
          if (lectura.getNum_hist_lect() > -1) {
            tbPreConsumo
                .setTbHistoricoLecturas(new TbHistoricoLecturas(lectura.getNum_hist_lect()));
          }
          tbPreConsumo.setTbPeriodo(periodo);
          tbPreConsumo.setTbSuministro(new TbSuministro(lectura.getNum_inscrip()));
          tbPreConsumo.setTbUnidadUso(new TbUnidadUso(lectura.getNum_unid_uso()));
          tbPreConsumo.setUnidadUsoSubcategoria("" + lectura.getSubcategoria());
          BigDecimal prorrateoBigDecimal = new BigDecimal(String.valueOf(lectura.getProrrateo()));
          tbPreConsumo.setProrrateoUu(prorrateoBigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP));
          if (tbPreConsumo.getIdOrigenConsumoT() == null) {
            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_SIN_CONSUMO.getVal()); // "-1");
          }
          tbPreConsumo.setDniUsuario(dniUsuarioGeneracionPreConsumos);
          tbPreConsumo.setFechaGeneracion(fechaGeneracionPreconsumos);
          tbPreConsumo.setDiasLectura(lectura.getDias());
          tbPreConsumo.setSuministroConMedicion(Boolean.TRUE);
          s.persist(tbPreConsumo);
        }

        bloques++;
        if (bloques > 800) {
          int porc = (cantidad_avance_registros * 100) / cantidad_total_registros;
          estadoDistrito.setPorcentajeAvanceProceso(porc);
          s.merge(estadoDistrito);
          verlog.info("Porc:" + porc);
          s.flush();
          s.clear();
          bloques = 0;

          tx.commit();
        }
        // VARIABLES DE AYUDA PARA CONSUMO RESTANTE, GUARDAR SUMINISTRO EVALUADO Y
        // CANTIDAD UNIDADES DE USO AUX
        consumoRestante = consumoRestante - consumo_redondeado;
        numInscripcionAnte = numInscripcionAEvaluar;
        cantidadUnidadesUsoAux++;
      } // ********************************FIN FOR**************************
        // **************************************INSERTANDO LOS RESTANTES PRECONSUMOS
        // GENERADOS**************************
      if (bloques > 0) {
        s.flush();
        s.clear();
        tx.commit();
      }
      // **************************************INSERTANDO LOS PRECONSUMOS A LOS
      // SUMINISTROS SIN MEDICIÓN**************************
      s.doWork(new Work() {
        @Override
        public void execute(Connection cn) throws SQLException {
          
          String sql01 = """
                  { call sp_med_gene_preconsu_sumi_no_presentes_padron_lecturas(
                  :anio,:mes,:id_provincia,:id_distrito,:id_ciclo)}""";
          
          CallableStatement cs = cn.prepareCall(sql01);
          cs.setInt("anio", anio);
          cs.setInt("mes", mes);
          cs.setInt("id_provincia", id_provincia);
          cs.setInt("id_distrito", id_distrito);
          cs.setInt("id_ciclo", id_ciclo);
          cs.execute();
          cs.close();
          
          String sql02 = """
                  { call f_med_gen_preconsumos_por_area_comun(:id_provincia,:id_distrito,:id_ciclo,:anio,:mes)}""";
          
          cs = cn.prepareCall(sql02);
          cs.setInt("id_provincia", id_provincia);
          cs.setInt("id_distrito", id_distrito);
          cs.setInt("id_ciclo", id_ciclo);
          cs.setInt("anio", anio);
          cs.setInt("mes", mes);
          cs.execute();
          cs.close();
        }
      });

      estadoDistrito.setPorcentajeAvanceProceso(100);
      estadoDistrito.setFechaGeneracionPreconsumos(fechaGeneracionPreconsumos);
      s.merge(estadoDistrito);
      TbDistrito distrito =
          (TbDistrito) s.get(TbDistrito.class, new TbDistritoPK(id_provincia, id_distrito));
      Nombre_Distrito = distrito.getDescripcionDistrito();
      Nombre_Provincia = distrito.getTbProvincia().getDescripcionProvincia();
      s.flush();
      s.clear();
      tx.commit();
      verlog.info("TERMINO LA GENERACION DE PRECONSUMOS");
    } catch (Exception e) {
      verlog.warn("EXCEPTION", e);
      if (tx != null) {
        tx.rollback();
        exito = false;

      }
      s.close();
      s = Sesion.getSesionComercial();
      estadoDistrito.setPorcentajeAvanceProceso(-1);
      s.merge(estadoDistrito);
      s.flush();
      s.close();
      throw e;
    }
    return exito;
  }

  @Override
  public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(Session s,
      int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector,
      boolean rutasCerradas) throws HibernateException {
    List<me_TableBeanBinding_Rutas_Lectura> lista = null;
    try {
      lista = s
          .createNamedQuery("me_TableBeanBinding_Rutas_Lectura.getRutasLecturaAvanceMedicion",
              me_TableBeanBinding_Rutas_Lectura.class)
          .setParameter("anio", anio)
          .setParameter("mes", mes)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_ciclo", id_ciclo)
          .setParameter("id_sector", id_sector)
          .setParameter("rutasCerradas", rutasCerradas)
          .getResultList();
    } catch (HibernateException e) {
      throw e;
    }
    return lista;
  }

  @Override
  public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(Session s,
      int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception {
    List<me_TableBeanBinding_DataPadronLecturasWS> listaDataPadronLecturasWS = null;
    listaDataPadronLecturasWS = s
        .createNamedQuery("me_TableBeanBinding_DataPadronLecturasWS.getDataPadronLecturasWS",
            me_TableBeanBinding_DataPadronLecturasWS.class)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .setParameter("anio", anio)
        .setParameter("mes", mes)
        .setParameter("numRuta", numRuta)
        .setParameter("idCiclo", idCiclo)
        .getResultList();
    return listaDataPadronLecturasWS;
  }

  @Override
  public DataInformeConsumoAtipico buscarDataParaInformeConsumoAtipicoOficio(Session s,
      Long numInscripcion, Integer mes, Integer anio) throws RuntimeException {
    DataInformeConsumoAtipico dataInformeConsumoAtipico = null;
    List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico = null;
    try {
      
      String sql01 = """
        SELECT * FROM sp_med_buscar_data_para_informe_consumo_atipico(
        :numInscripcion,:mes,.anio)""";
      
      // Buscamos Data
      dataInformeConsumoAtipico = s
          .createNativeQuery(sql01, DataInformeConsumoAtipico.class)/* SPBDCA001 */ // Data Previa al Registro de Identificacion
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("mes", mes)
          .setParameter("anio", anio)
          .uniqueResultOptional()
          .orElse(null);
      
      if (dataInformeConsumoAtipico == null) {
        throw new RuntimeException(
            "NO SE ENCONTRÓ INFORMACIÓN DE CONSUMO ATÍPICO DEL SUMINISTRO Nro " + numInscripcion
                + " EN EL PERÍODO " + mes + " " + anio);
      }
      
      String sql02 = """
          SELECT * FROM sp_med_historico_ultimos_doce_meses(
          :numInscripcion,:mes,:anio)""";
      
      // Buscamos 12 meses Historico Consumos
      listaDataHistoricoConsumoAtipico = s
          .createNativeQuery(sql02, DataHistoricoConsumoAtipico.class)
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("mes", mes)
          .setParameter("anio", anio)
          .getResultList();
      dataInformeConsumoAtipico
          .setListaDataHistoricoConsumoAtipico(listaDataHistoricoConsumoAtipico);
    } catch (RuntimeException e) {
      throw e;
    }
    return dataInformeConsumoAtipico;
  }

  @Override
  public DataInformeConsumoAtipico buscarDataDeInformeConsumoAtipicoOficio(Session s,
      Long numInscripcion, Integer mes, Integer anio) throws RuntimeException {
    DataInformeConsumoAtipico dataInformeConsumoAtipico = null;
    List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico = null;
    try {
      
      String sql01 = """
        SELECT * 
        FROM sp_med_buscar_data_de_informe_consumo_atipico(
        :numInscripcion,:mes,:anio)
        """;
      
      // Buscamos Data
      dataInformeConsumoAtipico = s
          .createNativeQuery(sql01, DataInformeConsumoAtipico.class)/* SPBDCA001 */ // Data Previa al Registro de Identificacion
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("mes", mes)
          .setParameter("anio", anio)
          .uniqueResultOptional()
          .orElse(null);
      
      if (dataInformeConsumoAtipico == null) {
        throw new RuntimeException(
            "NO SE ENCONTRÓ INFORMACIÓN DE CONSUMO ATÍPICO DEL SUMINISTRO Nro " + numInscripcion
                + " EN EL PERÍODO " + mes + " " + anio);
      }
      
      String sql02 = """
              SELECT * FROM sp_med_historico_ultimos_doce_meses(
              :numInscripcion,:mes,:anio)""";
      
      // Buscamos 12 meses Historico Consumos
      listaDataHistoricoConsumoAtipico = s
          .createNativeQuery(sql02, DataHistoricoConsumoAtipico.class)
          .setParameter("numInscripcion", numInscripcion)
          .setParameter("mes", mes)
          .setParameter("anio", anio)
          .getResultList();
      
      dataInformeConsumoAtipico
          .setListaDataHistoricoConsumoAtipico(listaDataHistoricoConsumoAtipico);
    } catch (RuntimeException e) {
      throw e;
    }
    return dataInformeConsumoAtipico;
  }

  @Override
  public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(
      Session s, int anio, int mes, Long numInscripcion) throws Exception {
    return s.createNamedQuery(
        "me_TableBeanBinding_DataLecturaAnteriorParaCriticar.getDataLecturaAnteriorParaCriticar",
        me_TableBeanBinding_DataLecturaAnteriorParaCriticar.class)
        .setParameter("anio", anio)
        .setParameter("mes", mes)
        .setParameter("numInscripcion", numInscripcion)
        .uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(
      Session s, int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception {
    return s
        .createNamedQuery(
            "me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministrosParaSubirLecturasWS",
            me_TableBeanBinding_DataPadronLecturasWS.class)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .setParameter("anio", anio)
        .setParameter("mes", mes)
        .setParameter("numRuta", numRuta)
        .setParameter("idCiclo", idCiclo)
        .uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Session s,
      Long numSuministro, int anio, int mes) throws Exception {
    return s
        .createNamedQuery(
            "me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministroParaSubirLecturaWS",
            me_TableBeanBinding_DataPadronLecturasWS.class)
        .setParameter("numSuministro", numSuministro)
        .setParameter("anio", anio)
        .setParameter("mes", mes)
        .uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(Session s,
      String csvData) throws Exception {

    // CUANDO SOLO SE MANDABA EN EL EXCEL EL NUMEOR DE
    // INSCRIPCION
    // AHORA SE ENVIA NUM INSCRIPCION Y DNI
    System.out.println("cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura");
    Integer codigo = 0; // 1: lista con onbservaciones, 2: lista sin observaciones
    String resultado = s
        .createNativeQuery(
            "SELECT * FROM sp_cargar_datos_suministros_persona_asignada_desde_excel(:param01)",
            String.class)
        .setParameter("param01", csvData.substring(0, csvData.length() - 1))
        .uniqueResultOptional()
        .orElse(null);
    List<TableBeanBinding_Excel_Suministros> lista =
        new ArrayList<TableBeanBinding_Excel_Suministros>();
    if (resultado.length() > 0) {
      String[] arrayListaConCodigo = resultado.split("\\|\\|");
      codigo = Integer.parseInt(arrayListaConCodigo[0]);
      if (codigo == 1) {
        System.out.println("LISTA_SUMINISTROS_OBSERVADOS");
        String[] arraySuministrosObservados = arrayListaConCodigo[1].split(";");
        for (String arraySuministroObservado : arraySuministrosObservados) {
          String[] suministrosObservado = arraySuministroObservado.split("\\|");
          lista.add(new TableBeanBinding_Excel_Suministros(Long.parseLong(suministrosObservado[0]),
              suministrosObservado[1], suministrosObservado[2]));
        }
      } else if (codigo == 2) {
        System.out.println("LISTA_SUMINISTROS_REGISTRADOS");
        String[] arraySuministrosRegistrados = arrayListaConCodigo[1].split(";");
        for (String arraySuministroRegistrado : arraySuministrosRegistrados) {
          String[] suministrosObservado = arraySuministroRegistrado.split("\\|");
          lista.add(new TableBeanBinding_Excel_Suministros(Long.parseLong(suministrosObservado[0]),
              suministrosObservado[1], suministrosObservado[2], suministrosObservado[3],
              suministrosObservado[4], suministrosObservado[5], suministrosObservado[6]));
        }
      }
    }
    System.out.println("lista.size(): " + lista.size());
    return new Object[] {codigo, lista};
  }

  @Override
  public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(
      Session s, String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito,
      String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros)
      throws Exception {

    TbSuministrosTomaLecturaPadron padron = new TbSuministrosTomaLecturaPadron(
        Funciones.getSiguienteCorrelativoTabla(s, "TbSuministrosTomaLecturaPadron", "idPadron"));
    TbSuministrosTomaLecturaPadron padronDos = s
        .createNamedQuery("TbSuministrosTomaLecturaPadron.findByIdPadron",
            TbSuministrosTomaLecturaPadron.class)
        .setParameter("idPadron", idPadron).uniqueResultOptional().orElse(null);
    TbSuministrosTomaLecturaPadron tbSuministrosTomaLecturaPadron =
        (registrarActualizar.equals("1")) ? padron : padronDos;
    TbSuministrosTomaLecturaPadron tbProyectoOtassPadronAnterior =
        (TbSuministrosTomaLecturaPadron) SerializationUtils.clone(tbSuministrosTomaLecturaPadron);

    List<TbSuministrosTomaLecturaPadron> listaTbSuministrosTomaLecturaPadron = s
        .createNamedQuery("TbSuministrosTomaLecturaPadron.findByNombrePadron",
            TbSuministrosTomaLecturaPadron.class)
        .setParameter("nombrePadron", nombrePadron).getResultList();
    if (!listaTbSuministrosTomaLecturaPadron.isEmpty())
      throw new ExceptionComercial("NOMBRE DE PADRÓN YA EXISTE");
    tbSuministrosTomaLecturaPadron.setNombrePadron(nombrePadron);
    tbSuministrosTomaLecturaPadron.setIdPersonaAsignada(idPersonaAsignada);
    tbSuministrosTomaLecturaPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
    tbSuministrosTomaLecturaPadron.setFechaRegistro(Calendar.getInstance().getTime());
    tbSuministrosTomaLecturaPadron.setIdProvincia(idProvincia);
    tbSuministrosTomaLecturaPadron.setIdDistrito(idDistrito);
    tbSuministrosTomaLecturaPadron.setFlagHabilitado(Boolean.TRUE);
    s.persist(tbSuministrosTomaLecturaPadron); // save: guarda y actualiza
    s.flush();
    int cont = 0;
    for (Object objSuministro : jsonArraySuministros) {
      JSONObject jsonSuministro = (JSONObject) objSuministro;
      System.out.println("jsonSuministro: " + jsonSuministro.toString());
      TbSuministrosTomaLecturaPadronDetalle tbSuministrosTomaLecturaPadronDetalle =
          new TbSuministrosTomaLecturaPadronDetalle(Funciones.getSiguienteCorrelativoTabla(s,
              "TbSuministrosTomaLecturaPadronDetalle", "idPadronDetalle"));
      tbSuministrosTomaLecturaPadronDetalle
          .setTbSuministrosTomaLecturaPadron(tbSuministrosTomaLecturaPadron);
      tbSuministrosTomaLecturaPadronDetalle
          .setNumInscripcion(jsonSuministro.getLong("numInscripcion"));
      tbSuministrosTomaLecturaPadronDetalle
          .setIdPersonaAsignada(jsonSuministro.getString("idPersonaAsignada"));
      s.persist(tbSuministrosTomaLecturaPadronDetalle);
      s.flush();
      cont++;
    }
    System.out.println("tbSuministrosTomaLecturaPadron.getIdPadron(): "
        + tbSuministrosTomaLecturaPadron.getIdPadron());
    tbSuministrosTomaLecturaPadron.setTotalSuministros(cont);
    s.flush(); // SE AGREGA PARA ACTUALIZAR EL TOTAL DE SUMINISTROS

    return buscarPadronSuministrosTomaLectura(s, tbSuministrosTomaLecturaPadron.getIdPadron());
  }

  @Override
  public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(
      Session s, Long idPadron) throws Exception {
    return s.createNamedQuery(
            "TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padron_suministros_toma_lectura",
            TableBeanBinding_Padron_Suministros_Toma_Lectura.class)
        .setParameter("idPadron", idPadron)
         .uniqueResultOptional()
         .orElse(null);
  }

  @Override
  public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(
      Session s, Integer idProvincia, Integer idDistrito) throws Exception {
    List<TableBeanBinding_Padron_Suministros_Toma_Lectura> lista = s.createNamedQuery(
        "TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padrones_suministros_toma_lectura",
        TableBeanBinding_Padron_Suministros_Toma_Lectura.class)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .getResultList();
    return lista;
  }

  @Override
  public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(
      Session s, Long idPadron) throws Exception {
    return s.createNamedQuery(
        "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.sp_med_padron_detalles_suministros_toma_lectura",
        TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.class)
        .setParameter("idPadron", idPadron)
        .getResultList();
  }

  @Override
  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(
      Session s, String idPersona) throws Exception {
    return s
        .createNamedQuery(
            "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_padron_detalle_asignado_suministros_toma_lectura",
            TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.class)
        .setParameter("idPersona", idPersona)
        .getResultList();
  }

  @Override
  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(
      Session s, String idPersona) throws Exception {
    return s.createNamedQuery(
            "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_suministros_asiganados_toma_lectura",
            TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.class)
        .setParameter("idPersona", idPersona)
        .getResultList();
  }
}
