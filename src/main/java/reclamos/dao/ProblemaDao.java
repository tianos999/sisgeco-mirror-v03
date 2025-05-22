/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import comercial.dao.entity.TbProblemaConformidadFacadeLocal;
import comercial.dao.entity.TbProblemaConformidadRealizadaFacadeLocal;
import comercial.dao.entity.TbProblemaFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbOrdenTrabajo;
import comercial.entity.TbProblema;
import comercial.entity.TbProblemaConformidad;
import comercial.entity.TbProblemaConformidadRealizada;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import controlmedidores.dao.ReporteDAOLocal;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import servicio.PlantillaServicio;
import sisgeco.mail.EnviaMail;
import helper.Fecha;
import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import pojo.RespuestaData;

/**
 *
 * @author pjatoche
 */
public class ProblemaDao implements ProblemaDaoLocal {

    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired
    private ReporteDAOLocal reporteDAOLocal;
    @Autowired
    private TbProblemaConformidadFacadeLocal tbProblemaConformidadFacadeLocal;
    @Autowired
    private TbProblemaConformidadRealizadaFacadeLocal tbProblemaConformidadRealizadaFacadeLocal;
    @Autowired
    private TbProblemaFacadeLocal tbProblemaFacadeLocal;
//    @Autowired
//    private ProblemasBusinessLocal problemasBusinessLocal;

