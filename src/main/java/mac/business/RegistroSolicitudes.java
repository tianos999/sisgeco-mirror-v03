/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;

import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.eps.servicios.RUCServiceInvoker;

import comercial.dao.entity.TbPredioFacadeLocal;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbComprobantePagoDetalle;
import comercial.entity.TbConceptos;
import comercial.entity.TbDistrito;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresRobados;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDeudasPendientes;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioConvenio;
import comercial.entity.TbSolicitudServicioConvenioDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioFactibilidadDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioImpugnacionDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbUbigeo;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarTablasDAOLocal;
import facturacionelectronica.business.FacturacionElectronicaBusiness;
import facturacionelectronica.dao.FacturacionElectronicaDAO;
import helper.Fecha;
import helper.Funciones;
import helper.ImporteDetalle;
import helper.ImporteIGVMontoTotal;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ConsultaMACDAOLocal;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import pojo.DataReclamoEmailConfirmacion;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSolicitudServicioWeb;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.DataSuministroFactibilidad;
import pojo.DataSuministroReclamo;
import pojo.DatosDocumentosAdjuntos;
import pojo.RespuestaData;
import pojo.ServicioSolicitado;
import pojo.ServicioSolicitadoTipoUso;
import pojo.SolicitudRecuperoConsumoIndebido;
import pojo.SolicitudServicioConfirmacionRespuesta;
import seguridad.servicios.ServicioUsuario;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.mail.EnviaMail;
import to.TO_Cliente;
import to.TO_RespuestaOseSunat;
import to.TO_SuministroHeader;

/**
 *
 * @author cesar
 */
public class RegistroSolicitudes implements RegistroSolicitudesLocal {

    @Autowired
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;
    @Autowired
    private BussinessSolicitudesLocal bussinessSolicitudesLocal;
    @Autowired
    private TbPredioFacadeLocal tbPredioFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private FacturacionElectronicaDAO facturacionElectronicaDAO;
    @Autowired
    private FacturacionElectronicaBusiness facturacionElectronicaBusiness;
    private String ruta_OSE;
    private String token_OSE;
    private static Logger verlog = LoggerFactory.getLogger(RegistroSolicitudes.class);
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired
    private EnviaMail mensajero;

    public String getRuta_OSE() {
        return ruta_OSE;
    }

    public void setRuta_OSE(String ruta_OSE) {
        this.ruta_OSE = ruta_OSE;
    }

    public String getToken_OSE() {
        return token_OSE;
    }

    public void setToken_OSE(String token_OSE) {
        this.token_OSE = token_OSE;
    }
    
