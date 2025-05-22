/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import comercial.entity.*;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.PlantillaServicio;
import sisgeco.mail.EnviaMail;

/**
 *
 * @author pjatoche
 */
public class ReconsideracionDao implements ReconsideracionDaoLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;
    @Autowired
    private PlantillaServicio plantillaServicio;
    private static Logger verlog = LoggerFactory.getLogger(ReconsideracionDao.class);

    private void derivarReconsideracionDespuesDeRegistrar(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) {
        TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion = new TbSeguimientoRecursoReconsideracion();
        tbSeguimientoRecursoRecosideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
        tbSeguimientoRecursoRecosideracion.setFechaTareaRealizada(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
        tbSeguimientoRecursoRecosideracion.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoRecursoRecosideracion.setTareaAreaActual("REGISTRAR RECURSO DE RECONSIDERACION");
        tbSeguimientoRecursoRecosideracion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoRecursoRecosideracion.setTareaAreaSiguiente("EVALUAR RECURSO DE RECONSIDERACION");
        tbSeguimientoRecursoRecosideracion.setFechaSeguimiento(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
        tbSeguimientoRecursoRecosideracion.setIdUsuario(tbRecursoReconsideracion.getDniUsuario());
        s.save(tbSeguimientoRecursoRecosideracion);
        s.flush();

        tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
        tbRecursoReconsideracion.setFechaSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getFechaSeguimiento());
        s.update(tbSeguimientoRecursoRecosideracion);
        s.flush();
    }

    @Override
    public void registrarRecursoReconsideracion(Session s, TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, List<TbRecursoReconsideracionMesesReclamados> listaReconsideracionMesesReclamadoses, List<TbRecursoReconsideracionDetalleRecibos> listaReconsideracionDetalleReciboses, TbReclamoInspeccionExterna tbReclamoInspeccionExterna, TbReclamoInspeccionInterna tbReclamoInspeccionInterna, TbReclamoInspeccionPersona tbReclamoInspeccionPersona, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas, TbReclamoMedidorPc tbReclamoMedidorPc) throws Exception {
        Transaction transaction = s.beginTransaction();
        try {            
            s.save(tbRecursoReconsideracion);
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();            
            tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_RECONSIDERACION.getVal());
            s.save(tbReclamo);            
            tbRecursoReconsideracionSolicitante.setIdCorrRecursoReconsideracion(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            tbRecursoReconsideracionSolicitante.setTbRecursoReconsideracion(tbRecursoReconsideracion);
            s.save(tbRecursoReconsideracionSolicitante);
            for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : listaTbRecursoReconsideracionPruebas) {
                tbRecursoReconsideracionPruebas.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbRecursoReconsideracionPruebas);
            }
            for (TbRecursoReconsideracionDetalleRecibos tbRecursoReconsideracionDetalleRecibos : listaReconsideracionDetalleReciboses) {
                tbRecursoReconsideracionDetalleRecibos.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbRecursoReconsideracionDetalleRecibos);
            }
            for (TbRecursoReconsideracionMesesReclamados tbRecursoReconsideracionMesesReclamados : listaReconsideracionMesesReclamadoses) {
                tbRecursoReconsideracionMesesReclamados.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbRecursoReconsideracionMesesReclamados);
            }
            if (tbReclamoMedidorPc != null) {                
                tbReclamoMedidorPc.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbReclamoMedidorPc);
            }
            Boolean flagUsuarioSolicitaInspeccion = tbRecursoReconsideracion.getFlagUsuarioSolicitaInspeccion();
            verlog.debug("flagUsuarioSolicitaInspeccion: "+ flagUsuarioSolicitaInspeccion);
            if (flagUsuarioSolicitaInspeccion != null && Boolean.TRUE.equals(flagUsuarioSolicitaInspeccion)) {
                s.save(tbReclamoInspeccionPersona);
                tbReclamoInspeccionExterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                tbReclamoInspeccionInterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                tbReclamoInspeccionInterna.setIdCorrTbReclamoInspeccionPersona(BigInteger.valueOf(tbReclamoInspeccionPersona.getIdCorrTbReclamoInspeccionPersona()));
                tbReclamoInspeccionExterna.setIdCorrTbReclamoInspeccionPersona(BigInteger.valueOf(tbReclamoInspeccionPersona.getIdCorrTbReclamoInspeccionPersona()));
                s.save(tbReclamoInspeccionExterna);
                s.save(tbReclamoInspeccionInterna);
                tbReclamoInspeccionPersona.setTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
                tbReclamoInspeccionPersona.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
                s.update(tbReclamoInspeccionPersona);
            }
            if(tbRecursoReconsideracion.getFlagEsExtemporaneo()){//Si es null -> esExtemporanea
                tbReclamosResolucionesExtemporaneas.setIdCorrTbReclamosResolucionesExtemporaneas(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
                tbReclamosResolucionesExtemporaneas.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbReclamosResolucionesExtemporaneas);
            }
            s.flush();
            derivarReconsideracionDespuesDeRegistrar(s, tbRecursoReconsideracion);
            registrarComportamientoComercialReconsideracion(s, tbRecursoReconsideracion);
            // enviarRecursoReconsideracionPorEmail(s, tbRecursoReconsideracion, tbRecursoReconsideracionSolicitante);
            transaction.commit();
        } catch (RuntimeException e) {
            verlog.warn("registrarRecurso de Reconsideracion,-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
    
    private void enviarRecursoReconsideracionPorEmail(Session s, TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante) throws Exception {        
        if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger().equals(tbRecursoReconsideracion.getIdTipoPlataformaT())){ // REGISTRADO POR OFICINA VIRTUAL            
            Map<String, Object> parametrosEmail = new HashMap<String, Object>();
            Map<String, byte[]> documentosAdjuntosParaMacPorRecursoReconsideracionOV = new HashMap<String, byte[]>();
            Map parametrosReporteRecursoReconsideracion = new HashMap();
            JasperPrint jpFormatoReclamo;
                    
            String descProvincia = servicioUsuario.getDescripcionProvincia(tbRecursoReconsideracion.getIdProvincia());
            String descDistrito = servicioUsuario.getDescripcionDistrito(tbRecursoReconsideracion.getIdProvincia(), tbRecursoReconsideracion.getIdDistrito());
            String desNumInscripcion = tbRecursoReconsideracion.getNumInscripcion()== null ? "" : " DEL SUMINISTRO N° " + tbRecursoReconsideracion.getNumInscripcion();
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            String desTipologia = tbReclamo.getTbTipoReclamoProblema().getDescripcion();
            
            parametrosEmail.put("MENSAJE", Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
            parametrosEmail.put("SUB_MENSAJE", Constantes.getRRRMensajeCuerpoEmail2(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion(), tbReclamo.getIdCorrReclamo(), desTipologia));
            
            String idTipoDocumentoT = tbRecursoReconsideracionSolicitante.getIdTipoDocumentoT();
            String idCliente = tbRecursoReconsideracionSolicitante.getIdCliente();           
            Long numInscripcion = tbRecursoReconsideracion.getNumInscripcion();                                            
            TbClienteOficinaVirtual tbClienteOficinaVirtual = (TbClienteOficinaVirtual) s.getNamedQuery("TbClienteOficinaVirtual.findByNumDocumentoClienteNumInscripcionConfirmado").setString("idTipoDocumentoT", idTipoDocumentoT).setString("idCliente", idCliente).setLong("numInscripcion", numInscripcion).setBoolean("flagConfirmado", true).setMaxResults(1).uniqueResult();                                     
            String urlImagenDocumentoIdentidad = tbClienteOficinaVirtual.getUrlImagenDocumentoIdentidad();            
            String extension = urlImagenDocumentoIdentidad.split("\\.")[urlImagenDocumentoIdentidad.split("\\.").length-1];
            String nombreArchivoDocumentoIdentidad = Parametro.getTipoDocumento(idTipoDocumentoT).getDescripcion() + " "+ idCliente + "." + extension;            
            String textoOV = " EN LA OFICINA VIRTUAL DE EPS GRAU S.A. ";
            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_RECURSO_RECONSIDERACION, parametrosEmail);
            String anexoTituloMensaje = "(" + Constantes.RRR_CODIGO_PARA_CORREO + "/" + descProvincia + " - " + descDistrito + ")";
            String tituloEmailASolicitante = Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + textoOV;
            String tituloEmailAMacReclamoOV = Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + textoOV + anexoTituloMensaje;                        
            String emailZonal = servicioUsuario.getEmailZonal(tbRecursoReconsideracion.getIdProvincia());
            String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbRecursoReconsideracion.getIdProvincia());          
            
            parametrosReporteRecursoReconsideracion.put("num_reclamo", tbReclamo.getIdCorrReclamo());
            parametrosReporteRecursoReconsideracion.put("duplicado", false);
            parametrosReporteRecursoReconsideracion.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
//            jpFormatoReclamo = reporteDAOLocal.generarReporte(s, esReclamoVMA ? "Rep_MAC_FormatoReclamoReferidoVMA_Nuevo.jasper" : "Rep_MAC_Reclamo_Presentacion.jasper", parametrosReporteReclamo);
//            archivoFormatoReclamo = JasperExportManager.exportReportToPdf(jpFormatoReclamo);
//            String nombreArchivoFormatoReclamo = "RECLAMO N° " + tbReclamo.getIdCorrReclamo() + ".pdf";
//            documentosAdjuntos.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo); 
            
//            byte[] archivoDocumentoIdentidad = huaweiClienteServicio.downloadFileTos3bucket(urlImagenDocumentoIdentidad);
//            documentosAdjuntosParaMacPorRecursoReconsideracionOV.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo);
//            documentosAdjuntosParaMacPorRecursoReconsideracionOV.put(nombreArchivoDocumentoIdentidad, archivoDocumentoIdentidad);
//            System.out.println("=== SE ENVIARA CORREO A SOLICITANTE");
//            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbRecursoReconsideracionSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");
//            System.out.println("=== SE ENVIARA CORREO A SISGECO");
//            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");                        
//            System.out.println("=== SE ENVIARA CORREO A ZONAL");
//            if (!mensajero.sendEmail(emailZonal, tituloEmailAMacReclamoOV, mensaje, null, null, null, documentosAdjuntosParaMacPorReclamoOV)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");            
        }                
        System.out.println("=== CORREOS ENVIADO ==="); 
    }
    
    private void registrarComportamientoComercialReconsideracion(Session s,TbRecursoReconsideracion tbRecursoReconsideracion){
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if(tbRecursoReconsideracion.getNumInscripcion() != null){
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE RECURSO DE RECONSIDERACIÓN DE RECLAMO N° "+tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo()+" POR USUARIO "+ servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RECURSO_RECONSIDERACION.getVal());
            comportamientoComercial.setNumAnexo("" + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            comportamientoComercial.setTbSuministro(tbRecursoReconsideracion.getTbReclamo().getTbSuministro());            
            s.save(comportamientoComercial);
        }
    }

    @Override
    public void derivarRecursoReconsideracion(Session s, TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion) {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(tbSeguimientoRecursoRecosideracion);
            TbRecursoReconsideracion tbRecursoReconsideracion = tbSeguimientoRecursoRecosideracion.getTbRecursoReconsideracion();
            tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
            tbRecursoReconsideracion.setFechaSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getFechaSeguimiento());
            s.update(tbRecursoReconsideracion);
            s.flush();
            tx.commit();
        } catch (HibernateException e) {
            verlog.warn("ReclamoDao --->" + e.getMessage());
            if (tx != null) tx.rollback();            
            throw e;
        }
    }
}
