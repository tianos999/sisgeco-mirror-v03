/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import alertas.dao.AdministrarAlertasDAO;
import comercial.entity.TbQueja;
import comercial.entity.TbQuejaPruebas;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbHistoricoConsumos;
import comercial.entity.TbNegociacion;
import comercial.entity.TbProblema;
import comercial.entity.TbQuejaSolicitante;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionInternaInstalaciones;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamoMesesReclamados;
import comercial.entity.TbReclamoPruebas;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import comercial.entity.TbSolicitudAplicacionMesesRefacturarConceptos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioConvenioDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import controlmedidores.dao.ReporteDAOLocal;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import java.io.IOException;
import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.jdbc.Work;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DatosDocumentosAdjuntos;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_ReclamosPendientes;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.delegate.SeguridadDelegate;

/**
 *
 * @author jacosta
 */
public class ReclamoDao implements ReclamoDaoLocal {

    private static Logger verlog = LoggerFactory.getLogger(ReclamoDao.class);
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired
    private ReporteDAOLocal reporteDAOLocal;
    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;

    @Override
    public void registrarReclamo(Session s, TbReclamo tbReclamo, TbReclamoSolicitante tbReclamoSolicitante, List<TbReclamoDetalleRecibos> listaTbReclamoDetalleRecibos, TbReclamoMedidorPc tbReclamoMedidorPc, List<TbReclamoPruebas> listaReclamoPruebases, List<TbReclamoMesesReclamados> listaMesesReclamados, TbReclamoInspeccionExterna tbReclamoInspeccionExterna, TbReclamoInspeccionPersona tbReclamoInspeccionPersona, TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception {
        Transaction transaccion = null;
        boolean esReclamoConsumoMedido = Boolean.FALSE;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.save(tbReclamo);
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            if (tbTipoReclamoProblema.getIdCorrTipoReclamoProblema() == Parametro.idTipoReclamoProblema_CONSUMO_MEDIDO.getInt()) esReclamoConsumoMedido = Boolean.TRUE;
            if (tbReclamo.getTbSuministro() != null) registrarComportamientoComercialReclamo(s, tbReclamo);
            tbReclamoSolicitante.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
            s.save(tbReclamoSolicitante);
            if (listaTbReclamoDetalleRecibos != null) {
                for (TbReclamoDetalleRecibos temp : listaTbReclamoDetalleRecibos) {
                    s.save(temp);
                    TbReciboFacturacion tbReciboFacturacion = temp.getTbReciboFacturacion();
                    tbReciboFacturacion.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRF_RECLAMO.getInt());
                    tbReciboFacturacion.setIdEstadoReciboReclamoT(Parametro.IdEstadoReciboReclamoT_EN_RECLAMO_SIN_REFACTURAR.getInt());
                    s.update(tbReciboFacturacion);
                    if (esReclamoConsumoMedido) bloqueandoConsumosSuministroPorReclamo(s, tbReciboFacturacion);
                }
            }
            if (tbReclamoMedidorPc != null) s.save(tbReclamoMedidorPc);
            if (listaReclamoPruebases != null) for (TbReclamoPruebas temp : listaReclamoPruebases) s.save(temp);            
            if (listaMesesReclamados != null) for (TbReclamoMesesReclamados temp : listaMesesReclamados) s.save(temp);
            if (tbReclamoInspeccionExterna != null) {
                tbReclamoInspeccionExterna.setTbReclamo(tbReclamo);
                s.save(tbReclamoInspeccionExterna);
                if (tbReclamo.getTbSuministro() != null) registrarComportamientoComercialInspeccionExterna(s, tbReclamoInspeccionExterna, true); //TRUE registro de inspeccion externa
            }
            if (tbReclamoInspeccionPersona != null) s.save(tbReclamoInspeccionPersona);
            if (tbReclamoInspeccionInterna != null) {
                tbReclamoInspeccionInterna.setTbReclamo(tbReclamo);
                tbReclamoInspeccionInterna.setIdCorrTbReclamoInspeccionPersona(BigInteger.valueOf(tbReclamoInspeccionPersona.getIdCorrTbReclamoInspeccionPersona()));
                s.save(tbReclamoInspeccionInterna);
                if (tbReclamo.getTbSuministro() != null) registrarComportamientoComercialInspeccionInterna(s, tbReclamoInspeccionInterna, true); //TRUE registro de inspeccion interna
            }
            //notificar a laboratorio y medicion para que descargen formato 7 en duplicados si solicita contrastacion orr.getPojoReclamo().getFlag_soli_contrastacion()            
            if (tbReclamo.getFlagUsuarioSolicitaContrastacion()) notificarReclamoToMedicionAndLaboratorio(tbReclamo);
            s.flush();
            derivarReclamoDespuesDeRegistrar(s, tbReclamo);
            if (esReclamoConsumoMedido) actualizarVolumenPromedioSuministro(s, tbReclamo.getTbSuministro());
            if (Boolean.TRUE.equals(tbReclamo.getFlagVieneDeSolicitudReclamo())) atendetSolicitudServicioReclamo(s, tbReclamo);
            if(Boolean.TRUE.equals(tbReclamo.getFlagAceptaNotificadoEmail()))
                if(tbReclamoSolicitante.getEmail()!= null && tbReclamoSolicitante.getEmail().trim().length()>0) enviarReclamoPorEmail(s, tbReclamo, tbReclamoSolicitante);            
            transaccion.commit();
            s.clear();

        } catch (Exception ex) {
            verlog.error("registrarReclamo --->" + ex.getMessage());
            if (transaccion != null) transaccion.rollback();
            throw ex;
        }
    }

    private void atendetSolicitudServicioReclamo(Session s, TbReclamo tbReclamo) throws ParseException {
        //ACTUALIZAR
        Date fechaProceso = tbReclamo.getFechaSeguimientoUlt();
        Long numSolicitud = tbReclamo.getNumSolicitud();
//        TbSolicitudServicioReclamo tbSolicitudServicioReclamo = (TbSolicitudServicioReclamo) s.get(TbSolicitudServicioReclamo.class, numSolicitud);
        TbSolicitudServicioReclamo tbSolicitudServicioReclamo = (TbSolicitudServicioReclamo) s.createQuery("FROM TbSolicitudServicioReclamo t WHERE t.tbSolicitudServicio.numSolicitud = ?").setLong(0, numSolicitud).uniqueResult();
        tbSolicitudServicioReclamo.setIdCorrReclamoGenerado(tbReclamo.getIdCorrReclamo());
        tbSolicitudServicioReclamo.setFechaReclamoGenerado(fechaProceso); //es la mimma que la fecha + hora
        tbSolicitudServicioReclamo.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
        tbSolicitudServicioReclamo.setIdCorrTipoReclamoProblemaFinal(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
        tbSolicitudServicioReclamo.setObservacionAdicional(tbReclamo.getObservacionAdicional());
        tbSolicitudServicioReclamo.setFlagSolicitaInspeccionFinal(tbReclamo.getFlagSolicitaInspeccion());
        s.update(tbSolicitudServicioReclamo);
        s.flush();
        //DERIVAR
        TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioReclamo.getTbSolicitudServicio();
        //Long numSolicitud = tbSolicitudServicio.getNumSolicitud();
        Long idCorrReclamo = tbReclamo.getIdCorrReclamo();
        Criteria criteria = s.createCriteria(TbSeguimientoSolicitudServicio.class).add(Expression.eq("tbSolicitudServicio.numSolicitud", numSolicitud)).addOrder(Order.desc("numSeguimiento")).setMaxResults(1);
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = (TbSeguimientoSolicitudServicio) criteria.uniqueResult();
        String tareaActual = "SE REGISTRÓ RECLAMO N° " + idCorrReclamo + " A PARTIR DE SOLICITUD N° " + numSolicitud;
        if (!Parametro.IdAreaCas_Comercializacion.getVal().equals(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT())) {
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
            tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
            tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitudServicio.setTareaAreaActual(tareaActual);
            tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACION AUTOMÁTICA)");
            tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);
            tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());
            s.save(tbSeguimientoSolicitudServicio);
            s.flush();
            tbSeguimientoSolicitudServicioUltimo = tbSeguimientoSolicitudServicio;
        }

        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual("INFORMAR A CLIENTE. " + tareaActual);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());
        s.save(tbSeguimientoSolicitudServicio);

        //ACTUALIZA ESTADO DE SOLICITUD
        tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(fechaProceso);
        s.update(tbSolicitudServicio);

        //AGREGAMOS COMPORTAMIENTO COMERCIAL
        if (tbReclamo.getTbSuministro() != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion(tareaActual + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(fechaProceso);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRO_RECLAMO_DESDE_SOLICITUD.getVal());
            comportamientoComercial.setNumAnexo(String.valueOf(numSolicitud));
            comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
            comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.save(comportamientoComercial);
            s.flush();
        }
    }

    private void enviarReclamoPorEmail(Session s, TbReclamo tbReclamo, TbReclamoSolicitante tbReclamoSolicitante) throws Exception {

        Map<String, Object> parametrosEmail = new HashMap<String, Object>();
        Map parametrosReporteReclamo = new HashMap(), parametrosReporteCartillaInformativa = new HashMap(), parametrosReporteSolicitudVerificacionPosterior = new HashMap(), parametrosReporteSolicitudVerificacionPosteriorFormato07 = new HashMap(), parametrosReporteListadoUvms = new HashMap();
        JasperPrint jpFormatoReclamo, jpCartillaInformativa, jpSolicitudVerificacionPosterior;
        byte[] archivoFormatoReclamo, archivoCartillaInformativa, archivoSolicitudVerificacionPosterior, archivoSolicitudVerificacionPosteriorFormato07, archivoListadoUvms;
        Map<String, byte[]> documentosAdjuntos = new HashMap<String, byte[]>();
        Map<String, byte[]> documentosAdjuntosParaMacPorReclamoOV = new HashMap<String, byte[]>();
        String descProvincia, descDistrito, desNumInscripcion;
        String fechaInspeccion, horaInspeccion1, horaInspeccion2, fechaNegociacion, horaNegociacion;
        Boolean esReclamoVMA = tbReclamo.getTbTipoReclamoProblema().getIdTipoReclamoT().equals(Parametro.IdTipoReclamo_PARTICULAR_RELATIVO_VMA.getVal());
        String desTipologia = tbReclamo.getTbTipoReclamoProblema().getDescripcion();
        String textoDocumentosAdjuntos = "Documentos adjuntos: formato 2 (Solicitud de reclamo), cartilla informativa";
        Boolean esReclamoRegistradoPorWeb = Boolean.FALSE;
        
        try {
            descProvincia = servicioUsuario.getDescripcionProvincia(tbReclamo.getIdProvinciaSuministro());
            descDistrito = servicioUsuario.getDescripcionDistrito(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());
            desNumInscripcion = tbReclamo.getTbSuministro() == null ? "" : " DEL SUMINISTRO N° " + tbReclamo.getTbSuministro().getNumInscripcion();                        
                                    
            parametrosEmail.put("MENSAJE", Constantes.RR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
            parametrosEmail.put("SUB_MENSAJE", Constantes.getRRMensajeCuerpoEmail2(tbReclamo.getIdCorrReclamo(), desTipologia));
            if(tbReclamo.getFechaInspeccion() !=null){
                fechaInspeccion = Fecha.getFechaFull(tbReclamo.getFechaInspeccion());
                horaInspeccion1 = Fecha.getHoraBD(tbReclamo.getHoraInspeccion());
                horaInspeccion2 = Fecha.getHoraLocale(Fecha.sumarHoras(tbReclamo.getHoraInspeccion(), 2));
                parametrosEmail.put("SUB_MENSAJE_1","• La inspección interna/externa se realizará el "+ fechaInspeccion +", entre las " + horaInspeccion1 + " y "+ horaInspeccion2 + ".");
            }            
            if(tbReclamo.getFechaNegociacion() !=null && !esReclamoVMA){
                fechaNegociacion = Fecha.getFechaFull(tbReclamo.getFechaNegociacion());
                horaNegociacion = Fecha.getHoraBD(tbReclamo.getHoraNegociacion());                
                parametrosEmail.put("SUB_MENSAJE_2","• La reunión de conciliación se realizará el "+ fechaNegociacion +" a la(s) " + horaNegociacion + ".");
                parametrosEmail.put("SUB_MENSAJE_3","• La reunión de conciliación será de manera presencial.");
            }            
            parametrosEmail.put("SUB_MENSAJE_4","• El plazo de atención de su reclamo es de 30 días hábiles.");            
            parametrosEmail.put("OTRA_SOLICITUD_CONVENIO_BTN", false);
            //ARCHIVOS MULTIPLES
            parametrosReporteReclamo.put("num_reclamo", tbReclamo.getIdCorrReclamo());
            parametrosReporteReclamo.put("duplicado", false);
            parametrosReporteReclamo.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            jpFormatoReclamo = reporteDAOLocal.generarReporte(s, esReclamoVMA ? "Rep_MAC_FormatoReclamoReferidoVMA_Nuevo.jasper" : "Rep_MAC_Reclamo_Presentacion.jasper", parametrosReporteReclamo);
            archivoFormatoReclamo = JasperExportManager.exportReportToPdf(jpFormatoReclamo);
            String nombreArchivoFormatoReclamo = "RECLAMO N° " + tbReclamo.getIdCorrReclamo() + ".pdf";
            documentosAdjuntos.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo);            
            
            jpCartillaInformativa = reporteDAOLocal.generarReporte(s, "Rep_Mac_Reclamo_Cartilla_Informativa_Sunass.jasper", parametrosReporteCartillaInformativa);
            archivoCartillaInformativa = JasperExportManager.exportReportToPdf(jpCartillaInformativa);
            String nombreArchivoCartillaInformativa = "CARTILLA INFORMATIVA.pdf";
            documentosAdjuntos.put(nombreArchivoCartillaInformativa, archivoCartillaInformativa);
                        
            if(Parametro.idTipoReclamoProblema_CONSUMO_MEDIDO.getLong() == tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema()){
                parametrosReporteSolicitudVerificacionPosterior.put("p_id_corr_reclamo", tbReclamo.getIdCorrReclamo());
                parametrosReporteSolicitudVerificacionPosterior.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                jpSolicitudVerificacionPosterior = reporteDAOLocal.generarReporte(s, "Rep_Mac_Reclamo_Solicitud_Verificacion_Posterior.jasper", parametrosReporteSolicitudVerificacionPosterior);
                archivoSolicitudVerificacionPosterior = JasperExportManager.exportReportToPdf(jpSolicitudVerificacionPosterior);
                String nombreArchivoSolicitudVerificacionPosterior = "SOLICITUD VERIFICACION POSTERIOR.pdf";
                documentosAdjuntos.put(nombreArchivoSolicitudVerificacionPosterior, archivoSolicitudVerificacionPosterior);
                parametrosEmail.put("SUB_MENSAJE_5","• En caso de reclamar porque considera que su consumo es menor al facturado en base a diferencia de lecturas (Consumo medido), se le informa que tiene derecho de solicitar la Verificación Posterior de su medidor para mayor detalle ver documento adjunto al respecto.");                
                textoDocumentosAdjuntos +=  ", solicitud de verificacion posterior";
                //NUEVOS ARCHIVOS
                parametrosReporteSolicitudVerificacionPosteriorFormato07.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                archivoSolicitudVerificacionPosteriorFormato07 = JasperExportManager.exportReportToPdf(reporteDAOLocal.generarReporte(s, "Rep_Mac_Solicitud_Verificacion_Posterior_Formato_07.jasper", parametrosReporteSolicitudVerificacionPosteriorFormato07));
                String nombreArchivoSolicitudVerificacionPosteriorFormato07 = "SOLICITUD VERIFICACION POSTERIOR FORMATO 07.pdf";                
                documentosAdjuntos.put(nombreArchivoSolicitudVerificacionPosteriorFormato07, archivoSolicitudVerificacionPosteriorFormato07);
                textoDocumentosAdjuntos +=  ", solicitud de verificacion posterior formato 07";
                
                parametrosReporteListadoUvms.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                archivoListadoUvms = JasperExportManager.exportReportToPdf(reporteDAOLocal.generarReporte(s, "Rep_Mac_Listado_Uvms.jasper", parametrosReporteListadoUvms));
                String nombreArchivoListadoUvms = "Listado Uvms.pdf";
                documentosAdjuntos.put(nombreArchivoListadoUvms, archivoListadoUvms);
                textoDocumentosAdjuntos +=  ", listado Uvms";
            } 
            textoDocumentosAdjuntos += ".";
            parametrosEmail.put("SUB_MENSAJE_6", textoDocumentosAdjuntos);
            parametrosEmail.put("SUB_MENSAJE_7","Finalmente, le solicitamos que brinde conformidad de recepción de la solicitud de reclamo. En caso de no recibirse respuesta automática de recepción en un plazo máximo de dos (2) días hábiles contados desde el día siguiente de efectuado el acto de notificación vía correo electrónico, se procede a notificar por cédula conforme al inciso 20.1.1 del TUO DE LA LEY DE PROCEDIMIENTO ADMINISTRATIVO GENERAL, volviéndose a computar el plazo establecido en el numeral 24.1 del artículo 24. (24.1 Toda notificación deberá practicarse a más tardar dentro del plazo de cinco (5) días, a partir de la expedición del acto que se notifique). Para dar conformidad por favor hacer clic en el botón confirmar recepción.");            

            //obteniendo token para correo
            if(tbReclamo.getNumSolicitud() != null){
                TbSolicitudServicioReclamo tbSolicitudServicioReclamo = (TbSolicitudServicioReclamo) s.createQuery("FROM TbSolicitudServicioReclamo t WHERE t.tbSolicitudServicio.numSolicitud = ?").setLong(0, tbReclamo.getNumSolicitud()).uniqueResult();
                if(tbSolicitudServicioReclamo!=null){
                     parametrosEmail.put("token", tbSolicitudServicioReclamo.getTokenEmailConfirmacion());
                }
            }
            
            esReclamoRegistradoPorWeb = Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger().equals(tbReclamo.getIdTipoPlataformaT());
            String textoOV = esReclamoRegistradoPorWeb ? " EN LA OFICINA VIRTUAL DE EPS GRAU S.A. " : " ";            
            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_RECLAMO, parametrosEmail);
            String anexoTituloMensaje = "(" + Constantes.RR_CODIGO_PARA_CORREO + "/" + descProvincia + " - " + descDistrito + ")";
            String tituloEmailASolicitante = Constantes.RR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + textoOV + (tbReclamo.getNumSolicitud() == null ? "" : Constantes.RR_MENSAJE_CUERPO_EMAIL_SOLICITUD + tbReclamo.getNumSolicitud());                        
            String tituloEmailAMacReclamoOV = Constantes.RR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + textoOV + anexoTituloMensaje;                        
            String emailZonal = servicioUsuario.getEmailZonal(tbReclamo.getIdProvinciaSuministro());
            String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbReclamo.getIdProvinciaSuministro());          
            System.out.println("=== SE ENVIARA CORREO A SOLICITANTE");
            // TEST PARA ENVIO DE ARCHIVO CARGADO EN OBS