    @Override
    public void registrarSolicitudServicioFact(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            prepararRegistroDesdeOficio(s, orss);
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicioFact(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);
            verificarAsientosContables(s, orss);
            asignarImportesSolicitud(orss);
            asignarEstadoPagoSolicitud(orss);
            asignarTipoSolicitanteSolicitud(orss);
            asignarSolicitudRecupero(orss);
            asignarTbSolicitudServiciosSolicitadosTiposUso(s, orss);
            this.bussinessSolicitudesLocal.validandoCierreOficinaDeRecaudacion(s, orss.getTbSolicitudServicio().getIdProvincia(), orss.getTbSolicitudServicio().getIdDistrito());
            this.registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarSolicitudServicioConfirmación(SolicitudServicioConfirmacionRespuesta sscr) throws Exception {
        Session s = null;
        TbSolicitudServicio tbSolicitudServicio;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, sscr.getNumSolicitud());
            validarSolicitudPorConfirmar(tbSolicitudServicio);
            sscr.setTbSolicitudServicio(tbSolicitudServicio);
            ObjetoRegistrarSolicitudServicio orss = obtenerObjetoRegistrarSolicitudConfirmacion(sscr);
            TbReciboColateral tbReciboColateral = obtenerReciboColateralConfirmación(s, orss);
            sscr.setExisteReciboColateral(tbReciboColateral != null);
            actualizarEstadosSolicitudConfirmacion(sscr);
            administrarSolicitudesDAOLocal.actualizarSolicitud(s, tbSolicitudServicio, tbReciboColateral);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
            actualizarFinalSolicitudServicioConfirmacion(sscr);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarSolicitudServicioColateral(ObjetoRegistrarSolicitudServicio orss) throws Exception, ExceptionComercial {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);
            verificarAsientosContables(s, orss);
            asignarImportesSolicitud(orss);
            asignarEstadoPagoSolicitud(orss);
            asignarTipoSolicitanteSolicitud(orss);
            this.bussinessSolicitudesLocal.validandoCierreOficinaDeRecaudacion(orss.getTbSolicitudServicio().getIdProvincia(), orss.getTbSolicitudServicio().getIdDistrito());
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
        } catch (ExceptionComercial ex) {
            throw ex;
        }
        catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarSolicitudServicioConCosto(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);
            verificarAsientosContables(s, orss);
            verificarServiciosClaseConCosto(orss);
            asignarImportesSolicitud(orss);
            asignarEstadoPagoSolicitud(orss);
            asignarTipoSolicitanteSolicitud(orss);
            this.bussinessSolicitudesLocal.validandoCierreOficinaDeRecaudacion(orss.getTbSolicitudServicio().getIdProvincia(), orss.getTbSolicitudServicio().getIdDistrito());
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void registrarSolicitudServicioSinCosto(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);
            verificarServiciosClaseSinCosto(orss);
            verificarDenunciaRobo(s, orss);
            asignarImportesSolicitud(orss);
            asignarEstadoPagoSolicitud(orss);
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override // PLANTILLA DE SOL CON COSTO
    public void registrarSolicitudConvenio(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);                        
            asignarImportesSolicitud(orss);            
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
            //Integer tiempo = Integer.parseInt(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"))+ 1;            
            anularSolicitudConvenioQueNoSeConfirmo(orss.getTbSolicitudServicio().getNumSolicitud(),  Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO")));
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override // PLANTILLA DE registrarSolicitudConvenio
    public void registrarSolicitudServicioReclamo(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);                        
            asignarImportesSolicitud(orss);            
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());            
            anularSolicitudServicioReclamoQueNoSeConfirmo(orss.getTbSolicitudServicio().getNumSolicitud(),  Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO")));
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override // PLANTILLA DE registrarSolicitudReclamo
    public void registrarSolicitudServicioFactibilidad(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);                        
            asignarImportesSolicitud(orss);            
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());            
            anularSolicitudServicioFactibilidadQueNoSeConfirmo(orss.getTbSolicitudServicio().getNumSolicitud(),  Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO")));
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override // PLANTILLA DE registrarSolicitudReclamo
    public void registrarSolicitudServicioImpugnacion(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {            
            s = Sesion.getSesionComercial();
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);                        
            asignarImportesSolicitud(orss);            
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());            
            anularSolicitudServicioImpugnacionQueNoSeConfirmo(orss.getTbSolicitudServicio().getNumSolicitud(),  Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO")));
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    public void anularSolicitudConvenioQueNoSeConfirmo(final Long numSolicitud, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion: " + new Date() + " / solicitud_convenio_anular: " + numSolicitud);                
                bussinessSolicitudesLocal.anularSolicitudServicioConvenioNoConfirmado(numSolicitud);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
    
    public void anularSolicitudServicioReclamoQueNoSeConfirmo(final Long numSolicitud, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion_solicitud_reclamo: " + new Date() + " / solicitud_anular: " + numSolicitud);                
                bussinessSolicitudesLocal.anularSolicitudServicioReclamoNoConfirmado(numSolicitud);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
    
    public void anularSolicitudServicioFactibilidadQueNoSeConfirmo(final Long numSolicitud, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion_solicitud_factibilidad: " + new Date() + " / solicitud_anular: " + numSolicitud);                
                bussinessSolicitudesLocal.anularSolicitudServicioFactibilidadNoConfirmado(numSolicitud);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
    
    public void anularSolicitudServicioImpugnacionQueNoSeConfirmo(final Long numSolicitud, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion_solicitud_impugnacion: " + new Date() + " / solicitud_anular: " + numSolicitud);                
                bussinessSolicitudesLocal.anularSolicitudServicioImpugnacionNoConfirmado(numSolicitud);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
    
    public void anularSolicitudServicioWebNoConfirmado(final Long numSolicitud, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion_solicitud_web: " + new Date() + " / solicitud_anular: " + numSolicitud);                
                bussinessSolicitudesLocal.anularSolicitudServicioWebNoConfirmado(numSolicitud);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
    
    @Override
    public void registrarSolicitudServicioCambioTitular(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            asignarServicioSolicitadoCambioTitular(s, orss);
            asignarTbSolicitudServiciosSolicitados(s, orss);
            asignarTipoServicio(s, orss);
            asignarTbSolicituATbSolicitudServiciosSolicitados(orss);
            asignarImportesSolicitud(orss);
            asignarEstadoPagoSolicitud(orss);
            asignarTipoSolicitanteSolicitud(orss);
            registrarSolicitudServiciosInicial(s, orss);
            generarSeguimientoSolicitud(s, orss);
            administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
            anularSolicitudServicioWebNoConfirmado(orss.getTbSolicitudServicio().getNumSolicitud(),  Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO")));
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void prepararRegistroDesdeOficio(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
        if (isProvieneDeOficioRespuesta(orss)) {
            asignarServiciosSolicitadosDesdeOficio(s, orss);
        }
    }

    private boolean isProvieneDeOficioRespuesta(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        return orss.getOficioNumero() != null && orss.getOficioNumero() > 0;
    }

    private void asignarServiciosSolicitadosDesdeOficio(Session s, ObjetoRegistrarSolicitudServicio orss) {
        Long oficioNumero = orss.getOficioNumero();
        int oficioAnio = orss.getOficioAnio();
        boolean seleccionAgua = false;
        boolean seleccionAlcantarillado = false;
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();

        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
            if (servicioSolicitado.getNumServicio() == Parametro.SERVICIO_APERTURA_AGUA.getInt() || servicioSolicitado.getNumServicio() == Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAgua.getInt() || servicioSolicitado.getNumServicio() == Parametro.SERVICIO_IncorporacionServicioAgua.getInt()) {
                seleccionAgua = true;
            } else if (servicioSolicitado.getNumServicio() == Parametro.SERVICIO_APERTURA_ALCANTARILLADO.getInt() || servicioSolicitado.getNumServicio() == Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarillado.getInt() || servicioSolicitado.getNumServicio() == Parametro.SERVICIO_IncorporacionServicioAlcantarillado.getInt()) {
                seleccionAlcantarillado = true;
            }
        }

        TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarOficioRpta(s, oficioNumero, oficioAnio);
        if (tbOficioRpta == null) {
            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA NO ENCONTRADO");
        }
        if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA ANULADO");
        }

        Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection = tbOficioRpta.getTbOficioRptaDetalleServiciosCollection();
        Map<Integer, ServicioSolicitado> seleccionados = new HashMap<Integer, ServicioSolicitado>();

        if (tbOficioRptaDetalleServiciosCollection == null || tbOficioRptaDetalleServiciosCollection.isEmpty()) {
            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " NO POSEE SERVICIOS SOLICITADOS");
        }
        for (TbOficioRptaDetalleServicios tbOficioRptaDetalleServicios : tbOficioRptaDetalleServiciosCollection) {
            ServicioSolicitado ss = null;
            if ((seleccionAgua && Parametro.IdTipoServicioT_AGUA.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT()))
                    || (seleccionAlcantarillado && Parametro.IdTipoServicioT_DESAGUE.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT()))) {
                ss = new ServicioSolicitado();
                ss.setCantidad(tbOficioRptaDetalleServicios.getCantidad());
                ss.setCosto(tbOficioRptaDetalleServicios.getMontoSinIgv());
                ss.setNumServicio(tbOficioRptaDetalleServicios.getTbServicio().getNumServicio());
            }

            if (ss != null) {
                if (seleccionados.containsKey(ss.getNumServicio())) {
                    ServicioSolicitado serSol = seleccionados.get(ss.getNumServicio());
                    serSol.setCantidad(serSol.getCantidad() + ss.getCantidad());
                } else {
                    seleccionados.put(ss.getNumServicio(), ss);
                }
            }
        }
        asignarSuministroDeSolicitudInicialANuevaSolicitud(tbOficioRpta, tbSolicitudServicio);
        Collection<ServicioSolicitado> values = seleccionados.values();
        listaServicioSolicitados.get(0).setListaActividades(new ArrayList(values));
        tbSolicitudServicio.setTbOficioRpta(tbOficioRpta);
        asignarServicioAContratarEnSolicitud(tbSolicitudServicio, seleccionAgua, seleccionAlcantarillado);
    }
    
    /**
     * Actualizar tipo de servicio a otorgar en solicitud, en caso no desee ambos servicios factibles
     * @param s
     * @param tbOficioRpta
     * @throws Exception 
     */
    private void asignarServicioAContratarEnSolicitud(TbSolicitudServicio tbSolicitudServicio, Boolean contrataAgua, Boolean contrataDesague){
        Parametro idServicioContratado;
        idServicioContratado = (contrataAgua && contrataDesague)?Parametro.IdTipoServicioT_AGUA_Y_DESAGUE:(contrataAgua?Parametro.IdTipoServicioT_AGUA:Parametro.IdTipoServicioT_DESAGUE);
        tbSolicitudServicio.setIdTipoServicioT(idServicioContratado.getVal());
    }

    private void asignarSuministroDeSolicitudInicialANuevaSolicitud(TbOficioRpta tbOficioRpta, TbSolicitudServicio tbSolicitudServicio) {
        TbSolicitudServicio tbSolicitudServicioInicial = tbOficioRpta.getTbSolicitudServicio();
        if (tbSolicitudServicioInicial != null) {
            TbSuministro tbSuministro = tbSolicitudServicioInicial.getTbSuministro();
            tbSolicitudServicio.setTbSuministro(tbSuministro);
        }
    }

    private boolean isSolicitudGeneraContrato(TbSolicitudServicio tbSolicitudServicio) {
        return tbSolicitudServicio.getTbOficioRpta() != null && tbSolicitudServicio.getTbOficioRpta().isFlagGeneraContrato();
    }

    private void asignarTipoSolicitanteSolicitud(ObjetoRegistrarSolicitudServicio orss) {
        List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = orss.getTbSolicitudDatosComplementarioses();
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        tbSolicitudServicio.setFlagPoderRp(Boolean.FALSE);
        tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_TITULAR.getVal());
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementarioses) {
            if (Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                tbSolicitudServicio.setFlagPoderRp(Boolean.TRUE);
                tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal());
            }
        }
    }

    private void asignarTipoServicioFact(Session s, ObjetoRegistrarSolicitudServicio orss)throws Exception{
        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        Parametro idTipoServicioT = Parametro.IdTipoServicioT_SIN_SERVICIO;
        boolean agua = false;
        boolean alcantarillado = false;
        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
            if (servicioSolicitado.getListaActividades() != null) {
                for (ServicioSolicitado servicioActividades : servicioSolicitado.getListaActividades()) {
                    if (Parametro.SERVICIO_FactibilidadAgua.getInt() == servicioActividades.getNumServicio() 
                            || Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() == servicioActividades.getNumServicio() || Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() == servicioActividades.getNumServicio()
                            || Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() == servicioActividades.getNumServicio() || Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() == servicioActividades.getNumServicio()
                            ) {
                        agua = true;
                        idTipoServicioT = Parametro.IdTipoServicioT_AGUA;
                    }
                    if (Parametro.SERVICIO_FactibilidadDesague.getInt() == servicioActividades.getNumServicio()
                            || Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() == servicioActividades.getNumServicio() || Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() == servicioActividades.getNumServicio()
                            || Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() == servicioActividades.getNumServicio() || Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() == servicioActividades.getNumServicio()
                            ) {
                        alcantarillado = true;
                        idTipoServicioT = Parametro.IdTipoServicioT_DESAGUE;
                    }                    
                }
                if (Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getInt() == servicioSolicitado.getNumServicio() || Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt() == servicioSolicitado.getNumServicio()){
                    String idTipoDocumentoT = "";
                    String numDocumento = "";
                    for(TbSolicitudDatosComplementarios tsdc:orss.getTbSolicitudDatosComplementarioses()){
                        if(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tsdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())){
                            idTipoDocumentoT = tsdc.getIdTipoDocumentoT();
                            numDocumento = tsdc.getCodigoCliente();
                            break;
                        }
                    }
                    verificarSolicitanteEsBeneficiarioProyMasiva(s, tbSolicitudServicio.getNumPredio(), idTipoDocumentoT, numDocumento, tbSolicitudServicio.getIdTipoServicioT());
                    idTipoServicioT = Parametro.getTipoServicio(tbSolicitudServicio.getIdTipoServicioT());
                }
            }
        }
        if (agua && alcantarillado) {
            idTipoServicioT = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
        }
        tbSolicitudServicio.setIdTipoServicioT(idTipoServicioT.compare(Parametro.IdTipoServicioT_SIN_SERVICIO.getVal())?tbSolicitudServicio.getIdTipoServicioT():idTipoServicioT.getVal());
    }

    private void asignarTipoServicio(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        if(tbSolicitudServicio.getIdTipoServicioT()!=null && !tbSolicitudServicio.getIdTipoServicioT().trim().isEmpty()){
            if(Parametro.SERVICIO_RecuperoUsuariosNotificados.getInt()==tbSolicitudServiciosSolicitadoses.get(0).getTbServicio().getNumServicio()){
                String idTipoDocumentoT = "";
                String numDocumento = "";
                for(TbSolicitudDatosComplementarios tsdc:orss.getTbSolicitudDatosComplementarioses()){
                    if(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tsdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())){
                        idTipoDocumentoT = tsdc.getIdTipoDocumentoT();
                        numDocumento = tsdc.getCodigoCliente();
                        break;
                    }
                }
                verificarSolicitanteEsBeneficiarioProyMasiva(s, tbSolicitudServicio.getNumPredio(), idTipoDocumentoT, numDocumento, tbSolicitudServicio.getIdTipoServicioT());
            }
        }else tbSolicitudServicio.setIdTipoServicioT(tbSolicitudServiciosSolicitadoses.get(0).getTbServicio().getIdTipoServicioT());            
    }

    private void asignarTbSolicituATbSolicitudServiciosSolicitados(ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) tbSolicitudServiciosSolicitados.setTbSolicitudServicio(tbSolicitudServicio);        
    }

    private void actualizarFinalSolicitudServicioConfirmacion(SolicitudServicioConfirmacionRespuesta sscr) {
        int tipoSolicitud = obtenerTipoSolicitudConfirmacion(sscr);
        String servicios = obtenerServiciosSolicitadosConfirmacion(sscr);
        TbSolicitudServicio tbSolicitudServicio = sscr.getTbSolicitudServicio();
        sscr.setTipoSolicitud(tipoSolicitud);
        sscr.setEstadoSolicitud(Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).toTO_ObjetoTipo());
        sscr.setServSolicitado(servicios);
        sscr.setTbSolicitudServicio(null);
    }

    private void actualizarEstadosSolicitudConfirmacion(SolicitudServicioConfirmacionRespuesta sscr) {
        TbSolicitudServicio tbSolicitudServicio = sscr.getTbSolicitudServicio();
        if (sscr.isExisteReciboColateral()) {
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt());
        }
        tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.toString());
    }

    private ObjetoRegistrarSolicitudServicio obtenerObjetoRegistrarSolicitudConfirmacion(SolicitudServicioConfirmacionRespuesta sscr) {
        ObjetoRegistrarSolicitudServicio orss = new ObjetoRegistrarSolicitudServicio();
        TbSolicitudServicio tbSolicitudServicio = sscr.getTbSolicitudServicio();
        orss.setTbSolicitudServicio(tbSolicitudServicio);
        orss.setTbSolicitudServiciosSolicitadoses(new ArrayList<TbSolicitudServiciosSolicitados>(tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection()));
        orss.setTbSolicitudDatosComplementarioses(new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection()));
        return orss;
    }

    private TbReciboColateral obtenerReciboColateralConfirmación(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbReciboColateral tbReciboColateral = null;
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        if (tbSolicitudServicio.getIdEstadoPagoT() == Parametro.IdEstadoPagoSolicitudT_POR_EMITIR.getInt()) {
            tbReciboColateral = bussinessSolicitudesLocal.getTbReciboColateralSolServ(orss);
            tbReciboColateral.setTbSolicitudServicio(tbSolicitudServicio);
            tbReciboColateral.setReccolCodigo(administrarSolicitudesDAOLocal.getSiguienteCodReciboColateral(s, tbReciboColateral.getReccolSerie()));
        }
        return tbReciboColateral;
    }

    private int obtenerTipoSolicitudConfirmacion(SolicitudServicioConfirmacionRespuesta sscr) {
        int tipoSolicitud = 2;
        TbSolicitudServicio tbSolicitudServicio = sscr.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosList = new ArrayList<TbSolicitudServiciosSolicitados>(tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection());
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadosList) {
            int numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
            if (numServicio == Parametro.SERVICIO_FactibilidadAgua.getInt() || numServicio == Parametro.SERVICIO_FactibilidadDesague.getInt()
                    || numServicio == Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() || numServicio == Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt()
                    || numServicio == Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() || numServicio == Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt()
                    || numServicio == Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() || numServicio == Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt()
                    || numServicio == Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() || numServicio == Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt()) {
                tipoSolicitud = 1;
            }
        }
        return tipoSolicitud;
    }

    private String obtenerServiciosSolicitadosConfirmacion(SolicitudServicioConfirmacionRespuesta sscr) {
        TbSolicitudServicio tbSolicitudServicio = sscr.getTbSolicitudServicio();
        Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        StringBuilder servicios = new StringBuilder();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadosCollection) {
            servicios.append(", ");
            servicios.append(tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion());
        }
        return servicios.toString().replaceFirst(", ", "");
    }

    private void validarSolicitudPorConfirmar(TbSolicitudServicio tbSolicitudServicio) {
        if (tbSolicitudServicio == null) {
            throw new ExceptionComercial("SOLICITUD NO ENCONTRADA");
        }

        Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
        switch (estadoAtencion) {
            case IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS:
                verificarSolicitudDocumentosPendientes(tbSolicitudServicio);
                break;
            default:
                throw new ExceptionComercial("SOLICITUD SE ENCUENTRA EN ESTADO: " + estadoAtencion.getDescripcion());
        }
    }

    private void verificarSolicitudDocumentosPendientes(TbSolicitudServicio tbSolicitudServicio) {
        Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection = tbSolicitudServicio.getTbSolicitudDocumentosAdjuntosCollection();
        Integer contador=0;
        for (TbSolicitudDocumentosAdjuntos tbSolicitudDocumentosAdjuntos : tbSolicitudDocumentosAdjuntosCollection) {
            Integer valor=Integer.parseInt(tbSolicitudDocumentosAdjuntos.getIdSolicitudTipoDocumentoT());
            if(valor==1 || valor==3 ||valor==4 ||valor==50){
                if(tbSolicitudDocumentosAdjuntos.isFlagRecibido()) contador++;    
            }
            else if(!tbSolicitudDocumentosAdjuntos.isFlagRecibido())throw new ExceptionComercial("SOLICITUD PRESENTA DOCUMENTOS PENDIENTES POR ENTREGAR");
        }
          if(contador==0)throw new ExceptionComercial("SOLICITUD NO PRESENTA DOCUMENTO QUE ACREDITE POSESIÓN DEL PREDIO");
    }

    private void verificarServiciosClaseConCosto(ObjetoRegistrarSolicitudServicio orss) {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        verificarClaseActividad(tbSolicitudServiciosSolicitadoses, Parametro.IdClaseActividadServ_CON_COSTO);
    }

    private void verificarServiciosClaseSinCosto(ObjetoRegistrarSolicitudServicio orss) {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        verificarClaseActividad(tbSolicitudServiciosSolicitadoses, Parametro.IdClaseActividadServ_SIN_COSTO);
    }

    private void verificarServiciosClaseColateral(ObjetoRegistrarSolicitudServicio orss) {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        verificarClaseActividad(tbSolicitudServiciosSolicitadoses, Parametro.IdClaseActividadServ_COLATERAL);
    }

    private void asignarEstadoPagoSolicitud(ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        Parametro idEstadoPagoT;
        if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
           // idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_POR_EMITIR;
            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_EMITIDA;
        } else if (tbSolicitudServicio.getTotal().compareTo(BigDecimal.ZERO) == 1) {
            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_EMITIDA;
        } else {
            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO;
        }
        tbSolicitudServicio.setIdEstadoPagoT(idEstadoPagoT.getInt());
    }

    private void asignarServicioSolicitadoCambioTitular(Session s, ObjetoRegistrarSolicitudServicio orss) {
        int numServicio = Parametro.SERVICIO_CAMBIO_TITULAR.getInt();
        agregarServicioSolicitado(s, orss, numServicio);
    }

    private void agregarServicioSolicitado(Session s, ObjetoRegistrarSolicitudServicio orss, int numServicio) {
        TbServicio tbServicio = this.administrarSolicitudesDAOLocal.buscarServicio(s, numServicio);
        ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
        servicioSolicitado.setCantidad(1);
        servicioSolicitado.setNumServicio(numServicio);
        servicioSolicitado.setCosto(tbServicio.getPrecio());
        servicioSolicitado.setListaActividades(null);

        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
        if (listaServicioSolicitados == null) {
            listaServicioSolicitados = new ArrayList<ServicioSolicitado>();
        }
        listaServicioSolicitados.add(servicioSolicitado);
        orss.setListaServicioSolicitados(listaServicioSolicitados);
    }

    public void verificarDenunciaRobo(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();

        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            if (tbServicio.getNumServicio().intValue() == Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getInt()) {
                TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
                if (tbSuministro == null) {
                    throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");
                }
                TbMedidoresRobados tbMedidorRobado = orss.getTbMedidorRobado();
                if (tbMedidorRobado == null) {
                    throw new ExceptionAdministrarSolicitudes("PARA EL SERVICIO " + Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getDescripcion() + " ES NECESARIO DATOS DEL MEDIDOR ASIGNADO AL SUMINISTRO ");
                }
                TbMedidor tbMedidor = administrarMedidorDAOLocal.buscarMedidor(s, tbMedidorRobado.getIdMedidor());
                if (tbMedidor == null) {
                    throw new ExceptionAdministrarSolicitudes("MEDIDOR " + tbMedidorRobado.getIdMedidor() + " NO EXISTE");
                }
            }
        }
    }

    private void verificarClaseActividad(List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses, Parametro claseActividadT) {
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            if (!claseActividadT.compare(tbServicio.getIdClaseActividadT().toString())
                    && !Parametro.IdClaseActividadServ_ACTIVIDAD.compare(tbServicio.getIdClaseActividadT().toString())) {
                throw new ExceptionAdministrarSolicitudes("SERVICIO NO CORRESPONDE A ACTIVIDAD " + claseActividadT.getDescripcion());
            }
        }
    }

    private void asignarTbSolicitudServiciosSolicitados(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
            List<ServicioSolicitado> listaActividades = servicioSolicitado.getListaActividades();
            TbSolicitudServiciosSolicitados tbServicioServicio = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, servicioSolicitado);
            listaTbSolicitudServiciosSolicitadoses.add(tbServicioServicio);
            if (listaActividades != null && !listaActividades.isEmpty()) {
                for (ServicioSolicitado actividadSolicitada : listaActividades) {
                    TbSolicitudServiciosSolicitados tbServicioActividad = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, actividadSolicitada);
                    listaTbSolicitudServiciosSolicitadoses.add(tbServicioActividad);
                }
                tbServicioServicio.setPrecio(BigDecimal.ZERO);
            }
        }
        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);
    }

    private void asignarTbSolicitudServiciosSolicitadosTiposUso(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
        List<TbSolicitudServicioTipoUso> listaTbSolicitudServicioTipoUso = new ArrayList<TbSolicitudServicioTipoUso>(1);
        List<ServicioSolicitadoTipoUso> listaTipos = orss.getListaServicioTipoUso();
        System.out.println("listaTipos size = " + listaTipos.size());
        int n, m;
        TbSolicitudServicioTipoUso tbTipoUso = null;
        for (int i = 0; i < listaTipos.size(); i++) {
             System.out.println("elemento :=" + listaTipos.get(i));
             tbTipoUso = new TbSolicitudServicioTipoUso();
             tbTipoUso.setIdTipoUso(listaTipos.get(i).getIdTipoUso());
             tbTipoUso.setCantidad(listaTipos.get(i).getCantidad());
             listaTbSolicitudServicioTipoUso.add(tbTipoUso);
        }
        orss.setTbSolicitudServicioTipoUso(listaTbSolicitudServicioTipoUso);
    }

    private TbSolicitudServicioTipoUso getTbSolicitudServiciosSolicitadosFromServicioSolicitadoTipoUso(Session s, ServicioSolicitadoTipoUso servicioSolicitadoTipoUso) throws Exception {
        TbSolicitudServicioTipoUso tbSolicitudServiciosSolicitadosTipoUso = new TbSolicitudServicioTipoUso();
        tbSolicitudServiciosSolicitadosTipoUso.setIdTipoUso(servicioSolicitadoTipoUso.getIdTipoUso());
        tbSolicitudServiciosSolicitadosTipoUso.setCantidad(servicioSolicitadoTipoUso.getCantidad());
        System.out.println("servicioSolicitadoTipoUso.getIdTipoUso()= " + servicioSolicitadoTipoUso.getIdTipoUso()
                + " servicioSolicitadoTipoUso.getCantidad()=" + servicioSolicitadoTipoUso.getCantidad() + "  num_solicitud ");
        return tbSolicitudServiciosSolicitadosTipoUso;
    }
    
    private void asignarImportesSolicitud(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        BigDecimal igv = BigDecimal.valueOf(servicioParametros.getIgv());
        ArrayList<ImporteDetalle> listaImporteServicio = new ArrayList<ImporteDetalle>();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitadoses) listaImporteServicio.add(new ImporteDetalle(BigDecimal.ONE.doubleValue(), tbSolicitudServiciosSolicitados.getPrecio(), true));        
        ImporteIGVMontoTotal iimt = ImporteIGVMontoTotal.calcularMontos(listaImporteServicio, igv);
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        tbSolicitudServicio.setImporte(iimt.getMontoBruto());
        tbSolicitudServicio.setIgv(iimt.getMontoIGV());
        tbSolicitudServicio.setTotal(iimt.getMontoTotalPago());
        tbSolicitudServicio.setRedondeo(iimt.getRedondeo());
    }

    private TbSolicitudServiciosSolicitados getTbSolicitudServiciosSolicitadosFromServicioSolicitado(Session s, ServicioSolicitado servicioSolicitado) throws Exception {
        BigDecimal costoActividad = servicioSolicitado.getCosto().multiply(BigDecimal.valueOf(servicioSolicitado.getCantidad()));
        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();
        TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = new TbSolicitudServiciosSolicitadosPK();
        tbSolicitudServiciosSolicitadosPK.setNumServicio(servicioSolicitado.getNumServicio());
        tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
        tbSolicitudServiciosSolicitados.setPrecio(costoActividad.setScale(2, RoundingMode.HALF_EVEN));
        tbSolicitudServiciosSolicitados.setCantidad(servicioSolicitado.getCantidad());
        TbServicio tbServicio = consultaMACDAOLocal.buscarServicio(s, servicioSolicitado.getNumServicio());
        if (tbServicio == null) throw new ExceptionComercial("SERVICIO " + servicioSolicitado.getNumServicio() + " NO ENCONTRADO");        
        tbSolicitudServiciosSolicitados.setTbServicio(tbServicio);
        return tbSolicitudServiciosSolicitados;
    }

    private boolean registrarSolicitudServiciosInicial(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        TbReciboColateral tbReciboColateral = null;
        tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_COMERCIALIZACION.getVal());
        evaluarSolicitud(s, orss);
        if(!tbSolicitudServicio.getFlagGeneroFacturaElectronica()){
            asignarGeneracionReciboColateral(orss);
            tbReciboColateral = orss.isGeneraReciboColateral() ? bussinessSolicitudesLocal.getTbReciboColateralSolServ(orss) : null;                
            orss.setTbReciboColateralGenerado(tbReciboColateral);
        }
        boolean inserto = administrarSolicitudesDAOLocal.registrarSolicitudServicio(s, orss, tbReciboColateral, null);
        if (inserto && tbSolicitudServicio.getTbSuministro() != null) registrarActividadComercial(s, orss);
        return inserto;
    }

    private void evaluarSolicitud(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws NullPointerException, ExceptionAdministrarSolicitudes, ParseException {
        String mensaje = "";
        if (objetoRegistrarSolicitudServicio == null) throw new NullPointerException("OBJETO REGISTRAR SERVICIO ES NULO");        
        if (objetoRegistrarSolicitudServicio.getTbSolicitudServicio() == null) throw new NullPointerException("SOLICITUD SERVICIO ES NULA");       
        if (objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().isEmpty()) throw new ExceptionAdministrarSolicitudes("NO HAY DATOS COMPLEMENTARIOS");        
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSol = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        if (tbSolicitudServiciosSol != null && !tbSolicitudServiciosSol.isEmpty()) {
            TbServicio tbServicio = tbSolicitudServiciosSol.get(0).getTbServicio();
            if (tbServicio == null || !(Parametro.IdClaseActividadServ_SIN_COSTO.compare(tbServicio.getIdClaseActividadT().toString()) || Parametro.IdClaseActividadServ_CON_COSTO.compare(tbServicio.getIdClaseActividadT().toString()))) {
                if (objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().size() < 2) throw new ExceptionAdministrarSolicitudes("NO HAY SOLICITANTE O FALTA PREDIO");                
            }
        } else throw new ExceptionAdministrarSolicitudes("NO EXISTEN SERVICIOS SOLICITADOS");  

        if (objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses().size() > 1) {
            Integer numServicio = -1;
            List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
                if (numServicio.intValue() == tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue()) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO ADMITE DUPLICIDAD DE SERVICIOS");                
                numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
            }
//            String idAreaReponsableT = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses().get(0).getTbServicio().getIdAreaReponsableT();
//            if (objetoRegistrarSolicitudServicio.getOficioNumero() != null) {
//                for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
//                    if (tbSolicitudServiciosSolicitados.getTbServicio().getIdAreaReponsableT().compareToIgnoreCase(idAreaReponsableT) != 0)
//                        throw new ExceptionAdministrarSolicitudes("EN UNA SOLICITUD SOLO VAN SERVICIOS DE UNA MISMA AREA");
//                    idAreaReponsableT = tbSolicitudServiciosSolicitados.getTbServicio().getIdAreaReponsableT();
//                }
//            }
        }
        List<TbPredioDeudasPendientes> lista_deudas = s.createQuery("from TbPredioDeudasPendientes as o where o.idTipoDocumentoT=? and o.idUsuario=? and o.flagActiva=true order by o.idCorrPredioDeudaSaneamiento desc ", TbPredioDeudasPendientes.class)
        		.setParameter(1, objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().get(0).getIdTipoDocumentoT())
        		.setParameter(2, objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().get(0).getCodigoCliente())
        		.list();
        
        
        if (lista_deudas.size() > 0) {
            TbPredioDeudasPendientes pendiente = lista_deudas.get(0);
            mensaje = "EL SOLICITANTE TIENE UNA DEUDA CON LA EMPRESA POR EL MONTO DE S/" + pendiente.getMontoDeuda() + "; REGISTRADO CON EL N° SUMINISTRO :" + pendiente.getNumInscripcion();
            objetoRegistrarSolicitudServicio.setMensaje(mensaje);
        }
    }

    public void asignarGeneracionReciboColateral(ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        if (administrarSolicitudesDAOLocal.solicitaConsumoAguaNoFacturado(orss)) {
            SolicitudRecuperoConsumoIndebido solicitudRecupero = orss.getSolicitudRecupero();
            if(solicitudRecupero != null){
                if (Parametro.IdModalidadPagoRecupero_CARG_PROX_FACT.compare(String.valueOf(solicitudRecupero.getIdModalidadPagoT()))) {
                    orss.setGeneraReciboColateral(Boolean.FALSE);
                    return;
                }
            }
        }        
        verlog.debug("---------"+tbSolicitudServicio.getIdEstadoAtencionT()); verlog.debug("---------"+tbSolicitudServicio.getIdEstadoPagoT());
        orss.setGeneraReciboColateral(Parametro.IdEstadoPagoSolicitudT_EMITIDA.compare(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT())));
       //orss.setGeneraReciboColateral(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.compare(tbSolicitudServicio.getIdEstadoAtencionT()) && Parametro.IdEstadoPagoSolicitudT_EMITIDA.compare(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()))); 
    }

    private void registrarActividadComercial(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String descripcion = "";
        for (TbSolicitudServiciosSolicitados obj : objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses()) {
            TbServicio servicio = s.createQuery("from TbServicio as o where o.numServicio=?", TbServicio.class)
            		.setParameter(1, obj.getTbServicio().getNumServicio())
            		.uniqueResultOptional()
            	    .orElse(null);
            
            
            
            descripcion = descripcion + servicio.getDescripcion() + ", ";
        }       //
        comportamientoComercial.setDescripcion("REGISTRO DE SOLICITUD DE " + descripcion.toUpperCase()+"POR "+ servicioUsuario.getDniUsuarioPlataforma()+ " - " + servicioUsuario.getUsuarioLogueadoPlataforma());
        comportamientoComercial.setFechaProceso(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getFecha());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SOLICITUD_GENERAL.getVal());
        comportamientoComercial.setNumAnexo("" + objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getNumSolicitud());
        comportamientoComercial.setTbSuministro(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro());
        s.save(comportamientoComercial);
        s.flush();
    }

    private void generarSeguimientoSolicitud(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = crearTbSeguimientoDesdeSolicitud(tbSolicitudServicio);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(tbSolicitudServicio.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
        Parametro estadoPago = Parametro.getEstadoPagoSolicitud(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()));
        Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
        List<TbSolicitudServiciosSolicitados> serviciosSolicitados = orss.getTbSolicitudServiciosSolicitadoses();
        String numeroRecibo = obtenerEtiquetaReciboColateralPorSolicitud(s, tbSolicitudServicio);
        if(!tbSolicitudServicio.getFlagGeneroFacturaElectronica()){
            switch (estadoPago) {
                case IdEstadoPagoSolicitudT_EMITIDA:
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_RECAUDACION.getVal());
                    break;
                case IdEstadoPagoSolicitudT_POR_EMITIR:
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    break;
                default:
                    if (isSolicitudGeneraContrato(tbSolicitudServicio)) {
                        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    } else {
                        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(tbSolicitudServicio.getIdAreaSiguienteT());
                    }
            }

            if (estadoAtencion == Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS) {
                tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS");
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ESPERAR RECEPCION DE DOCUMENTOS FALTANTES");
            } else if (isSolicitaServicio(serviciosSolicitados, Parametro.SERVICIO_FactibilidadAgua, Parametro.SERVICIO_FactibilidadDesague, Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso, Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso, Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso, Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso, Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso, Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso, Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso, Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso, Parametro.SERVICIO_DerechoInscripcionConexionesMasivas)) {
                tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE FACTIBILIDAD");
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("EVALUACION DE FACT. DE SERV." + numeroRecibo);
            } else if (isSolicitaServicio(serviciosSolicitados, Parametro.SERVICIO_CertificadoFactibilidadAgua, Parametro.SERVICIO_CertificadoFactibilidadDesague)) {
                tbSeguimientoSolicitudServicio.setTareaAreaActual("CERTIFICADO DE FACTIBILIDAD");
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("EVALUACION DE CERT. DE FACT." + numeroRecibo);
            } else if (isSolicitaServicio(serviciosSolicitados, Parametro.SERVICIO_CAMBIO_TITULAR)) {
                tbSeguimientoSolicitudServicio.setTareaAreaActual(Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("EVALUACION DE " + Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());
            } else if (estadoAtencion == Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO) { //SOLICITUDES DE CONVENIO Y RECLAMO
                tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS: " + orss.getTbSolicitudServicio().getObservacion());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ATENDER SOLICITUD");
            } else {
                tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS");
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ATENDER SOLICITUD");
            }
        } else{
            tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_FACTURACION_ELECTRONICA.getVal());
            tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS");
            tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("GENERAR FACTURA ELECTRÓNICA");
        }
        
        orss.setTbSeguimientoSolicitudServicio(tbSeguimientoSolicitudServicio);
    }

    private TbSeguimientoSolicitudServicio crearTbSeguimientoDesdeSolicitud(TbSolicitudServicio tbSolicitudServicio) {
        Date date = new Fecha().getDate();
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(date);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(date);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS");
        tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        return tbSeguimientoSolicitudServicio;
    }

    private String obtenerEtiquetaReciboColateralPorSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio) {
        String numeroRecibo = obtenerReciboColateralPorSolicitud(s, tbSolicitudServicio);
        numeroRecibo = (numeroRecibo.isEmpty()) ? "" : "Nro recibo:" + numeroRecibo;
        return numeroRecibo;
    }

    private String obtenerReciboColateralPorSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio) {
        String sql = "SELECT  reccol_serie||'-'|| reccol_codigo||'-'||reccol_verificacion "
                + " FROM tb_recibo_colateral where num_solicitud=? "
                + " ORDER BY id_corr_reccol DESC LIMIT 1";
        Object uniqueResult = s.createNativeQuery(sql, Object.class)
        		.setParameter(1, tbSolicitudServicio.getNumSolicitud())
        		.uniqueResultOptional()
        	    .orElse(null);
        
        
        String numeroRecibo = uniqueResult == null ? "" : uniqueResult.toString();
        return numeroRecibo;
    }

    private boolean isSolicitaServicio(Collection<TbSolicitudServiciosSolicitados> serviciosSolicitados, Parametro... servicios) {
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : serviciosSolicitados) {
            for (Parametro servicio : servicios) {
                if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == servicio.getInt()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void verificarAsientosContables(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception, ExceptionComercial {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        boolean existenActividades = existenActividadesEnLista(tbSolicitudServiciosSolicitadoses);
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            if (!existenActividades) {
                verificarAsientoContableServicio(s, tbServicio);
            } else if (existenActividades && !Parametro.IdClaseActividadServ_COLATERAL.compare(tbServicio.getIdClaseActividadT().toString())) {
                verificarAsientoContableServicio(s, tbServicio);
            }
        }
    }

    private boolean existenActividadesEnLista(List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses) {
        boolean existenActividades = false;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            if (Parametro.IdClaseActividadServ_ACTIVIDAD.compare(tbServicio.getIdClaseActividadT().toString())) {
                return existenActividades = true;
            }
        }
        return existenActividades;
    }

    private void verificarAsientoContableServicio(Session s, TbServicio tbServicio) throws Exception, ExceptionComercial {

        boolean tieneAsiento = administrarSolicitudesDAOLocal.tieneAsientoServicioFactColaCob(s, tbServicio.getNumServicio());
        if (!tieneAsiento) {
            throw new ExceptionComercial("SERVICIO \"" + tbServicio.getDescripcion() + "\" NO CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS");
        }

    }
    
    private void verificarSolicitanteEsBeneficiarioProyMasiva(Session s, Long numPredio, String idTipoDocumentoT, String numDocumento, String idTipoServicioT){
        if(numPredio == null)throw new ExceptionAdministrarSolicitudes("PARA REGISTRAR LA SOLICITUD ES NECESARIO INDICAR EL PREDIO BENEFICIARIO DE LA CONEXI&Oacute;N MASIVA");
        TbPredio tbPredio = tbPredioFacadeLocal.find(s, numPredio);
        if(tbPredio == null)throw new ExceptionAdministrarSolicitudes("EL PREDIO DEL BENEFICIARIO DEL PROYECTO NO EXISTE");
        TbPredioTitular  tbPredioTitular = tbPredio.getTbPredioTitular();
        if(tbPredioTitular != null){
            if(!tbPredioTitular.getIdTipoDocumentoT().equals(idTipoDocumentoT) || !tbPredioTitular.getIdCliente().equals(numDocumento)) throw new ExceptionAdministrarSolicitudes("EL SOLICITANTE NO ES BENEFICIARIO DE NINGUN PROYECTO DE CONEXION MASIVA");            
        }else throw new ExceptionAdministrarSolicitudes("NO EXISTE TITULAR DEL PREDIO DEL BENEFICIARIO DEL PROYECTO");        
        Parametro tipoServicio = Parametro.getTipoServicio(idTipoServicioT);
        if(tipoServicio == null)throw new ExceptionAdministrarSolicitudes("ERROR EN EL ENVIO DE DATOS, NO EXISTE RELACION DEL PROYECTO CON LOS SERVICIOS DE AGUA Y/O ALCANTARILLADO");
        TbProyectoConexiones tbProyectoAgua = tbPredio.getTbProyectoConexionesAgua();
        TbProyectoConexiones tbProyectoDesague = tbPredio.getTbProyectoConexionesDesague();
        switch(tipoServicio){
            case IdTipoServicioT_AGUA_Y_DESAGUE:
                if(tbProyectoAgua == null || tbProyectoDesague == null)throw new ExceptionAdministrarSolicitudes("NO PUEDE SOLICITAR EL SERVICIO DE " + tipoServicio.getDescripcion()+" PORQUE EL PROYECTO O PROYECTOS SEÑALADOS NO OTORGAN DICHOS SERVICIOS");
                break;
            case IdTipoServicioT_AGUA:
                if(tbProyectoAgua == null)throw new ExceptionAdministrarSolicitudes("NO PUEDE SOLICITAR EL SERVICIO DE"+tipoServicio.getDescripcion() + " PORQUE EL PROYECTO SEÑALADO NO OTORGA EL SERVICIO");
                break;
            case IdTipoServicioT_DESAGUE:
                if(tbProyectoDesague == null)throw new ExceptionAdministrarSolicitudes("NO PUEDE SOLICITAR EL SERVICIO DE"+tipoServicio.getDescripcion() + " PORQUE EL PROYECTO SEÑALADO NO OTORGA EL SERVICIO");
                break;
        }
    }
    
    private void asignarSolicitudRecupero(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
        SolicitudRecuperoConsumoIndebido solicitudRecupero = null;
        forSS:
        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
            List<ServicioSolicitado> listaActividades = servicioSolicitado.getListaActividades();
            if (listaActividades != null && !listaActividades.isEmpty()) {
                for (ServicioSolicitado actividadSolicitada : listaActividades) {
                    if(actividadSolicitada.getNumServicio() == Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt()){
                        solicitudRecupero = new SolicitudRecuperoConsumoIndebido();
                        solicitudRecupero.setIdCategoria(Long.valueOf(Parametro.IdCategoria_DOMESTICA_I.getVal()));
                        solicitudRecupero.setIdModalidadPagoT(Parametro.IdModalidadPagoRecupero_GENER_COLAT.getVal());
                        solicitudRecupero.setIdMotivoRecuperoT(Parametro.IdMotivoRecuperoConsumoIndebido_BYPASS.getVal());
                        solicitudRecupero.setVolumen(BigDecimal.ONE);
                        solicitudRecupero.setImporte(actividadSolicitada.getCosto());
                        break forSS;
                    }
                }
            }
        }
        orss.setSolicitudRecupero(solicitudRecupero);
    }
    
    @Override
    public RespuestaData confirmarSolicitudConvenio(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        RespuestaData respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbSolicitudServicioConvenio tbSolicitudServicioConvenio = s.createNamedQuery("TbSolicitudServicioConvenio.findByTokenConfirmacion", TbSolicitudServicioConvenio.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            	    .orElse(null);
            
            
            
            if(tbSolicitudServicioConvenio == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);
            Long numSuministro = tbSolicitudServicioConvenio.getTbSuministro().getNumInscripcion();            
            TbSolicitudServicioConvenio tbSolicitudServicioConvenioConfirmado = s.createNamedQuery("TbSolicitudServicioConvenio.findBySolicitudServicioConvenioConfirmado", TbSolicitudServicioConvenio.class)
            		.setParameter("numInscripcion", numSuministro)
            		.setParameter("flagConfirmado", true)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.setMaxResults(1)
            		.uniqueResultOptional()
            	    .orElse(null);
            
            
            
            if(tbSolicitudServicioConvenioConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            
            Date fechaRegistro = tbSolicitudServicioConvenio.getFechaRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);                        
            //TbParametros parametro = administrarTablasDAOLocal.obtenerParametro(s, "MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");                        
            //if(diferenciaMinutos > Integer.valueOf(parametro.getValor())) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioConvenio.getTbSolicitudServicio();            
            if(!tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())) throw new ExceptionComercial(Constantes.MENSAJE_ESTADO_SOLICITUD_INCORRECTO + Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).getDescripcion());            
                        
            toSuministroHeader = new TO_SuministroHeader();                        
            toSuministroHeader.setNumInscripcion(numSuministro);
            toSuministroHeader.setProvincia(tbSolicitudServicioConvenio.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSolicitudServicioConvenio.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSolicitudServicioConvenio.getIdProvincia(), tbSolicitudServicioConvenio.getIdDistrito()));
            
            toCliente = new TO_Cliente();
            //toCliente.setEmailCliente(tbSolicitudServicioConvenio.getEmailSolicitante() == null ? tbSolicitudServicioConvenio.getEmailRepresentante(): tbSolicitudServicioConvenio.getEmailSolicitante());
            toCliente.setEmailCliente(Parametro.IdTipoSolicitanteConvenio_REPRESENTANTE.getVal().equals(tbSolicitudServicioConvenio.getIdTipoSolicitanteConvenioT())? tbSolicitudServicioConvenio.getEmailRepresentante(): tbSolicitudServicioConvenio.getEmailSolicitante());
            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
            Collection<TbSolicitudServicioConvenioDocumentosAdjuntos> tbSolicitudServicioConvenioDocumentosAdjuntos = tbSolicitudServicioConvenio.getTbSolicitudServicioConvenioDocumentosAdjuntosCollection();                        
            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
            for (TbSolicitudServicioConvenioDocumentosAdjuntos tbSolicitudServicioConvenioDocumentosAdjunto : tbSolicitudServicioConvenioDocumentosAdjuntos) {                
                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                 dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioConvenioDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 dda.setUrl(tbSolicitudServicioConvenioDocumentosAdjunto.getUrl());
                 dda.setNombreArchivo(tbSolicitudServicioConvenioDocumentosAdjunto.getNombreArchivo());                 
                 documentosAdjuntosParaEmail.append("\n\n");
                 documentosAdjuntosParaEmail.append(tbSolicitudServicioConvenioDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 documentosAdjuntosParaEmail.append(". ");
                 documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbSolicitudServicioConvenioDocumentosAdjunto.getIdTipoDocumentoAdjuntoT()));
                 documentosAdjuntosParaEmail.append(", ");
                 listaDocumentosAdjuntos.add(dda);
            }                        
            respuestaData = new RespuestaData();
            respuestaData.setNumSolicitud(tbSolicitudServicioConvenio.getTbSolicitudServicio().getNumSolicitud());
            respuestaData.setSuministroHeader(toSuministroHeader);
            respuestaData.setCliente(toCliente);
            //respuestaData.setEmailEPS("denyls@hotmail.com");
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioConvenio.getIdProvincia(), tbSolicitudServicioConvenio.getIdDistrito()));            
            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);                                    
            tbSolicitudServicioConvenio.setFlagConfirmado(Boolean.TRUE);
            tbSolicitudServicioConvenio.setFechaConfirmacion(fechaConfirmación);
            tbSolicitudServicioConvenio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
                        
            s.update(tbSolicitudServicioConvenio);
            s.flush();            
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            s.update(tbSolicitudServicio);
            s.flush();
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
    
    @Override
    public DataSuministroReclamo confirmarSolicitudReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataSuministroReclamo respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbSolicitudServicioReclamo tbSolicitudServicioReclamo = s.createNamedQuery("TbSolicitudServicioReclamo.findByTokenConfirmacion", TbSolicitudServicioReclamo.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            
            if(tbSolicitudServicioReclamo == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);
            Long numSuministro = tbSolicitudServicioReclamo.getTbSuministro().getNumInscripcion();            
            TbSolicitudServicioReclamo tbSolicitudServicioReclamoConfirmado = s.createNamedQuery("TbSolicitudServicioReclamo.findBySolicitudServicioReclamoConfirmado", TbSolicitudServicioReclamo.class)
            		.setParameter("numInscripcion", numSuministro)
            		.setParameter("flagConfirmado", true)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.setMaxResults(1)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            
            if(tbSolicitudServicioReclamoConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            
            Date fechaRegistro = tbSolicitudServicioReclamo.getFechaRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");                                    
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioReclamo.getTbSolicitudServicio();            
            if(!tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())) throw new ExceptionComercial(Constantes.MENSAJE_ESTADO_SOLICITUD_INCORRECTO + Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).getDescripcion());            
                        
            toSuministroHeader = new TO_SuministroHeader();                        
            toSuministroHeader.setNumInscripcion(numSuministro);
            toSuministroHeader.setProvincia(tbSolicitudServicioReclamo.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSolicitudServicioReclamo.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSolicitudServicioReclamo.getIdProvincia(), tbSolicitudServicioReclamo.getIdDistrito()));
            
            toCliente = new TO_Cliente();
            //toCliente.setEmailCliente(tbSolicitudServicioReclamo.getEmailSolicitante() == null ? tbSolicitudServicioReclamo.getEmailRepresentante(): tbSolicitudServicioReclamo.getEmailSolicitante());
            toCliente.setEmailCliente(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT())? tbSolicitudServicioReclamo.getEmailRepresentante(): tbSolicitudServicioReclamo.getEmailSolicitante());
            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
            Collection<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntos = tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoDocumentosAdjuntosCollection();                        
            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
            for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjunto : tbSolicitudServicioReclamoDocumentosAdjuntos) {                
                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                 dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 dda.setUrl(tbSolicitudServicioReclamoDocumentosAdjunto.getUrl());
                 dda.setNombreArchivo(tbSolicitudServicioReclamoDocumentosAdjunto.getNombreArchivo());                 
                 documentosAdjuntosParaEmail.append("\n\n");
                 documentosAdjuntosParaEmail.append(tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 documentosAdjuntosParaEmail.append(". ");
                 documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT()));
                 documentosAdjuntosParaEmail.append(", ");
                 listaDocumentosAdjuntos.add(dda);
            }
            respuestaData = new DataSuministroReclamo();
            respuestaData.setNumSolicitud(tbSolicitudServicioReclamo.getTbSolicitudServicio().getNumSolicitud());
            respuestaData.setSuministroHeader(toSuministroHeader);
            respuestaData.setCliente(toCliente);                    
            //respuestaData.setEmailEPS("denyls@hotmail.com");
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioReclamo.getIdProvincia(), tbSolicitudServicioReclamo.getIdDistrito()));                        
            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);                                                
            tbSolicitudServicioReclamo.setFlagConfirmado(Boolean.TRUE);
            tbSolicitudServicioReclamo.setFechaConfirmacion(fechaConfirmación);
            tbSolicitudServicioReclamo.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
                   
            //para confirmacion de la recepcion del reclamo via email
            tbSolicitudServicioReclamo.setTokenEmailConfirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
            tbSolicitudServicioReclamo.setFlagEmailConfirmado(Boolean.FALSE);
            
            s.merge(tbSolicitudServicioReclamo);
            s.flush();            
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            s.merge(tbSolicitudServicio);
            s.flush();
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }            
    
    @Override
    public DataReclamoEmailConfirmacion confirmarEmailReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataReclamoEmailConfirmacion respuestaData;
        try{
            s = Sesion.getSesionComercial();
            respuestaData = new DataReclamoEmailConfirmacion();
            TbSolicitudServicioReclamo tbSolicitudServicioReclamo = s.createNamedQuery("TbSolicitudServicioReclamo.findByTokenEmailConfirmacion", TbSolicitudServicioReclamo.class)
            		.setParameter("tokenEmailConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            respuestaData.setNumReclamo(tbSolicitudServicioReclamo.getIdCorrReclamoGenerado());
            respuestaData.setFechaReclamoGenerado(new Fecha(tbSolicitudServicioReclamo.getFechaReclamoGenerado(),Fecha.DATE_FORMAT_NOW).getFecha());
            respuestaData.setNumSolicitud(tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
            respuestaData.setNombreCliente(tbSolicitudServicioReclamo.getNombreCompletoSolicitante());
            respuestaData.setEmailSolicitante(tbSolicitudServicioReclamo.getEmailSolicitante());
            //respuestaData.setEmailEPS("EYLER.CRUZ@EPSGRAU.COM.PE"); 
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioReclamo.getIdProvincia(), tbSolicitudServicioReclamo.getIdDistrito()));            

           if(respuestaData!=null) {
                Date fecha=new Date();
                Long dias=Fecha.getDiff(fecha, tbSolicitudServicioReclamo.getFechaReclamoGenerado(), Fecha.CHAR_DAY);
                respuestaData.setDiferenciaDias(dias);
                if(dias<3 && tbSolicitudServicioReclamo.getFlagEmailConfirmado().equals(Boolean.FALSE)){
                    tbSolicitudServicioReclamo.setFlagEmailConfirmado(Boolean.TRUE);
                    tbSolicitudServicioReclamo.setFechaEmailConfirmado(fecha);
                    tbSolicitudServicioReclamo.setNotificacionAutomatica(Boolean.FALSE);
                    respuestaData.setFlagEmailConfirmado(Boolean.TRUE);
                    respuestaData.setFechaEmailConfirmado(new Fecha(fecha, Fecha.DATE_FORMAT_NOW).getFecha());
                    respuestaData.setFueConfirmadoAnterioridad(Boolean.FALSE);
                    enviarReclamoPorEmail(s,respuestaData);
                    s.merge(tbSolicitudServicioReclamo);
                    s.flush();  
                }else{
                     respuestaData.setFlagEmailConfirmado(tbSolicitudServicioReclamo.getFlagEmailConfirmado());
                     respuestaData.setFueConfirmadoAnterioridad(Boolean.TRUE);
                     respuestaData.setFechaEmailConfirmado(new Fecha(tbSolicitudServicioReclamo.getFechaEmailConfirmado(), Fecha.DATE_FORMAT_NOW).getFecha());
                }
               
           }
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    } 
    
     private void enviarReclamoPorEmail(Session s,  DataReclamoEmailConfirmacion respuestaData) throws Exception{        
        
        Map<String, Object> parametrosEmail = new HashMap<String, Object>();        
     
        try {  
            
            String anexoTituloMensaje = "NOTIFICACIÓN ELECTRÓNICA DE SOLICITUD DE RECLAMO N° "+respuestaData.getNumReclamo()+" A PARTIR DE LA SOLICITUD N° "+respuestaData.getNumSolicitud();
            String cuerpo="El correo "+respuestaData.getEmailSolicitante()+" perteneciente al señor(a) "+respuestaData.getNombreCliente()
                    +" a confirmado al recepción del reclamo n° "+respuestaData.getNumReclamo()+" registrado con fecha "+respuestaData.getFechaReclamoGenerado()
                    +" y confirmado "+respuestaData.getFechaEmailConfirmado();
                      
            String emailZonal =respuestaData.getEmailEPS();
                    //parametrosEmail.put("MENSAJE", Constantes.PR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbProblema.getIdCorrTbProblemas() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
            parametrosEmail.put("titulo", anexoTituloMensaje);
            parametrosEmail.put("cuerpo", cuerpo);
            parametrosEmail.put("destinatario", respuestaData.getEmailSolicitante());

            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_CONFIRMACION_EMAIL_RECLAMO, parametrosEmail);        

            if (!mensajero.sendEmailDesdeNuevoCorreo(Constantes.CORREO_SISGECO,Constantes.CONTRASENIA_CORREO_SISGECO,emailZonal, anexoTituloMensaje, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");            
            //if(Parametro.idTipoPlataformaT_SISGECO.getInt() == tbProblema.getIdTipoPlataformaT()) if (!mensajero.sendEmail(servicioUsuario.getEmailZonal(tbProblema.getIdProvincia(), tbProblema.getIdDistrito()), tituloEmailAMac, mensaje, null, nombreArchivoEnviar, archivo)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");

        } catch (Exception ex) {
            System.out.println("JRException_enviarProblemaPorEmail: " + ex.toString());
            throw ex;
        }                
    } 
    
    @Override
    public DataSuministroFactibilidad confirmarSolicitudFactibilidad(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataSuministroFactibilidad respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad = s.createNamedQuery("TbSolicitudServicioFactibilidad.findByTokenConfirmacion", TbSolicitudServicioFactibilidad.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            
            if(tbSolicitudServicioFactibilidad == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);
            //Long numSuministro = tbSolicitudServicioFactibilidad.getTbSuministro().getNumInscripcion();            
            //TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidadConfirmado = (TbSolicitudServicioFactibilidad)s.getNamedQuery("TbSolicitudServicioFactibilidad.findBySolicitudServicioFactibilidadConfirmado").setLong("numInscripcion", numSuministro).setBoolean("flagConfirmado", true).setString("tokenConfirmacion", tokenConfirmacion).setMaxResults(1).uniqueResult();
            //if(tbSolicitudServicioFactibilidadConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            Long numSuministro = tbSolicitudServicioFactibilidad.getTbSuministro() == null ? null : tbSolicitudServicioFactibilidad.getTbSuministro().getNumInscripcion();
            if(Boolean.TRUE.equals(tbSolicitudServicioFactibilidad.getFlagConfirmado())) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);            

            Date fechaRegistro = tbSolicitudServicioFactibilidad.getFechaRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");                                    
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioFactibilidad.getTbSolicitudServicio();            
            if(!tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())) throw new ExceptionComercial(Constantes.MENSAJE_ESTADO_SOLICITUD_INCORRECTO + Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).getDescripcion());            
                        
            toSuministroHeader = new TO_SuministroHeader();                        
            toSuministroHeader.setNumInscripcion(numSuministro);
            toSuministroHeader.setProvincia(tbSolicitudServicioFactibilidad.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSolicitudServicioFactibilidad.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSolicitudServicioFactibilidad.getIdProvincia(), tbSolicitudServicioFactibilidad.getIdDistrito()));
            
            toCliente = new TO_Cliente();
            toCliente.setEmailCliente(Parametro.IdTipoSolicitanteFactibilidad_REPRESENTANTE.getVal().equals(tbSolicitudServicioFactibilidad.getIdTipoSolicitanteFactibilidadT())? tbSolicitudServicioFactibilidad.getEmailRepresentante(): tbSolicitudServicioFactibilidad.getEmailSolicitante());
            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
            Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntos = tbSolicitudServicioFactibilidad.getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection();                        
            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
            for (TbSolicitudServicioFactibilidadDocumentosAdjuntos tbSolicitudServicioFactibilidadDocumentosAdjunto : tbSolicitudServicioFactibilidadDocumentosAdjuntos) {
                DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioFactibilidadDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                dda.setUrl(tbSolicitudServicioFactibilidadDocumentosAdjunto.getUrl());
                dda.setNombreArchivo(tbSolicitudServicioFactibilidadDocumentosAdjunto.getNombreArchivo());                 
                documentosAdjuntosParaEmail.append("\n\n");
                documentosAdjuntosParaEmail.append(tbSolicitudServicioFactibilidadDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                documentosAdjuntosParaEmail.append(". ");
                documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaDocumentosAdjuntosFactibilidad(), tbSolicitudServicioFactibilidadDocumentosAdjunto.getIdTipoDocumentoAdjuntoT()));
                documentosAdjuntosParaEmail.append(", ");
                listaDocumentosAdjuntos.add(dda);
            }
            
            respuestaData = new DataSuministroFactibilidad();
            respuestaData.setNumSolicitud(tbSolicitudServicioFactibilidad.getTbSolicitudServicio().getNumSolicitud());
            respuestaData.setSuministroHeader(toSuministroHeader);
            respuestaData.setCliente(toCliente);                    
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioFactibilidad.getIdProvincia(), tbSolicitudServicioFactibilidad.getIdDistrito()));            
            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);                                                
            tbSolicitudServicioFactibilidad.setFlagConfirmado(Boolean.TRUE);
            tbSolicitudServicioFactibilidad.setFechaConfirmacion(fechaConfirmación);
            tbSolicitudServicioFactibilidad.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
                        
            s.update(tbSolicitudServicioFactibilidad);
            s.flush();            
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            s.update(tbSolicitudServicio);
            s.flush();
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
    
    @Override
    public DataSolicitudImpugnacion confirmarSolicitudImpugnacion(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataSolicitudImpugnacion respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion = s.createNamedQuery("TbSolicitudServicioImpugnacion.findByTokenConfirmacion", TbSolicitudServicioImpugnacion.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            if(tbSolicitudServicioImpugnacion == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);
            Long numSuministro = tbSolicitudServicioImpugnacion.getTbSuministro().getNumInscripcion();            
            TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacionConfirmado = s.createNamedQuery("TbSolicitudServicioImpugnacion.findBySolicitudServicioImpugnacionConfirmado", TbSolicitudServicioImpugnacion.class)
            		.setParameter("numInscripcion", numSuministro)
            		.setParameter("flagConfirmado", true)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.setMaxResults(1)
            		.uniqueResult();
            
            if(tbSolicitudServicioImpugnacionConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            
            Date fechaRegistro = tbSolicitudServicioImpugnacion.getFechaRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");                                    
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioImpugnacion.getTbSolicitudServicio();            
            if(!tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())) throw new ExceptionComercial(Constantes.MENSAJE_ESTADO_SOLICITUD_INCORRECTO + Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).getDescripcion());            
                        
            toSuministroHeader = new TO_SuministroHeader();                        
            toSuministroHeader.setNumInscripcion(numSuministro);
            toSuministroHeader.setProvincia(tbSolicitudServicioImpugnacion.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSolicitudServicioImpugnacion.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSolicitudServicioImpugnacion.getIdProvincia(), tbSolicitudServicioImpugnacion.getIdDistrito()));
            
            toCliente = new TO_Cliente();
            //toCliente.setEmailCliente(tbSolicitudServicioImpugnacion.getEmailSolicitante() == null ? tbSolicitudServicioImpugnacion.getEmailRepresentante(): tbSolicitudServicioImpugnacion.getEmailSolicitante());
            toCliente.setEmailCliente(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(tbSolicitudServicioImpugnacion.getIdTipoSolicitanteImpugnacionT())? tbSolicitudServicioImpugnacion.getEmailRepresentante(): tbSolicitudServicioImpugnacion.getEmailSolicitante());
            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
            Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntos = tbSolicitudServicioImpugnacion.getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection();                        
            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
            for (TbSolicitudServicioImpugnacionDocumentosAdjuntos tbSolicitudServicioImpugnacionDocumentosAdjunto : tbSolicitudServicioImpugnacionDocumentosAdjuntos) {                
                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                 dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioImpugnacionDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 dda.setUrl(tbSolicitudServicioImpugnacionDocumentosAdjunto.getUrl());
                 dda.setNombreArchivo(tbSolicitudServicioImpugnacionDocumentosAdjunto.getNombreArchivo());                 
                 documentosAdjuntosParaEmail.append("\n\n");
                 documentosAdjuntosParaEmail.append(tbSolicitudServicioImpugnacionDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
                 documentosAdjuntosParaEmail.append(". ");
                 documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbSolicitudServicioImpugnacionDocumentosAdjunto.getIdTipoDocumentoAdjuntoT()));
                 documentosAdjuntosParaEmail.append(", ");
                 listaDocumentosAdjuntos.add(dda);
            }
            respuestaData = new DataSolicitudImpugnacion();
            respuestaData.setNumSolicitud(tbSolicitudServicioImpugnacion.getTbSolicitudServicio().getNumSolicitud());
            respuestaData.setSuministroHeader(toSuministroHeader);
            respuestaData.setCliente(toCliente);                    
            //respuestaData.setEmailEPS("denyls@hotmail.com");
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioImpugnacion.getIdProvincia(), tbSolicitudServicioImpugnacion.getIdDistrito()));                        
            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);                                                
            tbSolicitudServicioImpugnacion.setFlagConfirmado(Boolean.TRUE);
            tbSolicitudServicioImpugnacion.setFechaConfirmacion(fechaConfirmación);
            tbSolicitudServicioImpugnacion.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
                        
            s.update(tbSolicitudServicioImpugnacion);
            s.flush();            
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            s.update(tbSolicitudServicio);
            s.flush();
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
    
    private TbComprobantePago obtenerComprobantePago(ObjetoRegistrarSolicitudServicio orss, Session s) throws Exception{
        TbComprobantePago tbComprobantePago = new TbComprobantePago();
        BigDecimal montoBrutoComprobante;
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        TbSolicitudDatosComplementarios solicitante = obtenerSolicitante(orss);
        Map empresa = RUCServiceInvoker.obtenerEmpresaSunat(solicitante.getCodigoCliente());
        if (empresa == null || empresa.get("ruc") == null || empresa.get("razonSocial") == null) {
            throw new ExceptionComercial("RUC NO ENCONTRADO EN SUNAT");
        }
        
        tbComprobantePago.setAnioFacturacion(Calendar.getInstance().get(Calendar.YEAR));
        tbComprobantePago.setIdCliente(empresa.get("ruc").toString());
        tbComprobantePago.setNombreCompletoCliente(empresa.get("razonSocial").toString());
        if(empresa.get("direccion")!= null){
            tbComprobantePago.setDireccionCompleta(empresa.get("direccion").toString());
        }else{
            TbDistrito tbDistrito = s.createNamedQuery("TbDistrito.findByIdProvinciaIdDistrito", TbDistrito.class)
                    .setParameter("idProvincia", tbSolicitudServicio.getIdProvincia())
                    .setParameter("idDistrito", tbSolicitudServicio.getIdDistrito())
                    .uniqueResultOptional()
                    .orElse(null);
            
            if(tbDistrito != null){
                String nombreDistritoProvincia = tbDistrito.getDescripcionDistrito()+" - "+tbDistrito.getTbProvincia().getDescripcionProvincia();
                tbComprobantePago.setDireccionCompleta(solicitante.getDireccion()+" "+nombreDistritoProvincia);
            }else{
                tbComprobantePago.setDireccionCompleta(solicitante.getDireccion());
            }
        }
        
        tbComprobantePago.setFechaEmision(Calendar.getInstance().getTime());
        tbComprobantePago.setIdTipoDocumentoT(Parametro.idTipoDocumentoFE_RUC.getVal());

        tbComprobantePago.setReccolVerificacion("01");
        tbComprobantePago.setIdEstadoReciboT(Parametro.idEstadoReciboFE_PENDIENTE.getShort());
        tbComprobantePago.setIdProvinciaGeneracion(tbSolicitudServicio.getIdProvincia());
        tbComprobantePago.setIdDistritoGeneracion(tbSolicitudServicio.getIdDistrito());
        tbComprobantePago.setIdTipoComprobanteT(Parametro.idTipoComprobanteFE_FACTURA.getVal());
        tbComprobantePago.setReccolSerie(servicioParametros.getSerie_factura_electronica());
        tbComprobantePago.setReccolCodigo(facturacionElectronicaDAO.getSiguienteCodComprobantePago(s, tbComprobantePago.getReccolSerie()));
        tbComprobantePago.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbComprobantePago.setIgvCalculado(Funciones.productoIGV(tbSolicitudServicio.getImporte(), BigDecimal.valueOf(servicioParametros.getIgv())));
        tbComprobantePago.setIgvUtilizado(servicioParametros.getIgv().toString());
        tbComprobantePago.setIdTipoOperacionT(Parametro.IdTipoOperacionComprobanteElectronico_VENTA_INTERNA.getVal());
        tbComprobantePago.setMesFacturacion(Calendar.getInstance().get(Calendar.MONTH) + 1);
        tbComprobantePago.setTotalPendiente(tbSolicitudServicio.getTotal());
        tbComprobantePago.setIdAreaSiguienteT(tbSolicitudServicio.getIdAreaSiguienteT());
        TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
        if (tbSuministro != null) {
            tbComprobantePago.setNumInscripcion(tbSuministro.getNumInscripcion());
        }
        tbComprobantePago.setTbUbigeo(new TbUbigeo(1025));
        tbComprobantePago.setTbComprobantePagoDetalleCollection(obtenerDetalleComprobante(orss, tbComprobantePago, s));
        montoBrutoComprobante = tbComprobantePago.getMontoPendiente().add(tbComprobantePago.getMontoPendienteNoImponible()).add(tbComprobantePago.getIgvCalculado());
        tbComprobantePago.setRedondeo(tbComprobantePago.getTotalPendiente().subtract(montoBrutoComprobante));
        System.out.println("tbComprobantePago: " + tbComprobantePago.toString());
        return tbComprobantePago;
    }
    
    private List<TbComprobantePagoDetalle> obtenerDetalleComprobante(ObjetoRegistrarSolicitudServicio orss, TbComprobantePago tbComprobantePago, Session s) {
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
        List<TbComprobantePagoDetalle> detalle = new ArrayList<TbComprobantePagoDetalle>(1);
        TbComprobantePagoDetalle tbComprobantePagoDetalle;
        TbConceptos tbConcepto;
        TbServicio tbServicio;
        BigDecimal montoUni, cantidad;
        Map<Character, BigDecimal> montosPen = new HashMap<Character, BigDecimal>();
        montosPen.put('I', BigDecimal.ZERO); // Monto imponible
        montosPen.put('N', BigDecimal.ZERO); // Monto no imponible
        Character keyMontoPen;
        BigDecimal igv = new BigDecimal(tbComprobantePago.getIgvUtilizado());
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitadoses) {
            if(tbSolicitudServiciosSolicitados.getPrecio().compareTo(BigDecimal.ZERO)>0){
                tbComprobantePagoDetalle = new TbComprobantePagoDetalle();
                tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
                tbConcepto = tbSolicitudServiciosSolicitados.getTbServicio().getTbConceptos();//tbServicioFacade.obtenerConceptoDeServicio(s, servicio.getNumServicio());
                cantidad = new BigDecimal(tbSolicitudServiciosSolicitados.getCantidad());
                if(tbServicio.getPrecio().compareTo(BigDecimal.ZERO)<0){//CUANDO EL PRECIO DEL SERVICIO ES -1.00
                    montoUni = tbSolicitudServiciosSolicitados.getPrecio().setScale(2, RoundingMode.HALF_EVEN);
                }else{
                    montoUni = tbServicio.getPrecio().setScale(2, RoundingMode.HALF_EVEN);
                }
                
                keyMontoPen = tbConcepto.getImponible() ? 'I' : 'N';

                tbComprobantePagoDetalle.setCantidad(cantidad);
                tbComprobantePagoDetalle.setConceptoCargo(tbServicio.getDescripcion());
                tbComprobantePagoDetalle.setIdConcepto(tbConcepto.getIdConcepto());
                tbComprobantePagoDetalle.setImponible(tbConcepto.getImponible());

                tbComprobantePagoDetalle.setIgvUtilizadoConcepto(tbComprobantePago.getIgvUtilizado());
                tbComprobantePagoDetalle.setMontoUnitario(montoUni);
                tbComprobantePagoDetalle.setMontoTotal(cantidad.multiply(montoUni));

                montosPen.put(keyMontoPen, montosPen.get(keyMontoPen).add(tbComprobantePagoDetalle.getMontoTotal()));

                tbComprobantePagoDetalle.setIgvCalculadoConcepto(tbConcepto.getImponible() ? cantidad.multiply(montoUni).multiply(igv) : BigDecimal.ZERO);
                tbComprobantePagoDetalle.setTbComprobantePago(tbComprobantePago);
                tbComprobantePagoDetalle.setNumServicio(tbServicio.getNumServicio());
                if (tbConcepto.getImponible()) {
                    tbComprobantePagoDetalle.setIdTipoAfectacionIgv(Parametro.idTipoAfectacionIGV_FE_GRAVADO_OPERACION_ONEROSA.getVal());
                } else {
                    tbComprobantePagoDetalle.setIdTipoAfectacionIgv(Parametro.idTipoAfectacionIGV_FE_INAFECTO_OPERACION_ONEROSA.getVal());
                }
                detalle.add(tbComprobantePagoDetalle);
            }
        }

        tbComprobantePago.setMontoPendiente(montosPen.get('I'));
        tbComprobantePago.setMontoPendienteNoImponible(montosPen.get('N'));

        return detalle;
    }
    
    private TbSolicitudDatosComplementarios obtenerSolicitante(ObjetoRegistrarSolicitudServicio orss) {
        List<TbSolicitudDatosComplementarios> datosComplementarioses = orss.getTbSolicitudDatosComplementarioses();
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : datosComplementarioses) {
            if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                return tbSolicitudDatosComplementarios;
            }
        }
        throw new ExceptionAdministrarSolicitudes("SOLICITANTE NO ENCONTRADO");
    }
    //YA NO SE VA A GENERAR NI ENVIAR FACTURA ELECTRÓNICA AL MOMENTO QUE SE GENERA LA SOLICITUD DE SERVICIO
    private boolean send_documento_electronico_a_nube_fact(Session s, ObjetoRegistrarSolicitudServicio orss, boolean inserto) throws Exception {
        Boolean registroInsertado = Boolean.FALSE;
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        if(inserto && tbSolicitudServicio.getFlagGeneroFacturaElectronica()){
            TbComprobantePago tbComprobantePago = orss.getTbComprobantePago();
            if(tbComprobantePago != null){
                String obtenerComprobantePago_Envio_OSE_SUNAT;
                obtenerComprobantePago_Envio_OSE_SUNAT = this.facturacionElectronicaDAO.obtenerComprobantePago_Envio_OSE_SUNAT(s, tbComprobantePago.getIdCorrComprobante());
                verlog.info("********"+obtenerComprobantePago_Envio_OSE_SUNAT);
                if (obtenerComprobantePago_Envio_OSE_SUNAT != null && !obtenerComprobantePago_Envio_OSE_SUNAT.isEmpty()) {
                    SSLContext ctx = SSLContext.getInstance("TLSv1.2");
                    ctx.init(null, null, null);
                    SSLContext.setDefault(ctx);
                    HttpClient cliente = new DefaultHttpClient();
                    HttpPost post = new HttpPost(this.ruta_OSE);
                    post.addHeader("Authorization", "Token token=" + this.token_OSE);
                    post.addHeader("Content-Type", "text/plain");
                    StringEntity parametros = new StringEntity(obtenerComprobantePago_Envio_OSE_SUNAT, "UTF-8");
                    post.setEntity(parametros);

                    HttpResponse response = cliente.execute(post);
                    BufferedReader rd = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
                    String linea = null;
                    Map<String, String> mapRespuesta = new HashMap<String, String>();
                    while ((linea = rd.readLine()) != null) {
                        String[] lineaSplit = linea.split("\\|");
                        int longitudLineaSplit = lineaSplit.length;
                        if (lineaSplit != null && longitudLineaSplit > 0) {
                            if (longitudLineaSplit == 1) {
                                mapRespuesta.put(lineaSplit[0], "");
                                verlog.info("longitudLineaSplit: "+longitudLineaSplit+", ******lineaSplit[0]: "+lineaSplit[0]);
                            } else if (longitudLineaSplit == 2) {
                                mapRespuesta.put(lineaSplit[0], lineaSplit[1]);
                            }
                        }
                    }
                    verlog.info("********mapRespuesta: "+mapRespuesta);
                    if (!mapRespuesta.isEmpty()) {
                        TO_RespuestaOseSunat tO_RespuestaOseSunat = new TO_RespuestaOseSunat();
                        tO_RespuestaOseSunat.setTipo_de_comprobante(Integer.parseInt(mapRespuesta.get("tipo_de_comprobante")));
                        tO_RespuestaOseSunat.setSerie_documento(mapRespuesta.get("serie"));
                        tO_RespuestaOseSunat.setNumero_documento(String.format("%08d", Integer.parseInt(mapRespuesta.get("numero"))));
                        tO_RespuestaOseSunat.setEnlace(mapRespuesta.get("enlace"));
                        tO_RespuestaOseSunat.setAceptada_por_sunat(Boolean.parseBoolean(mapRespuesta.get("aceptada_por_sunat")));
                        tO_RespuestaOseSunat.setSunat_description(mapRespuesta.get("sunat_description"));
                        tO_RespuestaOseSunat.setSunat_note(mapRespuesta.get("sunat_note"));
                        String sunatResponsecode = mapRespuesta.get("sunat_responsecode");
                        if (sunatResponsecode != null && !sunatResponsecode.isEmpty()) {
                            tO_RespuestaOseSunat.setSunat_responsecode(Integer.parseInt(mapRespuesta.get("sunat_responsecode")));
                        }
                        tO_RespuestaOseSunat.setSunat_soap_error(mapRespuesta.get("sunat_soap_error"));
                        tO_RespuestaOseSunat.setEnlace_del_pdf(mapRespuesta.get("enlace_del_pdf"));
                        tO_RespuestaOseSunat.setEnlace_del_xml(mapRespuesta.get("enlace_del_xml"));
                        tO_RespuestaOseSunat.setEnlace_del_cdr(mapRespuesta.get("enlace_del_cdr"));
                        tO_RespuestaOseSunat.setId_corr_comprobante(tbComprobantePago.getIdCorrComprobante());
                        registroInsertado = this.facturacionElectronicaBusiness.registrandoRespuestaOSE_SUNATConSession(s, tO_RespuestaOseSunat);
                    }
                }
            }
        }
        return registroInsertado;
    }
    
    @Override
    public DataSolicitudServicioWeb confirmarSolicitudServicioWeb(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataSolicitudServicioWeb respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbSolicitudServicioWeb tbSolicitudServicioWeb = s.createNamedQuery("TbSolicitudServicioWeb.findByTokenConfirmacion", TbSolicitudServicioWeb.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResult();
            
            if(tbSolicitudServicioWeb == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);
            Long numSuministro = tbSolicitudServicioWeb.getTbSuministro().getNumInscripcion();
            TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacionConfirmado = s.createNamedQuery("TbSolicitudServicioImpugnacion.findBySolicitudServicioImpugnacionConfirmado", TbSolicitudServicioImpugnacion.class)
            		.setParameter("numInscripcion", numSuministro)
            		.setParameter("flagConfirmado", true)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.setMaxResults(1)
            		.uniqueResultOptional()
            		.orElse(null);
            
            if(tbSolicitudServicioImpugnacionConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            
            Date fechaRegistro = tbSolicitudServicioWeb.getFechaRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO");
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
            
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioWeb.getTbSolicitudServicio();
            if(!tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())) throw new ExceptionComercial(Constantes.MENSAJE_ESTADO_SOLICITUD_INCORRECTO + Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).getDescripcion());
                        
            toSuministroHeader = new TO_SuministroHeader();
            toSuministroHeader.setNumInscripcion(numSuministro);
            toSuministroHeader.setProvincia(tbSolicitudServicioWeb.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSolicitudServicioWeb.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSolicitudServicioWeb.getIdProvincia(), tbSolicitudServicioWeb.getIdDistrito()));
            
            toCliente = new TO_Cliente();
            //toCliente.setEmailCliente(tbSolicitudServicioImpugnacion.getEmailSolicitante() == null ? tbSolicitudServicioImpugnacion.getEmailRepresentante(): tbSolicitudServicioImpugnacion.getEmailSolicitante());
            toCliente.setEmailCliente(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(tbSolicitudServicioWeb.getIdTipoSolicitanteT())? tbSolicitudServicioWeb.getEmailRepresentante(): tbSolicitudServicioWeb.getEmailSolicitante());
            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
            Collection<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection = tbSolicitudServicioWeb.getTbSolicitudServicioWebDocumentosAdjuntosCollection();
            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
            for (TbSolicitudServicioWebDocumentosAdjuntos tbSolicitudServicioWebDocumentosAdjuntos : tbSolicitudServicioWebDocumentosAdjuntosCollection) {
                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
                 dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioWebDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
                 dda.setUrl(tbSolicitudServicioWebDocumentosAdjuntos.getUrl());
                 dda.setNombreArchivo(tbSolicitudServicioWebDocumentosAdjuntos.getNombreArchivo());
                 documentosAdjuntosParaEmail.append("\n\n");
                 documentosAdjuntosParaEmail.append(tbSolicitudServicioWebDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
                 documentosAdjuntosParaEmail.append(". ");
                 documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbSolicitudServicioWebDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
                 documentosAdjuntosParaEmail.append(", ");
                 listaDocumentosAdjuntos.add(dda);
            }
            respuestaData = new DataSolicitudServicioWeb();
            respuestaData.setNumSolicitud(tbSolicitudServicioWeb.getTbSolicitudServicio().getNumSolicitud());
            respuestaData.setSuministroHeader(toSuministroHeader);
            respuestaData.setCliente(toCliente);
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSolicitudServicioWeb.getIdProvincia(), tbSolicitudServicioWeb.getIdDistrito()));
            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
            tbSolicitudServicioWeb.setFlagConfirmado(Boolean.TRUE);
            tbSolicitudServicioWeb.setFechaConfirmacion(fechaConfirmación);
            tbSolicitudServicioWeb.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
                        
            s.update(tbSolicitudServicioWeb);
            s.flush();
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            s.update(tbSolicitudServicio);
            s.flush();
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
    
    @Override
    public DataSuministroClienteOficinaVirtual confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        Session s = null;
        DataSuministroClienteOficinaVirtual respuestaData;
        TO_SuministroHeader toSuministroHeader;
        TO_Cliente toCliente;
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
        try{
            s = Sesion.getSesionComercial();
            
            TbClienteOficinaVirtual tbClienteOficinaVirtual = s.createNamedQuery("TbClienteOficinaVirtual.findByTokenConfirmacion", TbClienteOficinaVirtual.class)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.uniqueResultOptional()
            		.orElse(null);
            
            if(tbClienteOficinaVirtual == null) throw new ExceptionComercial(Constantes.MENSAJE_TOKEN_NO_ENCONTRADO);            
            TbSuministro tbSuministro = tbClienteOficinaVirtual.getTbSuministro();            
            TbClienteOficinaVirtual tbClienteOficinaVirtualConfirmado = s.createNamedQuery("TbClienteOficinaVirtual.findByRegistroClienteOficinaVirtualConfirmado", TbClienteOficinaVirtual.class)
            		.setParameter("numInscripcion", tbSuministro.getNumInscripcion())
            		.setParameter("flagConfirmado", true)
            		.setParameter("tokenConfirmacion", tokenConfirmacion)
            		.setMaxResults(1)
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            if(tbClienteOficinaVirtualConfirmado != null) throw new ExceptionComercial(Constantes.MENSAJE_ENLACE_YA_CONFIRMADO);
            
            Date fechaRegistro = tbClienteOficinaVirtual.getFechaSolicitudRegistro();
            Date fechaConfirmación = Calendar.getInstance().getTime();
            Long diferenciaMinutos =  Fecha.getDiff(fechaConfirmación, fechaRegistro, Fecha.CHAR_MINUTE);
            String parametro = servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_REGISTRO_CLIENTE_OFICINA_VIRTUAL");                                    
            if(diferenciaMinutos > Integer.valueOf(parametro)) throw new ExceptionComercial(Constantes.MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION);
                                                
            toSuministroHeader = new TO_SuministroHeader();                        
            toSuministroHeader.setNumInscripcion(tbSuministro.getNumInscripcion());
            toSuministroHeader.setProvincia(tbSuministro.getIdProvincia());
            toSuministroHeader.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia()));
            toSuministroHeader.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
            
            toCliente = new TO_Cliente(tbClienteOficinaVirtual);
            toCliente.setDesTipoDocumentoT(Parametro.getTipoDocumento(tbClienteOficinaVirtual.getIdTipoDocumentoT()).getDescripcion());