    private void derivarProblemaDespuesDeRegistrar(Session s, TbProblema tbProblema, String emailSolicitante) {
        TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
        if (tbTipoReclamoProblema.getIdAreaSiguienteT() == null) throw new ExceptionReclamos("TIPO PROBLEMA SELECCIONADO NO TIENE DEFINIDO EL ÁREA A DERIVAR. ACTUALICE EN MANTENIMIENTO DE TIPO DE RECLAMO PROBLEMAS.");
        String descripcionProblema = tbProblema.getDescripcionProblema();
        String tareaActual = "SE REGISTRÓ PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() + (emailSolicitante != null ? ". SE ENVIÓ FORMATO DE PROBLEMA AL EMAIL DEL SOLICITANTE " + emailSolicitante: "") + ". DESCRIPCIÓN: " + descripcionProblema + ".";
        TbSeguimientoProblema tbSeguimientoProblema = new TbSeguimientoProblema();
        tbSeguimientoProblema.setTbProblema(tbProblema);
        tbSeguimientoProblema.setFechaTareaRealizada(tbProblema.getFecha());
        tbSeguimientoProblema.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());        
        tbSeguimientoProblema.setTareaAreaActual(tareaActual);
        tbSeguimientoProblema.setIdAreaSiguienteT(tbProblema.getTbTipoReclamoProblema().getIdAreaSiguienteT());
        tbSeguimientoProblema.setTareaAreaSiguiente("EVALUAR PROBLEMA.");
        tbSeguimientoProblema.setFechaSeguimiento(tbProblema.getFecha());
        tbSeguimientoProblema.setIdUsuario(tbProblema.getDniUsuarioRecepcion());
        s.save(tbSeguimientoProblema);
        s.flush();
        tbProblema.setNumSeguimientoUlt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().intValue());
        tbProblema.setFechaSeguimientoUlt(tbSeguimientoProblema.getFechaSeguimiento());
        s.update(tbSeguimientoProblema);
        s.flush();
    }

    @Override
    public void registrarProblema(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante, TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception{
        try {
            Date time = Calendar.getInstance().getTime();
            tbProblema.setFecha(time);
            tbProblema.setFechaSeguimientoUlt(time);
            tbProblema.setNumSeguimientoUlt(0);//luego cambia al derivar
            TbOrdenTrabajo tbOrdenTrabajo = new TbOrdenTrabajo();
            tbOrdenTrabajo.setTbProblema(tbProblema);
            tbOrdenTrabajo.setIdEstado(Parametro.IdEstadoOrdenTrabajo_EMITIDA.getVal());            
            
            s.save(tbProblema);
            s.flush();
            tbProblemaSolicitante.setTbProblema(tbProblema);
            tbProblemaSolicitante.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
            s.save(tbProblemaSolicitante);
            s.flush();                                    
            if (tbProblemaDocumentosAdjuntos != null && tbProblemaDocumentosAdjuntos.getUrl()!=null) {
                    tbProblemaDocumentosAdjuntos.setTbProblema(tbProblema); //tbProblemaDocumentosAdjuntos.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());                    
                    s.save(tbProblemaDocumentosAdjuntos);
                    s.flush();            
            }
            derivarProblemaDespuesDeRegistrar(s, tbProblema, tbProblemaSolicitante.getEmail());            
            if(tbProblema.getTbSuministro() != null) registrarComportamientoComercialRegistroProblema(s, tbProblema, tbProblemaSolicitante.getEmail()); 
            if(tbProblemaSolicitante.getEmail()!= null && tbProblemaSolicitante.getEmail().trim().length()>0)
                //if(tbProblemaSolicitante.getEmail().trim().length()>0) {
                    enviarProblemaPorEmail(s, tbProblema, tbProblemaSolicitante);
                    //enviarCorreoElectronicoProblema(tbProblema);//test
                //}//if(tbProblemaSolicitante.getEmail().trim().length()>0) flagCorreoEnviado = mensajero.sendEmail(tbProblemaSolicitante.getEmail().trim(), "REGISTRO PROBLEMA 1", "TEST 1", null, null); //"http://localhost:8080/SistemaComercialEPS/seguridadComercial/imprimirSolicitudAtencionProblema.htm?filename=reporte&format=pdf&idCorrProblema=214386&idTipoProblema=1&visorpdf");                                
                //if (mensajero.conectarServidorMail()) { mensajero.completaDatos(tbProblemaSolicitante.getEmail().trim(), "REGISTRO PROBLEMA 2", "TEST 2", null, null); mensajero.ejecutarEnvio();}                                    
            s.save(tbOrdenTrabajo);
            s.flush();            
        } catch (RuntimeException e) {
            System.out.println("registrarProblema: " + e.toString());
            throw e;
        }
    }
    
    private void enviarCorreoElectronicoProblema(TbProblema tbProblema){
        TbProblemaSolicitante tbProblemaSolicitante = tbProblema.getTbProblemaSolicitante();
        String correoElectronicoSolicitante = "denyls@hotmail.com";
        if(correoElectronicoSolicitante != null && !correoElectronicoSolicitante.isEmpty()){
            TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
            Fecha fechaRegistroProblema = new Fecha(tbProblema.getFecha());
            Fecha horaRegistroProblema = new Fecha(tbProblema.getHora(), Fecha.DATE_FORMAT_HOUR);            
            Fecha horaSolucionProblema = new Fecha(Calendar.getInstance().getTime());
            String asuntoEmail = "CONFORMIDAD DE PROBLEMA EPSGRAU S.A. N° " + tbProblema.getIdCorrTbProblemas();
            String mensajeMail = "";
            String inicioDocumento = "<!DOCTYPE html><html lang='es'><head><meta charset='utf-8'></head><body style='font-family: Helvetica;'>";
            String inicioContainer = "<div style='margin:0 auto;text-align:center;'>";
            String findiv = "</div>";
            String finDocumento = " </body></html>";
            mensajeMail += inicioDocumento;
            mensajeMail += inicioContainer;
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/19865.png' alt='EPS GRAU S.A.'/>";
            mensajeMail += "<br><br><p style='color: #26457C;display: inline;'>Te informamos que se ha solucionado el problema:</p>";
            mensajeMail += "<br><br><p style='color: #26457C'>PROBLEMA N&deg;: <strong>" + tbProblema.getIdCorrTbProblemas() + "</strong>";
            mensajeMail += "<br><br>FECHA DE REGISTRO: <strong>" + fechaRegistroProblema.getFecha() + "</strong>";
            mensajeMail += "<br><br>HORA DE REGISTRO: <strong>" + horaRegistroProblema.getFecha() + "</strong>";
            mensajeMail += "<br><br>TIPO DE PROBLEMA: <strong>" + tbTipoReclamoProblema.getIdCorrTipoReclamoProblema() +" - "+ tbTipoReclamoProblema.getDescripcion()+ "</strong>";            
            mensajeMail += "<br><br>HORA DE SOLUCI&Oacute;N: <strong>" + horaSolucionProblema.getFecha()+"</strong><br></p>";
//            mensajeMail += "<a href='https://sisgeco.epsgrau.pe/sisgeco-ws/problema/enroll/"+tbProblemaConformidad.getTokenParaConfirmacion()+"'>CONFIRMAR SOLUCI&Oacute;N DE PROBLEMA</a><br>";
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/19881.jpeg' alt='QU&Eacute;DATE EN CASA' />";
            mensajeMail += findiv;//fin de container
            mensajeMail += finDocumento;//fin de documento
            if (mensajero.conectarServidorMail()) {
                mensajero.completaDatos(mensajero.getUsuario(), correoElectronicoSolicitante, asuntoEmail, mensajeMail, null, null, null, null);
                mensajero.ejecutarEnvio();
            }
        }
    }
    
    private void enviarProblemaPorEmail(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante) throws Exception{        
        
        Map<String, Object> parametrosEmail = new HashMap<String, Object>();        
        Map parametrosReporteProblema = new HashMap();        
        JasperPrint jasperPrint;
        byte[] archivo;
        Integer idTipoProblema;
        String desProblema, descProvincia, descDistrito, desNumInscripcion, formato1_o_anexo6;        
        try {
            desProblema = tbProblema.getTbTipoReclamoProblema().getDescripcion();
            idTipoProblema = Integer.valueOf(tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT());
            descProvincia = servicioUsuario.getDescripcionProvincia(tbProblema.getIdProvincia());
            descDistrito = servicioUsuario.getDescripcionDistrito(tbProblema.getIdProvincia(), tbProblema.getIdDistrito());        
            desNumInscripcion = tbProblema.getTbSuministro() == null ? "":" DEL SUMINISTRO N° " + tbProblema.getTbSuministro().getNumInscripcion();

            parametrosReporteProblema.put("id_corr_problema", tbProblema.getIdCorrTbProblemas());
            parametrosReporteProblema.put("duplicado", false);
            parametrosReporteProblema.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());        

            if (idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt())) {                
                    jasperPrint = reporteDAOLocal.generarReporte(s, "Rep_Mac_Solicitud_Atencion_Problemas_Alcance_General.jasper", parametrosReporteProblema);
                    formato1_o_anexo6 = Constantes.PR_TITULO_EMAIL_SOLICITANTE_ANEXO6;
            }else
                if (idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getInt())){
                    jasperPrint = reporteDAOLocal.generarReporte(s, "Rep_Mac_Solicitud_Atencion_Problemas_Particulares.jasper", parametrosReporteProblema);
                    formato1_o_anexo6 = Constantes.PR_TITULO_EMAIL_SOLICITANTE_FORMATO1;
                } else throw new ExceptionComercial("TIPO DE PROBLEMA DESCONOCIDO");

            //parametrosEmail.put("MENSAJE", Constantes.PR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbProblema.getIdCorrTbProblemas() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
            parametrosEmail.put("MENSAJE", Constantes.PR_MENSAJE_CUERPO_EMAIL_INICIO + Constantes.PR_MENSAJE_CUERPO_EMAIL_REGISTRO_2 + formato1_o_anexo6 + tbProblema.getIdCorrTbProblemas() + Constantes.PR_MENSAJE_CUERPO_EMAIL_TIPOLOGIA + "\""+ desProblema + "\", "+ desNumInscripcion + " de " + descProvincia + " - " + descDistrito + Constantes.PR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ_2);
            //parametrosEmail.put("SUB_MENSAJE", Constantes.PR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ);
            parametrosEmail.put("SUB_MENSAJE", Constantes.PR_MENSAJE_CUERPO_EMAIL_PLAZO_CONFORMIDAD);
            parametrosEmail.put("OTRO_PROBLEMA_BTN", false);

            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_PROBLEMA, parametrosEmail);        
            archivo = JasperExportManager.exportReportToPdf(jasperPrint);

            String anexoTituloMensaje = "(" + Constantes.PR_CODIGO_PARA_CORREO + "/" + descProvincia + " - " + descDistrito + ")";
            String tituloEmailASolicitante = Constantes.PR_TITULO_EMAIL_SOLICITANTE_2 + formato1_o_anexo6 + tbProblema.getIdCorrTbProblemas();
            String tituloEmailAMac = tituloEmailASolicitante + " "+ anexoTituloMensaje;        
            String nombreArchivoEnviar = "PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() + ".pdf";
            String emailZonal = servicioUsuario.getEmailZonal(tbProblema.getIdProvincia());
            String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbProblema.getIdProvincia());

            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbProblemaSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, nombreArchivoEnviar, archivo, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, nombreArchivoEnviar, archivo, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");            
            //if(Parametro.idTipoPlataformaT_SISGECO.getInt() == tbProblema.getIdTipoPlataformaT()) if (!mensajero.sendEmail(servicioUsuario.getEmailZonal(tbProblema.getIdProvincia(), tbProblema.getIdDistrito()), tituloEmailAMac, mensaje, null, nombreArchivoEnviar, archivo)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");

        } catch (IOException ex) {
            System.out.println("IOException_enviarProblemaPorEmail: " + ex.toString());            
            throw ex;        
        } catch (JRException ex) {
            System.out.println("JRException_enviarProblemaPorEmail: " + ex.toString());
            throw ex;
        }                
    } 
    
    private void registrarComportamientoComercialRegistroProblema(Session s, TbProblema tbProblema, String emailSolicitante) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String email = emailSolicitante!= null ? "":" Y NOTIFICACIÓN AL EMAIL " + emailSolicitante;
        Parametro parametroUsuarioWeb = Parametro.idUsuarioSistema_USUARIO_WEB;
        if (parametroUsuarioWeb.getVal().equals(tbProblema.getDniUsuarioRecepcion())) comportamientoComercial.setDescripcion("REGISTRO DE PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() + email +" POR USUARIO " + parametroUsuarioWeb.getVal() + " - " + parametroUsuarioWeb.getDescripcion());
        else  comportamientoComercial.setDescripcion("REGISTRO DE PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() + email + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());        
        comportamientoComercial.setFechaProceso(tbProblema.getFecha());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_PROBLEMA.getVal());
        comportamientoComercial.setNumAnexo("" + tbProblema.getIdCorrTbProblemas());
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbProblema.getTbSuministro().getNumInscripcion()).uniqueResult();
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }
    
    @Override  
    public void enviarEmailNotificacionAtencionProblema(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante, TbProblemaConformidadRealizada tbProblemaConformidadRealizada) throws Exception{

        Map<String, Object> parametrosEmail = new HashMap<String, Object>();        
        Integer idTipoProblema = Integer.valueOf(tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT());
        String formato1_o_anexo6 = (idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt())) ? Constantes.PR_TITULO_EMAIL_SOLICITANTE_ANEXO6 : (idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getInt()) || idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getInt()) ? Constantes.PR_TITULO_EMAIL_SOLICITANTE_FORMATO1: "");
        parametrosEmail.put("nombre", tbProblemaSolicitante.getNombres());
        parametrosEmail.put("id_corr_problema", tbProblema.getIdCorrTbProblemas());
        parametrosEmail.put("tipo_problema", tbProblema.getTbTipoReclamoProblema().getDescripcion());
        parametrosEmail.put("fecha_problema", Fecha.cambiarFormatoInmediato(tbProblema.getFecha(), Fecha.DATE_FORMAT_DEFAULT) + " "+ Fecha.cambiarFormatoInmediato(tbProblema.getHora(), Fecha.HORA_FORMAT_LOCALE));
        parametrosEmail.put("token_conformidad", tbProblemaConformidadRealizada.getTokenConformidad());
        parametrosEmail.put("token_inconformidad", tbProblemaConformidadRealizada.getTokenInconformidad());
