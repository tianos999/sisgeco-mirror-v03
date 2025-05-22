/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import alertas.dao.AdministrarAlertasDAO;
import catastro.business.BussinessSuministro;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbOrdenTrabajoFacadeLocal;
import comercial.dao.entity.TbProblemaConformidadFacadeLocal;
import comercial.dao.entity.TbProblemaConformidadRealizadaFacadeLocal;
import comercial.dao.entity.TbProblemaFacadeLocal;
import comercial.dao.entity.TbProblemaSolicitanteFacadeLocal;
import comercial.dao.entity.TbSeguimientoProblemaFacadeLocal;
import comercial.entity.TbCategoria;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDistrito;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOrdenTrabajo;
import comercial.entity.TbProblema;
import comercial.entity.TbProblemaConformidad;
import comercial.entity.TbProblemaConformidadRealizada;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbReclamo;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DataSuministroProblema;
import pojo.DatosDerivarReclamo;
import pojo.Problema;
import pojo.ProblemaDatos;
import pojo.ReclamoAtencion;
import pojo.RespuestaData;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.Usuario;
import recaudacion.business.BusinessBeanBindingRecaudacionLocal;
import reclamos.dao.ProblemaDaoLocal;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;
import to.TO_RecorridoReclamo;
import to.TO_SeguimientoReclamo;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class ProblemasBusiness implements ProblemasBusinessLocal {
    
    @Autowired
    private TbProblemaConformidadFacadeLocal tbProblemaConformidadFacadeLocal;
    @Autowired
    private TbProblemaConformidadRealizadaFacadeLocal tbProblemaConformidadRealizadaFacadeLocal;
    @Autowired
    private TbProblemaFacadeLocal tbProblemaFacadeLocal;
    @Autowired
    private TbOrdenTrabajoFacadeLocal tbOrdenTrabajoFacadeLocal;
    @Autowired
    private TbSeguimientoProblemaFacadeLocal tbSeguimientoProblemaFacadeLocal;
    @Autowired
    private TbProblemaSolicitanteFacadeLocal tbProblemaSolicitanteFacadeLocal;
    @Autowired
    private ProblemaDaoLocal problemaDaoLocal;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private BusinessBeanBindingRecaudacionLocal businessBeanBindingRecaudacionLocal;
    @Autowired
    private BussinessSuministro bussinessSuministro;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private EnviaMail mensajero;    
    
    private static Logger verlog = LoggerFactory.getLogger(ProblemasBusiness.class);
    //private Object tbReclamo;
    
//    @Override
    public void evaluarProblema(TbProblema tbProblema) {        
        if (tbProblema == null) throw new ExceptionComercial("PROBLEMA NO ENCONTRADO");        
        if (!tbProblema.getFlagPendiente()) tbProblema.setMensajeBusquedaProblema("PROBLEMA ENCONTRADO, PERO YA POSEE CONFORMIDAD");
        else tbProblema.setMensajeBusquedaProblema("PROBLEMA ENCONTRADO");
    }

    private void evaluarOrdenTrabajo(TbOrdenTrabajo tbOrdenTrabajo) {
        if (tbOrdenTrabajo == null) throw new ExceptionComercial("ORDEN DE TRABAJO NO ENCONTRADA");        
    }

    private void evaluarSiProblemaGeneraReclamo(Session s, TbProblema tbProblema) {
        if (tbProblema == null) throw new ExceptionComercial("PROBLEMA NO ENCONTRADO");
        else {
            TbReclamo tbReclamo = (TbReclamo) s.getNamedQuery("TbReclamo.findByIdCorrProblema").setLong("idCorrTbProblemas", tbProblema.getIdCorrTbProblemas()).uniqueResult();
            if (tbReclamo != null) {
                Fecha fechaRegistroReclamo = new Fecha(tbReclamo.getFechaReclamo());
                throw new ExceptionComercial("PROBLEMA YA TIENE RECLAMO GENERADO N° " + String.format("%08d", tbReclamo.getIdCorrReclamo()) + " - " + fechaRegistroReclamo.getAnio());
            }
            Date fechaRegistro = tbProblema.getFecha();
            Date horaRegistro = tbProblema.getHora();
            Integer plazoAtencionComoReclamo = tbProblema.getTbTipoReclamoProblema().getPlazoAtencionComoReclamo();            
            Integer plazoAtencionComoProblema = tbProblema.getTbTipoReclamoProblema().getPlazoAtencionComoProblema();
            String idTipoDiasT1 = tbProblema.getTbTipoReclamoProblema().getIdTipoDiasT1();           
            String idTipoDiasT2 = tbProblema.getTbTipoReclamoProblema().getIdTipoDiasT2();
            Boolean flagEsReclamo = tbProblema.getTbTipoReclamoProblema().getFlagEsReclamo();
            if (!Boolean.TRUE == flagEsReclamo || (idTipoDiasT1 == null || idTipoDiasT1.trim().isEmpty())  || plazoAtencionComoProblema == null) {
                if(!Boolean.TRUE == flagEsReclamo) throw new ExceptionComercial("PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() +  " CON TIPO DE RECLAMO-PROBLEMA N° " + tbProblema.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() + " NO ESTÁ CONSIDERADO COMO RECLAMO.");
                if(idTipoDiasT1 == null || idTipoDiasT1.trim().isEmpty()) throw new ExceptionComercial("PROBLEMA NO TIENE TIPO DÍAS DE ATENCIÓN COMO PROBLEMA VÁLIDO.");
                if(plazoAtencionComoProblema == null) throw new ExceptionComercial("PROBLEMA NO TIENE PLAZO DE ATENCIÓN COMO PROBLEMA DEFINIDO.");
            } else {
                if ((idTipoDiasT2 == null || idTipoDiasT2.trim().isEmpty())  || plazoAtencionComoReclamo == null) {
                    if(idTipoDiasT2 == null || idTipoDiasT2.trim().isEmpty()) throw new ExceptionComercial("PROBLEMA NO TIENE TIPO DÍAS DE ATENCIÓN COMO RECLAMO VÁLIDO.");
                    if(plazoAtencionComoReclamo == null) throw new ExceptionComercial("PROBLEMA NO TIENE PLAZO DE ATENCIÓN COMO RECLAMO DEFINIDO.");                    
                } else {
                    int tiempoPasadoDesdeRegistro = tiempoPasadoDesdeRegistroProblemaEnTipoDia(Integer.parseInt(idTipoDiasT1), fechaRegistro, horaRegistro);
                    int tiempoMaximo = Parametro.Tiempo_Maximo_Problema_A_Reclamo.getInt();
                    String descTipoDiasT1 = Parametro.getTipoDias(idTipoDiasT1).getDescripcion();
                    String descTipoDiasT2 = Parametro.getTipoDias(idTipoDiasT2).getDescripcion();
                    tiempoMaximo = (idTipoDiasT1.equals(Parametro.IdTipoDiasT1_HORAS.getVal())) ? tiempoMaximo * 24 : tiempoMaximo;
                    verlog.debug("fechaRegistro(date): " + fechaRegistro.toString());
                    verlog.debug("Tiempo pasado desde registro: " + tiempoPasadoDesdeRegistro);
                    verlog.debug("plazoAtencionComoProblema: " + plazoAtencionComoProblema);
                    verlog.debug("tiempoMaximo: " + tiempoMaximo);
                    if (tiempoPasadoDesdeRegistro > plazoAtencionComoProblema) {//Vencido la fecha de solucion
                        /*SE SOLICITÓ QUE SE REGISTRE PROBLEMAS A RECLAMOS SIN IMPORTAR EL PLAZO VENCIDO.
                        if (tiempoPasadoDesdeRegistro - plazoAtencionComoProblema > tiempoMaximo) {
                            throw new ExceptionComercial("PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() +  " TIENE TIEMPO MÁXIMO PARA PRESENTAR RECLAMO (" + tiempoMaximo + " " + descTipoDiasT1 + ") VENCIDO." + 
                                    " FECHA REGISTRO " + Fecha.cambiarFormatoInmediato(fechaRegistro, "dd/MM/YYYY") + ".PLAZO DE ATENCIÓN ("+ plazoAtencionComoProblema + descTipoDiasT1 + "). "+ tiempoPasadoDesdeRegistro + " " + descTipoDiasT1 +" TRANSCURRIDOS.");
                        }
                        */
                    } else {
                        throw new ExceptionComercial("PROBLEMA N° " + tbProblema.getIdCorrTbProblemas() +  " TIENE AÚN PLAZO DE ATENCION ("+ plazoAtencionComoProblema + " " +descTipoDiasT1 + "). FECHA REGISTRO " + Fecha.cambiarFormatoInmediato(fechaRegistro, "dd/MM/YYYY") + ". " + tiempoPasadoDesdeRegistro + " " + descTipoDiasT1 +" TRANSCURRIDOS.");
                    }
                }
            }
        }
    }

    private int tiempoPasadoDesdeRegistroProblemaEnTipoDia(int idTipoDiasT1, Date fechaRegistro, Date horaRegistro) {
        Calendar now = Calendar.getInstance();
        int tiempoPasadoDesdeRegistro = -1;

        switch (idTipoDiasT1) {
            case 1:
                Calendar cal1 = new GregorianCalendar();
                cal1.setTime(fechaRegistro);
                tiempoPasadoDesdeRegistro = Fecha.numeroDeDiasHabilesEntreFechas(cal1, now);
                break;
            case 2:
                tiempoPasadoDesdeRegistro = (int) Fecha.getDiff(now.getTime(), fechaRegistro, Fecha.CHAR_DAY);
                break;
            case 3:
                Calendar cal2 = new GregorianCalendar();
                cal2.setTime(fechaRegistro);
                cal2.set(Calendar.HOUR_OF_DAY, horaRegistro.getHours());
                cal2.set(Calendar.MINUTE, horaRegistro.getMinutes());
                cal2.set(Calendar.SECOND, horaRegistro.getSeconds());
                //tiempoPasadoDesdeRegistro = (int) Fecha.getDiff(now.getTime(), cal2.getTime(), Fecha.CHAR_HOUR);
                tiempoPasadoDesdeRegistro = Fecha.numeroDeHorasHabilesEntreFechas(cal2, now);
                break;
            case 4:
                throw new ExceptionComercial("EL PROBLEMA CONSULTADO TIENE PLAZO DE ATENCIÓN INMEDIATO. NO SE NECESITA REGISTRAR RECLAMO.");               
            default:
                throw new ExceptionComercial("COLUMNA idTipoDiasT1 DE TABLA CONTIENE VALORES DIFERENTES A 1,2,3 o 4");
        }
        return tiempoPasadoDesdeRegistro;
    }
    
//    @Override
//    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion) throws Exception {
//        problemaDaoLocal.darConformidadNotificarProblema(numProblema, dni, nombre, fechaSolucionado, horaSolucionado, observacion, codAccion);
//    }    
           
    private void enviarCorreoElectronicoConformidadProblema(TbProblema tbProblema, TbProblemaConformidad tbProblemaConformidad){
        TbProblemaSolicitante tbProblemaSolicitante = tbProblema.getTbProblemaSolicitante();
        String correoElectronicoSolicitante = tbProblemaSolicitante.getEmail();
        if(correoElectronicoSolicitante != null && !correoElectronicoSolicitante.isEmpty()){
            TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
            Fecha fechaRegistroProblema = new Fecha(tbProblema.getFecha());
            Fecha horaRegistroProblema = new Fecha(tbProblema.getHora(), Fecha.DATE_FORMAT_HOUR);
            Fecha fechaSolucionProblema = new Fecha(tbProblemaConformidad.getFechaSolucionado());
            Fecha horaSolucionProblema = new Fecha(tbProblemaConformidad.getHoraSolucinado(), Fecha.DATE_FORMAT_HOUR);
            String asuntoEmail = "CONFORMIDAD DE PROBLEMA EPSGRAU S.A. ";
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
            mensajeMail += "<br><br>ESTADO DE PROBLEMA: <strong>SOLUCIONADO</strong>";
            mensajeMail += "<br><br>FECHA DE SOLUCI&Oacute;N: <strong>" + fechaSolucionProblema.getFecha() + "</strong>";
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
    
    @Override
    public void confirmaClienteConformidadProblema(String tokenParaConfirmacion) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbProblemaConformidad tbProblemaConformidad = (TbProblemaConformidad)s.getNamedQuery("TbProblemaConformidad.findByTokenParaConfirmacion").setString("tokenParaConfirmacion", tokenParaConfirmacion).uniqueResult();
            if(tbProblemaConformidad == null)throw new ExceptionComercial("TOKEN DE CONFIRMACIÓN NO ENCONTRADO");                        
            Parametro parametroEstadoProblemaConformidadActual = Parametro.getTipoEstadoProblemaConformidad(null);//tbProblemaConformidad.getIdEstadoConfirmacion());
            switch (parametroEstadoProblemaConformidadActual) {
                case idTipoEstadoProblemaConformidad_EN_ESPERA:                    
                    break;
                default: throw new ExceptionComercial("YA NO PUEDE CONFIRMAR. ESTADO ACTUAL DE CONFIRMACIÓN: "+parametroEstadoProblemaConformidadActual.getDescripcion());
            }
            TbProblema tbProblema = tbProblemaConformidad.getTbProblema();
            Date fechaConfirmacionCliente = Calendar.getInstance().getTime();
//            tbProblemaConformidad.setIdEstadoConfirmacion(Parametro.idTipoEstadoProblemaConformidad_CONFORME.getVal());
//            tbProblemaConformidad.setFechaConfirmacion(fechaConfirmacionCliente);
//            tbProblemaConformidad.setHoraConfirmacion(fechaConfirmacionCliente);
            s.update(tbProblemaConformidad);
            tbProblema.setFlagPendiente(Boolean.FALSE);
            tbProblema.setTbProblemaConformidad(tbProblemaConformidad);
            s.update(tbProblema);
            s.flush();
            derivarProblemaDespuesDeDarConformidadProblema(s, tbProblema);
            if(tbProblema.getTbSuministro()!=null) registrarComportamientoComercialConformidadProblema(s, tbProblema, 1, null);
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    @Override
    public ProblemaDatos buscarDatosProblemaParaConformidad(long numProblema) {
        Session s = null;
        ProblemaDatos problemaDatos = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            evaluarProblema(tbProblema);
            verificarAreaProblema(s, tbProblema);
            verificarNotificacionProblema(s, tbProblema);
            
            tbProblemaFacadeLocal.verificarTieneQueja(tbProblema);
            problemaDatos = generarDatosProblema(s, tbProblema);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return problemaDatos;
    }
    
    private void verificarNotificacionProblema(Session s, TbProblema tbProblema) {        
        tbProblema.setCodigoAccionAtenderProblema(Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt());
        if (Boolean.TRUE.equals(tbProblema.getFlagDebeNotificarseEmail())){            
            if (tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_EN_ATENCION.getVal())) tbProblema.setCodigoAccionAtenderProblema(Parametro.codigoAccionAtencionProblema_ENVIAR_NOTIFICACION_EMAIL.getInt());
            if (tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_NOTIFICADO_EMAIL.getVal())) tbProblema.setMensajeBusquedaProblema("PROBLEMA ATENDIDO Y NOTIFICADO AL SOLICITANTE POR EMAIL, DEBE ESPERAR LA RESPUESTA DEL SOLICITANTE."); 
            if (tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_CON_CONFORMIDAD.getVal())) tbProblema.setMensajeBusquedaProblema("PROBLEMA ATENDIDO Y CON CONFORMIDAD DEL CLIENTE");                    
            if (tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_CON_INCONFORMIDAD.getVal())) {
                tbProblema.setMensajeBusquedaProblema("PROBLEMA ATENDIDO PERO CON INCONFORMIDAD DEL CLIENTE");
                tbProblema.setCodigoAccionAtenderProblema(Parametro.codigoAccionAtencionProblema_ENVIAR_NOTIFICACION_EMAIL.getInt());
            }                    
        }
    }

    @Override
    public void registrarResultadoOrdenTrabajo(long numOrden, String resultado) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbOrdenTrabajo tbOrdenTrabajo = tbOrdenTrabajoFacadeLocal.find(s, numOrden);
            evaluarOrdenTrabajo(tbOrdenTrabajo);
            if (Parametro.IdEstadoOrdenTrabajo_EVALUADA.compare(tbOrdenTrabajo.getIdEstado())) {
                throw new ExceptionComercial("ORDEN DE TRABAJO YA SE ENCUENTRA EVALUADA");
            }

            tbOrdenTrabajo.setDescripcionResultado(resultado);
            tbOrdenTrabajo.setFechaResultado(Calendar.getInstance().getTime());
            tbOrdenTrabajo.setIdEstado(Parametro.IdEstadoOrdenTrabajo_EVALUADA.getVal());
            tbOrdenTrabajo.setIdUsuarioResultado(servicioUsuario.getDniUsuario());
            s.update(tbOrdenTrabajo);
            s.flush();
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public ProblemaDatos buscarDatosProblema(int tipoDocumento, long numDocumento) {
        Session s = null;
        ProblemaDatos problemaDatos = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = null;
            TbOrdenTrabajo tbOrdenTrabajo = null;
            switch (tipoDocumento) {
                case 1:
                    tbProblema = tbProblemaFacadeLocal.find(s, numDocumento);
                    evaluarProblema(tbProblema);
                    tbOrdenTrabajo = tbOrdenTrabajoFacadeLocal.findByProblema(s, numDocumento);
                    evaluarOrdenTrabajo(tbOrdenTrabajo);
                    break;
                case 2:
                    tbOrdenTrabajo = tbOrdenTrabajoFacadeLocal.find(s, numDocumento);
                    evaluarOrdenTrabajo(tbOrdenTrabajo);
                    tbProblema = tbOrdenTrabajo.getTbProblema();
                    break;
                default:
                    throw new ExceptionComercial("TIPO DE DOCUMENTO NO ENCONTRADO");
            }
            evaluarProblema(tbProblema);
            if (Parametro.IdEstadoOrdenTrabajo_EVALUADA.compare(tbOrdenTrabajo.getIdEstado())) {
                throw new ExceptionComercial("ORDEN DE TRABAJO YA SE ENCUENTRA EVALUADA");
            }
            problemaDatos = generarDatosProblema(s, tbProblema);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return problemaDatos;
    }

    @Override
    public DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(long numProblema) throws ParseException{
        Session s = null;
        DataSuministroProblema dataSuministroProblema = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            evaluarSiProblemaGeneraReclamo(s, tbProblema);
            dataSuministroProblema = buscarDatosProblemaParaRegistrarReclamo(s, tbProblema);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataSuministroProblema;
    }

    private ProblemaDatos generarDatosProblema(Session s, TbProblema tbProblema) {
        TbProblemaSolicitante tbProblemaSolicitante = tbProblema.getTbProblemaSolicitante();
        TbProblemaConformidad tbProblemaConformidad = tbProblema.getTbProblemaConformidad();        
        TbProblemaConformidadRealizada tbProblemaConformidadRealizada = buscarUltimaConformidadRealizada(s, tbProblema.getIdCorrTbProblemas());        
        if (tbProblemaSolicitante == null) throw new RuntimeException("NO EXISTE ASOCIACION DE SOLICITANTE RECLAMO");        
        String nombres = tbProblemaSolicitante.getNombres();
        String apPaterno = tbProblemaSolicitante.getApPaterno();
        String apMaterno = tbProblemaSolicitante.getApMaterno();
        int idDistrito = tbProblemaSolicitante.getIdDistrito();
        int idProvincia = tbProblemaSolicitante.getIdProvincia();
        String via = tbProblemaSolicitante.getVia();
        String zona = tbProblemaSolicitante.getZona();
        String manzana = ((manzana = tbProblemaSolicitante.getManzana()) == null ? "" : manzana);
        String lote = ((lote = tbProblemaSolicitante.getLote()) == null ? "" : lote);
        String numero = ((numero = tbProblemaSolicitante.getNumero()) == null ? "" : numero);
        TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
        String sformat = " %s N° %s Lt. %s - %s MZ. %s, %s - %s";
        boolean flagPendiente = tbProblema.getFlagPendiente();
        Date fecha = tbProblema.getFecha();
        Date hora = tbProblema.getHora();
        String fechaHora = fecha.toString() + " " + hora.toString();
        String numInscripcion = tbProblema.getTbSuministro() == null ? "" : String.valueOf(tbProblema.getTbSuministro().getNumInscripcion());
        int plazoAtencion = tbProblema.getPlazoAtencion();
        String idModalidadProblemaReclamoT = tbProblema.getIdModalidadProblemaReclamoT();
        TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
        String tipoReclamoProblema = tbTipoReclamoProblema.getIdCorrTipoReclamoProblema() + " - " + tbTipoReclamoProblema.getDescripcion();
        Long idCorrTbProblemas = tbProblema.getIdCorrTbProblemas();
        Parametro modalidadProblemaReclamo = Parametro.getModalidadProblemaReclamo(idModalidadProblemaReclamoT);

        String descripcionProblema = tbProblema.getDescripcionProblema();
        String dni = tbProblemaSolicitante.getDocumentoIdentidad();
        String direccion = String.format(sformat, via, numero, lote, zona, manzana, tbDistrito.getDescripcionDistrito(), tbDistrito.getTbProvincia().getDescripcionProvincia());
        String nombreCompleto = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
        String idCorrOrdenTrabajo = null;
        TbOrdenTrabajo tbOrdenTrabajo = tbOrdenTrabajoFacadeLocal.findByProblema(s, tbProblema.getIdCorrTbProblemas());
        if (tbOrdenTrabajo != null) idCorrOrdenTrabajo = String.valueOf(tbOrdenTrabajo.getIdCorrOrdenTrabajo());        

        ProblemaDatos pd = new ProblemaDatos();
        pd.setDireccionSolicitante(direccion);
        pd.setDniSolicitante(dni);
        pd.setFecha(fechaHora);
        pd.setModalidadReclamo(modalidadProblemaReclamo.getDescripcion());
        pd.setNombreSolicitante(nombreCompleto);
        pd.setNumInscripcion(numInscripcion);
        pd.setPendiente(flagPendiente);
        pd.setPlazoAtencion(plazoAtencion);
        pd.setDescripcionProblema(descripcionProblema);
        pd.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
        pd.setTipoReclamoProblema(tipoReclamoProblema);
        pd.setIdProblema(idCorrTbProblemas);
        pd.setIdCorrOrdenTrabajo(idCorrOrdenTrabajo);
        
        if (tbProblemaConformidadRealizada != null) {
            pd.setFechaSolucionado(tbProblemaConformidadRealizada.getFechaSolucionado() == null ? "" : Fecha.cambiarFormatoInmediato(tbProblemaConformidadRealizada.getFechaSolucionado(), "dd/MM/YYYY"));
            pd.setHoraSolucionado(tbProblemaConformidadRealizada.getHoraSolucinado() == null ? "" : Fecha.cambiarFormatoInmediato(tbProblemaConformidadRealizada.getHoraSolucinado(), "HH:mm a"));
            pd.setDniOperador(tbProblemaConformidadRealizada.getDni());
            pd.setNombreOperador(tbProblemaConformidadRealizada.getNombres());
            pd.setObservacion(tbProblemaConformidadRealizada.getObservacion());
            pd.setObservacionSolicitante(tbProblemaConformidadRealizada.getFechaRegistroConformidad() != null ? tbProblemaConformidadRealizada.getObservacionConformidad() : (tbProblemaConformidadRealizada.getFechaRegistroInconformidad() != null ? tbProblemaConformidadRealizada.getObservacionInconformidad() : null));
            pd.setNumOrdenServicio(tbProblemaConformidadRealizada.getNumOrdenServicio());
            pd.setCausaIncumplimentoPlazo(tbProblemaConformidadRealizada.getCausaIncumplimentoPlazo());
            pd.setJustificacionIncumplimentoPlazo(tbProblemaConformidadRealizada.getJustificacionIncumplimentoPlazo());
        }
        if (tbProblemaConformidad != null) {
            pd.setFechaSolucionado(tbProblemaConformidad.getFechaSolucionado() == null ? "" : Fecha.cambiarFormatoInmediato(tbProblemaConformidad.getFechaSolucionado(), "dd/MM/YYYY"));
            pd.setHoraSolucionado(tbProblemaConformidad.getHoraSolucinado() == null ? "" : Fecha.cambiarFormatoInmediato(tbProblemaConformidad.getHoraSolucinado(), "HH:mm a"));
            pd.setDniOperador(tbProblemaConformidad.getDni());
            pd.setNombreOperador(tbProblemaConformidad.getNombres());
            pd.setObservacion(tbProblemaConformidad.getObservacion());
            pd.setObservacionSolicitante(tbProblemaConformidad.getFechaRegistroConformidad() != null ? tbProblemaConformidad.getObservacionConformidad() : (tbProblemaConformidad.getFechaRegistroInconformidad() != null ? tbProblemaConformidad.getObservacionInconformidad() : null));
            pd.setNumOrdenServicio(tbProblemaConformidad.getNumOrdenServicio());
            pd.setCausaIncumplimentoPlazo(tbProblemaConformidad.getCausaIncumplimentoPlazo());
            pd.setJustificacionIncumplimentoPlazo(tbProblemaConformidad.getJustificacionIncumplimentoPlazo());
        }
        pd.setMensajeBusquedaProblema(tbProblema.getMensajeBusquedaProblema());
        pd.setCodigoAccionAtenderProblema(tbProblema.getCodigoAccionAtenderProblema());
        pd.setIdEstadoProblemaT(tbProblema.getIdEstadoProblemaT());
        pd.setFlagHabilitaForm((tbProblema.getIdEstadoProblemaT() == null && flagPendiente) ? true: (tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_EN_ATENCION.getVal()) || tbProblema.getIdEstadoProblemaT().equals(Parametro.idEstadoProblema_CON_INCONFORMIDAD.getVal())));
        return pd;
    }

    private DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(Session s, TbProblema tbProblema) throws ParseException{
        DataSuministroProblema dataSuministroProblema = new DataSuministroProblema();
        TO_SuministroHeader tosh = null;
        TbSuministro tbSuministro = null;
        TbSuministroTitular tbSuministroTitular = null;
        TableBeanBinding_BuscarPredioPorNumInscripcion infoPredioSuministro = null;
        List<TO_ReciboFacturacion> listaReciboFacturacion = null;
        List<TbCategoria> listaCategorias = null;
        List<TO_ObjetoTipo> listCategorias = null;

        /*Problema*/
        TbProblemaSolicitante tbProblemaSolicitante = tbProblema.getTbProblemaSolicitante();                
        if (tbProblemaSolicitante == null) throw new RuntimeException("NO EXISTE ASOCIACION DE SOLICITANTE RECLAMO");        
        Long idCorrTbProblemas = tbProblema.getIdCorrTbProblemas();
        TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
        Long idCorrTipoReclamoProblema = tbTipoReclamoProblema.getIdCorrTipoReclamoProblema();
        String decripcionCorrTipoReclamoProblema = tbTipoReclamoProblema.getDescripcion();
        String idModalidadProblemaReclamoT = tbProblema.getIdModalidadProblemaReclamoT();
        Parametro modalidadProblemaReclamo = Parametro.getModalidadProblemaReclamo(idModalidadProblemaReclamoT);
        String descripcionModalidadProblemaReclamo = modalidadProblemaReclamo.getDescripcion();
        String descripcionProblema = tbProblema.getDescripcionProblema();
        Long numInscripcion = tbProblema.getTbSuministro()==null? null: tbProblema.getTbSuministro().getNumInscripcion();
        Date fec = tbProblema.getFecha();
        Date hor = tbProblema.getHora();
        String fecha = fec.toString();
        String hora = hor.toString();
        int idDistrito = tbProblemaSolicitante.getIdDistrito();
        int idProvincia = tbProblemaSolicitante.getIdProvincia();
        Integer plazoAtencionComoReclamo = tbProblema.getTbTipoReclamoProblema().getPlazoAtencionComoReclamo();
        Integer plazoAtencionComoProblema = tbProblema.getTbTipoReclamoProblema().getPlazoAtencionComoProblema();
        String dni = tbProblemaSolicitante.getDocumentoIdentidad();
        String nombres = tbProblemaSolicitante.getNombres();
        String apPaterno = tbProblemaSolicitante.getApPaterno();
        String apMaterno = tbProblemaSolicitante.getApMaterno();
        //String nombreCompleto = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
        String razonSocial = tbProblemaSolicitante.getRazonSocial();
        String via = tbProblemaSolicitante.getVia();
        String zona = tbProblemaSolicitante.getZona();
        String manzana = ((manzana = tbProblemaSolicitante.getManzana()) == null ? "" : manzana);
        String lote = ((lote = tbProblemaSolicitante.getLote()) == null ? "" : lote);
        String numero = ((numero = tbProblemaSolicitante.getNumero()) == null ? "" : numero);
        TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
        String sformat = " %s N° %s Lt. %s - %s MZ. %s, %s - %s";
        String direccion = String.format(sformat, via, numero, lote, zona, manzana, tbDistrito.getDescripcionDistrito(), tbDistrito.getTbProvincia().getDescripcionProvincia());
        boolean flagPendiente = tbProblema.getFlagPendiente();
        String idTipoReclamoT = tbProblema.getTbTipoReclamoProblema().getIdTipoReclamoT();
        if(idTipoReclamoT == null) throw new ExceptionComercial("NO ESTÁ DEFINIDO EL TIPO DE RECLAMO PARA LA TIPOLOGIA DE. PROBLEMA INGRESADO");        
        Parametro tipoReclamo = Parametro.getTipoReclamo(idTipoReclamoT);
        String descripcionTipoReclamoT = tipoReclamo.getDescripcion();
        String idTipoProblemaT = tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT();
        Parametro tipoProblema = Parametro.getTipoProblema(idTipoProblemaT);
        String descripcionTipoProblemaT = tipoProblema.getDescripcion();
        String idSubtipoFacturacion = tbTipoReclamoProblema.getIdSubtipoFacturacionT();
        String telefonoSolicitante = tbProblemaSolicitante.getTelefono();
        String emailSolicitante = tbProblemaSolicitante.getEmail();
        String idTipoDocumentoT = tbProblemaSolicitante.getIdTipoDocumentoT();
        String idTipoSolicitanteProblemaT = tbProblemaSolicitante.getIdTipoSolicitanteProblemaT();

        Problema problema = new Problema();
        problema.setIdCorrTbProblemas(idCorrTbProblemas);
        problema.setIdCorrTipoReclamoProblema(idCorrTipoReclamoProblema);
        problema.setDescripcionCorrTipoReclamoProblema(decripcionCorrTipoReclamoProblema);
        problema.setIdModalidadProblemaReclamoT(idModalidadProblemaReclamoT);
        problema.setDescripcionModalidadProblemaReclamo(descripcionModalidadProblemaReclamo);
        problema.setDescripcionProblema(descripcionProblema);
        problema.setNumInscripcion(numInscripcion);
        problema.setFecha(fecha);
        problema.setHora(hora);
        problema.setIdProvincia(idProvincia);
        problema.setDescripcionProvincia(servicioUsuario.getDescripcionProvincia(idProvincia));
        problema.setIdDistrito(idDistrito);
        problema.setDescripcionDistrito(servicioUsuario.getDescripcionDistrito(idProvincia, idDistrito));
        problema.setPlazoAtencionComoReclamo(plazoAtencionComoReclamo);
        problema.setPlazoAtencionComoProblema(plazoAtencionComoProblema);
        problema.setDniSolicitante(dni);
        problema.setNombresSolicitante(nombres);
        problema.setApellidoPaterno(apPaterno);
        problema.setApellidoMaterno(apMaterno);
        problema.setRazonSocial(razonSocial);
        problema.setDireccionSolicitante(direccion);
        problema.setFlagPendiente(flagPendiente);
        problema.setIdTipoReclamoT(idTipoReclamoT);
        problema.setDescripcionTipoReclamoT(descripcionTipoReclamoT);
        problema.setIdSubtipoFacturacion(idSubtipoFacturacion);
        problema.setTelefonoSolicitante(telefonoSolicitante);
        problema.setEmailSolicitante(emailSolicitante);
        problema.setFlagRequiereInspeccion(tbProblema.getTbTipoReclamoProblema().isFlagRequiereInspeccion());
        problema.setIdTipoDiasTProblema(tbTipoReclamoProblema.getIdTipoDiasT1());
        problema.setDescTipoDiasTProblema(Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT1()).getDescripcion());
        problema.setIdTipoDiasTReclamo(tbTipoReclamoProblema.getIdTipoDiasT2());
        problema.setDescTipoDiasTReclamo(Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT2()).getDescripcion());
        problema.setIdTipoProblemaT(idTipoProblemaT);
        problema.setDescripcionTipoProblemaT(descripcionTipoProblemaT);
        problema.setIdTipoDocumentoT(idTipoDocumentoT);
        problema.setIdTipoSolicitanteProblemaT(idTipoSolicitanteProblemaT);
        dataSuministroProblema.setProblema(problema);
        /*suministro*/
        tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
        if (tbSuministro != null) {
            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            tosh.setDni_cliente(tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente());
            infoPredioSuministro = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcion);
            listaReciboFacturacion = businessBeanBindingRecaudacionLocal.buscarRecibos_del_SuministrosSinReclamo(s, numInscripcion, Parametro.idTipoPlataformaT_SISGECO.getInt());
            listaCategorias = bussinessSuministro.obtenerCategoriasDelSuministro(tbSuministro);
            listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
        }
        dataSuministroProblema.setSuministroHeader(tosh);
        dataSuministroProblema.setPredioSuministro(infoPredioSuministro);
        dataSuministroProblema.setListaReciboFacturacion(listaReciboFacturacion);
        dataSuministroProblema.setListaCategorias(listCategorias);

        return dataSuministroProblema;
    }

    @Override
    public void registrarProblema(final TbProblema tbProblema, final TbProblemaSolicitante tbProblemaSolicitante, final TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception {
        Transaction transaction = null;
        final Session s = Sesion.getSesionComercial();
        try {
            transaction = s.beginTransaction();
            problemaDaoLocal.registrarProblema(s, tbProblema, tbProblemaSolicitante, tbProblemaDocumentosAdjuntos);
            /*
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() { 
                    String idTipoProblema = tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT();
                    System.out.println("idTipoProblema: " + idTipoProblema);
                    System.out.println("getval: " + Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getVal());
                    if(idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getVal())) enviarCorreoProblemaAlcanceGeneral(s, tbProblema);
                }
            });
            t.start();*/
            //Usamos hilos, envío de correo demora por lo que el registro del problema se retrasa
            //El registro de problema y envío de correo en hilos diferentes hace que no se genere el id corr de problema que necesita el eail. Por el primero no va en hilo.
            /*Thread t1 = new Thread(new Runnable() {
                @Override
                public void run() { problemaDaoLocal.registrarProblema(s, tbProblema, tbProblemaSolicitante, tbOrdenTrabajo); }
            });                       
            t1.start();*/ 
            
            transaction.commit();
        }catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoProblema(long numProblema) {
        Session s = null;
        TO_SeguimientoReclamo seguimientoReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            if (tbProblema == null) throw new ExceptionComercial("PROBLEMA " + numProblema + " NO EXISTE");           
            TbSuministro tbSuministro = null;
            //long numInscripcion = tbProblema.getNumInscripcion();
            if (tbProblema.getTbSuministro()!=null) tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, tbProblema.getTbSuministro().getNumInscripcion());            

            TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
            TbProblemaSolicitante ps = tbProblema.getTbProblemaSolicitante();
            List<TO_RecorridoReclamo> listaRecorridoReclamos = getRecorridoProblema(s, tbProblema);
            String nombreCompleto = Funciones.getNombreCompleto(ps.getNombres(), ps.getApPaterno(), ps.getApMaterno());

            seguimientoReclamo = new TO_SeguimientoReclamo();
            seguimientoReclamo.setIdCliente(ps.getDocumentoIdentidad());
            seguimientoReclamo.setCliente(nombreCompleto);
            if (tbSuministro != null) {
                seguimientoReclamo.setDireccion(tbSuministro.getDireccionPredio());
                seguimientoReclamo.setNumInscripcion(tbSuministro.getNumInscripcion());
            } else seguimientoReclamo.setDireccion(obtenerDireccionSolicitanteProblema(ps));            
            seguimientoReclamo.setLista(listaRecorridoReclamos);
            seguimientoReclamo.setFecha(new Fecha(tbProblema.getFecha()).getFecha());
            seguimientoReclamo.setTipoDocReclamo(Parametro.IdTipoDocumentoReclamo_PROBLEMA.toTO_ObjetoTipo());
            seguimientoReclamo.setNumDocReclamo(numProblema);
            seguimientoReclamo.setTipoProblema(tbTipoReclamoProblema.getAbreviaturaSunass() + " - " + tbTipoReclamoProblema.getDescripcion());
            Parametro par;
            if (tbTipoReclamoProblema.getFlagEsProblema()) {
                par = Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT1());
                seguimientoReclamo.setPlazoMaxAtencion(tbTipoReclamoProblema.getPlazoAtencionComoProblema() == null ? "" : "" + tbTipoReclamoProblema.getPlazoAtencionComoProblema() + " " + par.getDescripcion());
            } else {
                par = Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT2());
                seguimientoReclamo.setPlazoMaxAtencion((Integer) (tbTipoReclamoProblema.getPlazoAtencionComoReclamo()) == null ? "" : "" + tbTipoReclamoProblema.getPlazoAtencionComoReclamo() + " " + par.getDescripcion());
            }
            Calendar fecInicio = new GregorianCalendar();
            fecInicio.setTime(tbProblema.getFecha());
            Calendar fecFin = Calendar.getInstance();
            if(tbProblema.getTbProblemaConformidad() != null) {
                Date fechaSolucionProblema = tbProblema.getTbProblemaConformidad().getFechaSolucionado();
                if(fechaSolucionProblema != null) fecFin.setTime(fechaSolucionProblema);                
            }            
            seguimientoReclamo.setNumDiasTransc(Fecha.numeroDeDiasCalendarioEntreFechas(fecInicio, fecFin));
            par = (tbProblema.getIdEstadoProblemaT()==null) ? Parametro.getEstadoBasicoProblema(tbProblema.getFlagPendiente() ? "1" : "0") : Parametro.getEstadoProblema(tbProblema.getIdEstadoProblemaT());
            seguimientoReclamo.setDesEstadoReclamo(par.getDescripcion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoReclamo;
    }

    private String obtenerDireccionSolicitanteProblema(TbProblemaSolicitante tbProblemaSolicitante) {
        String direccion = "";
        String zona = tbProblemaSolicitante.getZona();
        String via = tbProblemaSolicitante.getVia();
        String mzn = null;
        String lote = null;
        String numero = null;
        direccion = direccion + via;
        if (tbProblemaSolicitante.getNumero() != null) {
            numero = tbProblemaSolicitante.getNumero();
            direccion = direccion + " N° " + numero;
        }
        direccion = direccion + " - " + zona;
        if (tbProblemaSolicitante.getManzana() != null) {
            mzn = tbProblemaSolicitante.getManzana();
            direccion = direccion + " MZ. " + mzn;
        }
        if (tbProblemaSolicitante.getLote() != null) {
            lote = tbProblemaSolicitante.getLote();
            direccion = direccion + " LT. " + lote;
        }

        return direccion;
    }

    private List<TO_RecorridoReclamo> getRecorridoProblema(Session s, TbProblema tbProblema) {
        List<TO_RecorridoReclamo> listaRecorrido = null;
        List<TbSeguimientoProblema> listaTbSeguimientoProblemas = new ArrayList<TbSeguimientoProblema>(tbProblema.getTbSeguimientoProblemaCollection());
        OrdenaListas.ordenarTbSeguimientoProblemas(listaTbSeguimientoProblemas, true);
        if (listaTbSeguimientoProblemas != null) {
            listaRecorrido = new ArrayList<TO_RecorridoReclamo>(listaTbSeguimientoProblemas.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoProblema tbSeguimientoProblema : listaTbSeguimientoProblemas) {
                String idUsuario=tbSeguimientoProblema.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
                String desUsuario = "";
                if (tbUsuario == null){
                    if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();                            
                } else desUsuario = tbUsuario.getNombreCalculado();
                TO_RecorridoReclamo recorrido = new TO_RecorridoReclamo();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoProblema.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoProblema.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoProblema.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoProblema.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoProblema.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoProblema.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }

    @Override
    public ReclamoAtencion buscarDatosProblemaParaDerivar(int idArea, long numProblema) {
        ReclamoAtencion rs = null;
        TbProblema tbProblema = null;
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            int idAreaActualProblema;
            if (tbProblema == null) throw new ExceptionReclamos("NO EXISTE PROBLEMA " + numProblema);            
            long numSeguimientoUlt = tbProblema.getNumSeguimientoUlt();
            TbSeguimientoProblema tbSeguimientoProblema = tbSeguimientoProblemaFacadeLocal.find(s, numSeguimientoUlt);
            idAreaActualProblema = Integer.parseInt(tbSeguimientoProblema.getIdAreaSiguienteT());
            if (idArea != idAreaActualProblema) throw new ExceptionReclamos("El problema N° " + numProblema + " no puede ser atendido por esta area");            
            if (!tbProblema.getFlagPendiente()) throw new ExceptionReclamos("El problema N° " + numProblema + " ya termino el proceso");            
            if (tbProblema.getFlagPendiente()) {
                TbSuministro tbSuministro = null;                
                if (tbProblema.getTbSuministro() != null) tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, tbProblema.getTbSuministro().getNumInscripcion());                
                TbProblemaSolicitante ps = tbProblema.getTbProblemaSolicitante();
                String nombreCliente = Funciones.getNombreCompleto(ps.getNombres(), ps.getApPaterno(), ps.getApMaterno());
                String codCatastral = "", direccion = "";
                String desReclamo = tbProblema.getTbTipoReclamoProblema().getDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }
                rs = new ReclamoAtencion();
                rs.setNumReclamo(numProblema);
                rs.setCodCatastral(codCatastral);
                rs.setNombreCliente(nombreCliente);
                rs.setDireccion(direccion);
                rs.setDesReclamo(desReclamo);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rs;
    }
    
    @Override
    public ReclamoAtencion buscarDatosProblemaParaDerivarDesdeCualquierArea(int areasPermitidas, long numProblema) {
        ReclamoAtencion rs = null;
        TbProblema tbProblema = null;
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            int idAreaActualProblema;
            if (tbProblema == null) throw new ExceptionReclamos("NO EXISTE PROBLEMA " + numProblema);            
            long numSeguimientoUlt = tbProblema.getNumSeguimientoUlt();
            TbSeguimientoProblema tbSeguimientoProblema = tbSeguimientoProblemaFacadeLocal.find(s, numSeguimientoUlt);
            idAreaActualProblema = Integer.parseInt(tbSeguimientoProblema.getIdAreaSiguienteT());
            //if (idArea != idAreaActualProblema) throw new ExceptionReclamos("El problema num. " + numProblema + " no puede ser atendido por esta area");            
            //if (!tbProblema.getFlagPendiente()) throw new ExceptionReclamos("ERROR: problema Num. " + numProblema + " ya termino el proceso");            
            //areasPermitidas: 1; todas areas, 2: solo desde cliente, 3: solo de otras areas
            if(areasPermitidas == 2) if (!Parametro.IdArea_CLIENTE.getVal().equals(idAreaActualProblema)) throw new ExceptionAdministrarSolicitudes("EL PROBLEMA NUM. " + numProblema + " NO ESTA EN AREA CLIENTE");
            if(areasPermitidas == 3) if (Parametro.IdArea_CLIENTE.getVal().equals(idAreaActualProblema)) throw new ExceptionAdministrarSolicitudes("EL PROBLEMA NUM. " + numProblema + " ESTA EN AREA CLIENTE");
            if (!tbProblema.getFlagPendiente()) throw new ExceptionReclamos("El problema N° " + numProblema + " ya termino el proceso");            
            if (tbProblema.getFlagPendiente()) {
                TbSuministro tbSuministro = null;                
                if (tbProblema.getTbSuministro() != null) tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, tbProblema.getTbSuministro().getNumInscripcion());                
                TbProblemaSolicitante ps = tbProblema.getTbProblemaSolicitante();
                String nombreCliente = Funciones.getNombreCompleto(ps.getNombres(), ps.getApPaterno(), ps.getApMaterno());
                String codCatastral = "", direccion = "";
                String desReclamo = tbProblema.getTbTipoReclamoProblema().getDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }
                rs = new ReclamoAtencion();
                rs.setNumReclamo(numProblema);
                rs.setCodCatastral(codCatastral);
                rs.setNombreCliente(nombreCliente);
                rs.setDireccion(direccion);
                rs.setDesReclamo(desReclamo);
                rs.setIdAreaActualT(tbSeguimientoProblema.getIdAreaSiguienteT());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rs;
    }

    @Override
    public TbSeguimientoProblema derivarProblema(DatosDerivarReclamo ddr) throws Exception {
        Session s = null;
        TbSeguimientoProblema tbSeguimientoProblema = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = tbProblemaFacadeLocal.find(s, ddr.getNumReclamo());
            if (tbProblema == null) throw new ExceptionComercial("PROBLEMA " + ddr.getNumReclamo() + " NO EXISTE");            
            tbSeguimientoProblema = new TbSeguimientoProblema();
            tbSeguimientoProblema.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoProblema.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
            tbSeguimientoProblema.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoProblema.setTareaAreaActual(ddr.getTareaRealizada());
            tbSeguimientoProblema.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoProblema.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoProblema.setIdUsuario(ddr.getIdusuario());
            tbSeguimientoProblema.setTbProblema(tbProblema);
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoProblema.getIdAreaSiguienteT())) {
                //se pasará atendido el problema solo cuando se de conformidad, si ya tiene conformidad y se pasará a a atendido el problema
                if(tbProblema.getTbProblemaConformidad()!=null) tbSeguimientoProblema.getTbProblema().setFlagPendiente(Boolean.FALSE);
                else throw new ExceptionComercial("UTILICE LA OPCIÓN: CONFORMIDAD A PROBLEMA, PARA PODER DAR COMO ATENDIDO AL PROBLEMA");
            }
            problemaDaoLocal.derivarProblema(s, tbSeguimientoProblema);
            notificarDerivacionProblemaUsuariosAreaDestino(tbProblema, tbSeguimientoProblema);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoProblema;
    }
    @Override
    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion, String numOrdenServicio, String causaIncumplimentoPlazo, String justificacionIncumplimentoPlazo,String placaHidrojet,Double metraje,Integer tipoConducto, Integer diametroRed,Integer numBuzon,String materialRed) throws Exception{
        Session s = null;
        Transaction transaction = null;
        try {            
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            TbProblema tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            evaluarProblema(tbProblema);
            if (!tbProblema.getFlagPendiente() || (tbProblema.getTbProblemaConformidad() != null && tbProblema.getTbProblemaConformidad().getFechaRegistroConformidad() != null)) throw new ExceptionComercial("YA SE HA OTORGADO CONFORMIDAD AL PROBLEMA NUMERO " + numProblema);                        
            Date fechaRegistro = Calendar.getInstance().getTime();
            if(fechaSolucionado.before(tbProblema.getFecha()))throw new ExceptionComercial("LA FECHA DE CONFORMIDAD NO PUEDE SER ANTERIOR A LA FECHA DE REGISTRO DEL PROBLEMA");                        
            String idUsuarioRegistro = servicioUsuario.getUsuario().getIdUsuario();
            String nombresUsuarioRegistro = servicioUsuario.getUsuario().getNombreCalculado();
            
            if(codAccion == Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt()){
                TbProblemaConformidad tbProblemaConformidad = new TbProblemaConformidad();
                tbProblemaConformidad.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
                tbProblemaConformidad.setDni(dni);
                tbProblemaConformidad.setNombres(nombre);
                tbProblemaConformidad.setTbProblema(tbProblema);
                tbProblemaConformidad.setFechaRegistro(fechaRegistro);
                tbProblemaConformidad.setFechaSolucionado(fechaSolucionado);
                tbProblemaConformidad.setHoraSolucinado(horaSolucionado);
                tbProblemaConformidad.setIdUsuarioRegistro(idUsuarioRegistro);
                tbProblemaConformidad.setNombresUsuarioRegistro(nombresUsuarioRegistro);
                tbProblemaConformidad.setObservacion(observacion);
                tbProblemaConformidad.setNumOrdenServicio(numOrdenServicio);
                tbProblemaConformidad.setCausaIncumplimentoPlazo(causaIncumplimentoPlazo);
                tbProblemaConformidad.setJustificacionIncumplimentoPlazo(justificacionIncumplimentoPlazo);
                //hidrojet
                tbProblemaConformidad.setPlacaHidrojet(placaHidrojet);
                tbProblemaConformidad.setMetraje(metraje);
                tbProblemaConformidad.setTipoConductoAlcantarilladoT(tipoConducto);
                tbProblemaConformidad.setIdCoDesaDiametro(diametroRed);
                tbProblemaConformidad.setNumBuzon(numBuzon);
                tbProblemaConformidad.setMaterialRed(materialRed);
                //
                tbProblema.setIdEstadoProblemaT(Parametro.idEstadoProblema_ATENDIDO.getVal());
                tbProblema.setFlagPendiente(Boolean.FALSE);
                tbProblema.setTbProblemaConformidad(tbProblemaConformidad);
                tbProblema.setFechaFinalizado(Calendar.getInstance().getTime());                
                s.save(tbProblemaConformidad);
                s.flush();
                s.update(tbProblema);
                s.flush();
                derivarProblemaDespuesDeDarConformidadProblema(s, tbProblema);
                if(tbProblema.getTbSuministro()!=null) registrarComportamientoComercialConformidadProblema(s, tbProblema, codAccion, fechaRegistro);
            } else{
                if(codAccion == Parametro.codigoAccionAtencionProblema_ENVIAR_NOTIFICACION_EMAIL.getInt()) {
                    boolean tieneConformidad = tbProblema.getTbProblemaConformidad() != null;
                    TbProblemaConformidad tbProblemaConformidad = tieneConformidad ? tbProblema.getTbProblemaConformidad() : new TbProblemaConformidad();
                    //TbProblemaConformidad tbProblemaConformidad = new TbProblemaConformidad();
                    tbProblemaConformidad.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
                    tbProblemaConformidad.setDni(dni);
                    tbProblemaConformidad.setNombres(nombre);
                    tbProblemaConformidad.setTbProblema(tbProblema);
                    tbProblemaConformidad.setFechaRegistro(fechaRegistro);
                    tbProblemaConformidad.setFechaSolucionado(fechaSolucionado);
                    tbProblemaConformidad.setHoraSolucinado(horaSolucionado);
                    tbProblemaConformidad.setIdUsuarioRegistro(idUsuarioRegistro);
                    tbProblemaConformidad.setNombresUsuarioRegistro(nombresUsuarioRegistro);
                    tbProblemaConformidad.setObservacion(observacion);
                    tbProblemaConformidad.setNumOrdenServicio(numOrdenServicio);
                    tbProblemaConformidad.setCausaIncumplimentoPlazo(causaIncumplimentoPlazo);
                    tbProblemaConformidad.setJustificacionIncumplimentoPlazo(justificacionIncumplimentoPlazo);
                    //s.save(tbProblemaConformidad);
                    if(tieneConformidad )s.update(tbProblemaConformidad);
                    else s.save(tbProblemaConformidad);
                    s.flush();
                
                    TbProblemaConformidadRealizada tbProblemaConformidadRealizada = new TbProblemaConformidadRealizada();                    
                    tbProblemaConformidadRealizada.setDni(dni);
                    tbProblemaConformidadRealizada.setNombres(nombre);                    
                    tbProblemaConformidadRealizada.setTbProblema(tbProblema);                    
                    tbProblemaConformidadRealizada.setFechaRegistro(fechaRegistro);
                    tbProblemaConformidadRealizada.setFechaSolucionado(fechaSolucionado);
                    tbProblemaConformidadRealizada.setHoraSolucinado(horaSolucionado);
                    tbProblemaConformidadRealizada.setIdUsuarioRegistro(idUsuarioRegistro);
                    tbProblemaConformidadRealizada.setNombresUsuarioRegistro(nombresUsuarioRegistro);
                    tbProblemaConformidadRealizada.setObservacion(observacion);
                    tbProblemaConformidadRealizada.setTokenConformidad(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
                    tbProblemaConformidadRealizada.setTokenInconformidad(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
                    tbProblemaConformidadRealizada.setNumOrdenServicio(numOrdenServicio);
                    tbProblemaConformidadRealizada.setCausaIncumplimentoPlazo(causaIncumplimentoPlazo);
                    tbProblemaConformidadRealizada.setJustificacionIncumplimentoPlazo(justificacionIncumplimentoPlazo);
                    s.save(tbProblemaConformidadRealizada);
                    s.flush();
                    tbProblema.setFlagPendiente(Boolean.TRUE);
                    tbProblema.setIdEstadoProblemaT(Parametro.idEstadoProblema_NOTIFICADO_EMAIL.getVal());
                    tbProblema.setTbProblemaConformidad(tbProblemaConformidad);
                    s.update(tbProblema);
                    s.flush();                    
                    derivarProblemaDespuesDeNotificarPorEmail(s, tbProblema, fechaRegistro);
                    if(tbProblema.getTbSuministro()!=null) registrarComportamientoComercialConformidadProblema(s, tbProblema, codAccion, fechaRegistro);
                    problemaDaoLocal.enviarEmailNotificacionAtencionProblema(s, tbProblema, tbProblema.getTbProblemaSolicitante(), tbProblemaConformidadRealizada);
                } else throw new ExceptionComercial("CODIGO DE ACCIÓN PARA ANTENDER PROBLEMA NO RECONOCIDA");
            }
            transaction.commit();
        } catch (RuntimeException e) {
            System.out.println("RuntimeException: " + e.toString());            
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    //@Override
    public void derivarProblemaDespuesDeDarConformidadProblema(Session s, TbProblema tbProblema) throws ParseException {

        TbSeguimientoProblema tbSeguimientoProblema = new TbSeguimientoProblema();
        TbSeguimientoProblema tbSeguimientoProblemaUltimo = buscarUltimoSeguimientoProblema(s, tbProblema.getIdCorrTbProblemas());        
        Date fechaActual = Calendar.getInstance().getTime();

        if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT())) {
            tbSeguimientoProblema.setTbProblema(tbProblema);
            tbSeguimientoProblema.setFechaTareaRealizada(fechaActual);
            tbSeguimientoProblema.setIdAreaActualT(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT());
            tbSeguimientoProblema.setTareaAreaActual("SE REGISTRÓ CONFORMIDAD A PROBLEMA N° "+tbProblema.getIdCorrTbProblemas());
            tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSeguimientoProblema.setTareaAreaSiguiente("PROBLEMA SOLUCIONADO.");
            tbSeguimientoProblema.setFechaSeguimiento(fechaActual);
            tbSeguimientoProblema.setIdUsuario(servicioUsuario.getUsuario().getIdUsuario());
            s.save(tbSeguimientoProblema);
            s.flush();
        }

        tbSeguimientoProblema = new TbSeguimientoProblema();
        tbSeguimientoProblema.setTbProblema(tbProblema);
        //tbSeguimientoProblema.setFechaTareaRealizada(tbProblema.getTbProblemaConformidad().getFechaSolucionado());
        tbSeguimientoProblema.setFechaTareaRealizada(new Fecha(tbProblema.getTbProblemaConformidad().getFechaSolucionado(), tbProblema.getTbProblemaConformidad().getHoraSolucinado(), Fecha.DATE_FORMAT_NOW_2).getDate());
        tbSeguimientoProblema.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoProblema.setTareaAreaActual("ARCHIVAR SOLICITUD DE PROBLEMA  N° "+ tbProblema.getIdCorrTbProblemas() + " PORQUE SE REGISTRÓ CONFORMIDAD.");
        tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
        tbSeguimientoProblema.setTareaAreaSiguiente("ARCHIVAR.");
        tbSeguimientoProblema.setFechaSeguimiento(fechaActual);
        tbSeguimientoProblema.setIdUsuario(servicioUsuario.getUsuario().getIdUsuario());
        s.save(tbSeguimientoProblema);
        s.flush();

        tbProblema.setNumSeguimientoUlt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().intValue());
        tbProblema.setFechaSeguimientoUlt(tbSeguimientoProblema.getFechaSeguimiento());
        s.update(tbSeguimientoProblema);
        s.flush();
    }
    
//    @Override
    public void derivarProblemaDespuesDeNotificarPorEmail(Session s, TbProblema tbProblema, Date fechaRegistro) {
                
        TbSeguimientoProblema tbSeguimientoProblemaUltimo = buscarUltimoSeguimientoProblema(s, tbProblema.getIdCorrTbProblemas());               
        TbSeguimientoProblema tbSeguimientoProblema = new TbSeguimientoProblema();
        tbSeguimientoProblema.setTbProblema(tbProblema);
        tbSeguimientoProblema.setFechaTareaRealizada(fechaRegistro);
        tbSeguimientoProblema.setIdAreaActualT(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT());
        tbSeguimientoProblema.setTareaAreaActual("SE NOTIFICÓ AL EMAL DEL CLIENTE  "+ tbProblema.getTbProblemaSolicitante().getEmail() + " LA ATENCIÓN DEL PROBLEMA.");
        tbSeguimientoProblema.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoProblema.setTareaAreaSiguiente("ESPERAR LA RESPUESTA DE CONFORMIDAD O INFORMIDAD DE CLIENTE.");
        tbSeguimientoProblema.setFechaSeguimiento(fechaRegistro);
        tbSeguimientoProblema.setIdUsuario(servicioUsuario.getUsuario().getIdUsuario());        
        s.save(tbSeguimientoProblema);
        s.flush();        

        tbProblema.setNumSeguimientoUlt(tbSeguimientoProblema.getIdCorrSeguimientoProblemas().intValue());
        tbProblema.setFechaSeguimientoUlt(tbSeguimientoProblema.getFechaSeguimiento());
        s.update(tbSeguimientoProblema);
        s.flush();
        System.out.println("derivarProblemaDespuesDeNotificarPorEmail_pk_2"); 
    }

    private void notificarDerivacionProblemaUsuariosAreaDestino(TbProblema tbProblema, TbSeguimientoProblema tbSeguimientoProblema) throws Exception {
        int idProvincia = tbProblema.getIdProvincia();
        int idDistrito = tbProblema.getIdDistrito();
//        String idUsuario = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername().toUpperCase();
//        String msj = "ATENDER SOLICITUD DE PROBLEMA N°:" + tbProblema.getIdCorrTbProblemas() + ". TIPO DE PROBLEMA: " + tbProblema.getTbTipoReclamoProblema().getDescripcion().toUpperCase();
        List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistema(Integer.parseInt(tbSeguimientoProblema.getIdAreaSiguienteT()));
        ArrayList<String> listaIdsUsuario = new ArrayList<String>(1);
        for (se_TableBeanBinding_UsuariosPorSistema usuarioCat : lista) {
            int idProvinciaUsuario = usuarioCat.getProvincia();
            int idDistritoUsuario = usuarioCat.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvincia && (idDistritoUsuario == 0 || idDistritoUsuario == idDistrito))) listaIdsUsuario.add(usuarioCat.getId_usuario());            
        }

