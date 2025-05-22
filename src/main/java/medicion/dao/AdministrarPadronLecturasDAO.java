/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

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
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.commons.lang.SerializationUtils;
import org.apache.commons.lang.StringUtils;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.jdbc.Work;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle_Asignado;
import pojo.CriticaTbHistoricoLecturas;
import pojo.DataHistoricoConsumoAtipico;
import pojo.DataInformeConsumoAtipico;
import pojo.DataMesConsumoAtipico;
import pojo.TablaTemporal;
import pojo.TableBeanBinding_Excel_Suministros;
import pojo.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.me_TableBeanBinding_ConsultarConsumos;
import pojo.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.me_TableBeanBinding_DataPadronLecturas;
import pojo.me_TableBeanBinding_DataPadronLecturasWS;
import pojo.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.me_TableBeanBinding_PadronLecturas;
import pojo.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.me_TableBeanBinding_Rutas_Lectura;
import pojo.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import pojo.me_TableBeanBinding_Suministros_para_Consumos;
import pojo.me_TableBeanBinding_lecturas_para_criticar_por_ruta;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import to.TO_CategoriasACriticar;

public class AdministrarPadronLecturasDAO implements AdministrarPadronLecturasDAOLocal {

    private TbSecuenciaLecturaFacadeLocal tbSecuenciaLecturaFacadeLocal;
    private TbRutaLecturaFacadeLocal tbRutaLecturaFacadeLocal;
    private TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private TbHistoricoLecturasTFacadeLocal tbHistoricoLecturasTFacadeLocal;
    private TbPeriodoFacadeLocal periodoFacadeLocal;
    private TbTipoObservacionFacadeLocal tbTipoObservacionFacadeLocal;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarPadronLecturasDAO.class);
    private TbRutaAvanceMedicionFacadeLocal tbRutaAvanceMedicionFacadeLocal;
    private TbFileExcelPadronLecturasFacadeLocal tbFileExcelPadronLecturasFacadeLocal;
    @Autowired
    private TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal;
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbParametrosCriticasDefaultFacadeLocal tbParametrosCriticasDefaultFacadeLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    private static Logger verLog = LoggerFactory.getLogger(AdministrarPadronLecturasDAO.class);

    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    @Override
    public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo, int id_ruta) throws HibernateException {

        List<me_TableBeanBinding_PadronLecturas> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_PadronLecturas.getPrevioPadronLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, id_ruta);
            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {

        List<me_TableBeanBinding_PrevioRutasPadronLecturas> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturas.getPrevioRutasPadronLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, id_sector);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {

        List<me_TableBeanBinding_SuministrosSinSecuenciaLect> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_SuministrosSinSecuenciaLect.getSuminSinSecLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(Session s, int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {

        List<me_TableBeanBinding_EmitirRutasPadronLecturas> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_EmitirRutasPadronLecturas.getPrevioRutasPadronLect").setInteger(0, periodoAnio).setInteger(1, periodoMes).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(Session s, int id_provincia, int id_distrito, int anio, int mes, int id_sector, int id_ruta, int id_ciclo) throws HibernateException {

        List<me_TableBeanBinding_EmitirPadronLecturas> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_EmitirPadronLecturas.getEmisionPadronLecturas").setInteger(0, id_provincia)
                    .setInteger(1, id_distrito).setInteger(2, anio).setInteger(3, mes)
                    .setInteger(4, id_sector).setInteger(5, id_ruta).setInteger(6, id_ciclo);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public boolean actualizaAvanceLecturas(Session s, TbHistoricoLecturas tbHistoricoLecturasT) throws RuntimeException {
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
    public TbHistoricoLecturas buscaAvanceLecturas(Session s, long numHistoricoLecturas, String idMedidor) throws RuntimeException {

        TbHistoricoLecturas historico = null;
        try {

            Query consulta = s.createQuery("FROM TbHistoricoLecturas t WHERE t.numHistoricoLectura=? AND t.idMedidor=?").setLong(0, numHistoricoLecturas).setString(1, idMedidor);
            if (consulta.uniqueResult() != null) {
                historico = (TbHistoricoLecturas) consulta.uniqueResult();
            }
        } catch (HibernateException e) {
            throw e;
        }

        return historico;

    }

    @Override
    public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(Session s, int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio, int periodoMes, int num_ruta) throws Exception {

        List<me_TableBeanBinding_SuministrosConsumos_Ruta> lista = null;
        try {
            Query consulta = s.getNamedQuery("me_TableBeanBinding_SuministrosConsumos_Ruta.getSuminConsumRuta").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_ciclo).setInteger(4, periodoAnio).setInteger(5, periodoMes).setInteger(6, num_ruta);
            lista = consulta.list();
        } catch (Exception e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_DataPadronLecturas> obtenerDataPadronLect(Session s, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        List<me_TableBeanBinding_DataPadronLecturas> lista = null;
        try {
            Query consulta = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturas.getDataPadronLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo);
            lista = consulta.list();
        } catch (Exception e) {
            throw e;
        }

        return lista;
    }

    @Override
    public String generarPadronLecturasByStoredProcedure(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_me_generarPadronLecturas(?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, this.servicioUsuario.getDniUsuario());
            cs.registerOutParameter(7, java.sql.Types.VARCHAR);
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
    public Long getCantidadSuministrosConMedidor(Session s, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Long msg = null;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cmed_getcantidadsuministrosconmedidores(?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.registerOutParameter(4, java.sql.Types.BIGINT);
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
    public String generarPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {

        String msg = "";
        List<me_TableBeanBinding_DataPadronLecturas> lista = null;

        String periodo = Fecha.getPeriodoActual();
        int periodoMes = Integer.parseInt(periodo.substring(0, 2));
        int periodoAnio = Integer.parseInt(periodo.substring(2, periodo.length()));
        Transaction tx = s.beginTransaction();
        Date now = Calendar.getInstance().getTime();

        try {
            Query q = s.createQuery(" from TbCicloMedicion as o "
                    + "where o.tbCicloMedicionPK.idPeriodoMes=? and "
                    + "o.tbCicloMedicionPK.idPeriodoAnio=? and "
                    + "o.tbCicloMedicionPK.idProvinciaCiclo=? and "
                    + "o.tbCicloMedicionPK.idDistritoCiclo=? and "
                    + "o.tbCicloMedicionPK.idCiclo=?").setInteger(0, periodoMes).setInteger(1, periodoAnio).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo);

//            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if (q.list() != null) {
                if (q.list().size() > 0) {
                    msg = "***ERROR:El padr&oacute;n de lecturas en este periodo, para este distrito ya ha sido generado";
                } else {

                    Query consulta = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturas.getDataPadronLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo);
                    lista = consulta.list();

                    TbCicloMedicion cMed = new TbCicloMedicion(periodoAnio, periodoMes, id_provincia, id_distrito, id_ciclo);
                    cMed.setFecApertura(now);
                    cMed.setFlagCierre(false);
                    s.persist(cMed);
                    consulta = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturas.getPrevioRutasPadronLect").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, -1);
                    List<me_TableBeanBinding_PrevioRutasPadronLecturas> lista_rutas = consulta.list();
                    for (me_TableBeanBinding_PrevioRutasPadronLecturas tbRutaLectura : lista_rutas) {
                        TbRutaAvanceMedicion obj = new TbRutaAvanceMedicion(tbRutaLectura.getNum_corr_ruta_lectura(), periodoAnio, periodoMes, id_provincia, id_distrito, id_ciclo);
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

                    TbTipoClasificacionAccionArea cla = (TbTipoClasificacionAccionArea) s.createQuery("from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.codSistema =5 and o.tbTipoClasificacionAccionAreaPK.codTipoAccion =1280 and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='GR'").uniqueResult();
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
                            hist.setFlagAplicaGradualidad(obj.getTieneConsumoAsignado() != null ? obj.getTieneConsumoAsignado() : false);
                            s.persist(hist);

                            Query q1 = s.createSQLQuery("select cast(count(*)as int) from tb_suministro_impedimento where num_inscripcion=? and subsanado=false ").setLong(0, obj.getNum_inscripcion());
                            int cant = ((Integer) q1.uniqueResult()).intValue();
                            if (cant == 0) {
//                            TbAccion obj_accion = new TbAccion();
//                            obj_accion.setFechaRegistro(Calendar.getInstance().getTime());
//                            obj_accion.setCantidad(1);
//                            obj_accion.setIdDistrito(id_distrito);
//                            obj_accion.setLogUser("miUser");
//                            obj_accion.setIdProvincia(id_provincia);                            
//                            obj_accion.setTbTipoClasificacionAccionArea(cla);
//                            s.persist(obj_accion);
//
//                            TbClienteAccion cli_acc = new TbClienteAccion(obj_accion.getIdAccion(), obj.getNum_inscripcion());
//                            cli_acc.setCodCatastral(obj.getCod_catastral());
//                            cli_acc.setNombreCliente(obj.getNombre_cliente());
//                            cli_acc.setDireccion(obj.getDireccion());
//                            cli_acc.setTbSuministro(new TbSuministro(obj.getNum_inscripcion()));
//                            cli_acc.setTbAccion(obj_accion);
//                            s.persist(cli_acc);
                            }
                        }

                    }
                    s.flush();
                    s.clear();
                    tx.commit();
                    msg = "&Eacute;XITO: SE GENER&Oacute; PADR&Oacute;N DE LECTURAS SATISFACTORIAMENTE.\n " + lista.size() + " Afectados ";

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
    public boolean registrarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT) throws Exception {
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
    public boolean guardarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT) throws Exception {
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
    public boolean levantarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT, TbRutaAvanceMedicion tbRutaAvanceMedicion, List<String> listaUrls) throws HibernateException {
        boolean bandera = false;
        //System.out.println("levantarLecturaIndividual");
        Transaction transaccion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.update(tbRutaAvanceMedicion);
            s.flush();

            s.save(tbHistoricoLecturasT);
            s.flush();
            if(listaUrls != null && !listaUrls.isEmpty()){
                Long numHistoricoLectura = tbHistoricoLecturasT.getNumHistoricoLectura();
                for(String url : listaUrls){
                    TbEvidenciaAcciones tbEvidenciaAcciones = new TbEvidenciaAcciones();
                    tbEvidenciaAcciones.setUrlEvidencia(url);
                    tbEvidenciaAcciones.setNumHistoricoLectura(numHistoricoLectura);
                    tbEvidenciaAcciones.setEsLevantamientoCritica(Boolean.TRUE);
                    s.persist(tbEvidenciaAcciones);
                }
            }
            transaccion.commit();
            bandera = true;
        } catch (HibernateException he) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            bandera = false;
            verlog.warn("levantarLecturaIndividual ---" + he.getMessage(), he);
            throw he;
        }

        return bandera;
    }

    @Override
    public boolean corregirLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT) throws HibernateException {
        boolean bandera = false;
        Transaction transaccion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.update(tbHistoricoLecturasT);
            s.flush();

            transaccion.commit();
            bandera = true;
        } catch (HibernateException he) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            bandera = false;
            verlog.warn("corregirLecturaIndividual ---" + he.getMessage(), he);
            throw he;
        }

        return bandera;
    }

    @Override
    public boolean registrarLecturasMasivo(Session s, List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception {
        boolean mensaje = false;
        Transaction transaccion = null;
        try {

            transaccion = s.beginTransaction();
            transaccion.begin();
            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if (listaTbHistoricoLecturasT != null) {
                for (TbHistoricoLecturas temp : listaTbHistoricoLecturasT) {
                    s.update(temp);
                }

                s.flush();
                transaccion.commit();

                mensaje = true;
            }
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }

        return mensaje;

    }

    @Override
    public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(Session s, int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
        List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_Rutas_para_Criticar.getRutas_para_Criticar").setInteger(0, anio_per).setInteger(1, mes_per).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo).setInteger(5, id_sector);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(Session s, int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
        List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_Rutas_para_Criticar.ConsultarRutasAvanceMedicion").setInteger(0, anio_per).setInteger(1, mes_per).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo).setInteger(5, id_sector);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public boolean darByCriticadoIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturas) throws Exception {
        boolean flag = false;
        try {
            this.tbHistoricoLecturasTFacadeLocal.create(s, tbHistoricoLecturas);
            flag = true;
        } catch (Exception e) {
            throw e;
        }
        return flag;
    }

    private int getProcentajeCritica(me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb, List<TO_CategoriasACriticar> lista_categorias_criticar) {
        int porcentaje = 0;
        for (TO_CategoriasACriticar categoriasACriticar : lista_categorias_criticar) {
            if (categoriasACriticar.getCod_categoria() == tbb.getCategoria().intValue()) {
                porcentaje = categoriasACriticar.getPorcentaje();
                break;
            }
        }
        return porcentaje;
    }

    private void criticarRuta(Session s, List<me_TableBeanBinding_lecturas_para_criticar_por_ruta> lista, TbRutaAvanceMedicion rutaAvanceMedicion, List<TbHistoricoLecturas> listaCriticados, List<String> lista_Observaciones, List<TO_CategoriasACriticar> lista_categorias_criticar, Boolean consumoCero, Boolean consumoNegativo, Boolean considerarLecturasConImpedimento, Integer diferenciaConsumo) {
        int cantidadCriticas = rutaAvanceMedicion.getNroSuministrosCriticados();
        int cantidadAtipicas = rutaAvanceMedicion.getNroSuministrosAtipicas();
        int cantidadAprobadas = rutaAvanceMedicion.getNroSuministrosAprobados();
        for (me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb : lista) {
            TbHistoricoLecturas tbHistoricoLecturas = (TbHistoricoLecturas) s.get(TbHistoricoLecturas.class, tbb.getNum_historico());
            int porcentaje = getProcentajeCritica(tbb, lista_categorias_criticar);
            CriticaTbHistoricoLecturas cc = new CriticaTbHistoricoLecturas(tbb, tbHistoricoLecturas, lista_Observaciones);
            cc.asignarParametros(porcentaje, consumoCero, consumoNegativo, considerarLecturasConImpedimento, diferenciaConsumo);
            cc.asignarCantidades(cantidadAprobadas, cantidadAtipicas, cantidadCriticas);
            cc.criticar();
            cantidadCriticas = cc.getCantidadCriticas();
            cantidadAtipicas = cc.getCantidadAtipicas();
            cantidadAprobadas = cc.getCantidadAprobadas();
            tbHistoricoLecturas = cc.getTbHistoricoLecturas();
            tbHistoricoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_EVALUADA.getInt());
            s.update(tbHistoricoLecturas);
            s.flush();
            if (!tbHistoricoLecturas.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal())) {
                cantidadCriticas++;
                listaCriticados.add(tbHistoricoLecturas);
            }
        }
        rutaAvanceMedicion.setNroSuministrosAtipicas(cantidadAtipicas);
        rutaAvanceMedicion.setNroSuministrosCriticados(cantidadCriticas);
        rutaAvanceMedicion.setNroSuministrosAprobados(cantidadAprobadas);
    }

    @Override
    public List<TbHistoricoLecturas> generarCritica_Ruta(Session s, int anio, int mes, int idProvincia, int idDistrito, int idSector, int idCiclo, int numRuta, List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones, Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento, Integer diferenciaConsumo) throws Exception {
        List<TbHistoricoLecturas> listaCriticados = new ArrayList<TbHistoricoLecturas>(1);
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            Query q = s.getNamedQuery("me_TableBeanBinding_lecturas_para_criticar_por_ruta.get_Lecturas_paraCriticar")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idSector)
                    .setInteger(3, idCiclo)
                    .setInteger(4, anio)
                    .setInteger(5, mes)
                    .setInteger(6, numRuta);
            List<me_TableBeanBinding_lecturas_para_criticar_por_ruta> lista = q.list();
            if (lista != null && !lista.isEmpty()) {
                verlog.info("CRITICANDO LECTURAS DE PROVINCIA: " + idProvincia + " DISTRITO: " + idDistrito + " CICLO: " + idCiclo + " SECTOR: " + idSector + " RUTA : " + numRuta);
                TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK(numRuta, anio, mes, idProvincia, idDistrito, idCiclo);
                TbRutaAvanceMedicion rutaAvanceMedicion = (TbRutaAvanceMedicion) s.get(TbRutaAvanceMedicion.class, tbRutaAvanceMedicionPK);
                criticarRuta(s, lista, rutaAvanceMedicion, listaCriticados, lista_Observaciones, lista_categorias_criticar, consumo_cero, consumo_negativo, considerarLecturasConImpedimento, diferenciaConsumo);
                s.update(rutaAvanceMedicion);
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

//    @Override
//    public TbHistoricoLecturas generarCriticaIndividual(Session s, long num_inscripcion, int anio, int mes) throws Exception {
//        TbHistoricoLecturas tbHistoricoLecturas = null;
//        Transaction tx = s.beginTransaction();
//        tx.begin();
//        try {
//            boolean consumoCero = false;
//            boolean consumo_negativo = false;
//            Query q = s.getNamedQuery("me_TableBeanBinding_lecturas_para_criticar_por_ruta.get_Lecturas_paraCriticarIndividual").setLong(0, num_inscripcion).setInteger(1, anio).setInteger(2, mes);
//            me_TableBeanBinding_lecturas_para_criticar_por_ruta tbb = (me_TableBeanBinding_lecturas_para_criticar_por_ruta) q.uniqueResult();
//            if(tbb != null){
//                
//                
//            }
////            if (q.list() != null) {
////                List<me_TableBeanBinding_lecturas_para_criticar_por_ruta> lista = q.list();
////                TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK(numRuta, anio, mes, idProvincia, idDistrito, idCiclo);
////                TbRutaAvanceMedicion rutaAvanceMedicion = (TbRutaAvanceMedicion) s.get(TbRutaAvanceMedicion.class, tbRutaAvanceMedicionPK);
////                criticarRuta(s, lista, rutaAvanceMedicion, listaCriticados, lista_Observaciones, lista_categorias_criticar, consumo_cero, consumo_negativo);
////                s.update(rutaAvanceMedicion);
////                tx.commit();
////            }
//        } catch (Exception e) {
//            verlog.warn("EXCEPCI&Oacute;N=>", e);
//            if (tx != null) {
//                tx.rollback();
//            }
//            verlog.warn("EXCEPCI&Oacute;N=>", e);
//            throw e;
//        } finally {
//        }
//        return tbHistoricoLecturas;
//    }
    @Override
    public List<TbHistoricoLecturas> buscarLecturaSuministroPeriodo(Session s, Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws HibernateException {
        //CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO
        List<TbHistoricoLecturas> list = null;
        list = s.createQuery("from TbHistoricoLecturas as o where o.tbSuministro.numInscripcion=? and o.tbPeriodo.tbPeriodoPK.idPeriodoAnio=? "
                + "and o.tbPeriodo.tbPeriodoPK.idPeriodoMes=?  and o.idOrigenLectura=" + Parametro.IdOrigenLectura_PADRONLECTURAS.getInt() + " order by o.numHistoricoLectura desc ")
                .setLong(0, numInscripcion)
                .setInteger(1, tbPeriodoPK.getIdPeriodoAnio())
                .setInteger(2, tbPeriodoPK.getIdPeriodoMes())
                .list();
        return list;
    }

    @Override
    public boolean darByCriticadoMasivo(Session s, List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception {
        boolean flag = false;
        Transaction transaccion = null;
        try {

            transaccion = s.beginTransaction();
            transaccion.begin();
            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if (listaTbHistoricoLecturasT != null && !listaTbHistoricoLecturasT.isEmpty()) {
                for (TbHistoricoLecturas temp : listaTbHistoricoLecturasT) {
                    s.persist(temp);
                }
                s.flush();
                transaccion.commit();
                flag = true;
            }
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }

        return flag;
    }

    @Override
    public boolean generacionConsumos(Session s, final int id_provincia, final int id_distrito, final int id_ciclo, final int anio, final int mes, int id_ruta, String usuario_responsable) throws Exception {
        boolean exito = true;
        Transaction tx = s.beginTransaction();
        TbPeriodo periodo = periodoFacadeLocal.buscarPeriodo(s, anio, mes, false);
        tx.begin();
        int cantidad_avance_registros = 0;
        int cantidad_total_registros = 0;
        String Nombre_Distrito = "";
        String Nombre_Provincia = "";
        int consumo_redondeado = 0;
        final String[] cadenaGeneraVolumen = {null};
        Double num;
        Double exceso;
        TbPeriodoEstadoDistrito estadoDistrito = null;
        Date fechaGeneracionConsumos = Calendar.getInstance().getTime();
        //---------------------------Proc Negocio-----------------------------
        // 1.Dif Lect,2 Prom Cons,3.Cons Asignad,4.Consu Minimo,
        //--------------------------------------------------------
        try {
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(periodo.getTbPeriodoPK().getIdPeriodoAnio(), periodo.getTbPeriodoPK().getIdPeriodoMes(), id_provincia, id_distrito, id_ciclo));
            estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_GENERANDO_CONSUMOS.getInt()); //2);
            estadoDistrito.setPorcentajeAvanceProceso(1);
            s.update(estadoDistrito);
            s.flush();
            tx.commit();
            tx.begin();
            int bloques = 0;
            verlog.debug("GENERANDO VOLÚMENES PROMEDIO AUTOMÁTICO");
            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_med_actualizar_vol_promedio_suministros(?,?,?,?,?,?) }");
                    cs.setInt(1, id_provincia);
                    cs.setInt(2, id_distrito);
                    cs.setInt(3, id_ciclo);
                    cs.setInt(4, anio);
                    cs.setInt(5, mes);
                    cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                    cs.execute();
                    cadenaGeneraVolumen[0] = cs.getString(6);
                    cs.close();
                }
            });

            if (!cadenaGeneraVolumen[0].equalsIgnoreCase("EXITO")) {
                throw new Exception("ACTUALIZACION DE DURACION  DE VOLUMEN PROMEDIO ASIGNADO A SUMINISTROS: " + cadenaGeneraVolumen);
            }
            verlog.info("CARGANDO DATOS PREVIOS DE CONSUMOS");
            Query q = s.getNamedQuery("me_TableBeanBinding_Suministros_para_Consumos.getDataSuministrosConsumos").setInteger(0, id_provincia)
                    .setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, anio).setInteger(4, mes).setInteger(5, id_ruta);
            List<me_TableBeanBinding_Suministros_para_Consumos> lista = q.list();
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
                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                            tbConsumo.setIdPuntoQuiebre(28);
                        } else {
                            int dif_lecturas = lectura.getLect_actual() - lectura.getLect_anterior();
                            System.out.println("dif_lecturas: " + dif_lecturas);
                            if (dif_lecturas >= 0) {
                                if (lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt() || lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL.getInt()) {// ke tenga medicion normal o medicion inicial
                                    if (lectura.getId_servicio_generado() >= Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt() && lectura.getId_servicio_generado() <= Parametro.IdTipoServicioT_AGUA.getInt()) { // TIENE SERVICIO DE AGUA Y DESAGÜE O SÓLO AGUA
                                        if (lectura.getDias() == null) {
                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbConsumo.setIdPuntoQuiebre(27);
                                        } else if (lectura.getDias() >= Parametro.idDiaLecturaMedidor_MINIMO.getInt() && lectura.getDias() <= Parametro.idDiaLecturaMedidor_MAXIMO.getInt()) {//Si Cumple los N° de Dias establecidos por Norma 
                                            if (lectura.getId_medidor_act().equals(lectura.getId_medidor_ant())) {
                                                if (lectura.getNum_unid_uso() != null) {//tipos diferentes de multifamiliar
                                                    if (lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_I.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_II.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_SOCIAL.getInt()) {//Dom I,Dom II,Social
                                                        if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORÍA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(36);
                                                        } else if (!lectura.getFlag_gradualidad()) {
                                                            //Si  no cumple con Gradualidad
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(1);
                                                        } else {//Aplica el Mes de Gradualidad 
                                                            switch (lectura.getMeses_instalacion()) {
                                                                case 0:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbConsumo.setIdPuntoQuiebre(2);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(3);
                                                                    }
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    break;
                                                                case 1:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    */
                                                                    break;
                                                                default:
                                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                    tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                    tbConsumo.setIdPuntoQuiebre(4);
                                                                    break;
                                                            }
                                                        }
                                                    } else {//Categorias No Residenciales
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(5);
                                                    }
                                                } else {
                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                    tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                    tbConsumo.setIdPuntoQuiebre(6);

                                                }
                                                // VER SI LECTURA ANTERIOR TIENE IMPEDIMENTO
                                                if (lectura.getId_impedimento_mes_anterior() > -1) {
                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                    tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                    tbConsumo.setIdPuntoQuiebre(26);
                                                }

                                            } else { // MEDIDOR ACTUAL ES DIFERENTE AL ANTERIOR
                                                /* 
                                                 * En caso se diera el retiro y la instalacion de nuevo medidor de una mes a otro. y se hayan registrado por toma de lecturas cada una 
                                                 * de las lecturas de cada medidor y marcadas como lecturas finales.====>Se impondra como consumo el consumo promedio 
                                                 */
                                                //tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                //tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().intValue());
                                                //agrege esto por ke en un caso de prueba , la instalacion inicial cumplia 
                                                Integer decision = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                        .setLong(0, lectura.getNum_inscrip())
                                                        .setInteger(1, lectura.getDias())
                                                        .setString(2, lectura.getId_medidor_act())
                                                        .setString(3, lectura.getId_medidor_ant())
                                                        .uniqueResult().toString());
                                                switch (decision) {
                                                    case 1: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(7);
                                                    }
                                                    break;
                                                    case 2: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                        tbConsumo.setIdPuntoQuiebre(8);
                                                    }
                                                    break;
                                                    case 3: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                        tbConsumo.setIdPuntoQuiebre(9);
                                                    }
                                                    break;
                                                }
                                            }

                                            //abajo
                                        } else // NO ESTÁ EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                                        /*
                                             * 1:si es usuario nuevo con medidor nuevo;el consumo es lo medido
                                             * 2:si ya es usuario y recien se le pone medidor y nunka a tenido medidor o ya tiene con mas de 12 meses con consumo igual a promedio , el consumo es igual al asignado ,
                                             * 3:Si  en caso no hayan pasado los 12 meses sin medidor (con Retiro Definitivo)el consumo es igual a promedio
                                         */ //Integer decision = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?);").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).uniqueResult().toString());
                                        if (lectura.getId_impedimento_mes_anterior() > -1) { // TIENE IMPEDIMENTO
                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbConsumo.setIdPuntoQuiebre(29);
                                        } else {
                                            Object o = s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                    .setLong(0, lectura.getNum_inscrip())
                                                    .setInteger(1, lectura.getDias())
                                                    .setString(2, lectura.getId_medidor_act())
                                                    .setString(3, lectura.getId_medidor_ant())
                                                    .uniqueResult();
                                            Integer decision = Integer.parseInt(o.toString());

                                            switch (decision) {
                                                case 1: {
                                                    if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORÍA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(37);
                                                    } else if (!lectura.getFlag_gradualidad()) {
                                                        //Si  no cumple con Gradualidad
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(10);
                                                    } else {//Aplica el Mes de Gradualidad 
                                                        switch (lectura.getMeses_instalacion()) {
                                                            case 0:
                                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                tbConsumo.setIdPuntoQuiebre(30);
                                                                tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                break;
                                                            case 1:
                                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                tbConsumo.setIdPuntoQuiebre(35);
                                                                tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbConsumo.setIdPuntoQuiebre(35);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(36);
                                                                    }
                                                                */
                                                                break;
                                                            default:
                                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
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
                                                    tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                    tbConsumo.setIdPuntoQuiebre(12);
                                                }
                                                break;
                                            }
                                        }// FIN DE NO ESTÁ EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                                    }// FIN TIENE SERVICIO DE AGUA Y DESAGÜE O SÓLO AGUA
                                    if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_DESAGUE.getInt()) {
                                        tbConsumo.setConsumoAguaFacturable(0);
                                        tbConsumo.setConsumoAguaDiferencial(0);
                                        tbConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
                                        tbConsumo.setConsumoAguaReal(0);
                                        tbConsumo.setConsumoDesague(lectura.getConsumo_solo_desague());
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                        tbConsumo.setIdPuntoQuiebre(13);

                                    }
                                    /* if (lectura.getId_servicio_generado() == 2) {
                                    tbConsumo.setConsumoDesague(0);
                                    }*/
                                    if (lectura.getNum_inspeccion() != null) {//SI lectura fue enviada a inspeccion.
                                        if (lectura.getFlag_insp_ejecutada()) {
                                            if (lectura.getFlag_exite_fugas()) {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                                tbConsumo.setIdPuntoQuiebre(14);
                                            } else {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                tbConsumo.setIdPuntoQuiebre(15);
                                            }

                                        } else if (lectura.getFlag_eps_culpable()) {
                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbConsumo.setIdPuntoQuiebre(16);
                                        } else {
                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                            tbConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                            tbConsumo.setIdPuntoQuiebre(17);
                                        }

                                    }

                                } else { // NO ES MEDICION INICIAL O NORMAL
                                    Integer nro_meses_con_impedimento = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_nro_meses_con_impedimento(?,?,?)").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).uniqueResult().toString());
                                    if (nro_meses_con_impedimento > 12) {
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());// ya no se divide entre 2:  setScale(0, BigDecimal.ROUND_HALF_UP).intValue()/ 2); el volumen promedio ya viene dividido entre 2 si fuera el caso.
                                        tbConsumo.setIdPuntoQuiebre(18);
                                    } else {
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                        tbConsumo.setIdPuntoQuiebre(19);
                                    }

                                    if (lectura.getId_impedimento_mes_anterior() > -1) {//Supuestamente deberia mandarme una notificacion a la Service
                                        verlog.debug("***ALERTA***:para Nro_Inscripcion" + lectura.getNum_inscrip());
                                        tbConsumo.setIdPuntoQuiebre(20);
                                    }

                                }
                            } else { // DIFERENCIA DE LECTURAS < 0
                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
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
                    System.out.println("Suministro: " + lectura.getNum_inscrip() + "****tbConsumo.getIdOrigenConsumoT()-tbConsumo.getIdPuntoQuiebre(): " + tbConsumo.getIdOrigenConsumoT() + "-" + tbConsumo.getIdPuntoQuiebre());
                    if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {
                        tbConsumo.setIdTipoVolumenPromedioT(suministro.getIdTipoVolumenPromedioT());
                    }
                } else if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {//-1 se daria ke el consumo es el promedio;pero no tiene promedio
                    if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO
                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                        tbConsumo.setIdPuntoQuiebre(tbConsumo.getIdPuntoQuiebre() * 10);
                    }

                }

                if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO

                    if (suministro.getVolumenPendiente() > 0) {
                        tbConsumo.setConsumoAguaReal(tbConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente());
                    }

                    if (tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Asignado.getVal())) { // NO SE CONSIDERA PRORRATEO DE LA UNIDAD DE USO, TIENE QUE SER EL 100%
                        double prorrateoTotal = 100.0;
                        if (lectura.getId_tipo_suministro() == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt()) {
                            prorrateoTotal = lectura.getProrrateo();
                        }
                        num = ((double) tbConsumo.getConsumoAguaReal() * prorrateoTotal) / 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
//                        exceso = (((double) tbConsumo.getConsumoAguaReal() * prorrateoTotal) * 100 / 100) % 100;
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){
                            cantidadUnidadesUsoAux = 1;
                        }
                    } else {
                        num = tbConsumo.getConsumoAguaReal() * lectura.getProrrateo() / 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){//SON DIFERENTES SUMINISTRO ANTERIOR CON SUMINISTRO A EVALUAR
                            consumoRestante = tbConsumo.getConsumoAguaReal();
                            cantidadUnidadesUsoAux = 1;
                        }else{
                            if(consumoRestante >= 0){
                                if(cantidadUnidadesUsoAux == cantidadUnidadesUsoDelsuministro){//ÚLTIMA UNIDAD DE USO DEL SUMINISTRO A EVALUAR
                                    consumo_redondeado = consumoRestante;
                                }else{
                                    if(consumoRestante < consumo_redondeado){
                                        consumo_redondeado = consumoRestante;
                                    }
                                }
                            }
                        }