//        String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA, parametrosEmail);
        String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA_EMAIL, parametrosEmail);        
        String tituloEmailASolicitante = Constantes.PR_TITULO_EMAIL_CONFIRMACION_2 + formato1_o_anexo6 + tbProblema.getIdCorrTbProblemas();
        String emailZonal = servicioUsuario.getEmailZonal(tbProblema.getIdProvincia());
        String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbProblema.getIdProvincia());
        
        //if (!mensajero.sendEmail(tbProblemaSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbProblemaSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        
        //if (!mensajero.sendEmail("denls@hotmail.com", tituloEmailASolicitante, mensaje, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
        //if (!mensajero.sendEmail("denylspunk@gmail.com", tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");        
    }
    
    @Override
    public void derivarProblema(Session s, TbSeguimientoProblema tbSeguimientoProblema) {

        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(tbSeguimientoProblema);
            TbProblema tbProblema = tbSeguimientoProblema.getTbProblema();
            tbProblema.setNumSeguimientoUlt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().intValue());
            tbProblema.setFechaSeguimientoUlt(tbSeguimientoProblema.getFechaSeguimiento());
            s.update(tbProblema);
            s.flush();
            tx.commit();

        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();            
            throw e;
        }
    }

    @Override
    public TbProblema buscarProblemaParaRegistrarReclamo(Session s, Long numProblema) {
        TbProblema tbProblema = null;
        try {
            /*Criteria createCriteria = s.createCriteria(TbRutaAvanceMedicion.class);
            createCriteria = createCriteria.add(Expression.eq("tbRutaLectura.numCorrRutaLectura", numRuta)).add(Expression.eq("flagCerrada", false));
            createCriteria = createCriteria.setMaxResults(1);
            tbRutaAvanceMedicion = (TbRutaAvanceMedicion) createCriteria.uniqueResult();*/
            //tbProblema = (TbProblema) s.createQuery("from TbProblema as o where o.tbRutaAvanceMedicionPK.numCorrRutaLectura=? and o.flagCerrada=? order by o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoAnio , o.tbCicloMedicion.tbCicloMedicionPK.idPeriodoMes desc ").setInteger(0, numRuta).setBoolean(1, false).list().get(0);
        } catch (HibernateException he) {
            throw he;
        }
        return tbProblema;    
    }
    
    @Override
    public RespuestaData respuestaClienteNotificacionAtencionProblema(Session s, String token, Boolean conformeInconforme, String observacion) throws Exception {       
        try {            
            TbProblemaConformidadRealizada tbProblemaConformidadRealizada = (TbProblemaConformidadRealizada)s.getNamedQuery("TbProblemaConformidadRealizada."+ (conformeInconforme ? "findByTokenConformidad":"findByTokenInconformidad")).setString((conformeInconforme ? "tokenConformidad" : "tokenInconformidad"), token).uniqueResult();
            if(tbProblemaConformidadRealizada == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);           
            if(observacion.length() > 100) throw new ExceptionComercial(Constantes.PR_OBSERVACION_SUPERA_NUM_MAX_CARACTERES_PERMITIDOS);           
            //if(conformeInconforme && tbProblemaConformidadRealizada.getFechaRegistroConformidad() != null) throw new ExceptionComercial(Constantes.PR_MENSAJE_ENLACE_CONFORMIDAD_YA_USADO);
            //if(!conformeInconforme && tbProblemaConformidadRealizada.getFechaRegistroInconformidad() != null) throw new ExceptionComercial(Constantes.PR_MENSAJE_ENLACE_INCONFORMIDAD_YA_USADO);
            if(tbProblemaConformidadRealizada.getFechaRegistroConformidad() != null) throw new ExceptionComercial(Constantes.PR_MENSAJE_YA_RESPONDIO_ATENCION_INDICANDO_CONFORMIDAD);
            if(tbProblemaConformidadRealizada.getFechaRegistroInconformidad() != null) throw new ExceptionComercial(Constantes.PR_MENSAJE_YA_RESPONDIO_ATENCION_INDICANDO_INCONFORMIDAD);
            TbProblema tbProblema = tbProblemaConformidadRealizada.getTbProblema();
            boolean tieneConformidad = tbProblema.getTbProblemaConformidad() != null;
            TbProblemaConformidad tbProblemaConformidad = tieneConformidad ? tbProblema.getTbProblemaConformidad() : new TbProblemaConformidad();
            Date fechaActual = Calendar.getInstance().getTime();
            tbProblemaConformidad.setIdCorrTbProblemas(tbProblemaConformidadRealizada.getTbProblema().getIdCorrTbProblemas());
            tbProblemaConformidad.setDni(tbProblemaConformidadRealizada.getDni());
            tbProblemaConformidad.setNombres(tbProblemaConformidadRealizada.getNombres());
            tbProblemaConformidad.setTbProblema(tbProblemaConformidadRealizada.getTbProblema());
            tbProblemaConformidad.setFechaRegistro(tbProblemaConformidadRealizada.getFechaRegistro());
            tbProblemaConformidad.setFechaSolucionado(tbProblemaConformidadRealizada.getFechaSolucionado());
            tbProblemaConformidad.setHoraSolucinado(tbProblemaConformidadRealizada.getHoraSolucinado());
            tbProblemaConformidad.setIdUsuarioRegistro(tbProblemaConformidadRealizada.getIdUsuarioRegistro());
            tbProblemaConformidad.setNombresUsuarioRegistro(tbProblemaConformidadRealizada.getNombresUsuarioRegistro());
            tbProblemaConformidad.setObservacion(tbProblemaConformidadRealizada.getObservacion());
            tbProblemaConformidad.setNumProblemaConformidadRealizada(tbProblemaConformidadRealizada.getNumProblemaConformidadRealizada());                    
//            tbProblemaConformidad.setFechaRegistroConformidad(conformeInconforme ? fechaActual : tbProblemaConformidad.getFechaRegistroConformidad());
//            tbProblemaConformidad.setObservacionConformidad(conformeInconforme ? observacion : tbProblemaConformidad.getObservacionConformidad());
//            tbProblemaConformidad.setFechaRegistroInconformidad(conformeInconforme ? tbProblemaConformidad.getFechaRegistroInconformidad() : fechaActual);
//            tbProblemaConformidad.setObservacionInconformidad(conformeInconforme ? tbProblemaConformidad.getObservacionInconformidad() : observacion);
            tbProblemaConformidad.setFechaRegistroConformidad(conformeInconforme ? fechaActual : null);
            tbProblemaConformidad.setObservacionConformidad(conformeInconforme ? observacion : null);
            tbProblemaConformidad.setFechaRegistroInconformidad(conformeInconforme ? null : fechaActual);
            tbProblemaConformidad.setObservacionInconformidad(conformeInconforme ? null : observacion);
            tbProblemaConformidadRealizada.setFechaRegistroConformidad(conformeInconforme ? fechaActual : null);
            tbProblemaConformidadRealizada.setObservacionConformidad(conformeInconforme ? observacion : null);
            tbProblemaConformidadRealizada.setFechaRegistroInconformidad(conformeInconforme ? null : fechaActual);
            tbProblemaConformidadRealizada.setObservacionInconformidad(conformeInconforme ? null : observacion);            
            
            tbProblema.setIdEstadoProblemaT(conformeInconforme ? Parametro.idEstadoProblema_ATENDIDO.getVal() : Parametro.idEstadoProblema_CON_INCONFORMIDAD.getVal());
            tbProblema.setFlagPendiente(!conformeInconforme);
            tbProblema.setTbProblemaConformidad(tbProblemaConformidad);
            tbProblema.setFechaFinalizado(conformeInconforme ? fechaActual : null);           
            tbProblema.setFlagFinalizadoAutomatico(false);           
            if(tieneConformidad )s.update(tbProblemaConformidad);
            else s.save(tbProblemaConformidad);
            s.flush();
            s.save(tbProblemaConformidadRealizada);
            s.flush();
            s.save(tbProblema);
            s.flush();
            derivarProblemaDespuesDeRespuestaClienteNotificacionAtencionProblema(s, tbProblema, conformeInconforme, fechaActual, observacion);
            if(tbProblema.getTbSuministro()!=null) registrarComportamientoComercialRespuestaClienteNotificacionAtencionProblema(s, tbProblema, conformeInconforme, fechaActual, observacion);
            
        } catch (RuntimeException e) {
            System.out.println("respuestaClienteNotificacionAtencionProblema: " + e.toString());
            throw e;
        }
        return null;
    }
    
    
    public void derivarProblemaDespuesDeRespuestaClienteNotificacionAtencionProblema(Session s, TbProblema tbProblema, Boolean conformeInconforme, Date fechaActual, String observacion) {

        TbSeguimientoProblema tbSeguimientoProblema = new TbSeguimientoProblema();
        TbSeguimientoProblema tbSeguimientoProblemaUltimo = buscarUltimoSeguimientoProblema(s, tbProblema.getIdCorrTbProblemas()); 
        String obsConInc = observacion.isEmpty() ? "" : " OBSERVACIÓN : " + observacion;
        String tareaActual = "CLIENTE RESPONDIÓ EMAIL SOBRE LA ATENCIÓN DEL PROBLEMA Y MANIFESTÓ QUE ESTÁ "+ (conformeInconforme ? "CONFORME.":"INCONFORME.") + obsConInc;
        String tareaSiguiente = "REVISAR LA ATENCIÓN DE PROBLEMA PORQUE EL CLIENTE INDICA QUE ESTÁ INCONFORME";
        if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT())) {
            tbSeguimientoProblema.setTbProblema(tbProblema);
            tbSeguimientoProblema.setFechaTareaRealizada(fechaActual);
            tbSeguimientoProblema.setIdAreaActualT(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT());
            tbSeguimientoProblema.setTareaAreaActual(tareaActual);
            tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSeguimientoProblema.setTareaAreaSiguiente((conformeInconforme ? "FINALIZAR ATENCION DEL PROBLEMA PORQUE CLIENTE INDICA QUE ESTÁ CONFORME": tareaSiguiente) + ". (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoProblema.setFechaSeguimiento(fechaActual);
            tbSeguimientoProblema.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoProblema);
            s.flush();
        }
        
        tbSeguimientoProblema = new TbSeguimientoProblema();
        tbSeguimientoProblema.setTbProblema(tbProblema);
        tbSeguimientoProblema.setFechaTareaRealizada(tbProblema.getTbProblemaConformidad().getFechaSolucionado());
        tbSeguimientoProblema.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoProblema.setTareaAreaActual(tareaActual);
        tbSeguimientoProblema.setIdAreaSiguienteT(conformeInconforme ? Parametro.IdArea_CLIENTE.getVal(): Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoProblema.setTareaAreaSiguiente((conformeInconforme ? "ARCHIVAR" : tareaSiguiente) + ". (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoProblema.setFechaSeguimiento(fechaActual);
        tbSeguimientoProblema.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoProblema);
        s.flush();       
        

        tbProblema.setNumSeguimientoUlt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().intValue());
        tbProblema.setFechaSeguimientoUlt(tbSeguimientoProblema.getFechaSeguimiento());
        s.update(tbSeguimientoProblema);
        s.flush();
    }
    
    public TbSeguimientoProblema buscarUltimoSeguimientoProblema(Session s, long numProblema) {

        TbSeguimientoProblema tbSeguimientoProblema = null;
        Criteria criteria = s.createCriteria(TbSeguimientoProblema.class).add(Expression.eq("tbProblema.idCorrTbProblemas", numProblema)).addOrder(Order.desc("idCorrSeguimientoProblemas")).setMaxResults(1);
        tbSeguimientoProblema = (TbSeguimientoProblema) criteria.uniqueResult();
        return tbSeguimientoProblema;
    }
    
    public void registrarComportamientoComercialRespuestaClienteNotificacionAtencionProblema(Session s, TbProblema tbProblema, Boolean conformeInconforme, Date fechaActual, String observacion) { 
        String obsConInc = observacion.isEmpty() ? "" : " OBSERVACIÓN : " + observacion;
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion((conformeInconforme ? Parametro.IdAnexo_RESPUESTA_CLIENTE_EMAIL_CONFORME.getDescripcion() : Parametro.IdAnexo_RESPUESTA_CLIENTE_EMAIL_INCONFORME.getDescripcion()) + obsConInc);
        comportamientoComercial.setFechaProceso(tbProblema.getTbProblemaConformidad().getFechaRegistro());
        comportamientoComercial.setIdTipoAnexo(conformeInconforme ? Parametro.IdAnexo_RESPUESTA_CLIENTE_EMAIL_CONFORME.getVal() : Parametro.IdAnexo_RESPUESTA_CLIENTE_EMAIL_INCONFORME.getVal());
        comportamientoComercial.setNumAnexo(tbProblema.getIdCorrTbProblemas().toString());
        comportamientoComercial.setTbSuministro(tbProblema.getTbSuministro());
        s.save(comportamientoComercial);
        s.flush();
    }    
}