//        administrarAlertasDAO.guardarLoteNotificacion(idUsuario, msj, listaIdsUsuario);
    }

    private void verificarAreaProblema(Session s, TbProblema tbProblema) {  
        if (tbProblema.getIdEstadoProblemaT()!=null && Parametro.idEstadoProblema_ATENDIDO.getVal().equals(tbProblema.getIdEstadoProblemaT())) throw new ExceptionComercial("PROBLEMA YA FUE ATENDIDO");        
        TbSeguimientoProblema tbSeguimientoProblemaUltimo = buscarUltimoSeguimientoProblema(s, tbProblema.getIdCorrTbProblemas());
        if (Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoProblemaUltimo.getIdAreaSiguienteT())) throw new ExceptionComercial("NO PUEDE DARSE CONFORMIDAD A UN PROBLEMA QUE SE ENCUENTRA EN ÁREA CLIENTE.");        
    }

    public TbSeguimientoProblema buscarUltimoSeguimientoProblema(Session s, long numProblema) {                  
        TbSeguimientoProblema tbSeguimientoProblema;
        Criteria criteria = s.createCriteria(TbSeguimientoProblema.class).add(Expression.eq("tbProblema.idCorrTbProblemas", numProblema)).addOrder(Order.desc("idCorrSeguimientoProblemas")).setMaxResults(1);
        tbSeguimientoProblema = (TbSeguimientoProblema) criteria.uniqueResult();
        return tbSeguimientoProblema;
    }
    
    public TbProblemaConformidadRealizada buscarUltimaConformidadRealizada(Session s, long numProblema) {                  
        TbProblemaConformidadRealizada tbProblemaConformidadRealizada;
        Criteria criteria = s.createCriteria(TbProblemaConformidadRealizada.class).add(Expression.eq("tbProblema.idCorrTbProblemas", numProblema)).addOrder(Order.desc("numProblemaConformidadRealizada")).setMaxResults(1);
        tbProblemaConformidadRealizada = (criteria != null ? ((TbProblemaConformidadRealizada) criteria.uniqueResult()) : null);
        return tbProblemaConformidadRealizada;
    }
    