//            listaDocumentosAdjuntos = new ArrayList<DatosDocumentosAdjuntos>();
//            Collection<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntos = tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoDocumentosAdjuntosCollection();                        
//            StringBuilder documentosAdjuntosParaEmail = new StringBuilder();
//            documentosAdjuntosParaEmail.append("\n\nDocumentos adjuntos cargados: ");
//            for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjunto : tbSolicitudServicioReclamoDocumentosAdjuntos) {                
//                 DatosDocumentosAdjuntos dda = new DatosDocumentosAdjuntos();
//                 dda.setIdTipoDocumentoAdjuntoT(tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
//                 dda.setUrl(tbSolicitudServicioReclamoDocumentosAdjunto.getUrl());
//                 dda.setNombreArchivo(tbSolicitudServicioReclamoDocumentosAdjunto.getNombreArchivo());                 
//                 documentosAdjuntosParaEmail.append("\n\n");
//                 documentosAdjuntosParaEmail.append(tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT());
//                 documentosAdjuntosParaEmail.append(". ");
//                 documentosAdjuntosParaEmail.append(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), tbSolicitudServicioReclamoDocumentosAdjunto.getIdTipoDocumentoAdjuntoT()));
//                 documentosAdjuntosParaEmail.append(", ");
//                 listaDocumentosAdjuntos.add(dda);
//            }
            respuestaData = new DataSuministroClienteOficinaVirtual(); 
            String contrasena = Funciones.generarClave(tbClienteOficinaVirtual.getApellidoPaterno(), tbClienteOficinaVirtual.getApellidoMaterno(), tbClienteOficinaVirtual.getNombreCliente());
            respuestaData.setSuministroHeader(toSuministroHeader);            
            respuestaData.setCliente(toCliente);    
            respuestaData.setContrasena(contrasena);
            respuestaData.setEmailEPS(servicioUsuario.getEmailZonal(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));                        
//            respuestaData.setDocumentosAdjuntosParaEmail(documentosAdjuntosParaEmail.substring(0,documentosAdjuntosParaEmail.length()-2) + ".");
//            respuestaData.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);                                                
            respuestaData.setUrlImagenDocumentoIdentidad(tbClienteOficinaVirtual.getUrlImagenDocumentoIdentidad());
            tbClienteOficinaVirtual.setContrasena(contrasena);
            tbClienteOficinaVirtual.setFlagConfirmado(Boolean.TRUE);
            tbClienteOficinaVirtual.setFlagHabilitado(Boolean.TRUE);            
            tbClienteOficinaVirtual.setFechaConfirmacionRegistro(fechaConfirmación);            
                               
            s.update(tbClienteOficinaVirtual);
            s.flush();                        
            
        }finally{
            Sesion.cerrarSession(s);
        }
        return respuestaData;
    }
}