//            String fileUrlObs = "https://s3.us-east-1.amazonaws.com/backups.epsgrau.pe/Backup-eps/oficinaVirtual/solicitudConvenio/documentosAdjuntos/2025/03/04/17:55:55_DNI_ASTRID_TAMARA_HERRERA_RAMIREZ.pdf";
//            byte[] archivoObs = huaweiClienteServicio.downloadFileTos3bucket(fileUrlObs);
//            documentosAdjuntos.put("fileUrlObs.pdf", archivoObs);
//            
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbReclamoSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");
            System.out.println("=== SE ENVIARA CORREO A SISGECO");
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");                        
            if (esReclamoRegistradoPorWeb) { // REGISTRADO POR OFICINA VIRTUAL
                System.out.println("=== SE ENVIARA CORREO A ZONAL");
                String idTipoDocumentoT = tbReclamoSolicitante.getIdTipoDocumentoT();
                String idCliente = tbReclamoSolicitante.getIdCliente();
                Long numInscripcion = tbReclamo.getTbSuministro().getNumInscripcion();                                
                TbClienteOficinaVirtual tbClienteOficinaVirtual = (TbClienteOficinaVirtual) s.getNamedQuery("TbClienteOficinaVirtual.findByNumDocumentoClienteNumInscripcionConfirmado").setString("idTipoDocumentoT", idTipoDocumentoT).setString("idCliente", idCliente).setLong("numInscripcion", numInscripcion).setBoolean("flagConfirmado", true).setMaxResults(1).uniqueResult();                                     
                String urlImagenDocumentoIdentidad = tbClienteOficinaVirtual.getUrlImagenDocumentoIdentidad();
                String extension = urlImagenDocumentoIdentidad.split("\\.")[urlImagenDocumentoIdentidad.split("\\.").length-1];
                String nombreArchivoDocumentoIdentidad = Parametro.getTipoDocumento(idTipoDocumentoT).getDescripcion() + " "+ idCliente + "." + extension;
                
                byte[] archivoDocumentoIdentidad = huaweiClienteServicio.downloadFileTos3bucket(urlImagenDocumentoIdentidad);
                documentosAdjuntosParaMacPorReclamoOV.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo);
                documentosAdjuntosParaMacPorReclamoOV.put(nombreArchivoDocumentoIdentidad, archivoDocumentoIdentidad);
                if (!mensajero.sendEmail(emailZonal, tituloEmailAMacReclamoOV, mensaje, null, null, null, documentosAdjuntosParaMacPorReclamoOV)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");            
            }                
            System.out.println("=== CORREOS ENVIADO ==="); 
        } catch (Exception ex) {
            throw ex;
        }
    }

    private void bloqueandoConsumosSuministroPorReclamo(Session s, TbReciboFacturacion tbReciboFacturacion) {
        List<TbHistoricoConsumos> listaTbHistoricoConsumos = null;
        listaTbHistoricoConsumos = s.getNamedQuery("TbHistoricoConsumos.findBySuministroPeriodo")
                .setLong("numInscripcion", tbReciboFacturacion.getTbSuministro().getNumInscripcion())
                .setInteger("idPeriodoAnio", tbReciboFacturacion.getAnioFacturacion())
                .setInteger("idPeriodoMes", tbReciboFacturacion.getMesFacturacion())
                .list();
        if (listaTbHistoricoConsumos != null && !listaTbHistoricoConsumos.isEmpty()) {
            for (TbHistoricoConsumos tbHistoricoConsumos : listaTbHistoricoConsumos) {
                Parametro param = Parametro.getTipoOrigenConsumo(tbHistoricoConsumos.getIdOrigenConsumoT());
                if (param != null && param.equals(Parametro.IdOrigenConsumo_DifLecturas)) {
                    tbHistoricoConsumos.setFlagReclamo(Boolean.TRUE);
                    s.update(tbHistoricoConsumos);
                }
            }
        }
    }

    private void actualizarVolumenPromedioSuministro(Session s, TbSuministro tbSuministro) throws ExceptionComercial {
        final String[] cadenaGeneraVolumen = {null};
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        }
        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.getUltimoReciboIdProvinciaDistritoCiclo")
                .setInteger("idProvincia", tbSuministro.getIdProvincia())
                .setInteger("idDistrito", tbSuministro.getIdDistrito())
                .setInteger("idCiclo", tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo())
                .setMaxResults(1)
                .uniqueResult();
        if (tbReciboFacturacion != null) {
            int anio = tbReciboFacturacion.getAnioFacturacion();
            int mes = tbReciboFacturacion.getMesFacturacion();
            final int anio_final = anio;
            final int mes_final = mes;
            final Long numInscripcion = tbSuministro.getNumInscripcion();
            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_med_actualizar_durac_vol_promed_asigna_suministro_especifico(?,?,?,?) }");
                    cs.setInt(1, anio_final);
                    cs.setInt(2, mes_final);
                    cs.setLong(3, numInscripcion);
                    cs.registerOutParameter(4, java.sql.Types.VARCHAR);
                    cs.execute();
                    cadenaGeneraVolumen[0] = cs.getString(4);
                    cs.close();
                }
            });
            if (!cadenaGeneraVolumen[0].equalsIgnoreCase("EXITO")) {
                throw new ExceptionComercial("ERROR AL ACTUALIZAR VOLUMEN PROMEDIO A SUMINISTRO: " + cadenaGeneraVolumen);
            }
        }
    }
    private void derivarReclamoDespuesDeRegistrar(Session s, TbReclamo tbReclamo) {
        TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
        tbSeguimientoReclamos.setTbReclamo(tbReclamo);
        tbSeguimientoReclamos.setFechaTareaRealizada(tbReclamo.getFechaReclamo());
        tbSeguimientoReclamos.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoReclamos.setTareaAreaActual("REGISTRAR RECLAMO");
        tbSeguimientoReclamos.setIdAreaSiguienteT(tbReclamo.getTbTipoReclamoProblema().getIdAreaSiguienteT());
        tbSeguimientoReclamos.setTareaAreaSiguiente("EVALUAR RECLAMO");
        tbSeguimientoReclamos.setFechaSeguimiento(tbReclamo.getFechaReclamo());
        tbSeguimientoReclamos.setIdUsuario(tbReclamo.getIdUsuario());

        s.save(tbSeguimientoReclamos);
        tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
        tbReclamo.setFechaSeguimientoUlt(tbSeguimientoReclamos.getFechaSeguimiento());
        tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_EN_ATENCION.getVal());
        s.update(tbReclamo);
        s.flush();

    }

    private void registrarComportamientoComercialReclamo(Session s, TbReclamo tbReclamo) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("REGISTRO DE RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " POR USUARIO " + servicioUsuario.getDniUsuarioPlataforma()+ " - " + servicioUsuario.getUsuarioLogueadoPlataforma());
        comportamientoComercial.setFechaProceso(tbReclamo.getFechaReclamo());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RECLAMO.getVal());
        comportamientoComercial.setNumAnexo("" + tbReclamo.getIdCorrReclamo());
        comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
        s.save(comportamientoComercial);
    }

    @Override
    public void derivarReclamo(Session s, TbSeguimientoReclamos tbSeguimientoReclamos) throws HibernateException {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(tbSeguimientoReclamos);
            TbReclamo tbReclamo = tbSeguimientoReclamos.getTbReclamo();
            tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
            tbReclamo.setFechaSeguimientoUlt(tbSeguimientoReclamos.getFechaSeguimiento());
            s.update(tbReclamo);
            s.flush();
            tx.commit();

        } catch (HibernateException e) {
            verlog.warn("ReclamoDao --->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
    }

    @Override
    public int buscarIdAreaActualReclamo(Session s, long numReclamo) {
        int idArea = 0;
        try {

            Query consulta = s.createSQLQuery("select * from sp_mac_idareapendiente_reclamo(?)").setLong(0, numReclamo);
            if (consulta.uniqueResult() != null) {
                idArea = Integer.parseInt(consulta.uniqueResult().toString());
            }
        } catch (HibernateException e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return idArea;
    }

    /*En TbReclamoFacade.java
     @Override
     public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(Session s, long numReclamo) {
        
     TbSeguimientoReclamos tbSeguimientoReclamos = null;        
     Criteria criteria = s.createCriteria(TbSeguimientoReclamos.class).add(Restrictions.eq("tbReclamo.idCorrReclamo", numReclamo)).addOrder(Order.desc("idCorrSeguimientoReclamos")).setMaxResults(1);        
     tbSeguimientoReclamos = (TbSeguimientoReclamos) criteria.uniqueResult();        
     return tbSeguimientoReclamos;
     }
    
     @Override
     public TbSeguimientoRecursoReconsideracion buscarUltimoSeguimientoRecursoReconsideracion(Session s, long numRecursoReconsideracion) {
        
     TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = null;        
     Criteria criteria = s.createCriteria(TbSeguimientoRecursoReconsideracion.class).add(Restrictions.eq("tbRecursoReconsideracion.idCorrRecursoReconsideracion", numRecursoReconsideracion)).addOrder(Order.desc("idCorrSeguimientoRecursoReconsideracion")).setMaxResults(1);        
     tbSeguimientoRecursoReconsideracion = (TbSeguimientoRecursoReconsideracion) criteria.uniqueResult();        
     return tbSeguimientoRecursoReconsideracion;
     }
    
     @Override
     public TbSeguimientoRecursoApelacion buscarUltimoSeguimientoRecursoApelacion(Session s, long numRecursoApelacion) {
        
     TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = null;        
     Criteria criteria = s.createCriteria(TbSeguimientoRecursoApelacion.class).add(Restrictions.eq("tbRecursoApelacion.idCorrRecursoApelacion", numRecursoApelacion)).addOrder(Order.desc("idCorrSeguimientoRecursoApelacion")).setMaxResults(1);        
     tbSeguimientoRecursoApelacion = (TbSeguimientoRecursoApelacion) criteria.uniqueResult();        
     return tbSeguimientoRecursoApelacion;
     }
     */

    @Override
    public TbReclamoInspeccionInterna buscarTbReclamoInspeccionInterna(Session s, Integer tipoBusqueda, Long numDocumento) throws Exception {
        TbReclamoInspeccionInterna trii = null;
        Query query = null;
        switch (tipoBusqueda) {
            case 1:
                query = s.createQuery("FROM TbReclamoInspeccionInterna t WHERE t.tbReclamo.idCorrReclamo = ? ").setLong(0, numDocumento);
                break;
            case 2:
                query = s.createQuery("FROM TbReclamoInspeccionInterna t WHERE t.tbRecursoReconsideracion.idCorrRecursoReconsideracion = ? ").setLong(0, numDocumento);
                break;
        }
        if (query != null) {
            if (query.uniqueResult() != null) {
                trii = (TbReclamoInspeccionInterna) query.uniqueResult();
            }
        }

        return trii;
    }

    @Override
    public TbReclamoInspeccionExterna buscarTbReclamoInspeccionExterna(Session s, Integer tipoBusqueda, Long numDocumento) throws Exception {
        TbReclamoInspeccionExterna trie = null;
        Query query = null;
        switch (tipoBusqueda) {
            case 1:
                query = s.createQuery("FROM TbReclamoInspeccionExterna t WHERE t.tbReclamo.idCorrReclamo = ? ").setLong(0, numDocumento);
                break;
            case 2:
                query = s.createQuery("FROM TbReclamoInspeccionExterna t WHERE t.tbRecursoReconsideracion.idCorrRecursoReconsideracion = ? ").setLong(0, numDocumento);
                break;
        }
        if (query != null) {
            if (query.uniqueResult() != null) {
                trie = (TbReclamoInspeccionExterna) query.uniqueResult();
            }
        }
        return trie;
    }

    @Override
    public TbReclamoInspeccionPersona buscarTbReclamoInspeccionPersona(Session s, Long idInspeccionPersona) throws Exception {
        TbReclamoInspeccionPersona trip = null;
        Query query = s.createQuery("FROM TbReclamoInspeccionPersona t WHERE t.idCorrTbReclamoInspeccionPersona = ? ").setLong(0, idInspeccionPersona);
        if (query.uniqueResult() != null) {
            trip = (TbReclamoInspeccionPersona) query.uniqueResult();
        }
        return trip;
    }

    @Override
    public List<TbReclamoInspeccionInternaInstalaciones> buscarInspeccionInternaInstalaciones(Session s, Long idCorrReclamoInspeccionInterna) throws Exception {
        List<TbReclamoInspeccionInternaInstalaciones> instalacioneses = new ArrayList<TbReclamoInspeccionInternaInstalaciones>();
        Query query = s.createQuery(" FROM TbReclamoInspeccionInternaInstalaciones t WHERE "
                + " t.tbReclamoInspeccionInterna.idCorrReclamoInspeccionInterna = ?").setLong(0, idCorrReclamoInspeccionInterna);
        if (query.list() != null) {
            instalacioneses = query.list();
        }

        return instalacioneses;
    }

    @Override
    public BigInteger obtenerCorrelativoNotificacionAudiencia(Session s) {
        BigInteger numeroNotificacionAudiencia = null;
        Object uniqueResult = s.createSQLQuery("SELECT nextval('seq_notificar_audiencias')").uniqueResult();
        numeroNotificacionAudiencia = new BigInteger(uniqueResult.toString());
        return numeroNotificacionAudiencia;
    }

    @Override
    public BigInteger obtenerCorrelativoNotificacionInspeccion(Session s) {
        BigInteger numeroNotificacionInspeccion = null;
        Object uniqueResult = s.createSQLQuery("SELECT nextval('seq_notificar_inspecciones')").uniqueResult();
        numeroNotificacionInspeccion = new BigInteger(uniqueResult.toString());
        return numeroNotificacionInspeccion;
    }

    @Override
    public void guardarInspeccionInternaExterna(Session s, TbReclamoInspeccionInterna trii, TbReclamoInspeccionPersona tripi, TbReclamoInspeccionExterna trie, List<TbReclamoInspeccionInternaInstalaciones> instalaciones) {
        Transaction transaccion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            if (trii != null) {
                s.update(trii);
                registrarComportamientoComercialInspeccionInterna(s, trii, false);//FALSE ingreso de datos
            }
            if (tripi != null) {
                s.update(tripi);
            }
            if (trie != null) {
                s.update(trie);
                registrarComportamientoComercialInspeccionExterna(s, trie, false);//FALSE ingreso de datos
            }
            if (!instalaciones.isEmpty()) {
                for (TbReclamoInspeccionInternaInstalaciones instalacion : instalaciones) {
                    if (instalacion != null) {
                        instalacionInspeccionInternaSaveOrUpdate(s, instalacion);
                    }
                }
            }

            s.flush();
            transaccion.commit();
            s.clear();

        } catch (RuntimeException ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }
    }

    private void registrarComportamientoComercialInspeccionInterna(Session s, TbReclamoInspeccionInterna trii, Boolean isInsert) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String descripcion = (isInsert ? "REGISTRO DE MANTENIMIENTO DE INSPECCIÓN INTERNA DE RECLAMO N° " + trii.getTbReclamo().getIdCorrReclamo() : "INGRESO DE DATOS EN MANTENIMIENTO DE INSPECCIÓN INTERNA DE RECLAMO N° " + trii.getTbReclamo().getIdCorrReclamo()) + ", POR USUARIO " + servicioUsuario.getDniUsuarioPlataforma()+ " - " + servicioUsuario.getUsuarioLogueadoPlataforma();
        comportamientoComercial.setDescripcion(descripcion);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_MANTENIMIENTO_INSPECCION_INTERNA.getVal());
        comportamientoComercial.setNumAnexo("" + trii.getIdCorrReclamoInspeccionInterna());
        TbSuministro tbSuministro = null;
        if (trii.getTbReclamo() != null) {
            tbSuministro = trii.getTbReclamo().getTbSuministro();
        } else if (trii.getTbRecursoReconsideracion() != null) {
            tbSuministro = trii.getTbRecursoReconsideracion().getTbReclamo().getTbSuministro();
        }
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }

    private void registrarComportamientoComercialInspeccionExterna(Session s, TbReclamoInspeccionExterna trie, Boolean isInsert) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String descripcion = (isInsert ? "REGISTRO DE MANTENIMIENTO DE INSPECCIÓN EXTERNA DE RECLAMO N° " + trie.getTbReclamo().getIdCorrReclamo() : "INGRESO DE DATOS EN MANTENIMIENTO DE INSPECCIÓN EXTERNA DE RECLAMO N° " + trie.getTbReclamo().getIdCorrReclamo()) + ", POR USUARIO " + servicioUsuario.getDniUsuarioPlataforma()+ " - " + servicioUsuario.getUsuarioLogueadoPlataforma();
        comportamientoComercial.setDescripcion(descripcion);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_MANTENIMIENTO_INSPECCION_EXTERNA.getVal());
        comportamientoComercial.setNumAnexo("" + trie.getIdCorrReclamoInspeccionExterna());
        TbSuministro tbSuministro = null;
        if (trie.getTbReclamo() != null) {
            tbSuministro = trie.getTbReclamo().getTbSuministro();
        } else if (trie.getTbRecursoReconsideracion() != null) {
            tbSuministro = trie.getTbRecursoReconsideracion().getTbReclamo().getTbSuministro();
        }
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }

    private void instalacionInspeccionInternaSaveOrUpdate(Session s, TbReclamoInspeccionInternaInstalaciones triii) throws RuntimeException {
        TbReclamoInspeccionInternaInstalaciones instalaciones = null;
        try {
            Query query = s.createQuery(" FROM TbReclamoInspeccionInternaInstalaciones t WHERE "
                    + " t.idTipoInstalacionT= ? AND t.idTipoEstadoInstalacionT = ?"
                    + " AND t.tbReclamoInspeccionInterna.idCorrReclamoInspeccionInterna = ?").setString(0, triii.getIdTipoInstalacionT()).setString(1, triii.getIdTipoEstadoInstalacionT()).setLong(2, triii.getTbReclamoInspeccionInterna().getIdCorrReclamoInspeccionInterna());
            if (query.uniqueResult() != null) {
                instalaciones = (TbReclamoInspeccionInternaInstalaciones) query.uniqueResult();
                if (triii.getCantidad() != 0) {
                    instalaciones.setCantidad(triii.getCantidad());
                    s.update(instalaciones);
                } else {
                    s.delete(instalaciones);
                }

            } else if (triii.getCantidad() != 0) {
                s.save(triii);
            }

        } catch (RuntimeException ex) {
            throw ex;
        }

    }

    @Override
    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(Session s, long numDoc, Parametro tipoDocReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws ParseException {
        List<ca_TableBeanBinding_ReclamosPendientes> lista = null;
        ca_TableBeanBinding_ReclamosPendientes objRecPendiente = new ca_TableBeanBinding_ReclamosPendientes();
        try {
            Query q = null;
            Date fechaI = ((fechaInicial.equals("")) ? (null) : (new Fecha(fechaInicial).getDate()));
            Date fechaF = ((fechaFinal.equals("")) ? (null) : (new Fecha(fechaFinal).getDate()));
            idArea = ((idArea.equals("")) ? (null) : (idArea));
            switch (tipoDocReclamo) {
                case IdTipoDocumentoReclamo_RECLAMO:
                    if (numDoc == -1) {
                        q = s.getNamedQuery("ca_TableBeanBinding_ReclamosPendientes.getReclamosPendientesByProvinciaDistritoFechaiFechaf");
                        q.setInteger(0, idProvincia);
                        q.setInteger(1, idDistrito);
                        q.setLong(2, numDoc);
                        q.setString(3, idArea);
                        q.setDate(4, fechaI);//se agrego fecha inicial 15-08-2016
                        q.setDate(5, fechaF);//se agrego fecha final 15-08-2016
                    } else {
                        TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, numDoc);
                        Collection<TbSeguimientoReclamos> listSeguimientoReclamo;
                        if (tbReclamo == null) {
                            throw new ExceptionComercial("RECLAMO NUM. " + numDoc + " NO ENCONTRADO");
                        }
                        listSeguimientoReclamo = tbReclamo.getTbSeguimientoReclamosCollection();
                        for (TbSeguimientoReclamos sr : listSeguimientoReclamo) {
                            if (sr.getIdCorrSeguimientoReclamos().equals(Long.valueOf(tbReclamo.getNumSeguimientoUlt()))) {
//                                if (!sr.getIdAreaSiguienteT().equals(idArea)) {
//                                    throw new ExceptionComercial("RECURSO DE RECLAMO NUM. " + numDoc + " NO PUEDE SER MONITOREADO POR ESTA AREA");
//                                }
                                objRecPendiente.setIdAreaAnterior(sr.getIdAreaActualT());
                                objRecPendiente.setTareaAreaSiguiente(sr.getTareaAreaSiguiente());
                                objRecPendiente.setIdAreaActual(sr.getIdAreaSiguienteT());
                            }
                        }
                        objRecPendiente.setIdCorrDocumento(tbReclamo.getIdCorrReclamo());
                        objRecPendiente.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
                        objRecPendiente.setFechaRegistro(tbReclamo.getFechaReclamo());
                        objRecPendiente.setFechaSeguimientoUltimo(tbReclamo.getFechaSeguimientoUlt());
                        objRecPendiente.setIdProvincia(tbReclamo.getIdProvincia());
                        objRecPendiente.setDesProvincia(servicioUsuario.getDescripcionProvincia(tbReclamo.getIdProvinciaSuministro()));
                        objRecPendiente.setIdDistrito(tbReclamo.getIdDistrito());
                        objRecPendiente.setDesDistrito(servicioUsuario.getDescripcionDistrito(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro()));
                        objRecPendiente.setTiempoAtencion(tbReclamo.getTbTipoReclamoProblema().getPlazoAtencionComoReclamo());
                        objRecPendiente.setDescEstadoDocumento(Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT()).getDescripcion());
                        //agregamos finalizado y descripcion tipo_reclamo_problema
                        TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
                        objRecPendiente.setFinalizado(tbReclamo.getFlagReclamoFinalizado());
                        objRecPendiente.setDescripcionTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
                    }
                    break;
                case IdTipoDocumentoReclamo_APELACION:
                    if (numDoc == -1) {
                        q = s.getNamedQuery("ca_TableBeanBinding_ReclamosPendientes.getApelacionesPendientesByProvinciaDistritoFechaiFechaf");
                        q.setInteger(0, idProvincia);
                        q.setInteger(1, idDistrito);
                        q.setLong(2, numDoc);
                        q.setString(3, idArea);
                        q.setDate(4, fechaI);//se agrego fecha inicial 15-08-2016
                        q.setDate(5, fechaF);//se agrego fecha final 15-08-2016
                    } else {
                        TbRecursoApelacion tbApelacion = (TbRecursoApelacion) s.get(TbRecursoApelacion.class, numDoc);
                        Collection<TbSeguimientoRecursoApelacion> listSeguimientoApelacion;
                        if (tbApelacion == null) {
                            throw new ExceptionComercial("RECURSO DE APELACION NUM. " + numDoc + " NO ENCONTRADO");
                        }
                        listSeguimientoApelacion = tbApelacion.getTbSeguimientoRecursoApelacionCollection();
                        for (TbSeguimientoRecursoApelacion sa : listSeguimientoApelacion) {
                            if (sa.getIdCorrSeguimientoRecursoApelacion().equals(Long.valueOf(tbApelacion.getNumSeguimientoUlt()))) {
//                                if (!sa.getIdAreaSiguienteT().equals(idArea)) {
//                                    throw new ExceptionComercial("RECURSO DE APELACION NUM. " + numDoc + " NO PUEDE SER MONITOREADO POR ESTA AREA");
//                                }
                                objRecPendiente.setIdAreaAnterior(sa.getIdAreaActualT());
                                objRecPendiente.setTareaAreaSiguiente(sa.getTareaAreaSiguiente());
                                objRecPendiente.setIdAreaActual(sa.getIdAreaSiguienteT());
                            }
                        }
                        objRecPendiente.setIdCorrDocumento(tbApelacion.getIdCorrRecursoApelacion());
                        objRecPendiente.setNumInscripcion(tbApelacion.getNumInscripcion());
                        objRecPendiente.setFechaRegistro(tbApelacion.getFechaRecursoApelacion());
                        objRecPendiente.setFechaSeguimientoUltimo(tbApelacion.getFechaSeguimientoUlt());
                        objRecPendiente.setIdProvincia(tbApelacion.getIdProvincia());
                        objRecPendiente.setDesProvincia(servicioUsuario.getDescripcionProvincia(tbApelacion.getIdProvincia()));
                        objRecPendiente.setIdDistrito(tbApelacion.getIdDistrito());
                        objRecPendiente.setDesDistrito(servicioUsuario.getDescripcionDistrito(tbApelacion.getIdProvincia(), tbApelacion.getIdDistrito()));
                        objRecPendiente.setTiempoAtencion(tbApelacion.getTbReclamo().getTbTipoReclamoProblema().getPlazoAtencionComoReclamo());
                        objRecPendiente.setDescEstadoDocumento(Parametro.getEstadoApelacion(tbApelacion.getIdEstadoApelacionT()).getDescripcion());
                        //agregamos finalizado y descripcion tipo_reclamo_problema
                        TbReclamo tbReclamo = tbApelacion.getTbReclamo();
                        TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
                        objRecPendiente.setFinalizado(tbReclamo.getFlagReclamoFinalizado());
                        objRecPendiente.setDescripcionTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
                    }
                    break;
                case IdTipoDocumentoReclamo_RECONSIDERACION:
                    if (numDoc == -1) {
                        q = s.getNamedQuery("ca_TableBeanBinding_ReclamosPendientes.getReconsideracionesPendientesByProvinciaDistritoFechaiFechaf");
                        q.setInteger(0, idProvincia);
                        q.setInteger(1, idDistrito);
                        q.setLong(2, numDoc);
                        q.setString(3, idArea);
                        q.setDate(4, fechaI);//se agrego fecha inicial 15-08-2016
                        q.setDate(5, fechaF);//se agrego fecha final 15-08-2016
                    } else {
                        TbRecursoReconsideracion tbReconsideracion = (TbRecursoReconsideracion) s.get(TbRecursoReconsideracion.class, numDoc);
                        Collection<TbSeguimientoRecursoReconsideracion> listSeguimientoReconsideracion;
                        if (tbReconsideracion == null) {
                            throw new ExceptionComercial("RECURSO DE RECONSIDERACION NUM. " + numDoc + " NO ENCONTRADO");
                        }
                        listSeguimientoReconsideracion = tbReconsideracion.getTbSeguimientoRecursoRecosideracionCollection();
                        for (TbSeguimientoRecursoReconsideracion sr : listSeguimientoReconsideracion) {
                            if (sr.getIdCorrSeguimientoRecursoReconsideracion().equals(Long.valueOf(tbReconsideracion.getNumSeguimientoUlt()))) {
//                                if (!sr.getIdAreaSiguienteT().equals(idArea)) {
//                                    throw new ExceptionComercial("RECURSO DE RECONSIDERACION NUM. " + numDoc + " NO PUEDE SER MONITOREADO POR ESTA AREA");
//                                }
                                objRecPendiente.setIdAreaAnterior(sr.getIdAreaActualT());
                                objRecPendiente.setTareaAreaSiguiente(sr.getTareaAreaSiguiente());
                                objRecPendiente.setIdAreaActual(sr.getIdAreaSiguienteT());
                            }
                        }
                        objRecPendiente.setIdCorrDocumento(tbReconsideracion.getIdCorrRecursoReconsideracion());
                        objRecPendiente.setNumInscripcion(tbReconsideracion.getNumInscripcion());
                        objRecPendiente.setFechaRegistro(tbReconsideracion.getFechaRecursoReconsideracion());
                        objRecPendiente.setFechaSeguimientoUltimo(tbReconsideracion.getFechaSeguimientoUlt());
                        objRecPendiente.setIdProvincia(tbReconsideracion.getIdProvincia());
                        objRecPendiente.setDesProvincia(servicioUsuario.getDescripcionProvincia(tbReconsideracion.getIdProvincia()));
                        objRecPendiente.setIdDistrito(tbReconsideracion.getIdDistrito());
                        objRecPendiente.setDesDistrito(servicioUsuario.getDescripcionDistrito(tbReconsideracion.getIdProvincia(), tbReconsideracion.getIdDistrito()));
                        objRecPendiente.setTiempoAtencion(tbReconsideracion.getTbReclamo().getTbTipoReclamoProblema().getPlazoAtencionComoReclamo());
                        objRecPendiente.setDescEstadoDocumento(Parametro.getEstadoReconsideracion(tbReconsideracion.getIdEstadoReconsideracionT()).getDescripcion());
                        //agregamos finalizado y descripcion tipo_reclamo_problema
                        TbReclamo tbReclamo = tbReconsideracion.getTbReclamo();
                        TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
                        objRecPendiente.setFinalizado(tbReclamo.getFlagReclamoFinalizado());
                        objRecPendiente.setDescripcionTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
                    }
                    break;
                case IdTipoDocumentoReclamo_PROBLEMA:
                    if (numDoc == -1) {
                        q = s.getNamedQuery("ca_TableBeanBinding_ReclamosPendientes.getProblemasPendientesByProvinciaDistritoFechaiFechaf");
                        q.setInteger(0, idProvincia);
                        q.setInteger(1, idDistrito);
                        q.setLong(2, numDoc);
                        q.setString(3, idArea);
                        q.setDate(4, fechaI);//se agrego fecha inicial 15-08-2016
                        q.setDate(5, fechaF);//se agrego fecha final 15-08-2016
                        q.setInteger(6, estadoProblema);
                    } else {
                        TbProblema tbProblema = (TbProblema) s.get(TbProblema.class, numDoc);
                        Collection<TbSeguimientoProblema> listSeguimientoProblema;
                        if (tbProblema == null) {
                            throw new ExceptionComercial("PROBLEMA NUM. " + numDoc + " NO ENCONTRADO");
                        }
                        listSeguimientoProblema = tbProblema.getTbSeguimientoProblemaCollection();
                        for (TbSeguimientoProblema sp : listSeguimientoProblema) {
                            if (sp.getIdCorrSeguimientoProblemas().equals(Long.valueOf(tbProblema.getNumSeguimientoUlt()))) {
//                                if (!sp.getIdAreaSiguienteT().equals(idArea)) {
//                                    throw new ExceptionComercial("RECURSO DE PROBLEMA NUM. " + numDoc + " NO PUEDE SER MONITOREADO POR ESTA AREA");
//                                }
                                objRecPendiente.setIdAreaAnterior(sp.getIdAreaActualT());
                                objRecPendiente.setTareaAreaSiguiente(sp.getTareaAreaSiguiente());
                                objRecPendiente.setIdAreaActual(sp.getIdAreaSiguienteT());
                            }
                        }
                        objRecPendiente.setIdCorrDocumento(tbProblema.getIdCorrTbProblemas());
                        objRecPendiente.setNumInscripcion(tbProblema.getTbSuministro() == null ? null : tbProblema.getTbSuministro().getNumInscripcion());
                        objRecPendiente.setFechaRegistro(tbProblema.getFecha());
                        objRecPendiente.setFechaSeguimientoUltimo(tbProblema.getFechaSeguimientoUlt());
                        objRecPendiente.setIdProvincia(tbProblema.getIdProvincia());
                        objRecPendiente.setDesProvincia(servicioUsuario.getDescripcionProvincia(tbProblema.getIdProvincia()));
                        objRecPendiente.setIdDistrito(tbProblema.getIdDistrito());
                        objRecPendiente.setDesDistrito(servicioUsuario.getDescripcionDistrito(tbProblema.getIdProvincia(), tbProblema.getIdDistrito()));
                        objRecPendiente.setTiempoAtencion(tbProblema.getTbTipoReclamoProblema().getPlazoAtencionComoProblema());
                        objRecPendiente.setDescEstadoDocumento(tbProblema.getFlagPendiente() ? Parametro.idEstadoProblemaFlag_PENDIENTE.getDescripcion() : Parametro.idEstadoProblemaFlag_ATENDIDO.getDescripcion());
                        //agregamos finalizado y descripcion tipo_reclamo_problema
                        //TbReclamo tbReclamo=tbReconsideracion.getTbReclamo();
                        TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
                        objRecPendiente.setFinalizado(!tbProblema.getFlagPendiente());
                        objRecPendiente.setDescripcionTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
                    }
                    break;
            }

            if (q != null && q.list() != null) {
                lista = q.list();
                System.out.println("lista.size: " + lista.size());
            } else {
                servicioUsuario.verificarUsuarioProvDist(objRecPendiente.getIdProvincia(), objRecPendiente.getIdDistrito());
                lista = new ArrayList<ca_TableBeanBinding_ReclamosPendientes>(1);
                lista.add(objRecPendiente);
            }
        } finally {
            verlog.debug("listarDocumentosPendientes");
        }
        return lista;
    }

    @Override
    public Long guardarSolicitudAplicacion(Session s, TbRecursoApelacion ra, TbSolicitudAplicacion tbSolicitudAplicacion, List<TbSolicitudAplicacionMesesRefacturar> list) throws Exception {
        Transaction transaccion = null;
        Long idCorrTbSolicitudAplicacion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.update(ra);
            if (tbSolicitudAplicacion != null) {
                s.save(tbSolicitudAplicacion);
                for (TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar : list) {
                    tbSolicitudAplicacionMesesRefacturar.setTbSolicitudAplicacion(tbSolicitudAplicacion);
                    s.save(tbSolicitudAplicacionMesesRefacturar);
                    Collection<TbSolicitudAplicacionMesesRefacturarConceptos> tbSolicitudAplicacionMesesRefacturarConceptosCollection = tbSolicitudAplicacionMesesRefacturar.getTbSolicitudAplicacionMesesRefacturarConceptosCollection();
                    if (tbSolicitudAplicacionMesesRefacturarConceptosCollection != null) {
                        for (TbSolicitudAplicacionMesesRefacturarConceptos tbSolicitudAplicacionMesesRefacturarConceptos : tbSolicitudAplicacionMesesRefacturarConceptosCollection) {
                            s.save(tbSolicitudAplicacionMesesRefacturarConceptos);
                        }
                    }
                }
                s.flush();
                derivarRecursoApelacionRegistroSolicitudAplicacion(s, tbSolicitudAplicacion);
                registrarComportamientoComercialSolicitudAplicacion(s, tbSolicitudAplicacion);
                transaccion.commit();
                s.clear();
                idCorrTbSolicitudAplicacion = tbSolicitudAplicacion.getIdCorrTbSolicitudAplicacion();
            }
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }
        return idCorrTbSolicitudAplicacion;
    }

    private void registrarComportamientoComercialSolicitudAplicacion(Session s, TbSolicitudAplicacion tbSolicitudAplicacion) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("REGISTRO DE SOLICITUD DE APLICACIÓN DE RECLAMO N° " + tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getIdCorrReclamo() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(tbSolicitudAplicacion.getFechaSolicitud());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SOLICITUD_APLICACION.getVal());
        comportamientoComercial.setNumAnexo("" + tbSolicitudAplicacion.getIdCorrTbSolicitudAplicacion());
        comportamientoComercial.setTbSuministro(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getTbSuministro());
        s.save(comportamientoComercial);
    }

    @Override
    public TbSolicitudAplicacion buscarSolicitudAplicacionPorNumRecursoApelacion(Session s, Long numRecursoApelacion) {
        TbSolicitudAplicacion tbSolicitudAplicacion;
        try {
            Object object = s.createQuery("FROM TbSolicitudAplicacion t WHERE t.tbRecursoApelacion.idCorrRecursoApelacion = ?").setLong(0, numRecursoApelacion).uniqueResult();
            tbSolicitudAplicacion = object == null ? null : (TbSolicitudAplicacion) object;

        } catch (RuntimeException ex) {
            throw ex;
        }
        return tbSolicitudAplicacion;
    }

    @Override
    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(Session s, long numApelacion) throws Exception {

        TableBeanBinding_Recurso_Apelacion tableBeanBindingRecursoApelacion = null;
        try {
            tableBeanBindingRecursoApelacion = (TableBeanBinding_Recurso_Apelacion) s.getNamedQuery("TableBeanBinding_Recurso_Apelacion.getRecursoApelacionPorNumApelacion").setLong(0, numApelacion).uniqueResult();

        } catch (Exception e) {
            verlog.warn("buscarTableBeanBindingRecursoApelacion-------->" + e.getMessage());
            throw e;
        }
        return tableBeanBindingRecursoApelacion;
    }

    @Override
    public Long registrarActaExtrajudicial(Session s, TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial, TbReclamoFacadeLocal tbReclamoFacadeLocal) throws Exception {
        Long numReclamoActaExtrajudicial = null;
        Transaction transaccion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            //setear proceso reclamo            
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbReclamoActaExtrajudicial.getTbReclamo().getIdCorrReclamo());
            TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
            TbRecursoApelacion tbApelacion = tbReclamo.getTbRecursoApelacion();
            TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
            tbReclamoActaExtrajudicial.setIdEstadoProcesoReclamoT(Parametro.IdEstadoProcesoReclamoT_RECLAMO.getInt());

            if (tbNegociacion != null) {
                tbReclamoActaExtrajudicial.setTbNegociacion(tbNegociacion);
                tbReclamoActaExtrajudicial.setIdEstadoProcesoReclamoT(Parametro.IdEstadoProcesoReclamoT_NEGOCIACION.getInt());
            }
            if (tbRecursoReconsideracion != null) {
                tbReclamoActaExtrajudicial.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                tbReclamoActaExtrajudicial.setIdEstadoProcesoReclamoT(Parametro.IdEstadoProcesoReclamoT_RECONSIDERACION.getInt());
            }
            if (tbApelacion != null) {
                tbReclamoActaExtrajudicial.setTbRecursoApelacion(tbApelacion);
                tbReclamoActaExtrajudicial.setIdEstadoProcesoReclamoT(Parametro.IdEstadoProcesoReclamoT_APELACION.getInt());
            }
            tbReclamo.setTbReclamoActaExtrajudicial(tbReclamoActaExtrajudicial);
            s.save(tbReclamoActaExtrajudicial);
            //tbReclamoFacadeLocal.revertirEstadoOriginalRecibosEnReclamo(s, tbReclamo);
            //tbReclamoFacadeLocal.derivarReclamoFinalizado(s, tbReclamo, Parametro.IdTipoFinalizacionReclamo_ACTA_EXTRAJUDICIAL.getVal(), recibosRefacturados);            
            registrarComportamientoComercialActaExtrajudicial(s, tbReclamo, tbReclamoActaExtrajudicial.getFlagDesistimiento());
            tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, tbReclamoActaExtrajudicial.getFlagDesistimiento() ? Parametro.IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_DESISTIMIENTO : Parametro.IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_ACUERDO, null, null, tbReclamoActaExtrajudicial.getIdCorrReclamoActaExtrajudicial().toString(), false, null, Boolean.FALSE);
            transaccion.commit();
            s.clear();
            numReclamoActaExtrajudicial = tbReclamoActaExtrajudicial.getIdCorrReclamoActaExtrajudicial();

        } catch (RuntimeException e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.warn("guardarTbReclamoActaExtrajudicial-------->" + e.getMessage());
            throw e;
        }
        return numReclamoActaExtrajudicial;
    }

    public void notificarReclamoToMedicionAndLaboratorio(TbReclamo tbReclamo) throws Exception {
        List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistemaAndNumRol(Parametro.IdArea_MEDICION.getInt(), Parametro.RolUsuario_PERFIL_CM_REGPRUCON.getInt());
        int idProvinciaReclamo = tbReclamo.getIdProvincia();
        int idDistritoReclamo = tbReclamo.getIdDistrito();
        int idProvinciaUsuario, idDistritoUsuario;
        for (se_TableBeanBinding_UsuariosPorSistema usuario : lista) {
            idProvinciaUsuario = usuario.getProvincia();
            idDistritoUsuario = usuario.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvinciaReclamo && (idDistritoUsuario == 0 || idDistritoUsuario == idDistritoReclamo))) {
//                String msj = "SOLICITUD DE CONTRASTACION DE MEDIDOR CON RECLAMO NUM: " + tbReclamo.getIdCorrReclamo() + ". PARA IMPRIMIR FORMATO 7 IR A LA OPCION DEL MENU DUPLICADOS.";
//                administrarAlertasDAO.guardarNotificacion("99999999", usuario.getId_usuario(), msj); //USUARIO SISGECO
            }
        }
    }

    private void registrarComportamientoComercialActaExtrajudicial(Session s, TbReclamo tbReclamo, Boolean flagDesistimiento) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if (tbReclamo.getTbSuministro() != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE ACTA EXTRAJUDICIAL POR " + (flagDesistimiento ? "DESISTIMIENTO" : "ACUERDO") + " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(new Date());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ACTA_EXTRAJUDICIAL.getVal());
            comportamientoComercial.setNumAnexo("" + tbReclamo.getTbReclamoActaExtrajudicial().getIdCorrReclamoActaExtrajudicial());
            comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
            s.save(comportamientoComercial);
        }
    }

    private void derivarRecursoApelacionRegistroSolicitudAplicacion(Session s, TbSolicitudAplicacion tbSolicitudAplicacion) {

        TbRecursoApelacion tbRecursoApelacion = tbSolicitudAplicacion.getTbRecursoApelacion();
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
        Date fecha = Calendar.getInstance().getTime();
        verlog.info("RECURSO APELACION " + tbRecursoApelacion.toString());

        if (!Parametro.IdArea_FACTURACION.getVal().equals(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT())) {
            tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
            tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
            tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
            tbSeguimientoRecursoApelacion.setTareaAreaActual("SE REGISTRÓ SOLICITUD DE APLICACIÓN N° " + tbSolicitudAplicacion.getIdCorrTbSolicitudAplicacion() + ", DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + ", DE RECLAMO N° " + tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
            tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_FACTURACION.getVal());
            tbSeguimientoRecursoApelacion.setTareaAreaSiguiente("EJECUTAR REBAJA.");
            tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
            tbSeguimientoRecursoApelacion.setIdUsuario(servicioUsuario.getDniUsuario());
            s.save(tbSeguimientoRecursoApelacion);
            s.flush();

            tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
            tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
            //esto debe hacerse al registrar la resolucion
            //tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_RESUELTO_POR_SUNASS.getVal());
            s.update(tbRecursoApelacion);
            s.flush();
        }
    }

    @Override
    public Boolean registrarQueja(Session s, TbQueja tbQueja, TbQuejaSolicitante tbQuejaSolicitante, List<TbQuejaPruebas> listaQuejaPruebas) throws Exception {
//        Transaction transaccion = null;
        Boolean valor=false;
        try {
//            transaccion = s.beginTransaction();
//            transaccion.begin();            
            Long idCorrQueja = Funciones.getSiguienteCorrelativoTabla(s, "TbQueja", "idCorrQueja");
            tbQueja.setIdCorrQueja(idCorrQueja);
            s.save(tbQueja);
            tbQuejaSolicitante.setIdCorrQueja(tbQueja.getIdCorrQueja());
            s.save(tbQuejaSolicitante);
            if (listaQuejaPruebas != null) 
                for (TbQuejaPruebas tbQuejaPruebas : listaQuejaPruebas){
                    Long idCorrQuejaPruebas = Funciones.getSiguienteCorrelativoTabla(s, "TbQuejaPruebas", "idCorrQuejaPruebas");
                    tbQuejaPruebas.setIdCorrQuejaPruebas(idCorrQuejaPruebas);
                    s.save(tbQuejaPruebas);
                }
            if(tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal())){
                TbProblema tbProblema = (TbProblema) s.get(TbProblema.class, tbQueja.getIdCorrProblemaReclamo());
                tbProblema.setFlagTieneQueja(Boolean.TRUE);
                tbProblema.setFlagQuejaAtendida(Boolean.FALSE);
                tbProblema.setIdCorrQueja(tbQueja.getIdCorrQueja());
            }else
                if(tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal())){
                    TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbQueja.getIdCorrProblemaReclamo());
                    tbReclamo.setFlagTieneQueja(Boolean.TRUE);
                    tbReclamo.setFlagQuejaAtendida(Boolean.FALSE);
                    tbReclamo.setIdCorrQueja(tbQueja.getIdCorrQueja());
                }
            s.flush();
            derivarQuejaDespuesDeRegistrar(s, tbQueja);
            if (tbQueja.getTbSuministro() != null) registrarComportamientoComercialQueja(s, tbQueja);
            if(tbQuejaSolicitante.getEmail()!= null && tbQuejaSolicitante.getEmail().trim().length()>0)                           
                enviarQuejaPorEmail(s, tbQueja, tbQuejaSolicitante, listaQuejaPruebas);