//    @Override
    public void registrarComportamientoComercialConformidadProblema(Session s, TbProblema tbProblema, int codAccion, Date fechaRegistro) {
        String descripcion = codAccion == Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt() ? ("REGISTRO DE CONFORMIDAD DE PROBLEMA N° "+tbProblema.getIdCorrTbProblemas()): "SE ENVÍO POR EMAIL LA NOTIFICACION DE ATENCION DEL PROBLEMA N° "+tbProblema.getIdCorrTbProblemas();
        String idTipoAnexo = codAccion == Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt() ? Parametro.IdAnexo_CONFORMIDAD_PROBLEMA.getVal():Parametro.IdAnexo_NOTIFICACION_EMAIL_ATENCION_PROBLEMA.getVal();        
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(descripcion);
        comportamientoComercial.setFechaProceso(fechaRegistro);
        comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
        comportamientoComercial.setNumAnexo(tbProblema.getIdCorrTbProblemas().toString());
        comportamientoComercial.setTbSuministro(tbProblema.getTbSuministro());
        s.save(comportamientoComercial);
        s.flush();
    }
    
    public void enviarCorreoProblemaAlcanceGeneral(Session s, TbProblema tbProblema){
                
//        System.out.println("enviarCorreoProblemaAlcanceGeneral");
        String descripcionTipoProblema = Parametro.getTipoProblema(tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT()).getDescripcion();
        String descripcionProblema = tbProblema.getTbTipoReclamoProblema().getDescripcion();
        String asuntoEmail = "NOTIFICACIÓN SISGECO. " + descripcionTipoProblema;
        
        StringBuilder mensajeMail = new StringBuilder();
        String saltoLinea = "\n";
        mensajeMail.append("Sistema Comercial EPS GRAU S.A").append(saltoLinea).append(saltoLinea);
        mensajeMail.append("Se ha ingresado un problema de tipo ").append(descripcionTipoProblema).append(saltoLinea);
        mensajeMail.append("N° problema: ").append(tbProblema.getIdCorrTbProblemas()).append(saltoLinea);
        mensajeMail.append("Fecha - Hora registro: ").append(Fecha.cambiarFormatoInmediato(tbProblema.getFecha(), "dd/MM/YYYY")).append(" - ").append(Fecha.cambiarFormatoInmediato(tbProblema.getHora(), "hh:mm:ss a")).append(saltoLinea);
        mensajeMail.append("Tipo problema: ").append(descripcionProblema).append(saltoLinea);
        mensajeMail.append("Plazo atención: ").append(tbProblema.getPlazoAtencion()).append(" ").append(Parametro.getTipoDias(tbProblema.getTbTipoReclamoProblema().getIdTipoDiasT1()).getDescripcion()).append(saltoLinea);
        mensajeMail.append("Referencia: ").append(tbProblema.getOrdenTrabajoEntre01()).append(" - ").append(tbProblema.getOrdenTrabajoEntre01()).append(saltoLinea);
        mensajeMail.append("Breve descripción del problema: ").append(tbProblema.getDescripcionProblema()).append(saltoLinea);
        mensajeMail.append("Enlace formato problema(abrir con Firefox): ").append(saltoLinea);
        //mensajeMail.append("http://localhost:8080/SistemaComercialEPS/seguridadComercial/imprimirSolicitudAtencionProblema.htm?filename=DuplicadoProblema&format=pdf&duplicado=true&idCorrProblema="+tbProblema.getIdCorrTbProblemas()+"&idTipoProblema=3&visorpdf").append(saltoLinea);;
        mensajeMail.append("https://199.89.53.23:8443/SISGECO/seguridadComercial/imprimirSolicitudAtencionProblema.htm?filename=DuplicadoProblema&format=pdf&duplicado=true&idCorrProblema="+tbProblema.getIdCorrTbProblemas()+"&idTipoProblema=3&visorpdf").append(saltoLinea);;
        mensajeMail.append("-------------------------------------------------------------------------------------------------------").append(saltoLinea);
        mensajeMail.append("Mensaje de prueba para la atencion de problemas operacionales. Cualquier sugerencia hacerla a OFIN").append(saltoLinea);
        mensajeMail.append("-------------------------------------------------------------------------------------------------------").append(saltoLinea);
        mensajeMail.append(Fecha.cambiarFormatoInmediato(new Date(), "dd/MM/YYYY hh:mm:ss a")).append(saltoLinea);
//        System.out.println("Parametro.idTipoNotificacion_EMAIL_REGISTRO_PROBLEMA_OPERACIONALES.getVal(): " + Parametro.idTipoNotificacion_EMAIL_REGISTRO_PROBLEMA_OPERACIONALES.getVal());
//        System.out.println("tbProblema.getIdProvincia() " + tbProblema.getIdProvincia());
//        System.out.println("tbProblema.getIdDistrito() " + tbProblema.getIdDistrito());
        List<Usuario> listaUsuarioNotificacionEmail = servicioUsuario.getListaUsuarioNotificar(Parametro.idTipoNotificacion_EMAIL_REGISTRO_PROBLEMA_OPERACIONALES.getVal(), tbProblema.getIdProvincia(), tbProblema.getIdDistrito());
        System.out.println("size listaUsuarioNotificacionEmail " + listaUsuarioNotificacionEmail.size());
        if (mensajero.conectarServidorMail()) {            
            for (Usuario usuario : listaUsuarioNotificacionEmail) {
//                System.out.println("Usuario.getNombreCompleto(): " + usuario.getNombreCompleto());
//                System.out.println("Usuario.getEmail(): " + usuario.getEmail());
//                System.out.println("Usuario.getprovincia distrito(): " + usuario.getIdProvincia()+ " - " + usuario.getIdDistrito());
//                System.out.println("Usuario.getIdTipoNotificacionT(): " + usuario.getIdTipoNotificacionT());
                mensajero.completaDatos(mensajero.getUsuario(), usuario.getEmail(), asuntoEmail, mensajeMail.toString(), null, null, null, null);
                mensajero.ejecutarEnvio();
            }
        }else
            System.out.println("PROBLEMAS PARA CONECTARSE AL SERVIDOR PARA ENVIAR EMAIL"); 
    }
    
    @Override
    public RespuestaData respuestaClienteNotificacionAtencionProblema(String token, Boolean conformeInconforme, String observacion) throws Exception {
        RespuestaData respuestaData;
        Transaction transaction = null;
        final Session s = Sesion.getSesionComercial();
        try {
            transaction = s.beginTransaction();
            respuestaData = problemaDaoLocal.respuestaClienteNotificacionAtencionProblema(s, token, conformeInconforme, observacion);  
            transaction.commit();
        }catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
    
    //SE FINALIZA POR PLAZO VENCIDO AUTOMATICO AL DEPLOYAR APP
    @Override
    public String finalizarProcesoProblemaAutomatico() throws Exception{
        Session s = null;
        Transaction transaccion = null;
        String resultado = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();            
            resultado = tbProblemaFacadeLocal.finalizarProcesoProblemaAutomatico(s);
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);            
        }
        return resultado;
    }    
}