//                        exceso = (tbConsumo.getConsumoAguaReal() * lectura.getProrrateo() * 100 / 100) % 100;
                    }
//                    if (exceso >= 50) {
//                        consumo_redondeado = consumo_redondeado + 1;
//                    }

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
                            tbConsumo.setConsumoAguaDiferencial(tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
                            if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                                tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
                            }
                        }
                        s.update(suministro);
                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
                        tbConsumo.setIdPuntoQuiebre(23);

                    } else {

                        tbConsumo.setConsumoAguaReal(consumo_redondeado);
                        tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
                        tbConsumo.setConsumoAguaDiferencial(tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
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
                    s.save(tbConsumo);

                }
                /*
                 * SE HA COMENTADO PORQUE YA NO SE GENERA DE ESTA FORMA
                 * LOS SUMINISTROS SECUNDARIOS SIN MEDICIÓN SE LES GENERA CONSUMO EN FUNCIÓN sp_med_gene_consu_sumi_no_presentes_padron_lecturas
                 * LUEGO SE RECALCULA SEGÚN EL MEDIDOR DEL MULTIFAMILIAR PRINCIPAL EN FUNCIÓN f_med_gen_consumos_por_area_comun
                 * ATTE................... JACOSTA :D
                else {
                    //SOLO SE TOMARA EN CUENTA LOS SUMINISTRO MULTIFAMILIARES DONDE TODOS LOS SUMINISTROS HIJOS NO TENGAN MEDICION 
                    Integer nro_suministro_unidad_HIJOS = Integer.parseInt(s.createSQLQuery("select count(*) from f_med_gen_consumos_unidad_hijos_sin_medicion(?,?,?)").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).uniqueResult().toString());
                    if (nro_suministro_unidad_HIJOS > 0) {

                        if (suministro.getVolumenPendiente() > 0) {
                            consumo_redondeado = tbConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente();
                            tbConsumo.setConsumoAguaReal(consumo_redondeado);

                            if (consumo_redondeado < 0) {
                                suministro.setVolumenPendiente(-consumo_redondeado);
                                tbConsumo.setConsumoAguaReal(consumo_redondeado);
                                tbConsumo.setConsumoAguaFacturable(0);
                                tbConsumo.setConsumoAguaDiferencial(-consumo_redondeado);
                                tbConsumo.setConsumoDesague(0);



                            } else {
                                suministro.setVolumenPendiente(0);
                                tbConsumo.setConsumoAguaReal(consumo_redondeado);
                                tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
                                tbConsumo.setConsumoAguaDiferencial(tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
                                if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                                    tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
                                }
                            }
                            s.update(suministro);
                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
                            tbConsumo.setIdPuntoQuiebre(24);

                        }








                        List<me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos> lista_hijos = s.getNamedQuery("me_TableBeanBinding_Suministros_HIjos_Sin_Medicion_para_Consumos.getDataSuministrosConsumosHijos").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).list();
                        for (me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos hijo : lista_hijos) {
                            //IMPORTANTE:ESTOS HIJOS NO DEBEN SER TOMADOS EN LA GENERACION DE CONSUMOS ASIGNADOS
                            TbHistoricoConsumos tbConsumo_hijo = new TbHistoricoConsumos();
                            tbConsumo_hijo.setConsumoAguaDiferencial(0);

                            num = (tbConsumo.getConsumoAguaReal() / hijo.getCant_hijos()) * hijo.getProrrateo() / 100;
                            consumo_redondeado = num.intValue();
                            exceso = (((double) tbConsumo.getConsumoAguaReal() / hijo.getCant_hijos()) * hijo.getProrrateo() * 100 / 100) % 100;
                            if (exceso >= 50) {
                                consumo_redondeado = consumo_redondeado + 1;
                            }

                            tbConsumo_hijo.setConsumoAguaFacturable(consumo_redondeado);
                            tbConsumo_hijo.setConsumoAguaPorAreaComun(0);
                            tbConsumo_hijo.setConsumoAguaPorAreaComunFlag(false);
                            tbConsumo_hijo.setConsumoAguaReal(tbConsumo.getConsumoAguaReal() / hijo.getCant_hijos());
                            if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                                tbConsumo_hijo.setConsumoDesague(consumo_redondeado);
                            }
                            tbConsumo_hijo.setFlagAnulado(false);
                            tbConsumo_hijo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            tbConsumo_hijo.setIdPuntoQuiebre(25);
                            tbConsumo_hijo.setIdServicioConsumoGeneradoT("" + lectura.getId_servicio_generado());
                            tbConsumo_hijo.setIdServicioContratadoT("" + lectura.getId_servicio_contratado());
                            tbConsumo_hijo.setLecturaActual(lectura.getLect_actual().longValue());
                            tbConsumo_hijo.setLecturaAnterior(lectura.getLect_anterior().longValue());
                            tbConsumo_hijo.setNumHistoricoLecturaAnterior(lectura.getNum_hist_lect_ant());
                            tbConsumo_hijo.setTbHistoricoLecturas(new TbHistoricoLecturas(lectura.getNum_hist_lect()));
                            tbConsumo_hijo.setTbPeriodo(periodo);

                            tbConsumo_hijo.setUnidadUsoSubcategoria("" + hijo.getId_categoria());
                            tbConsumo_hijo.setTbSuministro(new TbSuministro(hijo.getNum_inscrip()));
                            tbConsumo_hijo.setTbUnidadUso(new TbUnidadUso(hijo.getNum_unidad()));
                            s.save(tbConsumo_hijo);


                        }

                    }else{//Suministro Multifamiliar principal que tiene secundarios con/sin medicion. Se les genera consumo a los que tienen medición..... pero NO genera consumo a los sin medicón
                        
                    }

                }
                 */

                bloques++;
                if (bloques > 800) {

                    int porc = (cantidad_avance_registros * 100) / cantidad_total_registros;
                    estadoDistrito.setPorcentajeAvanceProceso(porc);
                    s.update(estadoDistrito);
                    verlog.info("Porc:" + porc);
                    s.flush();
                    s.clear();
                    bloques = 0;

                    tx.commit();
                    tx.begin();
                }
                //VARIABLES DE AYUDA PARA CONSUMO RESTANTE, GUARDAR SUMINISTRO EVALUADO Y CANTIDAD UNIDADES DE USO AUX
                consumoRestante = consumoRestante - consumo_redondeado;
                numInscripcionAnte = numInscripcionAEvaluar;
                cantidadUnidadesUsoAux ++;
            }//********************************FIN FOR**************************
            //**************************************INSERTANDO LOS RESTANTES CONSUMOS GENERADOS**************************
            if (bloques > 0) {
                s.flush();
                s.clear();
                tx.commit();
                tx.begin();
            }

            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    System.out.println("antes *********call f_med_gen_consumos_mes_anterior_con_impedimento");
                    CallableStatement cs = cn.prepareCall("{ call f_med_gen_consumos_mes_anterior_con_impedimento(?,?,?,?,?)}");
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
                //    System.out.println("antes *********call f_med_gen_consumos_por_area_comun");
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
            estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()); //3);
            estadoDistrito.setFechaGeneracionConsumos(fechaGeneracionConsumos);
            s.update(estadoDistrito);
            TbDistrito distrito = (TbDistrito) s.get(TbDistrito.class, new TbDistritoPK(id_provincia, id_distrito));
            Nombre_Distrito = distrito.getDescripcionDistrito();
            Nombre_Provincia = distrito.getTbProvincia().getDescripcionProvincia();
            s.flush();
            s.clear();
            tx.commit();

            //s.createSQLQuery(" select * from f_med_gen_consumos_por_area_comun(?,?,?,?,?)").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, anio).setInteger(4, mes);
            verlog.info("TERMINO LA GENERACION DE CONSUMOS");
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_MEDICION.getInt(), usuario_responsable, "<strong>CONSUMOS GENERADOS PARA LA PROVINCIA DE " + Nombre_Provincia + ", DISTRITO :" + Nombre_Distrito + " CICLO:" + id_ciclo + "</strong>");

        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            if (tx != null) {
                tx.rollback();
                exito = false;

            }
            s.close();
            s = Sesion.getSesionComercial();
            estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_SIN_GENERAR_CONSUMOS.getInt()); //1);
            estadoDistrito.setPorcentajeAvanceProceso(-1);
            s.update(estadoDistrito);
            s.flush();
            s.close();
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_MEDICION.getInt(), usuario_responsable, "<span class='lbFracaso'>  SE PRODUJO UN ERROR EN LA GENERACION DE CONSUMOS .<BR/>" + e.getMessage() + "</span>");

            throw e;
        }
        return exito;
    }

    private void notificarUsuariosSistema(int id_provincia, int id_distrito, int area, String usuario_responsable, String mensaje) throws Exception {
        List<se_TableBeanBinding_UsuariosPorSistema> listaUsu = seguridadDelegate.listaUsuariosPorSistema(area);
        for (se_TableBeanBinding_UsuariosPorSistema usuarioMed : listaUsu) {
            int idProvinciaUsuario = usuarioMed.getProvincia();
            int idDistritoUsuario = usuarioMed.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == id_provincia && (idDistritoUsuario == 0 || idDistritoUsuario == id_distrito))) {
                administrarAlertasDAO.guardarNotificacion(usuario_responsable, usuarioMed.getId_usuario(), mensaje);
            }
        }
    }

    @Override
    public boolean cerrarRutasAvanceMedicion(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        boolean exito = true;

        Transaction tx = s.beginTransaction();
        tx.begin();
        try {

            Query q = s.createQuery("from TbRutaAvanceMedicion as o where o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio=? and o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes=? and o.tbCicloMedicion.tbCicloMedicionPK.idProvinciaCiclo=? and o.tbCicloMedicion.tbCicloMedicionPK.idDistritoCiclo=? and o.tbCicloMedicion.tbCicloMedicionPK.idCiclo=? ").setInteger(0, anio).setInteger(1, mes).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo);
            List<TbRutaAvanceMedicion> lista = q.list();

            for (TbRutaAvanceMedicion tbRutaAvanceMedicion : lista) {
                tbRutaAvanceMedicion.setFlagCerrada(true);
                s.update(tbRutaAvanceMedicion);
            }

            q = s.createQuery("from TbCicloMedicion as o where o.tbCicloMedicionPK.idPeriodoAnio=? and o.tbCicloMedicionPK.idPeriodoMes=? and o.tbCicloMedicionPK.idProvinciaCiclo=? and o.tbCicloMedicionPK.idDistritoCiclo=? and o.tbCicloMedicionPK.idCiclo=? ").setInteger(0, anio).setInteger(1, mes).setInteger(2, id_provincia).setInteger(3, id_distrito).setInteger(4, id_ciclo);

            List<TbCicloMedicion> lista2 = q.list();
            for (TbCicloMedicion tbCicloMedicion : lista2) {

                tbCicloMedicion.setFlagCierre(true);
                tbCicloMedicion.setFlagConsumosGenerados(true);
                s.update(tbCicloMedicion);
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
    public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Session s, Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws Exception {
        List<TbHistoricoLecturas> lista = null;
        boolean flag = false;

        try {
            Order order = Order.desc("numHistoricoLectura");
            Criteria createCriteria = s.createCriteria(TbHistoricoLecturas.class).add(Expression.eq("tbSuministro.numInscripcion", numInscripcion)).add(Expression.eq("tbPeriodo.tbPeriodoPK.idPeriodoAnio", tbPeriodoPK.getIdPeriodoAnio())).add(Expression.eq("tbPeriodo.tbPeriodoPK.idPeriodoMes", tbPeriodoPK.getIdPeriodoMes())).addOrder(order);
            if (createCriteria.list() != null) {
                lista = createCriteria.list();

                if (lista
                        != null && !lista.isEmpty()) {
                    TbHistoricoLecturas temp = lista.get(0);
                    if (lista.size() == 1 && !temp.getLecturaFlagFinal() && temp.getLecturaFlagCriticada()) {
                        flag = true;
                    }
                }
            }
        } catch (Exception ex) {
            throw ex;
        }

        return flag;
    }

    @Override
    public List<TbMedicionCodigos> buscarCodigosLectura(Session s) throws RuntimeException {
        List<TbMedicionCodigos> lista = null;
        try {
            Order order = Order.asc("id");
            Criteria createCriteria = s.createCriteria(TbMedicionCodigos.class).addOrder(order);
            lista = createCriteria.list();
        } catch (RuntimeException ex) {
            throw ex;
        }
        return lista;
    }

    private TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLecturaCiclo(Session s, Integer numRuta, Integer ciclo) throws HibernateException {
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        try {
            List listRutas = s.createQuery("from TbRutaAvanceMedicion as o where o.tbRutaAvanceMedicionPK.numCorrRutaLectura=? and o.tbRutaAvanceMedicionPK.idCiclo=? "
                    + "and o.flagCerrada=? order by o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio desc, o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes desc ")
                    .setInteger(0, numRuta)
                    .setInteger(1, ciclo)
                    .setBoolean(2, Boolean.FALSE)
                    .list();
            if (listRutas != null && !listRutas.isEmpty()) {
                tbRutaAvanceMedicion = (TbRutaAvanceMedicion) listRutas.get(0);
            }
        } catch (HibernateException he) {
            throw he;
        }
        return tbRutaAvanceMedicion;
    }

    @Override
    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Session s, Integer numRuta) throws HibernateException {
        //CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        try {
            List listRutas = s.createQuery("from TbRutaAvanceMedicion as o where o.tbRutaAvanceMedicionPK.numCorrRutaLectura=? and o.flagCerrada=? order by o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio , o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes desc ")
                    .setInteger(0, numRuta).setBoolean(1, false).list();
            if (listRutas != null && !listRutas.isEmpty()) {
                tbRutaAvanceMedicion = (TbRutaAvanceMedicion) listRutas.get(0);
            }
        } catch (HibernateException he) {
            throw he;
        }
        return tbRutaAvanceMedicion;
    }

    @Override
    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Session s, Long numInscripcion) throws HibernateException {
        //CON EL ORDENAMIENTO NOS ASEGURAMOS QUE EL PRIMERO QUE LLEGUE EN LA LISTA(SI ES QUE HAY RESULTADOS) SEA LA ULTIMA LECTURA CRITICADA O NO LEVANTADA O NO
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        TbSuministro tbSuministro = null;
        Object object = null;
        try {
            tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();

            SQLQuery query = s.createSQLQuery("select rl.num_corr_ruta_lectura from tb_ruta_lectura rl, "
                    + "(select sl.num_corr_ruta_lectura from tb_secuencia_lectura sl where sl.num_inscripcion = ? ) c "
                    + " where rl.num_corr_ruta_lectura=c.num_corr_ruta_lectura and rl.flag_habilitado = true order by num_corr_ruta_lectura desc limit 1");
            Query setParameter = query.setParameter(0, numInscripcion);
            verlog.debug(setParameter.getQueryString());
            object = query.uniqueResult();
        } catch (HibernateException he) {
            throw he;
        }

        if (object != null) {
            tbRutaAvanceMedicion = buscarRutaAvanceMedicionByRutaLecturaCiclo(s, Integer.parseInt(object.toString()), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
        }
        return tbRutaAvanceMedicion;
    }

    @Override
    public void updateRutaAvanceMedicion(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception {
        tbRutaAvanceMedicionFacadeLocal.edit(s, tbRutaAvanceMedicion);
    }

    @Override
    public TbPeriodo buscarPeriodoActual(Session s) throws Exception {
        return periodoFacadeLocal.buscarPeriodoActual(s);
    }

    @Override
    public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia, String obs) throws Exception {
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
    public List<TbRutaLectura> buscaRutaLectura(Session s, Integer prov, Integer dist) throws RuntimeException {
        return this.tbRutaLecturaFacadeLocal.buscaRutasLectura(s, prov, dist);
    }

    @Override
    public void registrarRutaLectura(Session s, TbRutaLectura rutaLectura) throws Exception {
        this.tbRutaLecturaFacadeLocal.create(s, rutaLectura);
    }

    @Override
    public void actualizarRutaLectura(Session s, TbRutaLectura rutaLectura) throws RuntimeException {
        this.tbRutaLecturaFacadeLocal.edit(s, rutaLectura);
    }

    @Override
    public void cerrarRuta(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion) throws RuntimeException {
        Transaction transaccion = null;
        try {
            String idUsuarioCierre = this.servicioUsuario.getDniUsuario();
            TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = tbRutaAvanceMedicion.getTbRutaAvanceMedicionPK();
            Query createQuery = s.createQuery("UPDATE TbRutaAvanceMedicion SET flagCerrada = true, idUsuarioCierre =?"
                    + " WHERE tbRutaAvanceMedicionPK.idPeriodoAnio =:anio "
                    + " AND tbRutaAvanceMedicionPK.idPeriodoMes =:mes "
                    + " AND tbRutaAvanceMedicionPK.numCorrRutaLectura =:ruta "
                    + " AND tbRutaAvanceMedicionPK.idProvinciaCiclo =:prov "
                    + " AND tbRutaAvanceMedicionPK.idDistritoCiclo =:dist "
                    + " AND tbRutaAvanceMedicionPK.idCiclo =:idCiclo ")
                    .setLong("anio", tbRutaAvanceMedicionPK.getIdPeriodoAnio())
                    .setLong("mes", tbRutaAvanceMedicionPK.getIdPeriodoMes())
                    .setLong("ruta", tbRutaAvanceMedicionPK.getNumCorrRutaLectura())
                    .setLong("prov", tbRutaAvanceMedicionPK.getIdProvinciaCiclo())
                    .setLong("dist", tbRutaAvanceMedicionPK.getIdDistritoCiclo())
                    .setLong("idCiclo", tbRutaAvanceMedicionPK.getIdCiclo())
                    .setString(0, idUsuarioCierre);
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
    public boolean editaSecuenciaLectura(Session s, TbSecuenciaLectura tbSecuenciaLectura) throws Exception {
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
    public TbSecuenciaLectura buscaSecuenciaLectura(Session s, TbSecuenciaLecturaPK tbSecuenciaLecturaPK) throws Exception {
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
        Criteria criteria;
        TbSecuenciaLectura tbSecuenciaLectura = null;
        try {
            criteria = s.createCriteria(TbSecuenciaLectura.class).
                    add(Expression.eq("tbSecuenciaLecturaPK.numInscripcion", numInscripcion)).
                    add(Expression.eq("habilitada", true));
            tbSecuenciaLectura = (TbSecuenciaLectura) criteria.uniqueResult();

            //criteria = s.createQuery("from TbSecuenciaLectura as o where o. ")
        } catch (Exception e) {
            throw e;
        }
        return tbSecuenciaLectura;
    }

    @Override
    public List<TbRutaLectura> obtenerRutasLectura(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        return tbRutaLecturaFacadeLocal.buscaRutasLectura(s, idProvincia, idDistrito, idSectorComercial);
    }

    @Override
    public List<TbRutaReparto> obtenerRutasReparto(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        return tbRutaRepartoFacadeLocal.buscaRutasReparto(s, idProvincia, idDistrito, idSectorComercial);
    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia, Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
        return tbRutaLecturaFacadeLocal.buscaRutasLecturaRutaIniRutaFinal(s, idProvincia, idDistrito, idCorrRutaIni, idCorrRutaFin);
    }

    public TbRutaRepartoFacadeLocal getTbRutaRepartoFacadeLocal() {
        return tbRutaRepartoFacadeLocal;
    }

    public void setTbRutaRepartoFacadeLocal(TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal) {
        this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
    }

    //<editor-fold defaultstate="collapsed" desc="set&get">
    public void setTbSecuenciaLecturaFacadeLocal(TbSecuenciaLecturaFacadeLocal tbSecuenciaLecturaFacadeLocal) {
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

    public void setTbHistoricoLecturasTFacadeLocal(TbHistoricoLecturasTFacadeLocal tbHistoricoLecturasTFacadeLocal) {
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

    public void setTbTipoObservacionFacadeLocal(TbTipoObservacionFacadeLocal tbTipoObservacionFacadeLocal) {
        this.tbTipoObservacionFacadeLocal = tbTipoObservacionFacadeLocal;
    }

    public TbRutaAvanceMedicionFacadeLocal getTbRutaAvanceMedicionFacadeLocal() {
        return tbRutaAvanceMedicionFacadeLocal;
    }

    public void setTbRutaAvanceMedicionFacadeLocal(TbRutaAvanceMedicionFacadeLocal tbRutaAvanceMedicionFacadeLocal) {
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

    public void setTbFileExcelPadronLecturasFacadeLocal(TbFileExcelPadronLecturasFacadeLocal tbFileExcelPadronLecturasFacadeLocal) {
        this.tbFileExcelPadronLecturasFacadeLocal = tbFileExcelPadronLecturasFacadeLocal;
    }

    //</editor-fold>
    @Override
    public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        return tbRutaAvanceMedicionFacadeLocal.buscarTbRutaAvanceMedicion(s, tbRutaAvanceMedicionPK);
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        return tbRutaAvanceMedicionFacadeLocal.buscarTbRutasAvanceMedicion(s, tbRutaAvanceMedicionPK);
    }

    @Override
    public void cerrarCicloAvanceMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) {
        Transaction transaccion = null;
        try {
            Date now = Calendar.getInstance().getTime();
            TbCicloMedicion cicloMedicion = (TbCicloMedicion) s.get(TbCicloMedicion.class, tbCicloMedicionPK);
            cicloMedicion.setFlagCierre(Boolean.TRUE);
            cicloMedicion.setIdUsuarioCierre(this.servicioUsuario.getDniUsuario());
            cicloMedicion.setFecCierre(now);
            s.update(cicloMedicion);
            TbPeriodoEstadoDistritoPK pk = new TbPeriodoEstadoDistritoPK(tbCicloMedicionPK.getIdPeriodoAnio(), tbCicloMedicionPK.getIdPeriodoMes(), tbCicloMedicionPK.getIdProvinciaCiclo(), tbCicloMedicionPK.getIdDistritoCiclo(), tbCicloMedicionPK.getIdCiclo());
            TbPeriodoEstadoDistrito estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, pk);
            if (estadoDistrito == null) {
                TbPeriodoEstadoDistrito obj = new TbPeriodoEstadoDistrito(pk);
                s.save(obj);
                s.flush();
                estadoDistrito = obj;
            }
            estadoDistrito.setIdEstadoTomaLecturas(Parametro.idEstadoTomaLecturas_PADRON_GENERADO.getInt()); //3);
            estadoDistrito.setIdEstadoConsumos(Parametro.idEstadoConsumos_SIN_GENERAR_CONSUMOS.getInt()); //1);
            estadoDistrito.setIdEstadoCortes(Parametro.idEstadoCortes_SIN_INICIO_CORTES.getInt()); //1);
            estadoDistrito.setIdEstadoFacturacion(Parametro.idEstadoFacturacion_SIN_GENERAR_FACTURACION.getInt()); //1);
            estadoDistrito.setIdEstadoPrefacturacion(Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()); //1);
            estadoDistrito.setPorcentajeAvanceProceso(0);
            s.update(estadoDistrito);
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
    public TbCicloMedicion buscarTbCicloMedicion(Session s, int periodoAnio, int periodoMes, int idProvincia, int idDistrito, int idCiclo) throws Exception {
        TbCicloMedicion tbCicloMedicion = null;
        tbCicloMedicion = tbCicloMedicionFacadeLocal.buscarTbCicloMedicion(s, periodoAnio, periodoMes, idProvincia, idDistrito, idCiclo);
        return tbCicloMedicion;
    }

    @Override
    public int buscarCantidadPadronLecturas(Session s, int idProvincia, int idDistrito, int periodoAnio, int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception {
        int c = Integer.parseInt(s.createSQLQuery("select count(*) from sp_me_getemisionpadronlecturas(?,?,?,?,?,?,?)").setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, periodoAnio).setInteger(3, periodoMes).setInteger(4, idSector).setInteger(5, numRuta).setInteger(6, id_ciclo).uniqueResult().toString());
        return c;
    }

    @Override
    public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(Session s, int anio, int mes, int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception {
        List<me_TableBeanBinding_ConsultarConsumos> lista = null;
        lista = s.getNamedQuery("me_TableBeanBinding_ConsultarConsumos.getConsumos").setInteger(0, anio).setInteger(1, mes).setInteger(2, idProvincia).setInteger(3, idDistrito).setInteger(4, idSector).setInteger(5, idCiclo).list();
        return lista;
    }

    @Override
    public boolean guardarTbFileExcelPadronLecturas(Session s, TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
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
    public boolean registrarTbFileExcelPadronLecturas(Session s, TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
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
    public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Session s, Long idArchivo) throws RuntimeException {
        TbFileExcelPadronLecturas tbFileExcelPadronLecturas = null;
        tbFileExcelPadronLecturas = this.tbFileExcelPadronLecturasFacadeLocal.find(s, idArchivo);
        return tbFileExcelPadronLecturas;
    }

    @Override
    public void guardarTbNotificacionInspeccion(Session s, TbNotificacionInspeccion notificacionInspeccion) throws Exception {
        String usuario = servicioUsuario.getDniUsuario();
        notificacionInspeccion.setIdUsuario(usuario);
        s.save(notificacionInspeccion);
        s.flush();
    }

    @Override
    public TbNotificacionInspeccion buscarTbNotificacion(Session s, Long num_notificacion) throws Exception {
        return (TbNotificacionInspeccion) s.get(TbNotificacionInspeccion.class, num_notificacion);

    }

    @Override
    public void actualizarTbNotificacionInspeccion(Session s, TbNotificacionInspeccion notificacionInspeccion) throws Exception {
        s.update(notificacionInspeccion);
        s.flush();
    }

    @Override
    public TbHistoricoLecturas buscarHistoricoLecturas(Session s, Long idHistorico) throws RuntimeException {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        tbHistoricoLecturas = this.tbHistoricoLecturasTFacadeLocal.find(s, idHistorico);
        return tbHistoricoLecturas;
    }

    @Override
    public void actualizarAvanceRutasPorPadron(Session s, List<TbHistoricoLecturas> historicos, TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws RuntimeException {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            for (TbHistoricoLecturas tbHistoricoLecturas : historicos) {
                s.update(tbHistoricoLecturas);

                TbAccion tbAccion = new TbAccion();
                tbAccion.setFechaRegistro(tbHistoricoLecturas.getFechaLectura());
                tbAccion.setIdProvincia(tbHistoricoLecturas.getTbSuministro().getIdProvincia());
                tbAccion.setIdDistrito(tbHistoricoLecturas.getTbSuministro().getIdDistrito());
                tbAccion.setIdCiclo(tbHistoricoLecturas.getTbSuministro().getTbCiclo().getTbCicloPK().getIdCiclo());
                tbAccion.setIdPeriodoAnio(tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio());
                tbAccion.setIdPeriodoMes(tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes());
                tbAccion.setIdUsuario(servicioUsuario.getDniUsuario());
                tbAccion.setFechaEnvio(tbHistoricoLecturas.getFechaLectura());
                tbAccion.setCantidad(1);
                tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
                tbAccion.setIdTipoServiceT(Parametro.IdTipoServiceT_CONTRATISTA.getVal());

                TbAccionCliente tbAccionCliente = new TbAccionCliente();
                tbAccionCliente.setTbSuministro(tbHistoricoLecturas.getTbSuministro());
                tbAccionCliente.setDireccion(tbHistoricoLecturas.getTbSuministro().getDireccionPredio());
                tbAccionCliente.setNombreCliente(tbHistoricoLecturas.getTbSuministro().getNombreTitularSuministro());
                tbAccionCliente.setIdMedidor(tbHistoricoLecturas.getIdMedidor());
                tbAccionCliente.setTbAccion(tbAccion);

                TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = (TbTipoClasificacionAccionArea) s.createQuery("from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.idAreaT =? and o.tbTipoClasificacionAccionAreaPK.codTipoAccion =? and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='GR'").setInteger(0, Parametro.IdAreaCas_Medicion.getInt()).setInteger(1, Parametro.IdTipoAccion_LecturaMedidor.getInt()).uniqueResult();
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
                // Tiene observación
                TbMedicionCodigos tbMedicionCodigos = null;
                if (tbHistoricoLecturas.getIdTipoObservacionT() != null && !tbHistoricoLecturas.getIdTipoObservacionT().equals(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal())) { //"-1")) {
                    tbMedicionCodigos = (TbMedicionCodigos) s.getNamedQuery("TbMedicionCodigos.findById").setInteger("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoObservacionT())).uniqueResult();
                    if (tbMedicionCodigos != null) {
                        if(!tbMedicionCodigos.getFlagHabilitado()){
                            throw new RuntimeException("OBSERVACIÓN N° "+tbMedicionCodigos.getId()+" - "+tbMedicionCodigos.getDescripcion().toUpperCase()+" SE ENCUENTRA DESHABILITADA");
                        }
                        if(tbMedicionCodigos.getCodigoCas() != null){
                            TbTipoObservacion tbTipoObservacion = (TbTipoObservacion) s.getNamedQuery("TbTipoObservacion.findByCodTipoObservacion").setString("codTipoObservacion", tbMedicionCodigos.getCodigoCas()).uniqueResult();
                            tbResultados.setTbTipoObservacion(tbTipoObservacion);
                        }
                    }
                }
                tbMedicionCodigos = null;
                // Tiene Impedimento
                if (tbHistoricoLecturas.getIdTipoImpedimentoT() != null && !tbHistoricoLecturas.getIdTipoImpedimentoT().equals(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal())) { //"-1")) {
                    tbMedicionCodigos = (TbMedicionCodigos) s.getNamedQuery("TbMedicionCodigos.findById").setInteger("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoImpedimentoT())).uniqueResult();
                    if (tbMedicionCodigos != null) {
                        if(!tbMedicionCodigos.getFlagHabilitado()){
                            throw new RuntimeException("IMPEDIMENTO N° "+tbMedicionCodigos.getId()+" - "+tbMedicionCodigos.getDescripcion().toUpperCase()+" SE ENCUENTRA DESHABILITADO");
                        }
                        if(tbMedicionCodigos.getCodigoCas() != null){
                            TbTipoObservacion tbTipoObservacion = (TbTipoObservacion) s.getNamedQuery("TbTipoObservacion.findByCodTipoObservacion").setString("codTipoObservacion", tbMedicionCodigos.getCodigoCas()).uniqueResult();
                            tbResultados.setTbTipoObservacion(tbTipoObservacion);
                            tbResultados.setFlagEjecutada(Boolean.FALSE);
                        }
                    }
                }
                tbResultados.setIdAccion(tbAccion.getIdAccion());
                tbResultados.setTbAccion(tbAccion);
                s.persist(tbResultados);
            }
            s.update(tbFileExcelPadronLecturas);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public void actualizarRutaAvanceMedicion(Session s, TbRutaAvanceMedicion rutaAvanceMedicion) throws RuntimeException {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.update(rutaAvanceMedicion);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public void eliminarTemporalesPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo, int id_sector, int anio, int mes) throws RuntimeException {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            List<TbFileExcelPadronLecturas> lista = s.createQuery("from TbFileExcelPadronLecturas as o where o.idProvincia=? and o.idDistrito=? and "
                    + "o.idCiclo=? and o.idSector=? and o.anio=? and o.mes=? and o.flagProcesado=false")
                    .setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo).
                    setInteger(3, id_sector).setInteger(4, anio).setInteger(5, mes).list();
            for (TbFileExcelPadronLecturas tbFileExcelPadronLecturas : lista) {
                s.delete(tbFileExcelPadronLecturas);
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
    public TbRutaLectura buscarRutaLecturaAsignadaSuministro(Session s, Long num_inscripcion) throws RuntimeException {
        TbRutaLectura rutaLectura = null;
        TbSecuenciaLectura secuenciaLectura = (TbSecuenciaLectura) s.createQuery("from TbSecuenciaLectura as o where o.tbSecuenciaLecturaPK.numInscripcion=?").setLong(0, num_inscripcion).uniqueResult();
        rutaLectura = secuenciaLectura.getTbRutaLectura();
        return rutaLectura;
    }

    @Override
    public List<TbRutaLectura> buscaRutaLecturaHabilitadas(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        return this.tbRutaLecturaFacadeLocal.buscaRutasLecturaHabilitadas(s, idProvincia, idDistrito);
    }

    @Override
    public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo, int id_sector, int idTipoListaCriticas) throws HibernateException {
        List<me_TableBeanBinding_EmitirCriticasPadronLecturas> lista = null;
        try {
            Query consulta = s.getNamedQuery("me_TableBeanBinding_EmitirCriticasPadronLecturas.getEmisionCriticasPadronLecturas")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setInteger(6, id_ruta)
                    .setInteger(7, idTipoListaCriticas);
            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public Integer obtenerCantidadSuministros_SinSecuenciaLectura(Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
        Integer numSuministrosSinSecuenciaLectura = null;
        try {
            Query q1 = s.createSQLQuery("select cast(count(*)as int) from sp_me_suministros_sinSecuencia_lectura(?,?,?);")
                    .setInteger(0, id_provincia)
                    .setInteger(1, id_distrito)
                    .setInteger(2, id_ciclo);
            numSuministrosSinSecuenciaLectura = (Integer) q1.uniqueResult();
        } catch (HibernateException e) {
            throw e;
        }
        return numSuministrosSinSecuenciaLectura;
    }

    @Override
    public Integer obtenerCantidadSuministros_SinSecuenciaReparto(Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
        Integer numSuministrosSinSecuenciaLectura = null;
        try {
            Query q1 = s.createSQLQuery("select cast(count(*)as int) from sp_fa_suministros_sinSecuencia_reparto(?,?,?);").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo);
            numSuministrosSinSecuenciaLectura = (Integer) q1.uniqueResult();
        } catch (HibernateException e) {
            throw e;
        }
        return numSuministrosSinSecuenciaLectura;
    }

    @Override
    public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {

        List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> lista = null;
        try {

            Query consulta = s.getNamedQuery("me_TableBeanBinding_SuministrosSinSecuenciaReparto.getSuminSinSecReparto").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_ciclo);
            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public TbParametrosCriticasDefault buscarParametrosCriticasDefault(Session s, TbParametrosCriticasDefaultPK tpcdpk) throws Exception {
        TbParametrosCriticasDefault tbParametrosCriticasDefault = null;
        try {
            tbParametrosCriticasDefault = tbParametrosCriticasDefaultFacadeLocal.find(s, tpcdpk);

        } catch (Exception ex) {
            throw ex;
        }
        return tbParametrosCriticasDefault;
    }

    @Override
    public boolean eliminarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd) throws Exception {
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
    public boolean actualizarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd) throws Exception {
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
    public boolean guardarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd) throws Exception {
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
    public String generarVolumenPromedioSuministro(Session session, long num_inscripcion, int anio, int mes) throws Exception {
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = session.connection();
            cs = cn.prepareCall("{ call sp_med_actualizar_vol_promedio_a_suministro( ?,?,?,?) }");
            cs.setLong(1, num_inscripcion);
            cs.setInt(2, anio);
            cs.setInt(3, mes);
            cs.registerOutParameter(4, java.sql.Types.VARCHAR);
            cs.execute();
            ban = cs.getString(4);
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
    public boolean generacionPreConsumosUsuariosConMedicion(Session s, final int id_provincia, final int id_distrito, final int id_ciclo, final int anio, final int mes, int id_ruta, String usuario_responsable) throws Exception {
        boolean exito = Boolean.TRUE;
        Transaction tx = s.beginTransaction();
        TbPeriodo periodo = periodoFacadeLocal.buscarPeriodo(s, anio, mes, false);
        tx.begin();
        int cantidad_avance_registros = 0;
        int cantidad_total_registros = 0;
        String Nombre_Distrito = "";
        String Nombre_Provincia = "";
        int consumo_redondeado = 0;
        Double num;
        Double exceso;
        TbPeriodoEstadoDistrito estadoDistrito = null;
        //---------------------------Proc Negocio-----------------------------
        // 1.Dif Lect,2 Prom Cons,3.Cons Asignad,4.Consu Minimo,
        //--------------------------------------------------------
        try {
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(periodo.getTbPeriodoPK().getIdPeriodoAnio(), periodo.getTbPeriodoPK().getIdPeriodoMes(), id_provincia, id_distrito, id_ciclo));
            estadoDistrito.setPorcentajeAvanceProceso(1);
            s.update(estadoDistrito);
            s.flush();
            tx.commit();
            tx.begin();
            verlog.info("CARGANDO DATOS PREVIOS DE PRECONSUMOS");
            Query q = s.getNamedQuery("me_TableBeanBinding_Suministros_para_Consumos.getDataSuministrosConsumos").setInteger(0, id_provincia)
                    .setInteger(1, id_distrito).setInteger(2, id_ciclo).setInteger(3, anio).setInteger(4, mes).setInteger(5, id_ruta);
            List<me_TableBeanBinding_Suministros_para_Consumos> lista = q.list();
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
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, lectura.getNum_inscrip());
                cantidad_avance_registros++;
                verlog.debug("suministro.getNumInscripcion(): " + suministro.getNumInscripcion());
                numInscripcionAEvaluar = suministro.getNumInscripcion();
                Integer cantidadUnidadesUsoDelsuministro = lectura.getCantidadUnidadesUsoSuministro();
                TbHistoricoPreconsumos tbPreConsumo = new TbHistoricoPreconsumos();
                switch (lectura.getId_origen_lect()) {
                    case 10: {
                        if (lectura.getLect_anterior() == null) { // NO TIENE LECTURA ANTERIOR........
                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                            tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                            tbPreConsumo.setIdPuntoQuiebre(28);
                        } else {
                            int dif_lecturas = lectura.getLect_actual() - lectura.getLect_anterior();
                            System.out.println("dif_lecturas: " + dif_lecturas);
                            if (dif_lecturas >= 0) {
                                if (lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt() || lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL.getInt()) {// ke tenga medicion normal o medicion inicial
                                    if (lectura.getId_servicio_generado() >= Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt() && lectura.getId_servicio_generado() <= Parametro.IdTipoServicioT_AGUA.getInt()) { // TIENE SERVICIO DE AGUA Y DESAGÜE O SÓLO AGUA
                                        if (lectura.getDias() == null) {
                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbPreConsumo.setIdPuntoQuiebre(27);
                                        } else if (lectura.getDias() >= Parametro.idDiaLecturaMedidor_MINIMO.getInt() && lectura.getDias() <= Parametro.idDiaLecturaMedidor_MAXIMO.getInt()) {//Si Cumple los N° de Dias establecidos por Norma 
                                            if (lectura.getId_medidor_act().equals(lectura.getId_medidor_ant())) {
                                                if (lectura.getNum_unid_uso() != null) {//tipos diferentes de multifamiliar
                                                    if (lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_I.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_II.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_SOCIAL.getInt()) {//Dom I,Dom II,Social
                                                        if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORÍA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbPreConsumo.setIdPuntoQuiebre(36);
                                                        } else if (!lectura.getFlag_gradualidad()) {
                                                            //Si  no cumple con Gradualidad
                                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbPreConsumo.setIdPuntoQuiebre(1);
                                                        } else {//Aplica el Mes de Gradualidad 
                                                            switch (lectura.getMeses_instalacion()) {
                                                                case 0:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbPreConsumo.setIdPuntoQuiebre(2);
                                                                    } else {
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbPreConsumo.setIdPuntoQuiebre(3);
                                                                    }
                                                                    tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    break;
                                                                case 1:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbPreConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbPreConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbPreConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbPreConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    */
                                                                    break;
                                                                default:
                                                                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                    tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                    tbPreConsumo.setIdPuntoQuiebre(4);
                                                                    break;
                                                            }
                                                        }
                                                    } else {//Categorias No Residenciales
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbPreConsumo.setIdPuntoQuiebre(5);
                                                    }
                                                } else {
                                                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                    tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                    tbPreConsumo.setIdPuntoQuiebre(6);

                                                }
                                                // VER SI LECTURA ANTERIOR TIENE IMPEDIMENTO
                                                if (lectura.getId_impedimento_mes_anterior() > -1) {
                                                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                    tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                    tbPreConsumo.setIdPuntoQuiebre(26);
                                                }

                                            } else {// MEDIDOR ACTUAL ES DIFERENTE AL ANTERIOR
                                                /* 
                                                 * En caso se diera el retiro y la instalacion de nuevo medidor de una mes a otro. y se hayan registrado por toma de lecturas cada una 
                                                 * de las lecturas de cada medidor y marcadas como lecturas finales.====>Se impondra como consumo el consumo promedio 
                                                 */
                                                //tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                //tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().intValue());
                                                //agrege esto por ke en un caso de prueba , la instalacion inicial cumplia 
                                                Integer decision = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                        .setLong(0, lectura.getNum_inscrip())
                                                        .setInteger(1, lectura.getDias())
                                                        .setString(2, lectura.getId_medidor_act())
                                                        .setString(3, lectura.getId_medidor_ant())
                                                        .uniqueResult().toString());
                                                switch (decision) {
                                                    case 1: {
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbPreConsumo.setIdPuntoQuiebre(7);
                                                    }
                                                    break;
                                                    case 2: {
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                        tbPreConsumo.setIdPuntoQuiebre(8);
                                                    }
                                                    break;
                                                    case 3: {
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                        tbPreConsumo.setIdPuntoQuiebre(9);
                                                    }
                                                    break;
                                                }
                                            }

                                            //abajo
                                        } else // NO ESTÁ EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                                        /*
                                             * 1:si es usuario nuevo con medidor nuevo;el consumo es lo medido
                                             * 2:si ya es usuario y recien se le pone medidor y nunka a tenido medidor o ya tiene con mas de 12 meses con consumo igual a promedio , el consumo es igual al asignado ,
                                             * 3:Si  en caso no hayan pasado los 12 meses sin medidor (con Retiro Definitivo)el consumo es igual a promedio
                                         */ //Integer decision = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?);").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).uniqueResult().toString());
                                        if (lectura.getId_impedimento_mes_anterior() > -1) { // TIENE IMPEDIMENTO
                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbPreConsumo.setIdPuntoQuiebre(29);
                                        } else {
                                            Object o = s.createSQLQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                    .setLong(0, lectura.getNum_inscrip())
                                                    .setInteger(1, lectura.getDias())
                                                    .setString(2, lectura.getId_medidor_act())
                                                    .setString(3, lectura.getId_medidor_ant())
                                                    .uniqueResult();
                                            Integer decision = Integer.parseInt(o.toString());

                                            switch (decision) {
                                                case 1: {
                                                    if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORÍA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbPreConsumo.setIdPuntoQuiebre(37);
                                                    } else if (!lectura.getFlag_gradualidad()) {
                                                        //Si  no cumple con Gradualidad
                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbPreConsumo.setIdPuntoQuiebre(10);
                                                    } else {//Aplica el Mes de Gradualidad 
                                                        switch (lectura.getMeses_instalacion()) {
                                                            case 0:
                                                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                tbPreConsumo.setIdPuntoQuiebre(30);
                                                                tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                break;
                                                            case 1:
                                                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                tbPreConsumo.setIdPuntoQuiebre(35);
                                                                tbPreConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbPreConsumo.setIdPuntoQuiebre(35);
                                                                    } else {
                                                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbPreConsumo.setIdPuntoQuiebre(36);
                                                                    }
                                                                */
                                                                break;
                                                            default:
                                                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                tbPreConsumo.setConsumoAguaReal(dif_lecturas);
                                                                tbPreConsumo.setIdPuntoQuiebre(32);
                                                                break;
                                                        }
                                                    }
                                                }
                                                break;
                                                case 2: {
                                                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                    tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                    tbPreConsumo.setIdPuntoQuiebre(11);
                                                }
                                                break;
                                                case 3: {
                                                    tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                    tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                    tbPreConsumo.setIdPuntoQuiebre(12);
                                                }
                                                break;
                                            }
                                        }// FIN DE NO ESTÁ EN EL RANGO DE DÍAS VÁLIDOS DE LECTURA
                                    }// FIN TIENE SERVICIO DE AGUA Y DESAGÜE O SÓLO AGUA
                                    if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_DESAGUE.getInt()) {
                                        tbPreConsumo.setConsumoAguaFacturable(0);
                                        tbPreConsumo.setConsumoAguaDiferencial(0);
                                        tbPreConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
                                        tbPreConsumo.setConsumoAguaReal(0);
                                        tbPreConsumo.setConsumoDesague(lectura.getConsumo_solo_desague());
                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                        tbPreConsumo.setIdPuntoQuiebre(13);

                                    }
                                    /* if (lectura.getId_servicio_generado() == 2) {
                                    tbConsumo.setConsumoDesague(0);
                                    }*/
                                    if (lectura.getNum_inspeccion() != null) {//SI lectura fue enviada a inspeccion.
                                        if (lectura.getFlag_insp_ejecutada()) {
                                            if (lectura.getFlag_exite_fugas()) {
                                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                tbPreConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                                tbPreConsumo.setIdPuntoQuiebre(14);
                                            } else {
                                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                tbPreConsumo.setIdPuntoQuiebre(15);
                                            }

                                        } else if (lectura.getFlag_eps_culpable()) {
                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbPreConsumo.setIdPuntoQuiebre(16);
                                        } else {
                                            tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                            tbPreConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                            tbPreConsumo.setIdPuntoQuiebre(17);
                                        }

                                    }

                                } else { // NO ES MEDICION INICIAL O NORMAL
                                    Integer nro_meses_con_impedimento = Integer.parseInt(s.createSQLQuery("select f_med_gen_consumos_nro_meses_con_impedimento(?,?,?)").setLong(0, lectura.getNum_inscrip()).setInteger(1, anio).setInteger(2, mes).uniqueResult().toString());
                                    if (nro_meses_con_impedimento > 12) {
                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());// ya no se divide entre 2:  setScale(0, BigDecimal.ROUND_HALF_UP).intValue()/ 2); el volumen promedio ya viene dividido entre 2 si fuera el caso.
                                        tbPreConsumo.setIdPuntoQuiebre(18);
                                    } else {
                                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                        tbPreConsumo.setIdPuntoQuiebre(19);
                                    }

                                    if (lectura.getId_impedimento_mes_anterior() > -1) {//Supuestamente deberia mandarme una notificacion a la Service
                                        verlog.debug("***ALERTA***:para Nro_Inscripcion" + lectura.getNum_inscrip());
                                        tbPreConsumo.setIdPuntoQuiebre(20);
                                    }

                                }
                            } else { // DIFERENCIA DE LECTURAS < 0
                                tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                tbPreConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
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

//--------- 
                if (tbPreConsumo.getConsumoAguaReal() > -1) {
                    System.out.println("Suministro: " + lectura.getNum_inscrip() + "****tbPreConsumo.getIdOrigenConsumoT()-tbPreConsumo.getIdPuntoQuiebre(): " + tbPreConsumo.getIdOrigenConsumoT() + "-" + tbPreConsumo.getIdPuntoQuiebre());
                    if (tbPreConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {
                        tbPreConsumo.setIdTipoVolumenPromedioT(suministro.getIdTipoVolumenPromedioT());
                    }
                } else if (tbPreConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())) {//-1 se daria ke el consumo es el promedio;pero no tiene promedio
                    if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO
                        tbPreConsumo.setConsumoAguaReal(lectura.getVol_asig());
                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                        tbPreConsumo.setIdPuntoQuiebre(tbPreConsumo.getIdPuntoQuiebre() * 10);
                    }

                }

                if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO

                    if (suministro.getVolumenPendiente() > 0) {
                        tbPreConsumo.setConsumoAguaReal(tbPreConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente());
                    }
                    
                    if (tbPreConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Asignado.getVal())) { // NO SE CONSIDERA PRORRATEO DE LA UNIDAD DE USO, TIENE QUE SER EL 100%
                        double prorrateoTotal = 100.0;
                        if (lectura.getId_tipo_suministro() == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt()) {
                            prorrateoTotal = lectura.getProrrateo();
                        }
                        num = ((double) tbPreConsumo.getConsumoAguaReal() * prorrateoTotal) / 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
//                        exceso = (((double) tbPreConsumo.getConsumoAguaReal() * prorrateoTotal) * 100 / 100) % 100;
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){
                            cantidadUnidadesUsoAux = 1;
                        }
                    } else {
                        num = tbPreConsumo.getConsumoAguaReal() * lectura.getProrrateo() / 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){//SON DIFERENTES SUMINISTRO ANTERIOR CON SUMINISTRO A EVALUAR
                            consumoRestante = tbPreConsumo.getConsumoAguaReal();
                            cantidadUnidadesUsoAux = 1;
                        }else{
                            if(consumoRestante >= 0){
                                if(cantidadUnidadesUsoAux == cantidadUnidadesUsoDelsuministro){//ÚLTIMA UNIDAD DE USO DEL SUMINISTRO A EVALUAR
                                    consumo_redondeado = consumoRestante;
                                }else{
                                    if(consumoRestante < consumo_redondeado){
                                        consumo_redondeado = consumoRestante;
                                    }
                                }
                            }
                            
                        }
//                        exceso = (tbPreConsumo.getConsumoAguaReal() * lectura.getProrrateo() * 100 / 100) % 100;
                    }
//                    if (exceso >= 50) {
//                        consumo_redondeado = consumo_redondeado + 1;
//                    }

                    if (suministro.getVolumenPendiente() > 0) {
                        if (num < 0) {
//                            suministro.setVolumenPendiente(-tbConsumo.getConsumoAguaReal());
                            tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
                            tbPreConsumo.setConsumoAguaFacturable(0);
                            tbPreConsumo.setConsumoAguaDiferencial(-tbPreConsumo.getConsumoAguaReal());
                            tbPreConsumo.setConsumoDesague(0);

                        } else {
//                            suministro.setVolumenPendiente(0);
                            tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
                            tbPreConsumo.setConsumoAguaFacturable(tbPreConsumo.getConsumoAguaReal());
                            tbPreConsumo.setConsumoAguaDiferencial(tbPreConsumo.getConsumoAguaFacturable() - tbPreConsumo.getConsumoAguaReal());
                            if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                                tbPreConsumo.setConsumoDesague(tbPreConsumo.getConsumoAguaReal());
                            }
                        }
//                        s.update(suministro);
                        tbPreConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
                        tbPreConsumo.setIdPuntoQuiebre(23);

                    } else {
                        tbPreConsumo.setConsumoAguaReal(consumo_redondeado);
                        tbPreConsumo.setConsumoAguaFacturable(tbPreConsumo.getConsumoAguaReal());
                        tbPreConsumo.setConsumoAguaDiferencial(tbPreConsumo.getConsumoAguaFacturable() - tbPreConsumo.getConsumoAguaReal());
                        if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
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
                        tbPreConsumo.setTbHistoricoLecturas(new TbHistoricoLecturas(lectura.getNum_hist_lect()));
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
                    s.save(tbPreConsumo);
                }

                bloques++;
                if (bloques > 800) {
                    int porc = (cantidad_avance_registros * 100) / cantidad_total_registros;
                    estadoDistrito.setPorcentajeAvanceProceso(porc);
                    s.update(estadoDistrito);
                    verlog.info("Porc:" + porc);
                    s.flush();
                    s.clear();
                    bloques = 0;

                    tx.commit();
                    tx.begin();
                }
                //VARIABLES DE AYUDA PARA CONSUMO RESTANTE, GUARDAR SUMINISTRO EVALUADO Y CANTIDAD UNIDADES DE USO AUX
                consumoRestante = consumoRestante - consumo_redondeado;
                numInscripcionAnte = numInscripcionAEvaluar;
                cantidadUnidadesUsoAux ++;
            }//********************************FIN FOR**************************
            //**************************************INSERTANDO LOS RESTANTES PRECONSUMOS GENERADOS**************************
            if (bloques > 0) {
                s.flush();
                s.clear();
                tx.commit();
                tx.begin();
            }
            //**************************************INSERTANDO LOS PRECONSUMOS A LOS SUMINISTROS SIN MEDICIÓN**************************
            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                  //  System.out.println("antes *********call sp_med_gene_preconsu_sumi_no_presentes_padron_lecturas");
                    CallableStatement cs = cn.prepareCall("{ call sp_med_gene_preconsu_sumi_no_presentes_padron_lecturas(?,?,?,?,?)}");
                    cs.setInt(1, anio);
                    cs.setInt(2, mes);
                    cs.setInt(3, id_provincia);
                    cs.setInt(4, id_distrito);
                    cs.setInt(5, id_ciclo);
                    cs.execute();
                    cs.close();
                    System.out.println("antes *********call f_med_gen_preconsumos_por_area_comun");
                    cs = cn.prepareCall("{ call f_med_gen_preconsumos_por_area_comun(?,?,?,?,?)}");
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
            estadoDistrito.setFechaGeneracionPreconsumos(fechaGeneracionPreconsumos);
            s.update(estadoDistrito);
            TbDistrito distrito = (TbDistrito) s.get(TbDistrito.class, new TbDistritoPK(id_provincia, id_distrito));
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
            s.update(estadoDistrito);
            s.flush();
            s.close();
            throw e;
        }
        return exito;
    }

    @Override
    public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, boolean rutasCerradas) throws HibernateException {
        List<me_TableBeanBinding_Rutas_Lectura> lista = null;
        try {
            Query consulta = s.getNamedQuery("me_TableBeanBinding_Rutas_Lectura.getRutasLecturaAvanceMedicion")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setBoolean(6, rutasCerradas);

            lista = consulta.list();
        } catch (HibernateException e) {
            throw e;
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(Session s, int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception {
        List<me_TableBeanBinding_DataPadronLecturasWS> listaDataPadronLecturasWS = null;
        Query q = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturasWS.getDataPadronLecturasWS")
                .setInteger(0, idProvincia)
                .setInteger(1, idDistrito)
                .setInteger(2, anio)
                .setInteger(3, mes)
                .setInteger(4, numRuta)
                .setInteger(5, idCiclo);
        listaDataPadronLecturasWS = q.list();
        return listaDataPadronLecturasWS;
    }

    @Override
    public DataInformeConsumoAtipico buscarDataParaInformeConsumoAtipicoOficio(Session s, Long numInscripcion, Integer mes, Integer anio) throws RuntimeException {
        DataInformeConsumoAtipico dataInformeConsumoAtipico = null;
        List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico = null;
        try {
            //Buscamos Data
            dataInformeConsumoAtipico = (DataInformeConsumoAtipico) s.createSQLQuery("SELECT * FROM sp_med_buscar_data_para_informe_consumo_atipico(?,?,?)")/*SPBDCA001*/ //Data Previa al Registro de Identificacion
                    .setLong(0, numInscripcion)
                    .setInteger(1, mes)
                    .setInteger(2, anio)
                    .setResultTransformer(Transformers.aliasToBean(DataInformeConsumoAtipico.class)).uniqueResult();
            if (dataInformeConsumoAtipico == null) {
                throw new RuntimeException("NO SE ENCONTRÓ INFORMACIÓN DE CONSUMO ATÍPICO DEL SUMINISTRO N° " + numInscripcion + " EN EL PERÍODO " + mes + " " + anio);
            }
            //Buscamos 12 meses Historico Consumos
            listaDataHistoricoConsumoAtipico = s.createSQLQuery("SELECT * FROM sp_med_historico_ultimos_doce_meses(?,?,?)")
                    .setLong(0, numInscripcion)
                    .setInteger(1, mes)
                    .setInteger(2, anio)
                    .setResultTransformer(Transformers.aliasToBean(DataHistoricoConsumoAtipico.class)).list();
            dataInformeConsumoAtipico.setListaDataHistoricoConsumoAtipico(listaDataHistoricoConsumoAtipico);
        } catch (RuntimeException e) {
            throw e;
        }
        return dataInformeConsumoAtipico;
    }
    
    @Override
    public DataInformeConsumoAtipico buscarDataDeInformeConsumoAtipicoOficio(Session s, Long numInscripcion, Integer mes, Integer anio) throws RuntimeException {
        DataInformeConsumoAtipico dataInformeConsumoAtipico = null;
        List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico = null;
        try {
            //Buscamos Data
            dataInformeConsumoAtipico = (DataInformeConsumoAtipico) s.createSQLQuery("SELECT * FROM sp_med_buscar_data_de_informe_consumo_atipico(?,?,?)")/*SPBDCA001*/ //Data Previa al Registro de Identificacion
                    .setLong(0, numInscripcion)
                    .setInteger(1, mes)
                    .setInteger(2, anio)
                    .setResultTransformer(Transformers.aliasToBean(DataInformeConsumoAtipico.class)).uniqueResult();
            if (dataInformeConsumoAtipico == null) {
                throw new RuntimeException("NO SE ENCONTRÓ INFORMACIÓN DE CONSUMO ATÍPICO DEL SUMINISTRO N° " + numInscripcion + " EN EL PERÍODO " + mes + " " + anio);
            }
            //Buscamos 12 meses Historico Consumos
            listaDataHistoricoConsumoAtipico = s.createSQLQuery("SELECT * FROM sp_med_historico_ultimos_doce_meses(?,?,?)")
                    .setLong(0, numInscripcion)
                    .setInteger(1, mes)
                    .setInteger(2, anio)
                    .setResultTransformer(Transformers.aliasToBean(DataHistoricoConsumoAtipico.class)).list();
            dataInformeConsumoAtipico.setListaDataHistoricoConsumoAtipico(listaDataHistoricoConsumoAtipico);
        } catch (RuntimeException e) {
            throw e;
        }
        return dataInformeConsumoAtipico;
    }
    
    @Override
    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(Session s, int anio, int mes, Long numInscripcion) throws Exception {
        me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar = null;
        Query q = s.getNamedQuery("me_TableBeanBinding_DataLecturaAnteriorParaCriticar.getDataLecturaAnteriorParaCriticar")
                .setInteger(0, anio)
                .setInteger(1, mes)
                .setLong(2, numInscripcion);
        meAnteriorParaCriticar = (me_TableBeanBinding_DataLecturaAnteriorParaCriticar)q.uniqueResult();
        return meAnteriorParaCriticar;
    }
    
    @Override
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(Session s, int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception {
        me_TableBeanBinding_DataPadronLecturasWS infoSuministrosParaSubirLecturasWS = null;
        Query q = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministrosParaSubirLecturasWS")
                .setInteger(0, idProvincia)
                .setInteger(1, idDistrito)
                .setInteger(2, anio)
                .setInteger(3, mes)
                .setInteger(4, numRuta)
                .setInteger(5, idCiclo);
        infoSuministrosParaSubirLecturasWS = (me_TableBeanBinding_DataPadronLecturasWS)q.uniqueResult();
        return infoSuministrosParaSubirLecturasWS;
    }
    
    @Override
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Session s, Long numSuministro, int anio, int mes) throws Exception {
        me_TableBeanBinding_DataPadronLecturasWS infoSuministrosParaSubirLecturasWS = null;
        Query q = s.getNamedQuery("me_TableBeanBinding_DataPadronLecturasWS.getInfoSuministroParaSubirLecturaWS")
                .setLong(0, numSuministro)
                .setInteger(1, anio)
                .setInteger(2, mes);
        infoSuministrosParaSubirLecturasWS = (me_TableBeanBinding_DataPadronLecturasWS)q.uniqueResult();
        return infoSuministrosParaSubirLecturasWS;
    }
    
    @Override
    public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(Session s, String csvData) throws Exception {        
        
        // List<TableBeanBinding_Excel_Suministros> lista = s.getNamedQuery("TableBeanBinding_Excel_Suministros.sp_cargar_datos_suministros_desde_excel").setParameter(0, csvData).list(); // CUANDO SOLO SE MANDABA EN EL EXCEL EL NUMEOR DE INSCRIPCION
        // AHORA SE ENVIA NUM INSCRIPCION Y DNI
        System.out.println("cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura"); 
        Integer codigo = 0; // 1: lista con onbservaciones, 2: lista sin observaciones
        String resultado = (String) s.createSQLQuery("SELECT * FROM sp_cargar_datos_suministros_persona_asignada_desde_excel(?)").setString(0, csvData.substring(0, csvData.length() - 1)).uniqueResult();
        List<TableBeanBinding_Excel_Suministros> lista = new ArrayList<TableBeanBinding_Excel_Suministros>();                
        if (resultado.length()>0){
            String [] arrayListaConCodigo = resultado.split("\\|\\|");                        
            codigo = Integer.parseInt(arrayListaConCodigo[0]);                                
            if(codigo == 1){
                System.out.println("LISTA_SUMINISTROS_OBSERVADOS");
                String [] arraySuministrosObservados = arrayListaConCodigo[1].split(";");
                for (String arraySuministroObservado : arraySuministrosObservados) {
                    String [] suministrosObservado = arraySuministroObservado.split("\\|");                    
                    lista.add(new TableBeanBinding_Excel_Suministros(Long.parseLong(suministrosObservado[0]), suministrosObservado[1], suministrosObservado[2]));
                }
            }   
            else if(codigo == 2){
                System.out.println("LISTA_SUMINISTROS_REGISTRADOS");
                String [] arraySuministrosRegistrados = arrayListaConCodigo[1].split(";");
                for (String arraySuministroRegistrado : arraySuministrosRegistrados) {
                    String [] suministrosObservado = arraySuministroRegistrado.split("\\|");
                    lista.add(new TableBeanBinding_Excel_Suministros(Long.parseLong(suministrosObservado[0]), suministrosObservado[1], suministrosObservado[2], suministrosObservado[3], suministrosObservado[4], suministrosObservado[5], suministrosObservado[6]));
                }
            }                
        }
        System.out.println("lista.size(): " + lista.size());
        return new Object[] {codigo, lista};          
   }
    
    @Override
    public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(Session s, String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception {
            TbSuministrosTomaLecturaPadron tbSuministrosTomaLecturaPadron = (registrarActualizar.equals("1")) ? new TbSuministrosTomaLecturaPadron(Funciones.getSiguienteCorrelativoTabla(s, "TbSuministrosTomaLecturaPadron", "idPadron")) : (TbSuministrosTomaLecturaPadron) s.getNamedQuery("TbSuministrosTomaLecturaPadron.findByIdPadron").setLong("idPadron", idPadron).uniqueResult();        
            TbSuministrosTomaLecturaPadron tbProyectoOtassPadronAnterior = (TbSuministrosTomaLecturaPadron) SerializationUtils.clone(tbSuministrosTomaLecturaPadron);            
            
            List<TbSuministrosTomaLecturaPadron> listaTbSuministrosTomaLecturaPadron = s.getNamedQuery("TbSuministrosTomaLecturaPadron.findByNombrePadron").setString("nombrePadron", nombrePadron).list();
            if(!listaTbSuministrosTomaLecturaPadron.isEmpty()) throw new ExceptionComercial("NOMBRE DE PADRÓN YA EXISTE");
            tbSuministrosTomaLecturaPadron.setNombrePadron(nombrePadron);        
            tbSuministrosTomaLecturaPadron.setIdPersonaAsignada(idPersonaAsignada);
            tbSuministrosTomaLecturaPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());               
            tbSuministrosTomaLecturaPadron.setFechaRegistro(Calendar.getInstance().getTime());        
            tbSuministrosTomaLecturaPadron.setIdProvincia(idProvincia);
            tbSuministrosTomaLecturaPadron.setIdDistrito(idDistrito);
            tbSuministrosTomaLecturaPadron.setFlagHabilitado(Boolean.TRUE);
            s.save(tbSuministrosTomaLecturaPadron); // save: guarda y actualiza
            s.flush();
            int cont = 0;
            for (Object objSuministro : jsonArraySuministros) {
                JSONObject jsonSuministro = (JSONObject) objSuministro;
                System.out.println("jsonSuministro: " + jsonSuministro.toString());                
                TbSuministrosTomaLecturaPadronDetalle tbSuministrosTomaLecturaPadronDetalle = new TbSuministrosTomaLecturaPadronDetalle(Funciones.getSiguienteCorrelativoTabla(s, "TbSuministrosTomaLecturaPadronDetalle", "idPadronDetalle"));
                tbSuministrosTomaLecturaPadronDetalle.setTbSuministrosTomaLecturaPadron(tbSuministrosTomaLecturaPadron);                
                tbSuministrosTomaLecturaPadronDetalle.setNumInscripcion(jsonSuministro.getLong("numInscripcion"));                
                tbSuministrosTomaLecturaPadronDetalle.setIdPersonaAsignada(jsonSuministro.getString("idPersonaAsignada"));                
                s.save(tbSuministrosTomaLecturaPadronDetalle);
                s.flush();
                cont++;
            }
            System.out.println("tbSuministrosTomaLecturaPadron.getIdPadron(): " + tbSuministrosTomaLecturaPadron.getIdPadron());
            tbSuministrosTomaLecturaPadron.setTotalSuministros(cont);
            s.flush(); // SE AGREGA PARA ACTUALIZAR EL TOTAL DE SUMINISTROS
        
            return buscarPadronSuministrosTomaLectura(s, tbSuministrosTomaLecturaPadron.getIdPadron());
    }
    
    @Override
    public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(Session s, Long idPadron) throws Exception {                
        TableBeanBinding_Padron_Suministros_Toma_Lectura tableBeanBinding_Padron_Suministros_Toma_Lectura = (TableBeanBinding_Padron_Suministros_Toma_Lectura) s.getNamedQuery("TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padron_suministros_toma_lectura").setLong(0, idPadron).uniqueResult();
        return tableBeanBinding_Padron_Suministros_Toma_Lectura;          
   }
    
    @Override
    public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(Session s, Integer idProvincia, Integer idDistrito) throws Exception {                        
        List<TableBeanBinding_Padron_Suministros_Toma_Lectura> lista = s.getNamedQuery("TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padrones_suministros_toma_lectura").setInteger(0, idProvincia).setInteger(1, idDistrito).list();
        return lista;        
   }
    
    @Override
    public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(Session s, Long idPadron) throws Exception {                        
        List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> lista = s.getNamedQuery("TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.sp_med_padron_detalles_suministros_toma_lectura").setLong(0, idPadron).list();        
        return lista;        
   }
    
    @Override
    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(Session s, String idPersona) throws Exception {                
        List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = s.getNamedQuery("TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_padron_detalle_asignado_suministros_toma_lectura").setString(0, idPersona).list();
        return lista;        
   }
    
    @Override
    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(Session s, String idPersona) throws Exception {                
        List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = s.getNamedQuery("TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_suministros_asiganados_toma_lectura").setString(0, idPersona).list();
        return lista;        
   }
}