//            transaccion.commit();
            valor=true;
        } catch (Exception ex) {
            valor=false;
            verlog.error("registrarQueja --->" + ex.getMessage());
//            if (transaccion != null) transaccion.rollback();
            throw ex;
        }
        return valor;
    }
    
    private void enviarQuejaPorEmail(Session s, TbQueja tbQueja, TbQuejaSolicitante tbQuejaSolicitante, List<TbQuejaPruebas> listaQuejaPruebas) throws Exception{        
        
        Map<String, Object> parametrosEmail = new HashMap<String, Object>();        
        Map parametrosReporteProblema = new HashMap();        
        JasperPrint jasperPrint;
        byte[] archivo;
        String descProvincia;
        String descDistrito;
        String desNumInscripcion;
        StringBuilder documentosAdjuntosParaEmailAux  = new StringBuilder("");
        String documentosAdjuntosParaEmail = "";
        try {
        descProvincia = servicioUsuario.getDescripcionProvincia(tbQueja.getIdProvincia());
        descDistrito = servicioUsuario.getDescripcionDistrito(tbQueja.getIdProvincia(), tbQueja.getIdDistrito());
        
        desNumInscripcion = tbQueja.getTbSuministro() == null ? "":" DEL SUMINISTRO N° " + tbQueja.getTbSuministro().getNumInscripcion();
                
        if(Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger().equals(tbQueja.getIdTipoPlataformaT())){            
            documentosAdjuntosParaEmailAux.append("\n\nDocumentos adjuntos cargados: ");
            for (TbQuejaPruebas tbQuejaPrueba : listaQuejaPruebas) {                
                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                 dda.setIdTipoDocumentoAdjuntoT(tbQuejaPrueba.getIdTipoDocumentoAdjuntoT());
                 dda.setUrl(tbQuejaPrueba.getUrl());
                 dda.setNombreArchivo(tbQuejaPrueba.getNombreArchivo());                 
                 documentosAdjuntosParaEmailAux.append("\n\n");
                 documentosAdjuntosParaEmailAux.append(tbQuejaPrueba.getIdTipoDocumentoAdjuntoT());
                 documentosAdjuntosParaEmailAux.append(". ");
                 documentosAdjuntosParaEmailAux.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbQuejaPrueba.getIdTipoDocumentoAdjuntoT()));
                 documentosAdjuntosParaEmailAux.append("( ");
                 documentosAdjuntosParaEmailAux.append(tbQuejaPrueba.getUrl());
                 documentosAdjuntosParaEmailAux.append(" )");
                 documentosAdjuntosParaEmailAux.append(", ");             
            }
            documentosAdjuntosParaEmail = documentosAdjuntosParaEmailAux.substring(0,documentosAdjuntosParaEmailAux.length()-2) + ".";
        }                        
        parametrosEmail.put("MENSAJE", Constantes.QU_MENSAJE_CUERPO_EMAIL_REGISTRO + tbQueja.getIdCorrQueja() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
        parametrosEmail.put("SUB_MENSAJE", Constantes.QU_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ + " " + documentosAdjuntosParaEmail);
        parametrosEmail.put("OTRA_QUEJA_BTN", false);
        
        String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_QUEJA, parametrosEmail);
        parametrosReporteProblema.put("num_queja", tbQueja.getIdCorrQueja());
        parametrosReporteProblema.put("duplicado", false);
        parametrosReporteProblema.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        jasperPrint = reporteDAOLocal.generarReporte(s, "Rep_Mac_Queja.jasper", parametrosReporteProblema);
        archivo = JasperExportManager.exportReportToPdf(jasperPrint);
        
        String anexoTituloMensaje = "(" + Constantes.QU_CODIGO_PARA_CORREO + "/" + descProvincia + " - " + descDistrito + ")";
        String tituloEmailASolicitante = Constantes.QU_TITULO_EMAIL_SOLICITANTE + tbQueja.getIdCorrQueja();
        String tituloEmailAMac = tituloEmailASolicitante + " "+ anexoTituloMensaje;        
        String nombreArchivoEnviar = "QUEJA N° " + tbQueja.getIdCorrQueja() + ".pdf";
        if (!mensajero.sendEmail(tbQuejaSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, nombreArchivoEnviar, archivo, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        if (!mensajero.sendEmail(servicioUsuario.getEmailZonal(tbQueja.getIdProvincia()), tituloEmailAMac, mensaje, null, nombreArchivoEnviar, archivo, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        
        } catch (IOException ex) {
            System.out.println("JRException: " + ex.toString());            
            throw ex;        
        } catch (JRException ex) {
            System.out.println("JRException: " + ex.toString());
            throw ex;
        }                
    }

    private void derivarQuejaDespuesDeRegistrar(Session s, TbQueja tbQueja) {
        TbSeguimientoQuejas tbSeguimientoQuejas = new TbSeguimientoQuejas();
        //Long idCorrSeguimientoQuejas = Funciones.getSiguienteCorrelativoTabla(s, "TbSeguimientoQuejas", "idCorrSeguimientoQuejas");
        //tbSeguimientoQuejas.setIdCorrSeguimientoQuejas(idCorrSeguimientoQuejas);
        tbSeguimientoQuejas.setTbQueja(tbQueja);
        tbSeguimientoQuejas.setFechaTareaRealizada(tbQueja.getFechaRegistro());
        tbSeguimientoQuejas.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoQuejas.setTareaAreaActual("REGISTRAR QUEJA");
        tbSeguimientoQuejas.setIdAreaSiguienteT(tbQueja.getTbTipoReclamoProblema().getIdAreaSiguienteT());
        tbSeguimientoQuejas.setTareaAreaSiguiente("EVALUAR QUEJA");
        tbSeguimientoQuejas.setFechaSeguimiento(tbQueja.getFechaRegistro());
        tbSeguimientoQuejas.setIdUsuario(tbQueja.getIdUsuarioRegistro());

        s.save(tbSeguimientoQuejas);
        tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
        tbQueja.setFechaSeguimientoUlt(tbSeguimientoQuejas.getFechaSeguimiento());
        tbQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_RECEPCIONADO.getVal());
        s.update(tbQueja);
        s.flush();

    }
    
     private void registrarComportamientoComercialQueja(Session s, TbQueja tbQueja) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        Long numProblemaReclamo=tbQueja.getIdCorrProblemaReclamo();
        String problemaReclamo =(tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal()) ?"PROBLEMA":"RECLAMO") + " N° " +  numProblemaReclamo;
        comportamientoComercial.setDescripcion("REGISTRO DE QUEJA N° " + tbQueja.getIdCorrQueja() + " DE " + problemaReclamo + " POR USUARIO " + servicioUsuario.getDniUsuarioPlataforma()+ " - " + servicioUsuario.getUsuarioLogueadoPlataforma());
        comportamientoComercial.setFechaProceso(tbQueja.getFechaRegistro());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_QUEJA.getVal());
        comportamientoComercial.setNumAnexo("" + tbQueja.getIdCorrQueja());
        comportamientoComercial.setTbSuministro(tbQueja.getTbSuministro());
        s.save(comportamientoComercial);
    }
}
