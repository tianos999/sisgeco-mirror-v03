/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.business;

import cas.dao.ConsultaCASDAOLocal;
import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import catastro.dao.BeanBindingCatastroDAOLocal;
import comercial.dao.entity.TbCierreCajeroAutorizadoFacadeLocal;
import comercial.dao.entity.TbCierreCajeroFacadeLocal;
import comercial.dao.entity.TbCierreDiarioOficinaRecaudacionFacadeLocal;
import comercial.dao.entity.TbCierreOficinaAutorizadoFacadeLocal;
import comercial.dao.entity.TbConvenioCuotasFacadeLocal;
import comercial.dao.entity.TbConvenioRecibosCargosFacadeLocal;
import comercial.dao.entity.TbMedidorFacadeLocal;
import comercial.dao.entity.TbNotaCobranzaFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbPlanillaBancosFacadeLocal;
import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbRecaudacionDiariaFacadeLocal;
import comercial.dao.entity.TbRecaudadorFacadeLocal;
import comercial.dao.entity.TbReciboFacturacionCargosFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.dao.entity.facturacionelectronica.TbComprobantePagoFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbAfiliadoPagoProgramadoVisanetAutorizacion;
import comercial.entity.TbCheque;
import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbConceptos;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioCuotasPK;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDatosConexionPagoProgramado;
import comercial.entity.TbDepositosComerciales;
import comercial.entity.TbEmailDebitoAutomatico;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;
import comercial.entity.TbPredioDeudasPendientes;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudacionDiariaAnulacionAutorizada;
import comercial.entity.TbRecaudacionDiariaSustento;
import comercial.entity.TbRecaudacionMovimientos;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSesionPagoVisa;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSupervisor;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoPagoRecibo;
import comercial.entity.TbTransaccionPagoExterna;
import comercial.entity.TbTransaccionPagoExternaPK;
import comercial.entity.TbTransaccionPagoExternaReversoNoTerminado;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia;
import comercial.helper.Sesion;
import contabilidad.dao.entity.DAOTbAsientosContables;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import exceptions.ExceptionRecaudacion;
import exceptions.ExceptionUsuario;
import facturacion.bussiness.AdministrarReciboBusinessLocal;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import helper.VisanetUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.InetAddress;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mac.business.BussinessSolicitudesLocal;
import mac.dao.AdministrarSolicitudesDAOLocal;
import net.sf.json.JSONObject;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.client.HttpClientErrorException;
import pojo.DatosAfiliacionDebitoAutomatico;
import pojo.DatosParaPagoEspecialSinSesion;
import pojo.DatosPedidoPagoQR;
import pojo.DatosPedidoPagoWeb;
import pojo.DatosTicketPago;
import pojo.NotaCobranza;
import pojo.PagoComprobanteElectronico;
import pojo.PagoCuotasConvenios;
import pojo.PagoRecibo;
import pojo.RecaudacionDeposito;
import pojo.RecaudacionDiaria;
import pojo.RecaudacionDiariaSustento;
import pojo.ReciboFacturacionSanearCliente;
import pojo.SolicitudSeguimiento;
import pojo.SuministroSaldoFavor;
import pojo.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.TableBeanBinding_SuministroReciboFacturacion;
import pojo.rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre;
import pojo.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.rec_TableBeanBinding_DetalleReciboColat;
import pojo.rec_TableBeanBinding_DetalleReciboNota;
import pojo.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;
import recaudacion.dao.AdministrarPagosLocal;
import recaudacion.dao.BeanBindingBusquedaAvanzadaRecaudacionDAOLocal;
import recaudacion.dao.BeanBindingRecaudacionDAOLocal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.entity.TbUsuario;
import to.ResponsePagoAutorizacion;
import to.ResponseVerificarToken;
import to.TO_ComprobanteElectronico;
import to.TO_ReciboCobradoEntidadFinanciera;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado;
import to.TO_ReciboPagado;
import to.TO_Respuesta;
import to.TO_ResultadoArchivoCobradoEntidadFinanciera;
import to.TO_SuministroCorte;
import to.TO_SuministroHeader;

/**
 *
 * @author cmop
 */
public class BusinessPagos implements BusinessPagosLocal {

    private AdministrarPagosLocal administrarPagosLocal;
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    private BussinessSolicitudesLocal bussinessSolicitudesLocal;
    @Autowired
    private BussinessSuministroLocal bussinessSuministroLocal;
    private BeanBindingBusquedaAvanzadaRecaudacionDAOLocal beanBindingBusquedaAvanzadaRecaudacionDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbCierreCajeroAutorizadoFacadeLocal tbCierreCajeroAutorizadoFacadeLocal;
    @Autowired
    private TbRecaudadorFacadeLocal tbRecaudadorFacadeLocal;
    @Autowired
    private TbCierreOficinaAutorizadoFacadeLocal tbCierreOficinaAutorizadoFacadeLocal;
    @Autowired
    private TbRecaudacionDiariaFacadeLocal tbRecaudacionDiariaFacadeLocal;
    @Autowired
    private TbCierreCajeroFacadeLocal tbCierreCajeroFacadeLocal;
    @Autowired
    private TbCierreDiarioOficinaRecaudacionFacadeLocal tbCierreDiarioOficinaRecaudacionFacadeLocal;
    @Autowired
    private TbReciboFacturacionCargosFacadeLocal tbReciboFacturacionCargosFacadeLocal;
    @Autowired
    private TbConvenioCuotasFacadeLocal tbConvenioCuotasFacadeLocal;
    @Autowired
    private TbConvenioRecibosCargosFacadeLocal tbConvenioRecibosCargosFacadeLocal;
    @Autowired
    private BeanBindingRecaudacionDAOLocal beanBindingRecaudacionDAOLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private TbMedidorFacadeLocal tbMedidorFacadeLocal;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private TbNotaCobranzaFacadeLocal tbNotaCobranzaFacadeLocal;
    @Autowired
    private TbPlanillaBancosFacadeLocal tbPlanillaBancosFacadeLocal;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private AdministrarReciboBusinessLocal administrarReciboBusinessLocal;
    @Autowired
    private BeanBindingCatastroDAOLocal beanBindingCatastroDAOLocal;
    @Autowired
    private TbComprobantePagoFacadeLocal tbComprobantePagoFacadeLocal;
    @Autowired
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    BigDecimal redondeoDeDocumentoAPagar; // Es el redondeo aplicado a todo el pago en la vista
    BigDecimal redondeoAcumulado;
    Integer cantidadDocumentosPagoAux;
    @Autowired
    private EnviaMail mensajero;

    private static Logger verlog = LoggerFactory.getLogger(BusinessPagos.class);

    public void setadministrarPagosLocal(AdministrarPagosLocal administrarPagosLocal) {
        this.administrarPagosLocal = administrarPagosLocal;
    }

    public AdministrarPagosLocal getadministrarPagosLocal() {
        return administrarPagosLocal;
    }

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    public BussinessSolicitudesLocal getBussinessSolicitudesLocal() {
        return bussinessSolicitudesLocal;
    }

    public void setBussinessSolicitudesLocal(BussinessSolicitudesLocal bussinessSolicitudesLocal) {
        this.bussinessSolicitudesLocal = bussinessSolicitudesLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    public BeanBindingBusquedaAvanzadaRecaudacionDAOLocal getBeanBindingBusquedaAvanzadaRecaudacionDAOLocal() {
        return beanBindingBusquedaAvanzadaRecaudacionDAOLocal;
    }

    public void setBeanBindingBusquedaAvanzadaRecaudacionDAOLocal(BeanBindingBusquedaAvanzadaRecaudacionDAOLocal beanBindingBusquedaAvanzadaRecaudacionDAOLocal) {
        this.beanBindingBusquedaAvanzadaRecaudacionDAOLocal = beanBindingBusquedaAvanzadaRecaudacionDAOLocal;
    }

    public void registrarActividadComercialReciboColateral(Session s, TbSolicitudServicio solicitudServicio, TbReciboColateral tbReciboColateral, TbUsuario usuario) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("PAGO DE RECIBO COLATERAL, POR USUARIO " + usuario.getIdUsuario() + " - " + usuario.getNombreCalculado());
        comportamientoComercial.setIdUsuarioRegistro(usuario.getIdUsuario());
        comportamientoComercial.setFechaProceso(tbReciboColateral.getFechaCancelado());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_PAGOS_RECIBOS.getVal());
        comportamientoComercial.setNumAnexo("" + tbReciboColateral.getReccolSerie() + "-" + tbReciboColateral.getReccolCodigo() + "-" + tbReciboColateral.getReccolVerificacion());
        comportamientoComercial.setTbSuministro(solicitudServicio.getTbSuministro());
        s.save(comportamientoComercial);
    }

    public void registrarActividadComercialReciboNota(Session s, TbSolicitudServicio solicitudServicio, TbNota tbNota, TbUsuario usuario) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("PAGO DE RECIBO NOTA, POR USUARIO " + usuario.getIdUsuario() + " - " + usuario.getNombreCalculado());
        comportamientoComercial.setIdUsuarioRegistro(usuario.getIdUsuario());
        comportamientoComercial.setFechaProceso(tbNota.getFechaCancelado());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_PAGOS_RECIBOS.getVal());
        comportamientoComercial.setNumAnexo("" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaSerie() + "-" + tbNota.getNotaVerificacion());
        comportamientoComercial.setTbSuministro(solicitudServicio.getTbSuministro());
        s.save(comportamientoComercial);
    }

    @Override
    public void verificarUsuarioRecaudador() throws ExceptionAdministrarPagos {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            verificarUsuarioRecaudador(s);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    public void verificarUsuarioRecaudador(Session s) throws ExceptionAdministrarPagos {
        String dniUsuario = servicioUsuario.getDniUsuario();
        TbRecaudador recaudador = (TbRecaudador) s.createQuery("from TbRecaudador as o where o.tbRecaudadorPK.dniRecaudador=?").setString(0, dniUsuario).uniqueResult();
        if (recaudador == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE RECAUDADORES");
        } else if (!recaudador.isFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO PARA RECAUDAR ");
        }
    }

    @Override
    public TbOficinaRecaudacion obtenerOficinaRecaudacionDeRecaudador(String dniRecaudador) throws Exception {
        TbOficinaRecaudacion tbOficinaRecaudacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            if (recaudador == null) {
                throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE RECAUDADORES");
            }
            if (!recaudador.isFlagHabilitado()) {
                throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO PARA RECAUDAR ");
            }

            tbOficinaRecaudacion = recaudador.getTbOficinaRecaudacion();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficinaRecaudacion;
    }

    public TbRecaudador getTbRecaudador_CheckOficinaCierre_Pago(Session s, String dniRecaudador, Boolean isRecaudadorElectronico) {
        TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        TbOficinaRecaudacion tbOficinaRecaudacion;
        if (recaudador == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE RECAUDADORES");
        }
        if (!recaudador.isFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO PARA RECAUDAR ");
        }

        tbOficinaRecaudacion = recaudador.getTbOficinaRecaudacion();
        if (recaudador.getTbOficinaRecaudacion() == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA ASIGNADO A UNA OFICINA DE RECAUDACION");
        }
        if (!recaudador.getTbOficinaRecaudacion().getFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("SU OFICINA NO SE ENCUENTRA HABILITADA PARA RECAUDAR");
        }

        TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, Calendar.getInstance().getTime());
        if (tbCierreCajero != null) {
            throw new ExceptionAdministrarPagos("UD. YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
        }
        if (!isRecaudadorElectronico) {
            List<TbCierreDiarioOficinaRecaudacion> listaTbCierreDiarioOficinaRecaudacions = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarPorOficinaFecha(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion(), Calendar.getInstance().getTime());
            if (listaTbCierreDiarioOficinaRecaudacions != null && !listaTbCierreDiarioOficinaRecaudacions.isEmpty()) {
                throw new ExceptionAdministrarPagos("OFICINA YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
            }
        }
        return recaudador;
    }

    @Override
    public TO_ReciboPagado pagarReciboColateral(TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        TO_ReciboPagado toReciboPagado = null;
        Transaction tx = null;
        TbRecaudador tbRecaudador;
        try {
            s = Sesion.getSesionComercial();
            TbUsuario usuario = servicioUsuario.getUsuario();
            tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, usuario.getIdUsuario(), Boolean.FALSE);
            estaVencidoReciboColateral(tbReciboColateral, Calendar.getInstance().getTime());
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            tx = s.beginTransaction();
            tx.begin();
            toReciboPagado = administrarPagosLocal.pagarReciboColateral(s, tbReciboColateral, pagoRecibo, tbRecaudador, usuario.getIdUsuario(), null);
            TbSolicitudServicio solicitudServicio = (TbSolicitudServicio) s.createQuery("from TbSolicitudServicio as o where o.numSolicitud=?").setLong(0, tbReciboColateral.getTbSolicitudServicio().getNumSolicitud()).uniqueResult();
            if (solicitudServicio.getTbSuministro() != null) {
                registrarActividadComercialReciboColateral(s, solicitudServicio, tbReciboColateral, usuario);
                registrarAccionReapertura_SS(s, solicitudServicio, usuario.getIdUsuario());
                administrarPagosLocal.regularizarSituacionConexionCortada(s, solicitudServicio.getTbSuministro());
            }
            administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, toReciboPagado.getIdCorrTicket());
            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("===pagarReciboColateral(BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    public void registrarAccionReapertura_SS(Session s, TbSolicitudServicio tbSolicitudServicio, String idUsuarioRegistro) throws Exception {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        boolean regularizarProgCorte = true;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            Integer tipoAccionReapertura = null;
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()) { //97
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()) {//99
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaDesagueCajaRegistro.getInt()) {//92
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaDesague.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaAlcantarilladoAdecuacionVMA.getInt()) {//10222
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaServicioAlcantarilladoAdecuacionVMA.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaAlcantarilladoConfirmacionMuestreoInopinadoVMA.getInt()) {//10224
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaServicioAlcantarilladoConfirmacionMuestreoInopinadoVMA.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_CorteServicioAguaPeticion.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt()) {
                tipoAccionReapertura = Parametro.IdTipoAccion_CorteTemporalServicioDeAguaAPeticion.getInt();
                regularizarProgCorte = false;
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaCortesEspeciales.getInt()) { //10378
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion.getInt();
            }
            if (tipoAccionReapertura != null) {
                registrarAccion_SS(s, tbSolicitudServicio, tipoAccionReapertura, idUsuarioRegistro);
                if (regularizarProgCorte) {
                    regularizarProgramaCorteSuministro(s, tbSolicitudServicio.getTbSuministro());
                }
                //DERIVAR SOLICITUD A COBRANZA
                String idUsuarioGeneraDerivacionSolicitud = ((idUsuarioRegistro != null && !idUsuarioRegistro.isEmpty()) ? idUsuarioRegistro : servicioUsuario.getDniUsuarioPlataforma());
                administrarSolicitudesDAOLocal.derivarSolicitud(s, tbSolicitudServicio.getNumSolicitud(), Calendar.getInstance().getTime(), "SE PAGÓ LA NOTA POR INICIAL DE CONVENIO QUE CONTIENE SOLICITUD DE REAPERTURA.", Parametro.IdArea_COBRANZA.getVal(), "EJECUTAR LA ACCIÓN: " + tipoAccionReapertura + " - " + (Parametro.getTipoAccionCorteReaperturaLevantamiento(tipoAccionReapertura.toString()).getDescripcion()), idUsuarioGeneraDerivacionSolicitud);
            }
        }
    }

    public void registrarAccion_SS(Session s, TbSolicitudServicio tbSolicitudServicio, Integer tipoAccionReapertura, String idUsuarioRegistro) throws Exception {
        TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
        if (tbSuministro != null) {
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, Parametro.IdAreaCas_Cobranza.getInt(), tipoAccionReapertura);
            Parametro parametro = Parametro.getTipoAccionCorteReaperturaLevantamiento(tipoAccionReapertura.toString());
            String idTipoServiceT = null;
            Boolean flagConCargo = Boolean.FALSE;
            if (parametro != null) {
                TbAccion tbAccionCorteAnteriorReapertura = null;
                switch (parametro) {
                    case IdTipoAccion_ReaperturaSimpleActivos:
                        tbAccionCorteAnteriorReapertura = (TbAccion) s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreSimpleActivos.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        break;
                    case IdTipoAccion_ReaperturaMedioMetroTuberia:
                        tbAccionCorteAnteriorReapertura = (TbAccion) s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        flagConCargo = Boolean.TRUE;
                        break;
                    case IdTipoAccion_ReaperturaDesague:
                        tbAccionCorteAnteriorReapertura = (TbAccion) s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreDesague.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        break;
                    case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion:
                        tbAccionCorteAnteriorReapertura = (TbAccion) s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreAguaPotableConElementoDeObturacion.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        break;
                }
                if (tbAccionCorteAnteriorReapertura != null) {
                    idTipoServiceT = tbAccionCorteAnteriorReapertura.getIdTipoServiceT();
                }
            }
            if (idTipoServiceT == null) {
                idTipoServiceT = Parametro.IdTipoServiceT_CONTRATISTA.getVal();
            }
            TbAccion tbAccion = new TbAccion();
            tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
            tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
            tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
            if (idUsuarioRegistro != null) {
                tbAccion.setIdUsuario(idUsuarioRegistro);
            } else {
                tbAccion.setIdUsuario(this.servicioUsuario.getDniUsuario());
            }
            tbAccion.setObservacion("REAPERTURA POR SOLICITUD");
            tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
            tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
            tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
            tbAccion.setFlagAnulada(Boolean.FALSE);
            tbAccion.setCantidad(1);
            tbAccion.setFlagPorOcurrencia(Boolean.FALSE); //Cuando venga por solicitud FALSE.
            tbAccion.setIdTipoServiceT(idTipoServiceT);
            tbAccion.setFlagConCargo(flagConCargo ? flagConCargo : null);
            s.persist(tbAccion);
            s.flush();

            TbAccionCliente tbAccionCliente = new TbAccionCliente();
            tbAccionCliente.setTbSuministro(tbSuministro);
            tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
            tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            tbAccionCliente.setIdMedidor(tbMedidorFacadeLocal.buscarMedidorAsignadoSuministro(s, tbSuministro.getNumInscripcion()));
            tbAccionCliente.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
            tbAccionCliente.setTbAccion(tbAccion);
            s.persist(tbAccionCliente);
            s.flush();
        }

    }

    /*@Override
     public boolean pagarReciboNota(TbNota tbNota) throws Exception {
     Session s = null;
     boolean reciboNotaPagado = false;
     try {
     s = Sesion.getSesionComercial();
     verificarUsuarioRecaudador(s);
     reciboNotaPagado = administrarPagosLocal.pagarReciboNota(s, tbNota);
     if (reciboNotaPagado) {
     TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
     if (tbReciboFacturacion.getIdCorrRecfac() != null) {
     tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacionXIdCorrRecFac(s, tbReciboFacturacion.getIdCorrRecfac());
     if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt()) {
     tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_PAGO_CREDITO.getVal()));
     } else if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()) {
     tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_PAGO_DEBITO.getVal()));
     }
     tbNota.setTbReciboFacturacion(tbReciboFacturacion);
     }
     }
     TbSolicitudServicio solicitudServicio = (TbSolicitudServicio) s.createQuery("from TbSolicitudServicio as o where o.numSolicitud=?").setLong(0, tbNota.getNumSolicitud()).uniqueResult();
     if (solicitudServicio.getTbSuministro() != null) {
     registrarActividadComercialReciboNota(s, solicitudServicio, tbNota);
     }
     s.flush();
     } finally {
     Sesion.cerrarSession(s);
     }
     return reciboNotaPagado;
     }
     */
    public void estaVencidoReciboColateral(TbReciboColateral tbReciboColateral, Date hoy) {
        if (Fecha.getDiff(hoy, tbReciboColateral.getFechaVencimiento(), Fecha.CHAR_DAY) > 0) {
            throw new ExceptionAdministrarPagos("RECIBO COLATERAL HA VENCIDO EL " + new Fecha(tbReciboColateral.getFechaVencimiento()).getFecha());
        }
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacionCheque(TbCheque tbCheque, List listaRecibos) throws Exception {
        Session s = null;
//        Boolean reciboFacturacionChequePagado = null;
        TO_ReciboPagado toReciboPagado = null;
        try {
            s = Sesion.getSesionComercial();
            verificarUsuarioRecaudador(s);
            //reciboFacturacionChequePagado = administrarPagosLocal.pagarReciboFacturacionCheque(s, num_cheque, id_banco, monto);
            toReciboPagado = administrarPagosLocal.pagarReciboFacturacionCheque(s, tbCheque, listaRecibos);
            //TbSolicitudServicio solicitudServicio = (TbSolicitudServicio) s.createQuery("from TbSolicitudServicio as o where o.numSolicitud=?").setLong(0, tbNota.getNumSolicitud()).uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    @Override
    public TbReciboColateral buscarReciboColateral(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        Session s = null;
        TbReciboColateral tbReciboColateral = null;
        try {
            s = Sesion.getSesionComercial();
//            verificarUsuarioRecaudador(s);
            tbReciboColateral = administrarPagosLocal.buscarReciboColateral(s, reccol_serie, reccol_codigo, reccol_verificacion);

        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboColateral;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        Session s = null;
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
//            verificarUsuarioRecaudador(s);
            tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, serie, codigo, verfi);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacionByMesAnioSuministro(Integer mes, Integer anio, Long numInscripcion) throws ExceptionRecaudacion {
        Session s = null;
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            tbReciboFacturacion = (TbReciboFacturacion) s.createCriteria(TbReciboFacturacion.class).add(Restrictions.eq("tbSuministro", new TbSuministro(numInscripcion))).add(Restrictions.eq("mesFacturacion", mes)).add(Restrictions.eq("anioFacturacion", anio))
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    @Override
    public TbNota buscarReciboNota(String serie, String codigo, String verificacion) throws Exception {
        Session s = null;
        TbNota tbNota = null;
        try {
            s = Sesion.getSesionComercial();
//            verificarUsuarioRecaudador(s);
            tbNota = administrarPagosLocal.buscarReciboNota(s, serie, codigo, verificacion);

        } finally {
            Sesion.cerrarSession(s);
        }
        return tbNota;
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(long idCorrRecfac) throws ExceptionRecaudacion {
        Session s = null;
        List<TbReciboFacturacionCargos> list = new ArrayList<TbReciboFacturacionCargos>();
        try {
            s = Sesion.getSesionComercial();
            list = administrarPagosLocal.buscarTbReciboFacturacionCargos(s, idCorrRecfac);
        } finally {
            Sesion.cerrarSession(s);
        }
        return list;

    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_DetalleReciboColat> lista = new ArrayList<rec_TableBeanBinding_DetalleReciboColat>();
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.getDetalleRecibo(s, reccol_serie, reccol_codigo, reccol_verificacion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(long idCorrNota) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_DetalleReciboNota> lista = new ArrayList<rec_TableBeanBinding_DetalleReciboNota>();
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.getDetalleReciboNota(s, idCorrNota);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(String fecha, int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        TbLiquidacionDiaria tbLiquidacionDiaria = null;
        try {
            s = Sesion.getSesionComercial();
            tbLiquidacionDiaria = administrarPagosLocal.buscarLiquidacionDiariobyFecha(s, fecha, idProvincia, idDistrito);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbLiquidacionDiaria;
    }

    @Override
    public boolean isLiquidacionDiaria(String fecha, int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        TbLiquidacionDiaria tbLiquidacionDiaria = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            tbLiquidacionDiaria = administrarPagosLocal.buscarLiquidacionDiariobyFecha(s, fecha, idProvincia, idDistrito);
            if (tbLiquidacionDiaria != null) {
                flag = true;
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_DetalleLiquidacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.buscarConceptos_LiquidacionDiaria(s, fecha, id_provincia, id_distrito);
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public Long guardarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        Session s = null;
        Transaction tx = null;
        //List<rec_TableBeanBinding_DetalleLiquidacion> lista = null;
        TbLiquidacionDiaria liquidacionDiaria = new TbLiquidacionDiaria();
        UserDetails ud = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
//            lista = administrarPagosLocal.buscarConceptos_LiquidacionDiaria(s, fecha, id_provincia, id_distrito);

            liquidacionDiaria.setFechaLiquidacion(Fecha.getDate(fecha));
            liquidacionDiaria.setHoraLiquidacion(Calendar.getInstance().getTime());
            liquidacionDiaria.setIdDistrito(id_distrito);
            liquidacionDiaria.setIdProvincia(id_provincia);
            liquidacionDiaria.setIdUsuario(ud.getUsername());

            s.save(liquidacionDiaria);
            s.flush();

//            for (rec_TableBeanBinding_DetalleLiquidacion obj : lista) {
//                TbLiquidacionDiariaDetalle detalle = new TbLiquidacionDiariaDetalle();
//                detalle.setTbLiquidacionDiariaDetallePK(new TbLiquidacionDiariaDetallePK(liquidacionDiaria.getIdLiquidacion(), Long.parseLong(obj.getCodConcepto().trim())));
//                detalle.setNumCuenta(obj.getNumCuenta());
//                detalle.setMonto(obj.getImporte());
//                detalle.setTbLiquidacionDiaria(liquidacionDiaria);
//                detalle.setTbLiquidacionDiaria(liquidacionDiaria);
//                s.save(detalle);
//            }
            s.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return liquidacionDiaria.getIdLiquidacion();
    }
    //Devuelve los tipo de pago de recibo con flag t

    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo() {
        Session s = null;
        List<TbTipoPagoRecibo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.buscarTbTipoPagoRecibo(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    //Devuelve todos los tipo de pago de recibo

    @Override
    public List<TbTipoPagoRecibo> getTbTipoPagoRecibo() throws Exception {
        Session s = null;
        List<TbTipoPagoRecibo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.getTbTipoPagoRecibo(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public String getCodigoReciboNotaXIdCorrNota(long idCorrNota) throws Exception {
        Session s = null;
        String codigoReciboNota = null;
        try {
            s = Sesion.getSesionComercial();
            codigoReciboNota = administrarPagosLocal.getCodigoReciboNotaXIdCorrNota(s, idCorrNota);
        } finally {
            Sesion.cerrarSession(s);
        }
        return codigoReciboNota;
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
//        boolean reciboFacturacionPagado = false;
        TO_ReciboPagado toReciboPagado = null;
        try {
            s = Sesion.getSesionComercial();
            verificarUsuarioRecaudador(s);
            toReciboPagado = administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, estaEnSaneamiento, null, pagoRecibo); // Se envia el parametro idCorrTicket null porque solo se esta pagando un recibo se agrego para el pago con cheque
            //TbSolicitudServicio solicitudServicio = (TbSolicitudServicio) s.createQuery("from TbSolicitudServicio as o where o.numSolicitud=?").setLong(0, tbNota.getNumSolicitud()).uniqueResult();
        } catch (ExceptionAdministrarPagos ex) {
            throw ex;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
            //reciboFacturacionChequePagado;
        }
        return toReciboPagado;
    }

    public void validarRecibo_Pago(TbReciboFacturacion tbReciboFacturacion) {
        if (tbReciboFacturacion == null) {
            throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION NO EXISTE");
        }
        short idEstadoReciboT = tbReciboFacturacion.getIdEstadoReciboT();
        Parametro estadoPagoRecibo = Parametro.getEstadoPagoRF(idEstadoReciboT);

        switch (estadoPagoRecibo) {
            case IdEstadoPagoRF_PENDIENTE:
            case IdEstadoPagoRF_EN_NOTA_DEBITO:
            case IdEstadoPagoRF_EN_NOTA_CREDITO:
                break;
            case IdEstadoPagoRF_CANCELADO:
                String fechaCancelado = (new Fecha(tbReciboFacturacion.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION YA HA SIDO PAGADO EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION NO PUEDE SER PAGADO POR ENCONTRARSE EN ESTADO \"" + estadoPagoRecibo.getDescripcion() + "\"");
        }
    }

    public void validarRecibo_Pago(TbReciboColateral tbReciboColateral) {
        if (tbReciboColateral == null) {
            throw new ExceptionAdministrarPagos("RECIBO COLATERAL NO EXISTE");
        }
        short idEstadoColateralT = Short.parseShort(Long.toString(tbReciboColateral.getIdEstadoReciboT()));
        Parametro estadoPagoRC = Parametro.getEstadoPagoRC(idEstadoColateralT);
        System.out.println("estadoPagoRC : " + estadoPagoRC.getDescripcion());

        switch (estadoPagoRC) {
            case IdEstadoPagoRC_PENDIENTE:
                break;
            case IdEstadoPagoRC_CANCELADO:
                String fechaCancelado = (new Fecha(tbReciboColateral.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("EL RECIBO COLATERAL YA HA SIDO PAGADA EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("EL RECIBO COLATERAL NO PUEDE SER PAGADO POR ENCONTRARSE EN ESTADO \"" + estadoPagoRC.getDescripcion() + "\"");
        }
    }

    public void validarRecibo_Pago(TbNota tbNota) {
        if (tbNota == null) {
            throw new ExceptionAdministrarPagos("LA NOTA NO EXISTE");
        }
        short idEstadoNotaT = tbNota.getIdEstadoNotaT();
        Parametro estadoPagoN = Parametro.getEstadoPagoN(idEstadoNotaT);

        switch (estadoPagoN) {
            case IdEstadoPagoN_PENDIENTE:
                break;
            case IdEstadoPagoN_CANCELADO:
                String fechaCancelado = (new Fecha(tbNota.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("LA NOTA YA HA SIDO PAGADO EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("LA NOTA NO PUEDE SER PAGADO POR ENCONTRARSE EN ESTADO \"" + estadoPagoN.getDescripcion() + "\"");
        }
    }

    public void validarRecibo_Pago(TbNotaCobranza tbNotaCobranza) {
        if (tbNotaCobranza == null) {
            throw new ExceptionAdministrarPagos("LA NOTA DE COBRANZA NO EXISTE");
        }
        short idEstadoNotaT = tbNotaCobranza.getIdEstadoReciboT();
        Parametro estadoPagoN = Parametro.getEstadoPagoNOTACOBRANZA(idEstadoNotaT);

        switch (estadoPagoN) {
            case IdEstadoNotaCobranza_PENDIENTE:
                break;
            case IdEstadoNotaCobranza_CANCELADA:
                String fechaCancelado = (new Fecha(tbNotaCobranza.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("LA NOTA YA HA SIDO PAGADA EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("LA NOTA NO PUEDE SER PAGADO POR ENCONTRARSE EN ESTADO \"" + estadoPagoN.getDescripcion() + "\"");
        }
    }

    public TbReciboFacturacion getTbReciboFacturacion_Pago(TbReciboFacturacion tbReciboFacturacion, TbOficinaRecaudacion tbOficinaRecaudacion, Integer idTipoPagoT, String dniRecaudador, Fecha now) {
        tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_CANCELADO.getVal())); //CANCELADO
        tbReciboFacturacion.setFechaCancelado(now.getDate());
        tbReciboFacturacion.setFechaRegistroPago(now.getDate());
        tbReciboFacturacion.setIdUsuarioPago(dniRecaudador);
        tbReciboFacturacion.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbReciboFacturacion.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPagoT));
        return tbReciboFacturacion;
    }

    public TbReciboColateral getTbReciboColateral_Pago(TbReciboColateral tbReciboColateral, TbOficinaRecaudacion tbOficinaRecaudacion, Integer idTipoPagoT, String dniRecaudador, Fecha now) {
        tbReciboColateral.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRC_CANCELADO.getVal())); //CANCELADO
        tbReciboColateral.setFechaCancelado(now.getDate());
        tbReciboColateral.setIdUsuarioPago(dniRecaudador);
        tbReciboColateral.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbReciboColateral.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbReciboColateral.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPagoT));
        return tbReciboColateral;
    }

    /**
     * *
     * * Metodo que Modifica los atributos de la Nota de Cobranza que sera
     * pagada
     *
     * @param tbNotaCobranza
     * @param tbOficinaRecaudacion
     * @param idTipoPagoT
     * @param dniRecaudador
     * @param now
     * @return
     */
    public TbNotaCobranza getTbNotaCobranza_Pago(TbNotaCobranza tbNotaCobranza, TbOficinaRecaudacion tbOficinaRecaudacion, Integer idTipoPagoT, String dniRecaudador, Fecha now) {
        tbNotaCobranza.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoNotaCobranza_CANCELADA.getVal())); //CANCELADO
        tbNotaCobranza.setFechaCancelado(now.getDate());
        tbNotaCobranza.setFechaRegistroPago(now.getDate());
        tbNotaCobranza.setIdUsuarioPago(dniRecaudador);
        tbNotaCobranza.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbNotaCobranza.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbNotaCobranza.setIdCorrTipoPagoRecibo(idTipoPagoT);
        return tbNotaCobranza;
    }

    public PagoCuotasConvenios getPagoCuotasConvenio(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception {

        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos = new ArrayList<TbReciboFacturacionCargos>(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenio = new ArrayList<TbReciboFacturacionCargos>(1);
        OrdenaListas.ordenarTbReciboFacturacionCargos(listTbReciboFacturacionCargos, true);

        verlog.debug(listTbReciboFacturacionCargos.toString());
        /*PARCHE PARA ELIMINAR EL PAGO DE LAS CUOTAS DE CONVENIO DE UN RECIBO QUE SE ENCUENTRA EN CONVENIO*/
 /* Obtener los recibos del convenio al que pertenece el recibo*/
        List<TbConvenioRecibos> recibosconvenio = new ArrayList<TbConvenioRecibos>(tbReciboFacturacion.getTbConvenioRecibosCollection());
        /*Obtener el Convenio*/
        if (!recibosconvenio.isEmpty()) {
            TbConvenio convenio = recibosconvenio.get(0).getTbConvenio();
            /*Si el convenio esta activo y el recibo tiene cuota de otro convenio debe omitirse*/
            verlog.info("IdEstadoConvenioT: " + convenio.getIdEstadoConvenioT());
            if (Parametro.IdEstadoConvenio_ACTIVO.compare(convenio.getIdEstadoConvenioT())) {
                List<TbReciboFacturacionCargos> eliminarConceptoCuotaConvenio = new ArrayList<TbReciboFacturacionCargos>();
                for (TbReciboFacturacionCargos o : listTbReciboFacturacionCargos) {
                    if (o.getTbConceptos().getIdConcepto().intValue() == Parametro.IdConcepto_CuotaConvenio.getInt()) {
                        eliminarConceptoCuotaConvenio.add(o);
                    }
                }
                listTbReciboFacturacionCargos.removeAll(eliminarConceptoCuotaConvenio);
            }
        }
        /*FIN PARCHE PARA ELIMINAR EL PAGO DE LAS CUOTAS DE CONVENIO DE UN RECIBO QUE SE ENCUENTRA EN CONVENIO*/
        HashSet<TbConvenioCuotas> hsConvenioCuotases = new HashSet<TbConvenioCuotas>();
        HashSet<TbConvenio> hsConvenios = new HashSet<TbConvenio>();
        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : listTbReciboFacturacionCargos) {
            Long idCorrConvenios = null;
            Integer numCuota = tbReciboFacturacionCargos.getNumCuota();
            if (numCuota != null && (idCorrConvenios = tbReciboFacturacionCargos.getIdCorrConvenios()) != null && (Parametro.IdConcepto_CuotaConvenio.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString()) || Parametro.IdConcepto_FONAVI.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString()) || Parametro.IdConcepto_CuotaFraccionamientoDU.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString()))) {
                TbConvenio tbConvenioConcepto = (TbConvenio) s.getNamedQuery("TbConvenio.findByIdCorrConvenios").setLong("idCorrConvenios", idCorrConvenios).uniqueResult();
                if (tbConvenioConcepto != null && !Parametro.IdEstadoConvenio_ACTIVO.getVal().equals(tbConvenioConcepto.getIdEstadoConvenioT())) {
                    if (Parametro.IdEstadoConvenio_CONCLUIDO.getVal().equals(tbConvenioConcepto.getIdEstadoConvenioT())) {
                        continue;
                    }
                    Parametro miParamEstadoConvenio = Parametro.getEstadoConvenio(tbConvenioConcepto.getIdEstadoConvenioT());
                    throw new ExceptionConvenio("El CONVENIO N° " + idCorrConvenios + " SE ENCUENTRA EN ESTADO " + miParamEstadoConvenio.getDescripcion() + ". RECIBO " + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion());
                }
                TbConvenioCuotas tbConvenioCuotas = tbConvenioCuotasFacadeLocal.find(s, new TbConvenioCuotasPK(idCorrConvenios, numCuota));
                if (tbConvenioCuotas == null) {
                    throw new ExceptionConvenio("CUOTA " + numCuota + " DE CONVENIO " + idCorrConvenios + " NO ENCONTRADA");
                }
                TbConvenio tbConvenioTmp = new TbConvenio(idCorrConvenios);
                if (!hsConvenios.contains(tbConvenioTmp)) {
                    TbConvenio tbConvenio = tbConvenioCuotas.getTbConvenio();
                    hsConvenios.add(tbConvenio);
                }
                hsConvenioCuotases.add(tbConvenioCuotas);
                listTbReciboFacturacionCargos_Convenio.add(tbReciboFacturacionCargos);
            }
        }

        PagoCuotasConvenios pcc = calcularBajadaCuotaEnConvenio(s, hsConvenios, hsConvenioCuotases, tbReciboFacturacion, null);
        pcc.setListTbReciboFacturacionCargos(listTbReciboFacturacionCargos);
        pcc.setListTbReciboFacturacionCargos_Convenio(listTbReciboFacturacionCargos_Convenio);
//        List<TbReciboFacturacion> listTbReciboFacturacionEnConvenio = new CopyOnWriteArrayList(pcc.getListTbReciboFacturacionEnConvenio());
//        for (TbReciboFacturacion tbReciboFacturacionEnConvenio : listTbReciboFacturacionEnConvenio) {
//            PagoCuotasConvenios pagoCuotasConvenio = getPagoCuotasConvenio(s, tbReciboFacturacionEnConvenio);
//            pcc.addPagoCuotasConvenios(pagoCuotasConvenio);
//        }

//        List<TbNota> listTbNotaEnConvenio = new CopyOnWriteArrayList(pcc.getListTbNotaEnConvenio());
//        for (TbNota tbNotaEnConvenio : listTbNotaEnConvenio) {
//            PagoCuotasConvenios pagoCuotasConvenio = getPagoCuotasConvenio(s, tbNotaEnConvenio);
//            pcc.addPagoCuotasConvenios(pagoCuotasConvenio);
//        }
        return pcc;

//        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos = new ArrayList<TbReciboFacturacionCargos>(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
//
//        PagoCuotasConvenios pcc = null;
//        List<TbConvenio> listTbConvenio = new ArrayList<TbConvenio>(1);
//        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenio = new ArrayList<TbReciboFacturacionCargos>(1);
//        List<TbConvenioCuotas> listTbConvenioCuotas = new ArrayList<TbConvenioCuotas>(1);
//        List<TbConvenioRecibos> listTbConvenioRecibos = new ArrayList<TbConvenioRecibos>(1);
//        List<TbConvenioRecibosCargos> listTbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>(1);
//
//        verlog.debug(listTbReciboFacturacionCargos.toString());
//
//        for (TbReciboFacturacionCargos tbReciboFacturacionCargo : listTbReciboFacturacionCargos) {
//            if (tbReciboFacturacionCargo.getNumCuota() != null) {
//                TbConvenioCuotas tbConvenioCuotas = tbConvenioCuotasFacadeLocal.find(s, new TbConvenioCuotasPK(tbReciboFacturacionCargo.getIdCorrConvenios(), tbReciboFacturacionCargo.getNumCuota()));
//                TbConvenio tbConvenio = tbConvenioCuotas.getTbConvenio();
//                calcularBajadaCuotaEnConvenio(s, tbConvenio, tbConvenioCuotas, listTbConvenioRecibos, listTbConvenioRecibosCargos);
//
//                if (tbReciboFacturacionCargo.getNumCuota().intValue() == tbReciboFacturacionCargo.getTotalCuotas().intValue()) {
//                    tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
//                }
//
//                tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
//
//                listTbConvenioCuotas.add(tbConvenioCuotas);
//                listTbConvenio.add(tbConvenio);
//                listTbReciboFacturacionCargos_Convenio.add(tbReciboFacturacionCargo);
//            }
//        }
//
//        pcc = new PagoCuotasConvenios();
//        pcc.setListTbConvenio(listTbConvenio);
//        pcc.setListTbConvenioCuotas(listTbConvenioCuotas);
//        pcc.setListTbConvenioRecibos(listTbConvenioRecibos);
//        pcc.setListTbConvenioRecibosCargos(listTbConvenioRecibosCargos);
//        pcc.setListTbReciboFacturacionCargos(listTbReciboFacturacionCargos);
//        pcc.setListTbReciboFacturacionCargos_Convenio(listTbReciboFacturacionCargos_Convenio);
//        return pcc;
    }

//    public PagoCuotasConvenios getPagoCuotasConvenio(Session s, TbNota tbNota) {
//
//        List<TbNotaDetalleCargos> listTbNotaDetalleCargos = (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection();
//
//        Collections.sort(listTbNotaDetalleCargos, new Comparator<TbNotaDetalleCargos>() {
//
//            @Override
//            public int compare(TbNotaDetalleCargos o1, TbNotaDetalleCargos o2) {
//                return (int) (o1.getIdCorrNotaDetalleCargos() - o2.getIdCorrNotaDetalleCargos());
//            }
//        });
//
//        verlog.debug(listTbNotaDetalleCargos.toString());
//
//        PagoCuotasConvenios pcc = null;
//        List<TbConvenio> listTbConvenio = new ArrayList<TbConvenio>(1);
//        List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenio = new ArrayList<TbNotaDetalleCargos>(1);
//        List<TbConvenioCuotas> listTbConvenioCuotas = new ArrayList<TbConvenioCuotas>(1);
//        List<TbConvenioRecibos> listTbConvenioRecibos = new ArrayList<TbConvenioRecibos>(1);
//        List<TbConvenioRecibosCargos> listTbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>(1);
//
//        for (TbNotaDetalleCargos tbNotaDetalleCargos : listTbNotaDetalleCargos) {
//            if (tbNotaDetalleCargos.getNumCuota() != null) {
//                TbConvenioCuotas tbConvenioCuotas = tbConvenioCuotasFacadeLocal.find(s, new TbConvenioCuotasPK(tbNotaDetalleCargos.getTbConvenio().getIdCorrConvenios(), tbNotaDetalleCargos.getNumCuota()));
//                TbConvenio tbConvenio = tbConvenioCuotas.getTbConvenio();
//
//                calcularBajadaCuotaEnConvenio(s, tbConvenio, tbConvenioCuotas, listTbConvenioRecibos, listTbConvenioRecibosCargos);
//
//                if (tbNotaDetalleCargos.getNumCuota().intValue() == tbNotaDetalleCargos.getTotalCuotas().intValue()) {
//                    tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
//                }
//
//                tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
//
//                listTbConvenioCuotas.add(tbConvenioCuotas);
//                listTbConvenio.add(tbConvenio);
//                listTbNotaDetalleCargos_Convenio.add(tbNotaDetalleCargos);
//            }
//        }
//
//        pcc = new PagoCuotasConvenios();
//        pcc.setListTbConvenio(listTbConvenio);
//        pcc.setListTbConvenioCuotas(listTbConvenioCuotas);
//        pcc.setListTbConvenioRecibos(listTbConvenioRecibos);
//        pcc.setListTbConvenioRecibosCargos(listTbConvenioRecibosCargos);
//        pcc.setListTbNotaDetalleCargos(listTbNotaDetalleCargos);
//        pcc.setListTbNotaDetalleCargos_Convenio(listTbNotaDetalleCargos_Convenio);
//        return pcc;
//    }
    public PagoCuotasConvenios calcularBajadaCuotaEnConvenio(Session s, HashSet<TbConvenio> hsConvenios, HashSet<TbConvenioCuotas> hsConvenioCuotases, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota) throws Exception {
        PagoCuotasConvenios pcc = null;
        List<TbConvenioRecibos> listaTbConvenioRecibos = new ArrayList<TbConvenioRecibos>(1);
        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>(1);
        Map<TbConvenio, List<TbConvenioCuotas>> mapConvenioCuotas = new HashMap<TbConvenio, List<TbConvenioCuotas>>(hsConvenios.size());
        for (TbConvenio tbConvenio : hsConvenios) {
            String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
            Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);
            switchConvenio:
            switch (estadoConvenio) {
                case IdEstadoConvenio_ACTIVO:
                    break switchConvenio;
//                case IdEstadoConvenio_ANULADO:
//                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE SE ENCUENTRA ANULADO");
                case IdEstadoConvenio_CONCLUIDO:
                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE HA CULMINADO");
//                default:
//                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " NO PRESENTA ESTADO " + estadoConvenio);
            }

            List<TbConvenioCuotas> lista = new ArrayList<TbConvenioCuotas>(1);
            for (TbConvenioCuotas tbConvenioCuotas : hsConvenioCuotases) {
                if (tbConvenio.equals(tbConvenioCuotas.getTbConvenio())) {
                    Parametro estadoCuotaConvenio = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
                    switchCuotaConvenio:
                    switch (estadoCuotaConvenio) {
                        case IdEstadoCuotaConvenioT_PENDIENTE:
                        case IdEstadoCuotaConvenioT_FACTURADA:
                        case IdEstadoCuotaConvenioT_REFINANCIADA: // preguntar a martin                           
                            lista.add(tbConvenioCuotas);
//                            hsConvenioCuotases.remove(tbConvenioCuotas);
                            break switchCuotaConvenio;
                        case IdEstadoCuotaConvenioT_ANULADA:
//                            hsConvenioCuotases.remove(tbConvenioCuotas);
                            verlog.debug("CUOTA DE CONVENIO " + tbConvenioCuotas + " ESTA ANULADA");
                            break switchCuotaConvenio;
                        case IdEstadoCuotaConvenioT_CANCELADA:
                            String mensaje = "NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE YA TIENE CANCELADA LA CUOTA " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota();
                            if (tbReciboFacturacion != null || tbNota != null) {
                                mensaje = mensaje + " FACTURADO EN " + ((tbReciboFacturacion != null) ? "RECIBO " : "NOTA ") + ((tbReciboFacturacion != null) ? tbReciboFacturacion.getIdCorrRecfac() : tbNota.getIdCorrTbNota());
                            }
                            throw new ExceptionConvenio(mensaje);
                    }
                }
            }
            mapConvenioCuotas.put(tbConvenio, lista);
        }

        verlog.debug(mapConvenioCuotas.toString());

        Set<TbConvenio> keySetTbConvenios = mapConvenioCuotas.keySet();

        forConvenio:
        for (TbConvenio tbConvenio : keySetTbConvenios) {
            if (!Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT()).compare(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())) {
//                int countByTbConvenio = tbConvenioCuotasFacadeLocal.countByTbConvenio(s, tbConvenio.getIdCorrConvenios());
                List<TbConvenioCuotas> listaTbConvenioCuotases = mapConvenioCuotas.get(tbConvenio);
                List<TbConvenioRecibos> tbConvenioReciboses = (List<TbConvenioRecibos>) tbConvenio.getTbConvenioRecibosCollection();
                OrdenaListas.ordenarTbConvenioCuotas(listaTbConvenioCuotases, Boolean.TRUE);
                OrdenaListas.ordenarTbConvenioRecibos(tbConvenioReciboses, Boolean.TRUE);
                forConvenioCuota:
                for (TbConvenioCuotas tbConvenioCuotas : listaTbConvenioCuotases) {
                    BigDecimal montoCuotaConvenio = tbConvenioCuotas.getMonto();
                    String pkRecibo = tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios() + " - " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota();
                    verlog.debug("CUOTA DE CONVENIO  " + pkRecibo + " monto convenido " + montoCuotaConvenio + " tipo de convenio " + tbConvenio.getIdTipoConvenioT());
                    forConvenioRecibo:
                    for (TbConvenioRecibos tbConvenioRecibos : tbConvenioReciboses) {
                        if (!tbConvenioRecibos.getFlagPendiente()) {
                            continue forConvenioRecibo;
                        }
                        TbNota tbNotaConvenio = tbConvenioRecibos.getTbNota();
                        if (tbNotaConvenio != null && Parametro.IdTipoNotaT_CREDITO.compare(String.valueOf(tbNotaConvenio.getIdTipoNota()))) {
                            continue forConvenioRecibo;
                        }
                        TbNotaCobranza tbNotaCobranzaConvenio = tbConvenioRecibos.getTbNotaCobranza();
                        if (tbNotaCobranzaConvenio != null && (!Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()))) {
                            continue forConvenioRecibo;
                        }
                        BigDecimal montoCuotaConvenioPendienteCargo = montoCuotaConvenio;
                        verlog.debug("\tRECIBO " + tbConvenioRecibos.getIdCorrConvenioDocumentos() + " MONTO PENDIENTE " + tbConvenioRecibos.getMontoPendienteActual() + " SALDO MONTO CONVENIO " + montoCuotaConvenio);
                        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargosPorPrioridad = tbConvenioRecibosCargosFacadeLocal.buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(s, tbConvenioRecibos);
                        //                    verlog.debug("\t\tCARGOS "+listaTbConvenioRecibosCargosPorPrioridad);
                        if (listaTbConvenioRecibosCargosPorPrioridad != null) {
                            forConvenioReciboCargo:
                            for (TbConvenioRecibosCargos tbConvenioRecibosCargos : listaTbConvenioRecibosCargosPorPrioridad) {
                                boolean existe = listaTbConvenioRecibosCargos.contains(tbConvenioRecibosCargos);
                                if (existe) {
                                    int indexOf = listaTbConvenioRecibosCargos.indexOf(tbConvenioRecibosCargos);
                                    TbConvenioRecibosCargos tbConvenioRecibosCargosEvaluado = listaTbConvenioRecibosCargos.get(indexOf);
                                    tbConvenioRecibosCargos = tbConvenioRecibosCargosEvaluado;//                         
                                }

                                if (!tbConvenioRecibosCargos.getFlagPendiente()) {
                                    continue forConvenioReciboCargo;
                                }
                                String pkCargo = tbConvenioRecibosCargos.getTbConvenioRecibos().getIdCorrConvenioDocumentos() + " - " + tbConvenioRecibosCargos.getIdConcepto();
                                verlog.debug("\t\tCARGO " + pkCargo + " MONTO PENDIENTE " + tbConvenioRecibosCargos.getMontoPendienteActual() + " SALDO MONTO CONVENIO " + montoCuotaConvenioPendienteCargo);
                                BigDecimal diferencia = montoCuotaConvenioPendienteCargo.subtract(tbConvenioRecibosCargos.getMontoPendienteActual());
                                if (diferencia.signum() >= 0) {
                                    verlog.debug("\t\t\tCARGO PAGADO, SALDO " + diferencia);
                                    tbConvenioRecibosCargos.setFlagPendiente(Boolean.FALSE);
                                    tbConvenioRecibosCargos.setMontoPendienteActual(BigDecimal.ZERO);
                                    montoCuotaConvenioPendienteCargo = diferencia;
                                    if (!existe) {
                                        listaTbConvenioRecibosCargos.add(tbConvenioRecibosCargos);
                                    }
                                    /*
                                     * VERIFICAR SI EL CARGO PAGADO ES CUOTA DE FONAVI PARA BAJAR LA CUOTA DEL CONVENIO
                                     */
                                    if (Parametro.IdConcepto_FONAVI.compare("" + tbConvenioRecibosCargos.getIdConcepto())) {
                                        TbConvenioCuotas cuotaFonavi = obtenerCuotaFonaviCargoConvenio(s, tbConvenioRecibosCargos);
                                        if (cuotaFonavi != null) {
                                            hsConvenioCuotases.add(cuotaFonavi);
                                            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES EN CONVENIO DE FONAVI*/
                                            TbConvenio convenioFonavi = cuotaFonavi.getTbConvenio();
                                            boolean finalizarConvenioFonavi = verificarCuotasPendientesConvenio(convenioFonavi);
                                            if (finalizarConvenioFonavi) {
                                                convenioFonavi.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
                                                convenioFonavi.setFechaTermino(Calendar.getInstance().getTime());
                                                hsConvenios.add(convenioFonavi);
                                                verlog.debug("CONVENIO DE FONAVI " + tbConvenio.getIdCorrConvenios() + " SE TERMINO DE PAGAR ");
                                            }
                                            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
                                        }
                                    }
                                    /*
                                     * FIN VERIFICAR CUOTA FONAVI
                                     */
                                } else {
                                    verlog.debug("\t\t\tCARGO PENDIENTE, SALDO " + diferencia.negate());
                                    tbConvenioRecibosCargos.setMontoPendienteActual(diferencia.negate());
                                    montoCuotaConvenioPendienteCargo = BigDecimal.ZERO;
                                    if (!existe) {
                                        listaTbConvenioRecibosCargos.add(tbConvenioRecibosCargos);
                                    }
                                    break forConvenioReciboCargo;
                                }
                            }
                        }

                        BigDecimal diferencia = montoCuotaConvenio.subtract(tbConvenioRecibos.getMontoPendienteActual());
                        if (diferencia.signum() >= 0) {
                            verlog.debug("\tRECIBO PAGADO, SALDO " + diferencia);
                            tbConvenioRecibos.setFlagPendiente(Boolean.FALSE);
                            tbConvenioRecibos.setMontoPendienteActual(BigDecimal.ZERO);
                            montoCuotaConvenio = diferencia;
                            if (!listaTbConvenioRecibos.contains(tbConvenioRecibos)) {
                                listaTbConvenioRecibos.add(tbConvenioRecibos);
                            }
                        } else {
                            verlog.debug("\tRECIBO PENDIENTE, SALDO " + diferencia.negate());
                            tbConvenioRecibos.setMontoPendienteActual(diferencia.negate());
                            montoCuotaConvenio = BigDecimal.ZERO;
                            if (!listaTbConvenioRecibos.contains(tbConvenioRecibos)) {
                                listaTbConvenioRecibos.add(tbConvenioRecibos);
                            }
                            break forConvenioRecibo;
                        }
                    }
                    tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    if (tbReciboFacturacion != null) {
                        tbConvenioCuotas.setFechaPagoCuota(tbReciboFacturacion.getFechaCancelado());
                    }
                    verlog.debug("CUOTA CONVENIO " + pkRecibo + " SE TERMINO DE BAJAR, SALDO " + montoCuotaConvenio);
                }
            } else if (Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT()).compare(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())) {
                List<TbConvenioCuotas> listaTbConvenioCuotases = mapConvenioCuotas.get(tbConvenio);
                OrdenaListas.ordenarTbConvenioCuotas(listaTbConvenioCuotases, true);
                for (TbConvenioCuotas tbConvenioCuotas : listaTbConvenioCuotases) {
                    tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    if (tbReciboFacturacion != null) {
                        tbConvenioCuotas.setFechaPagoCuota(tbReciboFacturacion.getFechaCancelado());
                    }
                    verlog.debug("CUOTA CONVENIO FONAVI " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota() + " SE TERMINO DE BAJAR ");
                }
            }
            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
            boolean finalizarConvenio = verificarCuotasPendientesConvenio(tbConvenio);
            if (finalizarConvenio) {
                tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
                tbConvenio.setFechaTermino(Calendar.getInstance().getTime());
                for (TbConvenioRecibos tbConvenioRecibos : tbConvenio.getTbConvenioRecibosCollection()) {
                    if (tbConvenioRecibos.getFlagPendiente()) {
                        tbConvenioRecibos.setFlagPendiente(Boolean.FALSE);
                        tbConvenioRecibos.setMontoPendienteActual(BigDecimal.ZERO);
                        for (TbConvenioRecibosCargos tempo : tbConvenioRecibos.getTbConvenioRecibosCargosCollection()) {
                            if (tempo.getFlagPendiente()) {
                                tempo.setFlagPendiente(Boolean.FALSE);
                                tempo.setMontoPendienteActual(BigDecimal.ZERO);
                                boolean existeCargo = listaTbConvenioRecibosCargos.contains(tempo);
                                if (existeCargo) {
                                    verlog.debug("*********** existe cargo ************");
                                    int indexOf = listaTbConvenioRecibosCargos.indexOf(tempo);
                                    listaTbConvenioRecibosCargos.set(indexOf, tempo);
                                } else {
                                    listaTbConvenioRecibosCargos.add(tempo);
                                }
                            }
                        }
                        boolean existeRecibo = listaTbConvenioRecibos.contains(tbConvenioRecibos);
                        if (existeRecibo) {
                            verlog.debug("*********** existe recibo ************");
                            int indexOf = listaTbConvenioRecibos.indexOf(tbConvenioRecibos);
                            listaTbConvenioRecibos.set(indexOf, tbConvenioRecibos);
                        } else {
                            listaTbConvenioRecibos.add(tbConvenioRecibos);
                        }
                    }
                }
                verlog.debug("CONVENIO " + tbConvenio.getIdCorrConvenios() + " SE TERMINO DE PAGAR ");
            }
            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
        }

        List<TbReciboFacturacion> listTbReciboFacturacionAfectados = new ArrayList<TbReciboFacturacion>(1);
        List<TbReciboColateral> listTbReciboColateralAfectados = new ArrayList<TbReciboColateral>(1);
        List<TbNota> listTbNotaAfectados = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranzaAfectadas = new ArrayList<TbNotaCobranza>(1);
        for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
            boolean flagPendiente = tbConvenioRecibos.getFlagPendiente();
            Parametro idEstadoReciboRF = Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboRC = Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboN = Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboNC = Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO;
            TbTipoPagoRecibo tbTipoPagoRecibo = null;
            Integer idProvinciaCancelado = null;
            Integer idDistritoCancelado = null;
            Date fechaCancelado = null;
            String idUsuarioPago = null;

            if (!flagPendiente) {
                idEstadoReciboRF = Parametro.IdEstadoPagoRF_PAGO_TOTAL_CONVENIO;
                idEstadoReciboRC = Parametro.IdEstadoPagoRC_PAGO_TOTAL_CONVENIO;
                idEstadoReciboN = Parametro.IdEstadoPagoN_PAGO_TOTAL_CONVENIO;
                idEstadoReciboNC = Parametro.IdEstadoNotaCobranza_APLICADA_CONVENIO;
                tbTipoPagoRecibo = new TbTipoPagoRecibo(Parametro.idTipoPagoRecibo_CONVENIO.getInt());
                idProvinciaCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getIdProvinciaCancelado() : tbNota.getIdProvinciaCancelado();
                idDistritoCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getIdDistritoCancelado() : tbNota.getIdDistritoCancelado();
                fechaCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getFechaCancelado() : tbNota.getFechaCancelado();
            }
            TbReciboFacturacion tbReciboFacturacionEnConvenio = tbConvenioRecibos.getTbReciboFacturacion();
            if (tbReciboFacturacionEnConvenio != null) {
                tbReciboFacturacionEnConvenio.setIdEstadoReciboT((short) idEstadoReciboRF.getInt());
                tbReciboFacturacionEnConvenio.setFechaCancelado(fechaCancelado);
                tbReciboFacturacionEnConvenio.setFechaRegistroPago(fechaCancelado);
                tbReciboFacturacionEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                tbReciboFacturacionEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                tbReciboFacturacionEnConvenio.setIdUsuarioPago(idUsuarioPago);
                tbReciboFacturacionEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                listTbReciboFacturacionAfectados.add(tbReciboFacturacionEnConvenio);
            } else {
                TbNota tbNotaEnConvenio = tbConvenioRecibos.getTbNota();
                if (tbNotaEnConvenio != null) {
                    tbNotaEnConvenio.setIdEstadoNotaT((short) idEstadoReciboN.getInt());
                    tbNotaEnConvenio.setFechaCancelado(fechaCancelado);
                    tbNotaEnConvenio.setFechaRegistroPago(fechaCancelado);
                    tbNotaEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                    tbNotaEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                    tbNotaEnConvenio.setIdUsuarioPago(idUsuarioPago);
                    tbNotaEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                    listTbNotaAfectados.add(tbNotaEnConvenio);
                } else {
                    TbReciboColateral tbReciboColateralEnConvenio = tbConvenioRecibos.getTbReciboColateral();
                    if (tbReciboColateralEnConvenio != null) {
                        tbReciboColateralEnConvenio.setIdEstadoReciboT((short) idEstadoReciboRC.getInt());
                        tbReciboColateralEnConvenio.setFechaCancelado(fechaCancelado);
                        tbReciboColateralEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                        tbReciboColateralEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                        tbReciboColateralEnConvenio.setIdUsuarioPago(idUsuarioPago);
                        tbReciboColateralEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                        listTbReciboColateralAfectados.add(tbReciboColateralEnConvenio);
                    } else {
                        TbNotaCobranza tbNotaCobranzaEnConvenio = tbConvenioRecibos.getTbNotaCobranza();
                        if (tbNotaCobranzaEnConvenio != null) {
                            tbNotaCobranzaEnConvenio.setIdEstadoReciboT((Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT())) ? (short) idEstadoReciboNC.getInt() : (short) Parametro.IdEstadoNotaCobranza_PAGO_TOTAL_CONVENIO.getInt());
                            tbNotaCobranzaEnConvenio.setFechaCancelado(fechaCancelado);
                            tbNotaCobranzaEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                            tbNotaCobranzaEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                            tbNotaCobranzaEnConvenio.setIdUsuarioPago(idUsuarioPago);
                            tbNotaCobranzaEnConvenio.setIdCorrTipoPagoRecibo(tbTipoPagoRecibo != null ? tbTipoPagoRecibo.getIdCorrTipoPagoRecibo() : null);
                            listaNotasCobranzaAfectadas.add(tbNotaCobranzaEnConvenio);
                        }
                    }
                }
            }
        }

        pcc = new PagoCuotasConvenios();
        pcc.getListTbConvenio().addAll(hsConvenios);
        pcc.getListTbConvenioCuotas().addAll(hsConvenioCuotases);

        pcc.getListTbConvenioRecibos().addAll(listaTbConvenioRecibos);
        pcc.getListTbConvenioRecibosCargos().addAll(listaTbConvenioRecibosCargos);

        pcc.getListTbNotaEnConvenio().addAll(listTbNotaAfectados);
        pcc.getListTbReciboColateralEnConvenio().addAll(listTbReciboColateralAfectados);
        pcc.getListTbReciboFacturacionEnConvenio().addAll(listTbReciboFacturacionAfectados);
        pcc.getListTbNotaCobranzaEnConvenio().addAll(listaNotasCobranzaAfectadas);
        //verlog.debug("CONVENIOS A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenio().toString());
        //verlog.debug("CUOTAS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioCuotas().toString());
        //verlog.debug("RECIBOS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioRecibos().toString());
        //verlog.debug("CARGOS DE LOS RECIBOS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioRecibosCargos().toString());
        //verlog.debug("RECIBOS COLATERALES ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbReciboColateralEnConvenio().toString());
        //verlog.debug("RECIBOS FACTURACION ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbReciboFacturacionEnConvenio().toString());
        //verlog.debug("NOTAS ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbNotaEnConvenio().toString());
        return pcc;
    }

    //***************** no cuotas de convenio
    public PagoCuotasConvenios getPagoCuotasConvenio(Session s, TbNota tbNota) throws Exception {

        HashSet<TbConvenioCuotas> hsConvenioCuotases = new HashSet<TbConvenioCuotas>();
        HashSet<TbConvenio> hsConvenios = new HashSet<TbConvenio>();

        List<TbNotaDetalleCargos> listTbNotaDetalleCargos = (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection();
        verlog.debug("CARGOS DE LA NOTA: " + listTbNotaDetalleCargos);
        List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenio = new ArrayList<TbNotaDetalleCargos>(1);
        /*PARCHE PARA ELIMINAR EL PAGO DE LAS CUOTAS DE CONVENIO DE UNA NOTA QUE SE ENCUENTRA EN CONVENIO*/
 /* Obtener los recibos del convenio al que pertenece la nota*/
        List<TbConvenioRecibos> recibosconvenio = new ArrayList<TbConvenioRecibos>(tbNota.getTbConvenioRecibosCollection());
        /*Obtener el Convenio*/
        if (!recibosconvenio.isEmpty()) {
            TbConvenio convenio = recibosconvenio.get(0).getTbConvenio();
            /*Si el convenio esta activo y la nota tiene cuota de otro convenio debe omitirse*/
            if (Parametro.IdEstadoConvenio_ACTIVO.compare(convenio.getIdEstadoConvenioT())) {
                List<TbNotaDetalleCargos> eliminarConceptoCuotaConvenio = new ArrayList<TbNotaDetalleCargos>();
                for (TbNotaDetalleCargos o : listTbNotaDetalleCargos) {
                    if (o.getTbConceptos().getIdConcepto().intValue() == Parametro.IdConcepto_CuotaConvenio.getInt()) {
                        eliminarConceptoCuotaConvenio.add(o);
                    }
                }
                listTbNotaDetalleCargos.removeAll(eliminarConceptoCuotaConvenio);
            }
        }
        /*FIN PARCHE PARA ELIMINAR EL PAGO DE LAS CUOTAS DE CONVENIO DE UNA NOTA QUE SE ENCUENTRA EN CONVENIO*/
        OrdenaListas.ordenarTbNotaDetalleCargos(listTbNotaDetalleCargos, true);
        verlog.debug("CARGOS DE LA NOTA ORDENADO: " + listTbNotaDetalleCargos.toString());

        /*SOLO SE PAGARA CUOTAS DE CONVENIO A PARTIR DE NOTA DE PAGO*/
        for (TbNotaDetalleCargos tbNotaDetalleCargos : listTbNotaDetalleCargos) {
            TbConvenio tbConvenio = null;
            Integer numCuota = tbNotaDetalleCargos.getNumCuota();
            if (numCuota != null && (tbConvenio = tbNotaDetalleCargos.getTbConvenio()) != null
                    && Parametro.IdTipoNotaT_PAGO.compare(String.valueOf(tbNota.getIdTipoNota()))
                    && (Parametro.IdConcepto_CuotaConvenio.compare(tbNotaDetalleCargos.getTbConceptos().getIdConcepto().toString())
                    || Parametro.IdConcepto_FONAVI.compare(tbNotaDetalleCargos.getTbConceptos().getIdConcepto().toString())
                    || Parametro.IdConcepto_CuotaFraccionamientoDU.compare(tbNotaDetalleCargos.getTbConceptos().getIdConcepto().toString()))) {
                if (tbConvenio != null) {
                    TbConvenioCuotas tbConvenioCuotas = tbConvenioCuotasFacadeLocal.find(s, new TbConvenioCuotasPK(tbConvenio.getIdCorrConvenios(), numCuota));
                    hsConvenios.add(tbConvenio);
                    hsConvenioCuotases.add(tbConvenioCuotas);
                    listTbNotaDetalleCargos_Convenio.add(tbNotaDetalleCargos);
                }
            }
        }

        PagoCuotasConvenios pcc = calcularBajadaCuotaEnConvenio(s, hsConvenios, hsConvenioCuotases, null, tbNota);
        pcc.setListTbNotaDetalleCargos(listTbNotaDetalleCargos);
        pcc.setListTbNotaDetalleCargos_Convenio(listTbNotaDetalleCargos_Convenio);
        return pcc;
    }

    /*
     * Cancelar cuota de FONAVI al pagar cargo de fonavi en convenio
     */
    public TbConvenioCuotas obtenerCuotaFonaviCargoConvenio(Session s, TbConvenioRecibosCargos cargoConvenio) {
        TbReciboFacturacion recFac = cargoConvenio.getTbConvenioRecibos().getTbReciboFacturacion();
        TbNota nt = cargoConvenio.getTbConvenioRecibos().getTbNota();
        Integer numCuota;
        Long idCorrConvenios;
        TbConvenioCuotas cuota = null;
        if (recFac != null) {
//            System.out.println("recFac" + recFac.getIdCorrRecfac());
            for (TbReciboFacturacionCargos rfcargo : recFac.getTbReciboFacturacionCargosCollection()) {
                if (Parametro.IdConcepto_FONAVI.compare("" + rfcargo.getTbConceptos().getIdConcepto())) {
                    numCuota = rfcargo.getNumCuota();
                    idCorrConvenios = rfcargo.getIdCorrConvenios();
                    cuota = tbConvenioCuotasFacadeLocal.getCuotaConvenioXNumCuotaAndIdConvenio(s, numCuota, idCorrConvenios);
                    if (cuota != null) {
                        cuota.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    } else {
                        throw new ExceptionConvenio("**CUOTA NO ENCONTRADA " + numCuota + " DEL CONVENIO " + idCorrConvenios + ". RECIBO: " + recFac.getIdCorrRecfac());
                    }
                }
            }
        } else if (nt != null) {
            for (TbNotaDetalleCargos ntcargo : nt.getTbNotaDetalleCargosCollection()) {
                if (Parametro.IdConcepto_FONAVI.compare("" + ntcargo.getTbConceptos().getIdConcepto())) {
                    numCuota = ntcargo.getNumCuota();
                    idCorrConvenios = ntcargo.getTbConvenio().getIdCorrConvenios();
                    cuota = tbConvenioCuotasFacadeLocal.getCuotaConvenioXNumCuotaAndIdConvenio(s, numCuota, idCorrConvenios);
                    if (cuota != null) {
                        cuota.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    } else {
                        throw new ExceptionConvenio("**CUOTA NO ENCONTRADA " + numCuota + " DEL CONVENIO " + idCorrConvenios + ". NOTA: " + nt.getIdCorrTbNota());
                    }
                }
            }
        }
        return cuota;
    }

    /*
     * Verificar que existen cuotas pendientes de un convenio
     */
    public Boolean verificarCuotasPendientesConvenio(TbConvenio tbConvenio) {
        for (TbConvenioCuotas cuota : tbConvenio.getTbConvenioCuotasCollection()) {
            verlog.debug("convenio=" + cuota.getTbConvenioCuotasPK().getIdCorrConvenios() + " cuota=" + cuota.getTbConvenioCuotasPK().getNumCuota() + " estado=" + cuota.getIdEstadoCuotaT() + "---");
            if (cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal())
                    || cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_FACTURADA.getVal())
                    || cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_EN_FRACCIONAMIENTO.getVal())
                    || cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_REFINANCIADA.getVal())) {
                return false;
            }
        }
        return true;
    }

    public TbNota getTbNota_Pago(TbNota tbNota, TbRecaudador tbRecaudador, PagoRecibo pagoRecibo, String dniRecaudador) {
        TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
        Date now = Calendar.getInstance().getTime();
        tbNota.setIdEstadoNotaT(Short.parseShort(Parametro.IdEstadoPagoN_CANCELADO.getVal())); //CANCELADO
        tbNota.setFechaCancelado(now);
        tbNota.setFechaRegistroPago(now);
        tbNota.setIdUsuarioPago(dniRecaudador);
        tbNota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbNota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbNota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
        return tbNota;
    }

    public TbNota getTbNotaDebito_Pago(TbNota tbNota, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, String dniRecaudador, Fecha now) {
        tbNota.setIdEstadoNotaT(Short.parseShort(Parametro.IdEstadoPagoN_CANCELADO.getVal()));
        tbNota.setFechaCancelado(now.getDate());
        tbNota.setFechaRegistroPago(now.getDate());
        tbNota.setIdUsuarioPago(dniRecaudador);
        tbNota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbNota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbNota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
        return tbNota;
    }

    @Override
    public List<TbOficinaRecaudacion> buscarOficinaxProvDist(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbOficinaRecaudacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbOficinaRecaudacion as o where o.idProvincia =? and o.idDistrito=?").setInteger(0, idProvincia).setInteger(1, idDistrito).list();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean verificaOrigenRecaudador(int idProvincia, int idDistrito, String dni_recaudador) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dni_recaudador);
            if (tbRecaudador != null) {
                if (tbRecaudador.getTbOficinaRecaudacion().getIdProvincia() == idProvincia) {
                    if (tbRecaudador.getTbOficinaRecaudacion().getIdDistrito() == idDistrito) {
                        flag = true;
                    } else {
                        throw new ExceptionRecaudacion("RECAUDADOR NO PERTENECE A ESTE DISTRITO");
                    }
                } else {
                    throw new ExceptionRecaudacion("RECAUDADOR NO PERTENECE A ESTA PROVINCIA");
                }
            } else {
                throw new ExceptionRecaudacion("RECAUDADOR NO ENCONTRADO EN EL SISTEMA");
            }
            return flag;
        } catch (Exception e) {

            verlog.warn(e.getMessage());
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_ReciboPagado pagarReciboNota(PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        TO_ReciboPagado toReciboPagado = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            String dniRecaudador = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.FALSE);
            TbNota tbNota = administrarPagosLocal.buscarReciboNota(s, pagoRecibo.getSerie(), pagoRecibo.getCodigo(), pagoRecibo.getVerficacion());
            validarRecibo_Pago(tbNota);
            pagoRecibo.setTotalAPagar(tbNota.getTotalPagoUsuario());
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            tbNota = getTbNota_Pago(tbNota, tbRecaudador, pagoRecibo, dniRecaudador);
            PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbNota);
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago(s, tbNota, tbRecaudador, pagoRecibo, null);
            SolicitudSeguimiento solicitudUltimoSeguimiento = getTbSolicitudServicio_Pago(s, tbNota);
            tx = s.beginTransaction();
            tx.begin();
            administrarPagosLocal.pagarReciboNota(s, tbNota, tbRecaudacionDiaria, pcc, solicitudUltimoSeguimiento);
            /*GENERAR ACCION DE REAPERTURA SI COLATERAL FUE PUESTO EN CONVENIO*/
            generarAccionReaperturasPagoCuotaInicial(s, tbNota, dniRecaudador);
            toReciboPagado = new TO_ReciboPagado();
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
            administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, toReciboPagado.getIdCorrTicket());
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    /*
     MODIFICAR LA DECLARACION (TIPO DE RETORNO) DEL METODO PARA QUE DEVUELVA LA SOLICITUD Y EL NUEVO SEGUIMIENTO.
     */
    public SolicitudSeguimiento getTbSolicitudServicio_Pago(Session s, TbNota tbNota) throws Exception {
        SolicitudSeguimiento solicitudUltimoSeguimiento = null;
        Long numSolicitud = tbNota.getNumSolicitud();
        TbSolicitudServicio tbSolicitudServicio;
        if (numSolicitud != null && numSolicitud > 0) {
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                return null;
            }
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo;
            tbSeguimientoSolicitudUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT().compareTo(Parametro.IdArea_RECAUDACION.getVal()) != 0) {
                throw new ExceptionAdministrarPagos("SOLICITUD NO SE ENCUENTRA EN EL ÁREA DE RECAUDACION");
            }
            Date now = Calendar.getInstance().getTime();
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudNuevo;
            tbSeguimientoSolicitudNuevo = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudNuevo.setFechaSeguimiento(now);
            tbSeguimientoSolicitudNuevo.setFechaTareaRealizada(now);
            tbSeguimientoSolicitudNuevo.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitudNuevo.setTareaAreaActual("RECAUDACION DE NOTA DE PAGO");
            tbSeguimientoSolicitudNuevo.setTareaAreaSiguiente("CONTINUAR PROCESO");
            tbSeguimientoSolicitudNuevo.setIdAreaSiguienteT(tbNota.getIdAreaSiguienteT());
            tbSeguimientoSolicitudNuevo.setIdUsuario(servicioUsuario.getDniUsuario());
            tbSeguimientoSolicitudNuevo.setTbSolicitudServicio(tbSolicitudServicio);

            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.toString());
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt());
            tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitudNuevo.getFechaSeguimiento());
            solicitudUltimoSeguimiento = new SolicitudSeguimiento();
            solicitudUltimoSeguimiento.setTbSeguimientoSolicitudServicio(tbSeguimientoSolicitudNuevo);
            solicitudUltimoSeguimiento.setTbSolicitudServicio(tbSolicitudServicio);
        }
        return solicitudUltimoSeguimiento;

    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacion(PagoRecibo pagoRecibo) throws Exception {
        TO_ReciboPagado toReciboPagado;
        Session s;
        Transaction tx = null;
        s = Sesion.getSesionComercial();
        try {
            tx = s.beginTransaction();
            tx.begin();
            Long numeroAsiento;
            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
            String dniRecaudador = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.FALSE);
            Fecha now = new Fecha();
            toReciboPagado = pagarRecibosFacturacion_Nro_Recibo(s, pagoRecibo, null, numeroAsiento, tbRecaudador.getTbOficinaRecaudacion(), dniRecaudador, now);
            tx.commit();
        } catch (Exception e) {
            verlog.warn("BusinessPagos, pagarRecibosFacturacion-------->" + e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    /**
     * Método Principal que se encarga del pago de los documentos
     *
     * @param pagoRecibo
     * @param recibosPagar Lista de Recibos de Facturacion
     * @param notasPagar Lista de Notas de Debito
     * @param notasCredito Lista de Notas de Credito
     * @param notasCobranza Lista de Notas de Cobranza para pagar y aplicar
     * @return
     * @throws Exception
     */
    //PAGO POR VENTANILLA
    @Override
    public TO_ReciboPagado pagarDocumentosSuministro(PagoRecibo pagoRecibo, List<Long> recibosPagar, List<Long> notasPagar, List<Long> notasCredito, List<Long> notasCobranza, Long idCorrSuministroAutorizacionPagoEspecial) throws Exception {
        TO_ReciboPagado toReciboPagado = null;
        Session s = null;
        Transaction tx = null;
        boolean pasoPrimerRecibo = false;
        //primerDocumentoARedondearParaPago = Boolean.FALSE; //Servirá para saber que recibo se va a redondear        
        redondeoDeDocumentoAPagar = BigDecimal.ZERO;
        redondeoAcumulado = BigDecimal.ZERO;
        cantidadDocumentosPagoAux = 0;
        Long idCorrTicketPrimerRecibo = null;
        Long numeroAsiento;
        TbRecaudador recaudador = null;
        Boolean flagRegularizacion = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            List<PagoRecibo> listaPagoRecibos = getListaParaPagarRecibosFacturacion(s, pagoRecibo, recibosPagar);
//            System.out.println("Se pagaran " + listaPagoRecibos.size() + " RF"); 
            List<PagoRecibo> listaPagoNotas = getListaParaPagarNotas(s, pagoRecibo, notasPagar);
//            System.out.println("Se pagaran " + listaPagoNotas.size() + " ND");
            List<PagoRecibo> listaDocumentosPagados = new ArrayList<PagoRecibo>();
            BigDecimal montoCaja = BigDecimal.ZERO;
            /*Unir Listas y ordernar por periodo*/
            List<PagoRecibo> documentosPagar = new ArrayList<PagoRecibo>();
            documentosPagar.addAll(listaPagoRecibos);
            documentosPagar.addAll(listaPagoNotas);
            Collections.sort(documentosPagar, new Comparator<PagoRecibo>() {

                @Override
                public int compare(PagoRecibo o1, PagoRecibo o2) {
                    if (o1.getPeriodoAnio().equals(o2.getPeriodoAnio())) {
                        return o1.getPeriodoMes().compareTo(o2.getPeriodoMes());
                    } else {
                        return o1.getPeriodoAnio().compareTo(o2.getPeriodoAnio());
                    }
                }
            });
            tx = s.beginTransaction();
            tx.begin();
            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
            TbSuministro suministro = null;
            String dniRecaudador = null;
            Fecha now = new Fecha();
            flagRegularizacion = pagoRecibo.getFlagRegularizarPago() != null && pagoRecibo.getFlagRegularizarPago();
            if (flagRegularizacion) {
                dniRecaudador = pagoRecibo.getDniRecaudador();
                recaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.TRUE);
            } else {
                dniRecaudador = servicioUsuario.getDniUsuario();
                recaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.FALSE);
            }
            TbOficinaRecaudacion oficina = recaudador.getTbOficinaRecaudacion();
            for (PagoRecibo documento : documentosPagar) {
                if (suministro == null) {
                    suministro = (TbSuministro) s.get(TbSuministro.class, documento.getNum_inscripcion());
                }
                switch (Parametro.getTipoDocumentoSustento(String.valueOf(documento.getIdTipoDocumentoSustento()))) {
                    case IdTipoDocumentoSustento_RF: {
                        toReciboPagado = pagarRecibosFacturacion(s, documento, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now, null);
                        if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                            idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                            pasoPrimerRecibo = true;
                        }
                        listaDocumentosPagados.add(documento);
                        montoCaja = montoCaja.add(documento.getTotalAPagar());
                        break;
                    }
                    case IdTipoDocumentoSustento_ND: {
                        toReciboPagado = pagarNotaDebito(s, documento, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now);
                        if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                            idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                            pasoPrimerRecibo = true;
                        }
                        listaDocumentosPagados.add(documento);
                        montoCaja = montoCaja.add(documento.getTotalAPagar());
                        break;
                    }
                }
            }
            /*Aqui se empieza la parte para el pago de las notas de cobranza pendientes*/
            verlog.debug("Se procedera a manipular las notas de cobranza");
            List<PagoRecibo> notasCobranzaParaPago;
            List<PagoRecibo> notasCobranzaParaAplicacion;
            System.out.println("********************NC PAGO");
            notasCobranzaParaPago = getListaParaPagarNotasCobranza(s, pagoRecibo, notasCobranza);
            System.out.println("********************NC APLICACION");
            notasCobranzaParaAplicacion = getListaParaAplicarNotasCobranza(s, pagoRecibo, notasCobranza);
            for (PagoRecibo ncobpago : notasCobranzaParaPago) {
                if (suministro == null) {
                    suministro = (TbSuministro) s.get(TbSuministro.class, ncobpago.getNum_inscripcion());
                }
                toReciboPagado = pagarNotaCobranza(s, ncobpago, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now);
                if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                    idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                    pasoPrimerRecibo = true;
                }
                montoCaja = montoCaja.add(ncobpago.getTotalAPagar());
                listaDocumentosPagados.add(ncobpago);
            }
            /*Aqui se empieza la parte para la aplicación de las notas de crédito*/
 /*-La logica sera que para aplicar una nota de credito se usaran los asientos del momento 3 Nota Credito*/
            for (Long notaCredito : notasCredito) {
                BigDecimal rebaja = aplicarNotaCreditoDesdeRecaudacion(s, notaCredito, numeroAsiento, oficina, pagoRecibo, idCorrTicketPrimerRecibo, dniRecaudador, now);
                montoCaja = montoCaja.subtract(rebaja);
            }
            /**/
 /*Aqui se empieza la parte para la aplicación de las notas de cobranza*/
 /**/
            for (PagoRecibo pr : notasCobranzaParaAplicacion) {
                BigDecimal rebaja = aplicarNotaCobranzaDesdeRecaudacion(s, (TbNotaCobranza) s.get(TbNotaCobranza.class, pr.getIdCorr()), numeroAsiento, oficina, pr, idCorrTicketPrimerRecibo, dniRecaudador, now);
//                System.out.println("Rebaja: " + rebaja + " - CAJA: " + montoCaja);
                montoCaja = montoCaja.subtract(rebaja);
            }
            /**/
 /*Aqui se registra el asiento de caja*/
            Integer provinciaDoc = null;
            Integer distritoDoc = null;
            Integer provinciaPagoDoc = null;
            Integer distritoPagoDoc = null;
            TbSuministro tbSuministroDocumento;
            Object documentoBD;
            PagoRecibo dp = null;
            if (!listaDocumentosPagados.isEmpty()) {
                dp = listaDocumentosPagados.get(0);
                switch (Parametro.getTipoDocumentoSustento(String.valueOf(dp.getIdTipoDocumentoSustento()))) {
                    case IdTipoDocumentoSustento_RF: {
                        documentoBD = s.get(TbReciboFacturacion.class, dp.getIdCorr());
                        provinciaDoc = ((TbReciboFacturacion) documentoBD).getTbSuministro().getIdProvincia();
                        distritoDoc = ((TbReciboFacturacion) documentoBD).getTbSuministro().getIdDistrito();
                        provinciaPagoDoc = ((TbReciboFacturacion) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbReciboFacturacion) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                    case IdTipoDocumentoSustento_ND:
                    case IdTipoDocumentoSustento_NC: {
                        documentoBD = s.get(TbNota.class, dp.getIdCorr());
                        tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", ((TbNota) documentoBD).getNumInscripcion())).uniqueResult();
                        provinciaDoc = tbSuministroDocumento.getIdProvincia();
                        distritoDoc = tbSuministroDocumento.getIdDistrito();
                        provinciaPagoDoc = ((TbNota) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbNota) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                    case IdTipoDocumentoSustento_NCOB: {
                        documentoBD = s.get(TbNotaCobranza.class, dp.getIdCorr());
                        tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", ((TbNotaCobranza) documentoBD).getNumInscripcion())).uniqueResult();
                        provinciaDoc = tbSuministroDocumento.getIdProvincia();
                        distritoDoc = tbSuministroDocumento.getIdDistrito();
                        provinciaPagoDoc = ((TbNotaCobranza) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbNotaCobranza) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                }
            }
            //throws new ExceptionAdministrarPagos("ERROR");
            if (dp != null) {
                System.out.println("PagoRecibo: " + pagoRecibo.toString());
                System.out.println("MONTOS (" + pagoRecibo.getTotalAPagar() + " / " + montoCaja + ")");
                if (Boolean.TRUE.equals(suministro.getFlagNuevoRedondeo()) || pagoRecibo.getTotalAPagar().equals(montoCaja)) {
                    System.out.println("¡¡¡TOTAL A PAGAR ES IGUAL A CAJA!!!");
                    if (listaDocumentosPagados.size() == 1) { //Hay que identificar si es un documento unico o multiples
                        System.out.println("solo un pago: ");
                        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, dp.getIdTipoDocumentoSustento(), dp.getSerie(), dp.getCodigo(), dp.getVerficacion(), montoCaja, provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                        if (pagoRecibo.getMontoRedondeo().abs().compareTo(BigDecimal.ZERO) > 0) {// AGREGAMOS EL ASIENTO DE REDONDEO NUEVO                       
                            administrarPagosLocal.registrarAsientoRedondeoPorPagoDocumento(s, 1, dp.getIdTipoDocumentoSustento(), dp.getSerie(), dp.getCodigo(), dp.getVerficacion(), pagoRecibo.getMontoRedondeo().abs(), provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                        }

                    } else {
                        System.out.println("Multiples pagos");
                        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, -1, "", "", "", montoCaja, provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                        if (pagoRecibo.getMontoRedondeo().abs().compareTo(BigDecimal.ZERO) > 0) {// AGREGAMOS EL ASIENTO DE REDONDEO NUEVO                        
                            administrarPagosLocal.registrarAsientoRedondeoPorPagoDocumento(s, 1, -1, "", "", "", pagoRecibo.getMontoRedondeo().abs(), provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                        }
                    }
                } else {
                    throw new ExceptionAdministrarPagos("INCONSISTENCIA EN EL PAGO (" + pagoRecibo.getTotalAPagar() + " / " + montoCaja + ")");
                }
            }
            DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicketPrimerRecibo, numeroAsiento);
            /*Fin del Asiento Caja*/
            if (idCorrTicketPrimerRecibo != null) {
                TO_SuministroCorte toSuministroCorte = bussinessSuministroLocal.obtenerTOSuministroCorte(s, suministro);
                toReciboPagado = new TO_ReciboPagado();
                toReciboPagado.setIdCorrTicket(idCorrTicketPrimerRecibo);
                toReciboPagado.setPuedeSolicitarReapertura(puedeSolicitarReapertura(s, suministro, toSuministroCorte));
                toReciboPagado.setEsCorteDrastico(toSuministroCorte.isCorteDrastico());
                administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, idCorrTicketPrimerRecibo);
            }
            //
            if (idCorrSuministroAutorizacionPagoEspecial != 0) { //Cero equivale a null
                TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial = (TbSuministroAutorizacionPagoEspecial) s.get(TbSuministroAutorizacionPagoEspecial.class, idCorrSuministroAutorizacionPagoEspecial);
                tbSuministroAutorizacionPagoEspecial.setIdCorrTicket(toReciboPagado.getIdCorrTicket());
                tbSuministroAutorizacionPagoEspecial.setFlagAutorizacionUsada(Boolean.TRUE);
                tbSuministroAutorizacionPagoEspecial.setIdUsuarioRegistroPago(servicioUsuario.getDniUsuario());
                tbSuministroAutorizacionPagoEspecial.setNombreUsuarioRegistroPago(servicioUsuario.getUsuarioLogueado());
                s.update(tbSuministroAutorizacionPagoEspecial);
                registrarComportamientoComercialAutorizarPagoEspecialRecibos(s, suministro, tbSuministroAutorizacionPagoEspecial, Parametro.IdAnexo_REGISTRO_PAGO_ESPECIAL_RECIBOS.getInt());
            }
            if (flagRegularizacion) {
                System.out.println("idCorrTicketPrimerRecibo = " + idCorrTicketPrimerRecibo);
                TbRecaudacionDiaria ticket = new TbRecaudacionDiaria();
                ticket.setIdCorrTicket(idCorrTicketPrimerRecibo);
                ticket.setNumInscripcion(suministro != null ? suministro.getNumInscripcion() : null);
                ticket.setDniRecaudador(dniRecaudador);
                registrarMovimientoRecaudacion(s, ticket, pagoRecibo.getTotalAPagar(), "REGULARIZACIÓN REALIZADA POR " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado(), Parametro.idMovimientoRecaudacion_PAGO_REGULARIZADO.getVal(), pagoRecibo.getMotivoRegularizacion());
            }
            tx.commit();
            s.flush();
        } catch (Exception e) {
            verlog.warn("BusinessPagos, pagarRecibosFacturacion-------->" + e.getMessage(), e);
            if (tx != null /*&& !tx.wasCommitted()*/) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    //PAGO POR OCPION DE PAGO DE RECIBO FACTURACION
    public TO_ReciboPagado pagarRecibosFacturacion_Nro_Recibo(Session s, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String dniUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        boolean enSaneamiento = false;
        TbReciboFacturacion tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, pagoRecibo.getSerie(), pagoRecibo.getCodigo(), pagoRecibo.getVerficacion());
        validarRecibo_Pago(tbReciboFacturacion);
        tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), dniUsuario, now);
        PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoReciboFacturacion(s, tbReciboFacturacion, tbOficinaRecaudacion, enSaneamiento, idCorrTicket, pagoRecibo, null);
        administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento, true);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(), tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion(), tbRecaudacionDiaria.getMontoRecaudado(), tbReciboFacturacion.getIdProvincia(), tbReciboFacturacion.getIdDistrito(), tbReciboFacturacion.getTbSuministro().getNumInscripcion(), numeroAsiento, tbReciboFacturacion.getIdProvinciaCancelado(), tbReciboFacturacion.getIdDistritoCancelado());

        return toReciboPagado;
    }
// METODO USADO POR PAGO POR VENTANILLA Y PAGO WEB

    public TO_ReciboPagado pagarRecibosFacturacion(Session s, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now, String idCanal) throws Exception {
        TO_ReciboPagado toReciboPagado;
        boolean enSaneamiento = false;
        TbReciboFacturacion tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, pagoRecibo.getSerie(), pagoRecibo.getCodigo(), pagoRecibo.getVerficacion());
        validarRecibo_Pago(tbReciboFacturacion);
        tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoReciboFacturacion(s, tbReciboFacturacion, tbOficinaRecaudacion, enSaneamiento, idCorrTicket, pagoRecibo, idCanal);
        administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento, true);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    //USASO SOLO PAPRA PAGO POR VENTANILLA
    public BigDecimal aplicarNotaCreditoDesdeRecaudacion(Session s, Long notaCredito, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket, String idUsuario, Fecha now) throws Exception {
        TbNota nota = (TbNota) s.get(TbNota.class, notaCredito);
        nota.setFechaCancelado(now.getDate());
        nota.setFechaRegistroPago(now.getDate());
        nota.setIdUsuarioPago(idUsuario);
        nota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
        nota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
        nota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        nota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        s.save(nota);
        registrarAsientosContablesAplicacionNCredito(s, nota, numeroAsiento);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCredito(s, nota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCredito_CuentaCorriente(s, nota, tbRecaudacionDiaria);
        //return nota.getTotalNota();
        return tbRecaudacionDiaria.getMontoRecaudado().negate();
    }

    private void registrarAsientosContablesAplicacionNCredito(Session s, TbNota nota, Long numeroAsiento) throws Exception {
        TbReciboColateral col;
        TbReciboFacturacion fact;
        for (TbNotaDetalleCargos tbNotaDetalleCargos : nota.getTbNotaDetalleCargosCollection()) {
            TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
            BigDecimal monto;
            Boolean insertarAsientoContableConcepto = false;
            monto = tbNotaDetalleCargos.getMontoNota();
            String docuSerieOri = null;
            String docuNumeroOri = null;
            String docuVerificacionOri = null;
            String tipoReciboOrigen = null;
            String tipoCarteraContable = null;
            col = nota.getTbReciboColateral();
            fact = nota.getTbReciboFacturacion();
            if (fact != null) {
                docuSerieOri = fact.getReccolSerie();
                docuNumeroOri = fact.getReccolCodigo();
                docuVerificacionOri = fact.getReccolVerificacion();
                tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
                String idTipoCarteraContable = fact.getIdTipoCarteraContableT();
                Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
                if (param != null) {
                    tipoCarteraContable = param.getDescripcion();
                }
                insertarAsientoContableConcepto = true;
            } else if (nota.getTbReciboColateral() != null) {
                docuSerieOri = col.getReccolSerie();
                docuNumeroOri = col.getReccolCodigo();
                docuVerificacionOri = col.getReccolVerificacion();
                tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
                insertarAsientoContableConcepto = true; // comentado porque aun falta mas logica de colaterales
            }
            if (insertarAsientoContableConcepto) {
                TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", nota.getNumInscripcion())).uniqueResult();
                administrarPagosLocal.registrarAsientoAplicacionNotaCredito(s, tbConceptos.getIdConcepto(), 1, new Fecha(nota.getFechaEmision()).getAnio(), new Fecha(nota.getFechaEmision()).getMes() + 1, nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion(), monto.abs(), tbSuministroDocumento.getIdProvincia(), tbSuministroDocumento.getIdDistrito(), nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, nota.getIdProvinciaCancelado(), nota.getIdDistritoCancelado(), new Fecha(nota.getFechaEmision()).getAnio(), new Fecha(nota.getFechaEmision()).getMes() + 1, tipoCarteraContable);
            }
        }
    }

    //METODO USADO PARA PAGO POR VENTANILLA Y WEB
    public TO_ReciboPagado pagarNotaDebito(Session s, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado = null;
        try {
            TbNota tbNota = administrarPagosLocal.buscarReciboNota(s, pagoRecibo.getSerie(), pagoRecibo.getCodigo(), pagoRecibo.getVerficacion());
            validarRecibo_Pago(tbNota);
            tbNota = getTbNotaDebito_Pago(tbNota, tbOficinaRecaudacion, pagoRecibo, idUsuario, now);
            PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbNota);
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaDebito(s, tbNota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
            SolicitudSeguimiento solicitudUltimoSeguimiento = null;
            administrarPagosLocal.pagarReciboNotaDebito(s, tbNota, tbRecaudacionDiaria, pcc, solicitudUltimoSeguimiento, numeroAsiento);
            toReciboPagado = new TO_ReciboPagado();
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
        return toReciboPagado;
    }

    //METODO USADO EN PAGO POR VENTANILLA Y WEB. PARA NOTAS CON SALDO PENDIENTE
    public TO_ReciboPagado pagarNotaCobranza(Session s, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado = null;
        try {
            TbNotaCobranza ncobBD = tbNotaCobranzaFacadeLocal.find(s, pagoRecibo.getIdCorr());
            validarRecibo_Pago(ncobBD);
            getTbNotaCobranza_Pago(ncobBD, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);/*La tabla aun no soporta tipo de pago*/
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCobranzaPorPagar(s, ncobBD, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
            administrarPagosLocal.pagarNotaCobranza(s, ncobBD, tbRecaudacionDiaria, numeroAsiento);
            toReciboPagado = new TO_ReciboPagado();
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
        return toReciboPagado;
    }

    public boolean puedeSolicitarReapertura(Session s, TbSuministro tbSuministro, TO_SuministroCorte toSuministroCorte) throws Exception {
        TbConexionAgua tbConexionAgua = tbSuministro.getTbConexionAgua();
        //SI TIENE CONEXIÓN DE AGUA CORTADA Y TIENE A LO MUCHO UN RECIBO PENDIENTE ENTONCES QUE LE SALGA VENTANA PARA GENERAR REAPERTURA
        if (tbConexionAgua != null && Parametro.IdSituacionConexion_CORTADA.compare(tbConexionAgua.getIdSituacionConaguaT())) {
            verlog.debug("TbConexionAgua :" + tbConexionAgua + " - " + tbConexionAgua.getIdSituacionConaguaT());
            long cantidad = beanBindingRecaudacionDAOLocal.obtenerCantidadRecibosPendientes(s, tbSuministro.getNumInscripcion());
            verlog.debug("cantidad :" + cantidad);
            boolean tieneReaperturaServicioPendiente = tieneReaperturaServicioPendiente(s, tbSuministro.getNumInscripcion());
            if (cantidad <= 1 && !tieneReaperturaServicioPendiente) {
                return true;
            }
        }
        return false;
    }

    public boolean tieneReaperturaServicioPendiente(Session s, long numSuministro) throws Exception {
        Boolean tieneReaperturaServicioPendiente = (Boolean) s.createSQLQuery("select * from f_tiene_reapertura_servicio_pendiente(?)")
                .setLong(0, numSuministro)
                .uniqueResult();
        if (tieneReaperturaServicioPendiente == null) {
            tieneReaperturaServicioPendiente = Boolean.FALSE;
        }
        return tieneReaperturaServicioPendiente;
    }

    //USADO PARA PAGO POR VENTANILLA
    public List<PagoRecibo> getListaParaPagarRecibosFacturacion(Session s, PagoRecibo pagoRecibo, List<Long> recibosPagar) {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(recibosPagar.size());
//        Session s = null;
        try {
//            s = Sesion.getSesionComercial();
            for (Long idCorrRecibo : recibosPagar) {
                TbReciboFacturacion recibo = administrarPagosLocal.buscarReciboFacturacionXIdCorrRecFac(s, idCorrRecibo);
                PagoRecibo pr = new PagoRecibo();
                pr.setIdCorr(idCorrRecibo);
                pr.setCodigo(recibo.getReccolCodigo());
                pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getReccolSerie(), recibo.getReccolCodigo(), recibo.getReccolVerificacion()));
                pr.setIdTipoPagoT(pagoRecibo.getIdTipoPagoT());
                pr.setMontoEntregado(pagoRecibo.getMontoEntregado());
                pr.setMontoVuelto(pagoRecibo.getMontoVuelto());
                pr.setSerie(recibo.getReccolSerie());
                pr.setVerficacion(recibo.getReccolVerificacion());
                pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_RF.getInt());
                pr.setPeriodoAnio(recibo.getAnioFacturacion());
                pr.setPeriodoMes(recibo.getMesFacturacion());
                pr.setNum_inscripcion(recibo.getTbSuministro().getNumInscripcion());
                pr.setTotalAPagar((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(recibo.getTotalPendiente(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : recibo.getTotalPendiente());
                pr.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
                pr.setNumOperacionPos(pagoRecibo.getNumOperacionPos());
                pr.setCodCheque(pagoRecibo.getCodCheque());
                pr.setTbCheque(pagoRecibo.getTbCheque());
                pr.setIdMedioPagoT(Parametro.idMedioPagoT_VENTANILLA.getInteger());
                lista.add(pr);
            }
        } catch (Exception e) {
            verlog.error("getListaParaPagarRecibosFacturacion", e);
        }
//        finally {
//            Sesion.cerrarSession(s);
//        }
        return lista;
    }

    public BigDecimal montoTotalAplicandoNuevoRedondeo(BigDecimal totalPendiente, BigDecimal redondeoDeDocumentoAPagar, Integer cantidadDocumentosPago) {
//        System.out.println("METODO REDONDEAR");
//        System.out.println("totalPendiente: " + totalPendiente + " / redondeoDeDocumentoAPagar: " + redondeoDeDocumentoAPagar + " / RedondeoAcumulado: " + redondeoAcumulado + " / Cantidad recibos: " + cantidadDocumentosPago + " / Cantidad recibos Aux: " + this.cantidadDocumentosPagoAux);
        this.cantidadDocumentosPagoAux++;
        BigDecimal total = totalPendiente;
        Boolean esDocumentoParaPagar = (totalPendiente.compareTo(BigDecimal.ZERO) > 0);
        BigDecimal redondeoRecibo = Funciones.obtenerRedondeo(totalPendiente).abs();
        BigDecimal redondeoPago = redondeoDeDocumentoAPagar.abs();
        BigDecimal redondeoRestante = redondeoPago.subtract(redondeoAcumulado.abs());
        //CONDICIONALES PARA REDONDEAR
        Boolean reciboTieneRedondeo = redondeoRecibo.compareTo(BigDecimal.ZERO) > 0;
        Boolean redondeoReciboEsMenorARedondeoRestante = ((esDocumentoParaPagar) ? redondeoRecibo : redondeoRecibo.negate()).compareTo(redondeoRestante.abs()) <= 0;
        Boolean esElUltimoRecibo = (cantidadDocumentosPagoAux.equals(cantidadDocumentosPago));
        Boolean hayRedondeoPorAplicar = (redondeoAcumulado.abs()).compareTo(redondeoPago) < 0;
//        System.out.println( "redondeoPago: " + redondeoPago + " /  redondeoRecibo: " + redondeoRecibo + " redondeoRestante: " + redondeoRestante);
//        System.out.println( "x: " + ((esDocumentoParaPagar) ? redondeoRecibo:redondeoRecibo.negate()) + " /  y: " + redondeoPago.subtract(redondeoAcumulado.abs()) + " y: " +  (redondeoAcumulado.abs()).compareTo(redondeoPago));
        // SE APLICA REDONDEO AL PRIMER RF QUE LO NECESITE, SI ES EL ÚLTIMO RECIBO SE APLICA EL REDONDEO RESTANTE       
        if (((reciboTieneRedondeo && redondeoReciboEsMenorARedondeoRestante) || esElUltimoRecibo) && hayRedondeoPorAplicar) {
//                System.out.println("***NUEVO REDONDEO***");        
            this.redondeoDeDocumentoAPagar = esElUltimoRecibo ? redondeoRestante.negate() : (esDocumentoParaPagar) ? redondeoRecibo.negate() : redondeoPago.subtract(redondeoAcumulado.abs()).negate();
            total = totalPendiente.add(this.redondeoDeDocumentoAPagar);
        } else {
            this.redondeoDeDocumentoAPagar = BigDecimal.ZERO;
        }
        redondeoAcumulado = redondeoAcumulado.add(this.redondeoDeDocumentoAPagar);
//        System.out.println("total: " + total + " / this.redondeoDeDocumentoAPagar: " + this.redondeoDeDocumentoAPagar + " / RedondeoAcumulado: " + redondeoAcumulado);
        return total;
    }

    //USADO PARA PAGAR POR VENTANILLA
    public List<PagoRecibo> getListaParaPagarNotas(Session s, PagoRecibo pagoRecibo, List<Long> notasPagar) { //NOTAS DE DEBITO
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(notasPagar.size());
//        Session s = null;
        try {
//            s = Sesion.getSesionComercial();
            for (Long idCorrNota : notasPagar) {
                TbNota nota = administrarPagosLocal.buscarNotaXIdCorrTbNota(s, idCorrNota);
                TbReciboFacturacion fact = nota.getTbReciboFacturacion();
                TbReciboColateral col = nota.getTbReciboColateral();
                PagoRecibo pr = new PagoRecibo();
                pr.setIdCorr(idCorrNota);
                pr.setCodigo(nota.getNotaCodigo());
                pr.setCodigoRecibo(Funciones.generarCodigoRecibo(nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion()));
                pr.setIdTipoPagoT(pagoRecibo.getIdTipoPagoT());
                pr.setMontoEntregado(pagoRecibo.getMontoEntregado());
                pr.setMontoVuelto(pagoRecibo.getMontoVuelto());
                pr.setSerie(nota.getNotaSerie());
                pr.setVerficacion(nota.getNotaVerificacion());
                pr.setNum_inscripcion(nota.getNumInscripcion());
                if (fact != null) {
                    pr.setPeriodoAnio(nota.getTbReciboFacturacion().getAnioFacturacion());
                    pr.setPeriodoMes(nota.getTbReciboFacturacion().getMesFacturacion());
                } else if (col != null) {
                    Fecha fecCol = new Fecha(col.getFechaEmision());
                    pr.setPeriodoAnio(fecCol.getAnio());
                    pr.setPeriodoMes(fecCol.getMes() + 1);
                }
                switch (nota.getIdTipoNota()) {
                    case 1: {
                        pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NC.getInt());
                        break;
                    }
                    case 2: {
                        pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_ND.getInt());
                        break;
                    }
                    case 3: {
                        pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NP.getInt());
                        break;
                    }
                }
                //pr.setTotalAPagar(nota.getTotalNota());
                pr.setTotalAPagar((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(nota.getTotalNota(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : nota.getTotalNota());
                pr.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
                pr.setNumOperacionPos(pagoRecibo.getNumOperacionPos());
                pr.setCodCheque(pagoRecibo.getCodCheque());
                pr.setTbCheque(pagoRecibo.getTbCheque());
                pr.setIdMedioPagoT(Parametro.idMedioPagoT_VENTANILLA.getInteger());
                lista.add(pr);
            }
        } catch (Exception e) {
            verlog.error("getListaParaPagarNotas", e);
        }
//        finally {
//            Sesion.cerrarSession(s);
//        }
        return lista;
    }

    // USADO PARA PAGO POR VENTANILLA. NOTA DE COBRANZA CON SALDO PENDIENTE
    public List<PagoRecibo> getListaParaPagarNotasCobranza(Session s, PagoRecibo pagoRecibo, List<Long> notasCobranza) {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(notasCobranza.size());
        List<Long> borrar = new ArrayList<Long>();
        try {
            Calendar calendario = Calendar.getInstance();
            for (Long correlativo : notasCobranza) {
                TbNotaCobranza recibo = tbNotaCobranzaFacadeLocal.find(s, correlativo);
                if (Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO) {
                    PagoRecibo pr = new PagoRecibo();
                    pr.setIdCorr(correlativo);
                    pr.setCodigo(recibo.getNcobCodigo());
                    pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getNcobSerie(), recibo.getNcobCodigo(), recibo.getNcobVerificacion()));
                    pr.setIdTipoPagoT(pagoRecibo.getIdTipoPagoT());
                    pr.setMontoEntregado(pagoRecibo.getMontoEntregado());
                    //pr.setTotalAPagar(recibo.getTotalPendiente());
                    pr.setTotalAPagar((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(recibo.getTotalPendiente(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : recibo.getTotalPendiente());
                    pr.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
                    pr.setMontoVuelto(pagoRecibo.getMontoVuelto());
                    pr.setSerie(recibo.getNcobSerie());
                    pr.setVerficacion(recibo.getNcobVerificacion());
                    pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
                    calendario.setTime(recibo.getFechaEmision());
                    pr.setPeriodoAnio(calendario.get(Calendar.YEAR));
                    pr.setPeriodoMes(calendario.get(Calendar.MONTH));
                    pr.setNum_inscripcion(recibo.getNumInscripcion());
                    pr.setNumOperacionPos(pagoRecibo.getNumOperacionPos());
                    pr.setTbCheque(pagoRecibo.getTbCheque());
                    pr.setIdMedioPagoT(Parametro.idMedioPagoT_VENTANILLA.getInteger());
                    lista.add(pr);
                    borrar.add(correlativo);
                }
            }
            notasCobranza.remove(borrar);
        } finally {
        }
        return lista;
    }

    // USADO PARA PAGO POR VENTANILLA PARA NOTA DE COBRANZA CON SALDO A FAVOR
    public List<PagoRecibo> getListaParaAplicarNotasCobranza(Session s, PagoRecibo pagoRecibo, List<Long> notasCobranza) {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(notasCobranza.size());
        List<Long> borrar = new ArrayList<Long>();
        try {
            Calendar calendario = Calendar.getInstance();
            for (Long correlativo : notasCobranza) {
                TbNotaCobranza recibo = tbNotaCobranzaFacadeLocal.find(s, correlativo);
                if (Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO) {
                    PagoRecibo pr = new PagoRecibo();
                    pr.setIdCorr(correlativo);
                    pr.setCodigo(recibo.getNcobCodigo());
                    pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getNcobSerie(), recibo.getNcobCodigo(), recibo.getNcobVerificacion()));
                    pr.setIdTipoPagoT(pagoRecibo.getIdTipoPagoT());
                    pr.setMontoEntregado(pagoRecibo.getMontoEntregado());
                    pr.setMontoVuelto(pagoRecibo.getMontoVuelto());
                    pr.setSerie(recibo.getNcobSerie());
                    pr.setVerficacion(recibo.getNcobVerificacion());
                    pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
                    calendario.setTime(recibo.getFechaEmision());
                    pr.setPeriodoAnio(calendario.get(Calendar.YEAR));
                    pr.setPeriodoMes(calendario.get(Calendar.MONTH));
                    pr.setNum_inscripcion(recibo.getNumInscripcion());
                    //pr.setTotalAPagar(recibo.getTotalPendiente());
                    pr.setTotalAPagar((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(recibo.getTotalPendiente().negate(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : recibo.getTotalPendiente().negate());
                    pr.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
                    pr.setNumOperacionPos(pagoRecibo.getNumOperacionPos());
                    pr.setTbCheque(pagoRecibo.getTbCheque());
                    pr.setIdMedioPagoT(Parametro.idMedioPagoT_VENTANILLA.getInteger());
                    lista.add(pr);
                    borrar.add(correlativo);
                }
            }
            notasCobranza.remove(borrar);
        } finally {
        }
        return lista;
    }

    public TbRecaudacionDiaria getTbRecaudacionDiaria_Pago(Session s, TbNota tbNota, TbRecaudador tbRecaudador, PagoRecibo pagoRecibo, Long idCorrTicket) {
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbRecaudador.getTbRecaudadorPK().getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNota.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNota.getNotaCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNota.getNotaSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNota.getNotaVerificacion());
        recaudacionDiaria.setFecha(tbNota.getFechaCancelado());
        recaudacionDiaria.setHora(tbNota.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA.getInt());
        if ((short) Parametro.IdTipoNotaT_CREDITO.getInt() == tbNota.getIdTipoNota()) {
            recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario().negate());
        } else {
            recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario());
        }
        recaudacionDiaria.setNumInscripcion(tbNota.getNumInscripcion());
        if (pagoRecibo != null) {
            recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
            recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
            recaudacionDiaria.setTbTipoPagoRecibo(tbNota.getTbTipoPagoRecibo());
            recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
            recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        }
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        return recaudacionDiaria;
    }

    //USADO PARA PAGO POR VENTANILLA, WEB Y PARA SALDO A FAVOR
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoNotaCredito(Session s, TbNota tbNota, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket) {
//        System.out.println("PAGO_NC: pagoRecibo: " + pagoRecibo.toString());
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNota.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNota.getNotaCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNota.getNotaSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNota.getNotaVerificacion());
        recaudacionDiaria.setFecha(tbNota.getFechaCancelado());
        recaudacionDiaria.setHora(tbNota.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA.getInt());
        if ((short) Parametro.IdTipoNotaT_CREDITO.getInt() == tbNota.getIdTipoNota()) {
            if (pagoRecibo.getIdMedioPagoT().equals(Parametro.idMedioPagoT_VENTANILLA.getInteger())) { // SOLO PAGO POR VENTANILLA
//                System.out.println("aplicacionNC: " + tbNota.getTotalPagoUsuario().negate());                
                recaudacionDiaria.setMontoRecaudado((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(tbNota.getTotalPagoUsuario().negate(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : tbNota.getTotalPagoUsuario().negate());
                recaudacionDiaria.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
            } else { // NULL SI ES POR PAGO ELECTRONICO O SI ES PAGO POR SALDO A FAVOR
//                System.out.println("1");
                recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario().negate());
                recaudacionDiaria.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA Y POR SALDO A FAVOR NO SE REALIZARÁ CON REDONDEO NUEVO
            }
        } else {
            if (pagoRecibo.getIdMedioPagoT().equals(Parametro.idMedioPagoT_VENTANILLA.getInteger())) { // PAGO POR VENTANILLA
//                System.out.println("aplicacionND: " + tbNota.getTotalPagoUsuario());
                recaudacionDiaria.setMontoRecaudado((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? montoTotalAplicandoNuevoRedondeo(tbNota.getTotalPagoUsuario(), pagoRecibo.getMontoRedondeo(), pagoRecibo.getCantidadDocumentosPago()) : tbNota.getTotalPagoUsuario());
                recaudacionDiaria.setMontoRedondeo((Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt() == pagoRecibo.getIdTipoPagoT() || Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) ? this.redondeoDeDocumentoAPagar : BigDecimal.ZERO);
            } else { // NULL SI ES POR PAGO ELECTRONICO O SI ES PAGO POR SALDO A FAVOR
//                System.out.println("2");
                recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario());
                recaudacionDiaria.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA Y POR SALDO A FAVOR NO SE REALIZARÁ CON REDONDEO NUEVO
            }
        }
        recaudacionDiaria.setNumInscripcion(tbNota.getNumInscripcion());
        if (pagoRecibo.getIdMedioPagoT().equals(Parametro.idMedioPagoT_VENTANILLA.getInteger()) || pagoRecibo.getIdMedioPagoT().equals(Parametro.idMedioPagoT_WEB.getInteger())) { // SI NO ES POR WEB            
            recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
            recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
            recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
            recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        }
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        recaudacionDiaria.setTbTipoPagoRecibo(tbNota.getTbTipoPagoRecibo());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbNota.getIdUsuarioPago());
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return recaudacionDiaria;
    }

    //USADO PARA PAGOS POR SALDO A FAVOR, POR VENTANILLA Y WEB
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoNotaDebito(Session s, TbNota tbNota, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket) {
//        System.out.println("PAGO_ND: pagoRecibo: " + pagoRecibo.toString());
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNota.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNota.getNotaCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNota.getNotaSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNota.getNotaVerificacion());
        recaudacionDiaria.setFecha(tbNota.getFechaCancelado());
        recaudacionDiaria.setHora(tbNota.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA.getInt());
        //recaudacionDiaria.setMontoRecaudado(tbNota.getTotalNota());        
        recaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar());
        recaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
        recaudacionDiaria.setNumInscripcion(tbNota.getNumInscripcion());
        recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
        recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        recaudacionDiaria.setTbTipoPagoRecibo(tbNota.getTbTipoPagoRecibo());
        recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbNota.getIdUsuarioPago());
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return recaudacionDiaria;
    }

    //USADO PARA PAGAR POR VENTANILLA, SALDO A FAVOR Y POR WEB
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, TbOficinaRecaudacion tbOficinaRecaudacion, boolean estaEnSaneamiento, Long idCorrTicket, PagoRecibo pagoRecibo, String idCanal) {
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        BigDecimal montoEntregado = pagoRecibo.getMontoEntregado();
        BigDecimal montoVuelto = pagoRecibo.getMontoVuelto();
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        TbRecaudacionDiaria tbRecaudacionDiaria = new TbRecaudacionDiaria();
        tbRecaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        tbRecaudacionDiaria.setDniRecaudador(tbReciboFacturacion.getIdUsuarioPago());
        tbRecaudacionDiaria.setDocumentoCodigo(tbReciboFacturacion.getReccolCodigo());
        tbRecaudacionDiaria.setDocumentoSerie(tbReciboFacturacion.getReccolSerie());
        tbRecaudacionDiaria.setDocumentoVerificacion(tbReciboFacturacion.getReccolVerificacion());
        tbRecaudacionDiaria.setFecha(tbReciboFacturacion.getFechaCancelado());
        tbRecaudacionDiaria.setHora(tbReciboFacturacion.getFechaCancelado());
        tbRecaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        tbRecaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_RF.getInt());
        tbRecaudacionDiaria.setIdCanal(idCanal);
        if (estaEnSaneamiento) {
            tbRecaudacionDiaria.setMontoRecaudado(administrarPagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(s, tbReciboFacturacion.getIdCorrRecfac()).getMontoSaneamiento());
        } else {
            tbRecaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar()); // tbRecaudacionDiaria.setMontoRecaudado(tbReciboFacturacion.getTotalPendiente());        
        }
        tbRecaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
        tbRecaudacionDiaria.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
        tbRecaudacionDiaria.setFlagSaneamiento(estaEnSaneamiento);
        tbRecaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        tbRecaudacionDiaria.setMontoEntregado(montoEntregado);
        tbRecaudacionDiaria.setMontoVuelto(montoVuelto);
        tbRecaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        tbRecaudacionDiaria.setTbTipoPagoRecibo(tbReciboFacturacion.getTbTipoPagoRecibo());
        tbRecaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        tbRecaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbReciboFacturacion.getIdUsuarioPago());
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        tbRecaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return tbRecaudacionDiaria;
    }

    //(COPIADO DE getTbRecaudacionDiaria_PagoReciboFacturacion)
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbOficinaRecaudacion tbOficinaRecaudacion, Long idCorrTicket, PagoRecibo pagoRecibo) {
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        BigDecimal montoEntregado = pagoRecibo.getMontoEntregado();
        BigDecimal montoVuelto = pagoRecibo.getMontoVuelto();
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        TbRecaudacionDiaria tbRecaudacionDiaria = new TbRecaudacionDiaria();
        tbRecaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        tbRecaudacionDiaria.setDniRecaudador(tbReciboColateral.getIdUsuarioPago());
        tbRecaudacionDiaria.setDocumentoCodigo(tbReciboColateral.getReccolCodigo());
        tbRecaudacionDiaria.setDocumentoSerie(tbReciboColateral.getReccolSerie());
        tbRecaudacionDiaria.setDocumentoVerificacion(tbReciboColateral.getReccolVerificacion());
        tbRecaudacionDiaria.setFecha(tbReciboColateral.getFechaCancelado());
        tbRecaudacionDiaria.setHora(tbReciboColateral.getFechaCancelado());
        tbRecaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        tbRecaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_RC.getInt());
        tbRecaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar());
        tbRecaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
        tbRecaudacionDiaria.setNumInscripcion(tbReciboColateral.getNumInscripcion());
        tbRecaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        tbRecaudacionDiaria.setMontoEntregado(montoEntregado);
        tbRecaudacionDiaria.setMontoVuelto(montoVuelto);
        tbRecaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        tbRecaudacionDiaria.setTbTipoPagoRecibo(tbReciboColateral.getTbTipoPagoRecibo());
        tbRecaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        tbRecaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbReciboColateral.getIdUsuarioPago());
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        tbRecaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return tbRecaudacionDiaria;
    }

    //USADO PARA PAGO VENTANILLA, WEB Y SALDO A FAVOR, PARA NOTAS DE COBRANZA POR SALDO PENDIENTE
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoNotaCobranzaPorPagar(Session s, TbNotaCobranza tbNotaCobranza, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket) {
//        System.out.println("PAGO_NCO pagoRecibo: " + pagoRecibo.toString());
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNotaCobranza.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNotaCobranza.getNcobCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNotaCobranza.getNcobSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNotaCobranza.getNcobVerificacion());
        recaudacionDiaria.setFecha(tbNotaCobranza.getFechaCancelado());
        recaudacionDiaria.setHora(tbNotaCobranza.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        if (tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal()) == 0) {
            //recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente());
            recaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar());
        } else {
            //recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente().negate());
            recaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar().negate());
        }

        recaudacionDiaria.setNumInscripcion(tbNotaCobranza.getNumInscripcion());
        if (Parametro.idMedioPagoT_VENTANILLA.getInteger().equals(pagoRecibo.getIdMedioPagoT()) || Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInteger().equals(pagoRecibo.getIdMedioPagoT()) || Parametro.idMedioPagoT_WEB.getInteger().equals(pagoRecibo.getIdMedioPagoT())) {
            recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
            recaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
            recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
//            TbTipoPagoRecibo tbTipoPagoRecibo = (TbTipoPagoRecibo) s.getNamedQuery("TbTipoPagoRecibo.findByIdCorrTipoPagoRecibo")
//                    .setLong("idCorrTipoPagoRecibo", pagoRecibo.getIdTipoPagoT()).uniqueResult();
            recaudacionDiaria.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
            recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
            recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        }

        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbNotaCobranza.getIdUsuarioPago());
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return recaudacionDiaria;
    }

    //USADO PARA LOS TRES MEDIOS DE PAGO PARA NOTAS DE COBRANZA PARA APLICAR
    public TbRecaudacionDiaria getTbRecaudacionDiaria_PagoNotaCobranzaPorAplicar(Session s, TbNotaCobranza tbNotaCobranza, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket) {
//        System.out.println("Pago_NCO pagoRecibo: " + pagoRecibo.toString());
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNotaCobranza.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNotaCobranza.getNcobCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNotaCobranza.getNcobSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNotaCobranza.getNcobVerificacion());
        recaudacionDiaria.setFecha(tbNotaCobranza.getFechaCancelado());
        recaudacionDiaria.setHora(tbNotaCobranza.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        if (tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal()) == 0 || tbNotaCobranza.getIdTipoOrigenNotaCobranzaT().compareTo(Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal()) == 0) {
            if (Parametro.idMedioPagoT_VENTANILLA.getInteger().equals(pagoRecibo.getIdMedioPagoT())) { // ES DIFERENTE DE NULLO SI ES PAGO POR VENTANILLA O SALDO A FAVOR                
                recaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar());
                recaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
            } else {
                recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente());
                recaudacionDiaria.setMontoRedondeo(BigDecimal.ZERO);
            }

        } else {
            if (Parametro.idMedioPagoT_VENTANILLA.getInteger().equals(pagoRecibo.getIdMedioPagoT())) {
                recaudacionDiaria.setMontoRecaudado(pagoRecibo.getTotalAPagar());
                recaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
            } else {
                recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente().negate());
                recaudacionDiaria.setMontoRedondeo(BigDecimal.ZERO);
            }
        }
        recaudacionDiaria.setNumInscripcion(tbNotaCobranza.getNumInscripcion());
        TbTipoPagoRecibo tbTipoPagoRecibo = null;
        if (Parametro.idMedioPagoT_VENTANILLA.getInteger().equals(pagoRecibo.getIdMedioPagoT()) || Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInteger().equals(pagoRecibo.getIdMedioPagoT())) {
            recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
            recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
            recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
            recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
            tbTipoPagoRecibo = new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT());
        } else if (tbNotaCobranza.getIdCorrTipoPagoRecibo() != null) {
            tbTipoPagoRecibo = new TbTipoPagoRecibo(tbNotaCobranza.getIdCorrTipoPagoRecibo());
        }
        recaudacionDiaria.setTbTipoPagoRecibo(tbTipoPagoRecibo);
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbNotaCobranza.getIdUsuarioPago());
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(pagoRecibo.getIdMedioPagoT());
        return recaudacionDiaria;
    }

    @Override
    public void registrarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.persist(oficinaRecaudacion);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(oficinaRecaudacion);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);

        }
    }

    @Override
    public boolean isCajeroCerrado(String dni) throws Exception {
        Session s = null;
        TbCierreCajero cierreCajero;
        boolean boo = false;
        try {
            s = Sesion.getSesionComercial();
            //cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador=? order by o.idCorrCierreOperador desc ").setString(0, dni).setMaxResults(1).uniqueResult();
            //PARA CONTEMPLAR CASO EN QUE RECAUDADOR PUEDE COBRAR EN MAS DE UNA OFICINA POR DÍA
            cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador = ? and o.idCorrOficinaRecaudacion in (select tbOficinaRecaudacion.idCorrOficinaRecaudacion from TbRecaudador as r where tbRecaudadorPK.dniRecaudador = ?) order by o.idCorrCierreOperador desc ").setString(0, dni).setString(1, dni).setMaxResults(1).uniqueResult();
            if (cierreCajero != null) {
                if (new Fecha(Calendar.getInstance().getTime()).getFecha().equals(new Fecha(cierreCajero.getFecha()).getFecha())) {
                    boo = true;
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return boo;
    }

    @Override
    public boolean isCajeroCerradoFecha(String dni_usuario, Date fecha) throws RuntimeException {
        Session s = null;
        boolean boo = false;
        try {
            s = Sesion.getSesionComercial();
            boo = administrarPagosLocal.isCajeroCerradoFecha(s, dni_usuario, fecha);
        } finally {
            Sesion.cerrarSession(s);
        }
        return boo;
    }

    @Override
    public boolean isOficinaCerrada(int oficina, Date fecha) throws RuntimeException {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = administrarPagosLocal.isOficinaCerrada(s, oficina, fecha);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean isOficinaCerrada(String dni) throws Exception {
        Session s = null;
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = null;
        TbOficinaRecaudacion tbOficinaRecaudacion = null;
        TbRecaudador tbRecaudador = null;
        boolean boo = false;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudador = (TbRecaudador) s.getNamedQuery("TbRecaudador.findByDniRecaudador").setString("dniRecaudador", dni).uniqueResult();
            if (tbRecaudador != null) {
                tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
                if (tbOficinaRecaudacion != null) {
                    tbCierreDiarioOficinaRecaudacion = (TbCierreDiarioOficinaRecaudacion) s.createQuery(" from TbCierreDiarioOficinaRecaudacion as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion=? order by o.idCorrCierreOficinaRecaudacion desc").setLong(0, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion()).setMaxResults(1).uniqueResult();
                    if (tbCierreDiarioOficinaRecaudacion != null) {
                        if (new Fecha(Calendar.getInstance().getTime()).getFecha().equals(new Fecha(tbCierreDiarioOficinaRecaudacion.getFecha()).getFecha())) {
                            boo = true;
                        }
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return boo;
    }

    @Override
    public boolean isOficinaCerradaPorSupervisor(String dni) throws Exception {
        Session s = null;
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = null;
        TbOficinaRecaudacion tbOficinaRecaudacion = null;
        TbRecaudador tbRecaudador = null;
        TbSupervisor tbSupervisor = null;
        boolean boo = false;
        try {
            s = Sesion.getSesionComercial();
            //tbRecaudador = (TbRecaudador) s.getNamedQuery("TbRecaudador.findByDniRecaudador").setString("dniRecaudador", dni).uniqueResult();
            tbSupervisor = (TbSupervisor) s.getNamedQuery("TbSupervisor.findByDniSupervisor").setString("dniSupervisor", dni).uniqueResult();

            if (tbRecaudador != null) {
                //tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
                tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
                if (tbOficinaRecaudacion != null) {
                    tbCierreDiarioOficinaRecaudacion = (TbCierreDiarioOficinaRecaudacion) s.createQuery(" from TbCierreDiarioOficinaRecaudacion as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion=? order by o.idCorrCierreOficinaRecaudacion desc").setLong(0, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion()).setMaxResults(1).uniqueResult();
                    if (tbCierreDiarioOficinaRecaudacion != null) {
                        if (new Fecha(Calendar.getInstance().getTime()).getFecha().equals(new Fecha(tbCierreDiarioOficinaRecaudacion.getFecha()).getFecha())) {
                            boo = true;
                        }
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return boo;
    }

    @Override
    public TbOficinaRecaudacion buscarOficinaRecaudacion(Long id_oficina) throws Exception {
        Session s = null;
        TbOficinaRecaudacion oficinaRecaudacion = null;
        try {
            s = Sesion.getSesionComercial();
            oficinaRecaudacion = (TbOficinaRecaudacion) s.get(TbOficinaRecaudacion.class, id_oficina);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return oficinaRecaudacion;
    }

    @Override
    public String isCajaDiaAnteriorCerrada(String dni_usuario) throws Exception {
        Session s = null;
        Date fechaActual = Calendar.getInstance().getTime();
        Calendar fechaActualTmp = Calendar.getInstance();
        Calendar calendarioDiaAnterior = Calendar.getInstance();
        Funciones.setHoraCero(fechaActualTmp);
        calendarioDiaAnterior.add(Calendar.DAY_OF_YEAR, -1);
        Date fechaDiaAnterior = calendarioDiaAnterior.getTime();
        try {
            s = Sesion.getSesionComercial();
            String miFechaActual = new Fecha(fechaActual).getFecha();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dni_usuario);
            if (tbRecaudador == null) {
                return "UD. NO SE ENCUENTRA REGISTRADO COMO RECAUDADOR";
            }
            TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
            if (tbOficinaRecaudacion == null) {
                return "UD. NO SE ENCUENTRA ASIGNADO A UNA OFICINA DE RECAUDACION";
            }
            if (!tbOficinaRecaudacion.getFlagHabilitado()) {
                return "OFICINA DE RECAUDACI&Oacute;N NO SE ENCUENTRA HABILITADA";
            }
            Long idOficinaRecaudacion = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
            TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dni_usuario);
            if (tbCierreCajeroAutorizado != null) {
                Fecha fechaAuto = new Fecha(tbCierreCajeroAutorizado.getFechaAutorizada());
                return "RECAUDADOR: " + dni_usuario + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha();
            }
            TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, idOficinaRecaudacion);
            if (tbCierreOficinaAutorizado != null) {
                Fecha fechaAuto = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
                return "OFICINA DE RECAUDADOR: " + dni_usuario + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha();
            }
            /*Evaluar si tiene depósitos pendientes por efectuar anteriores al día actual*/
            List<RecaudacionDeposito> depositosPendientes = beanBindingRecaudacionDAOLocal.obtenerDepositosPendientesRecaudador(s, dni_usuario);
            if (depositosPendientes != null && !depositosPendientes.isEmpty()) {
                return "RECAUDADOR: " + dni_usuario + " TIENE DEP&Oacute;SITO(S) PENDIENTE(S) DEL(LOS) D&Iacute;A(S) " + concatenaDepositosPendientes(depositosPendientes);
            }

            TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacionHoy = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarTbCierrePorOficinaFecha(s, idOficinaRecaudacion, fechaActual);
            if (tbCierreDiarioOficinaRecaudacionHoy != null) {
                return "NO SE PUEDE RECAUDAR, YA SE REALIZO EL CIERRE DE CAJA DE OFICINA ";
            }

            TbRecaudacionDiaria tbRecaudacionDiaria_Ultima_Oficina = tbRecaudacionDiariaFacadeLocal.buscarUltimaRecaudacionOficinaADia(s, idOficinaRecaudacion, fechaActual);
            if (tbRecaudacionDiaria_Ultima_Oficina != null) {
                Date fechaUltimaRecaudacion_Oficina = tbRecaudacionDiaria_Ultima_Oficina.getFecha();
                String ultimaFechaRecaudacion = new Fecha(fechaUltimaRecaudacion_Oficina).getFecha();
                if (!miFechaActual.equals(ultimaFechaRecaudacion)) {
                    TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarTbCierrePorOficinaFecha(s, idOficinaRecaudacion, fechaUltimaRecaudacion_Oficina);
                    if (tbCierreDiarioOficinaRecaudacion != null) {
                        return "true";
                    } else {
                        Long tmpIdOfi = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
                        String tmpDesOfi = tbOficinaRecaudacion.getDescripcion();
                        return "NO SE HA REALIZADO EL CIERRE DE LA OFICINA " + tmpIdOfi + " - " + tmpDesOfi + " EL DIA " + ultimaFechaRecaudacion;
                    }
                } else {
                    TbRecaudacionDiaria tbRecaudacionDiariaDiaAnterior = (TbRecaudacionDiaria) s.getNamedQuery("TbRecaudacionDiaria.findByFecha_IdCorrOficinaRecaudacion")
                            .setDate("fecha", fechaDiaAnterior)
                            .setLong("idCorrOficinaRecaudacion", idOficinaRecaudacion)
                            .setMaxResults(1).uniqueResult();
                    if (tbRecaudacionDiariaDiaAnterior != null) { //HA RECAUDADO
                        Date fechaRecaudacionDiariaDiaAnterior = tbRecaudacionDiariaDiaAnterior.getFecha();
                        String stringFechaRecaudacionDiariaDiaAnterior = new Fecha(fechaRecaudacionDiariaDiaAnterior).getFecha();
                        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarTbCierrePorOficinaFecha(s, idOficinaRecaudacion, fechaRecaudacionDiariaDiaAnterior);
                        if (tbCierreDiarioOficinaRecaudacion == null) {
                            Long tmpIdOfi = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
                            String tmpDesOfi = tbOficinaRecaudacion.getDescripcion();
                            return "NO SE HA REALIZADO EL CIERRE DE LA OFICINA " + tmpIdOfi + " - " + tmpDesOfi + " EL DIA " + stringFechaRecaudacionDiariaDiaAnterior;
                        }
                    }
                    return "true";
                }

            } else {
                return "true";//no existe recaudacion en esta oficina
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private String concatenaDepositosPendientes(List<RecaudacionDeposito> depositos) {
        String cadena = "";
        for (RecaudacionDeposito rd : depositos) {
            cadena += (new Fecha(rd.getFecha()).getFecha()) + " - " + rd.getMonto() + ", ";
        }
        cadena = cadena.length() > 0 ? cadena.substring(0, cadena.length() - 2) : cadena;
        return cadena;
    }

    @Override
    public List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> buscarCajerosCerrados(Long idOficina, Date fec) throws Exception {
        Session s = null;
        List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre.getCajeros_CS_CierreTodos").setLong(0, idOficina).setString(1, new Fecha(fec).getFecha()).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Long inscripcionOgrupo, int tipoBusqueda) {
        Session s = null;
        List<TableBeanBinding_SuministroReciboFacturacion> tbbsrf = null;
        //TableBeanBinding_SuministroReciboFacturacion tbbsrf = null;
        try {
            s = Sesion.getSesionComercial();
//            verificarUsuarioRecaudador(s);
            tbbsrf = administrarPagosLocal.buscarReciboFacturacion(s, inscripcionOgrupo, tipoBusqueda);
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbbsrf;
    }

    @Override
    public TbReciboFacturacion buscarReciboXFlag(String serie, String codigo, String verfi, int flag) throws Exception {
        Session s = null;
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            tbReciboFacturacion = administrarPagosLocal.buscarReciboXFlag(s, serie, codigo, verfi, flag);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    @Override
    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_SuministroHeader suministroHeader = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            verificarSuministro(tbSuministro);
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            suministroHeader.setDni_cliente(titular.getTbCliente().getTbClientePK().getIdCliente());
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroHeader;
    }

    public void verificarSuministro(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {
        if (tbSuministro == null) {
            throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
        }
        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionAdministrarSuministro("EL SUMINISTRO CON N&Uacute;MERO DE INSCRIPCI&Oacute;N: " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
    }

    public void verificarSuministroaSanear(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {
        if (tbSuministro == null) {
            throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
        }
        if (tbSuministro.getHabilitado()) {
            throw new ExceptionAdministrarSuministro("EL SUMINISTRO CON N&Uacute;MERO DE INSCRIPCI&Oacute;N: " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA HABILITADO");
        }
    }

    @Override
    public ReciboFacturacionSanearCliente buscarReciboFacturacionSanearCliente(Long numInscripcion) throws Exception {
        Session s = null;
        ReciboFacturacionSanearCliente rfsc = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministroaSanear(tbSuministro);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            List<TO_ReciboFacturacion> recibosFacturacionSanearCliente = verificarRecibosFacturacionSanearCliente(s, numInscripcion);
            List<TO_ReciboFacturacion> colateralesSanearCliente;
            colateralesSanearCliente = verificaColaterales(s, numInscripcion);
            if (colateralesSanearCliente != null) {
                recibosFacturacionSanearCliente.addAll(colateralesSanearCliente);
            }

            if (!recibosFacturacionSanearCliente.isEmpty()) {
                rfsc = new ReciboFacturacionSanearCliente();
                rfsc.setListaRecibosFacturacion(recibosFacturacionSanearCliente);
                rfsc.setSuministroHeader(suministroHeader);
                rfsc.setRecibosSaneados(false);
                if (this.administrarPagosLocal.buscarTbPredioDeudasPendientesSanearCliente(s, numInscripcion)) {
                    rfsc.setRecibosSaneados(true);
                }
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return rfsc;
    }

    public List<TO_ReciboFacturacion> verificarRecibosFacturacionSanearCliente(Session s, Long numInscripcion) throws ExceptionAdministrarPagos {

        List<TO_ReciboFacturacion> torfs = new ArrayList<TO_ReciboFacturacion>();

        List<TbReciboFacturacion> recibosFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, numInscripcion);

        String mensaje = "";
        if (!recibosFacturacion.isEmpty()) {
            for (TbReciboFacturacion tbReciboFacturacion : recibosFacturacion) {

                if (tbReciboFacturacion.getFlagJudicial()) {
                    mensaje = "CLIENTE TIENE RECIBO EN PROCESO JUDICIAL, N° DE RECIBO: " + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion();
                }
                if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                    List<TbReclamoDetalleRecibos> trdrs = (List<TbReclamoDetalleRecibos>) tbReciboFacturacion.getTbReclamoDetalleRecibosCollection();

                    if (trdrs.isEmpty()) {
                        mensaje = "CLIENTE TIENE RECIBOS EN RECLAMO PENDIENTE";
                    } else {
                        mensaje = "CLIENTE TIENE UN RECIBO EN RECLAMO PENDIENTE, N° DE RECLAMO: " + trdrs.get(0).getTbReclamo().getIdCorrReclamo();
                    }
                }
                if (tbReciboFacturacion.getFlagEnConvenio()) {
                    if (tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt() || tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                        mensaje = "CLIENTE TIENE RECIBOS EN CONVENIO";
                    }
                }

                if (mensaje.isEmpty()) {
                    if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PENDIENTE.getInt() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt()) {
                        torfs.add(Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, false));
                    }
                }
            }

        } else {
            throw new ExceptionAdministrarPagos("SUMINISTRO NO TIENE RECIBOS DE FACTURACION PARA SANEAR");
        }

        return torfs;
    }

    @Override
    public TO_Respuesta verificarPagarNota(TbNota tbNota, TbSolicitudServicio tbss) throws Exception {
        String mensaje = null;
        TO_Respuesta rptaNota = new TO_Respuesta();
        Session s = null;
        s = Sesion.getSesionComercial();
        boolean esRecibo = false;
        //verificar recibo anterior
        Parametro estadoPagoNota = Parametro.getEstadoPagoN(tbNota.getIdEstadoNotaT());
        int estadoNota = tbNota.getIdEstadoNotaT();
        try {
            if (!tbNota.getFlagSaneado()) {
                if (!tbNota.getFlagJudicial()) {
                    if (!tbNota.getFlagEnConvenio()) {
                        if (!tbNota.getFlagCanceladoAnticipo()) {
                            switch (estadoPagoNota) {
                                case IdEstadoPagoN_RECLAMO:
                                    mensaje = "NOTA SE ENCUENTRA EN RECLAMO";
                                    rptaNota.setId(TO_Respuesta.FRACASO);
                                    rptaNota.setMensaje(mensaje);
                                    break;
                                case IdEstadoPagoN_ANULADO:
                                    mensaje = "NOTA SE ENCUENTRA ANULADA";
                                    rptaNota.setId(TO_Respuesta.FRACASO);
                                    rptaNota.setMensaje(mensaje);
                                    break;
                                case IdEstadoPagoN_EXONERADO:
                                    mensaje = "NOTA EXONERADA DE PAGO";
                                    rptaNota.setId(TO_Respuesta.FRACASO);
                                    rptaNota.setMensaje(mensaje);
                                    break;
                                case IdEstadoPagoN_CANCELADO:
                                    mensaje = "NOTA YA HA SIDO CANCELADA, EL D&Iacute;A " + new Fecha(tbNota.getFechaCancelado()).getFecha();
                                    rptaNota.setId(TO_Respuesta.FRACASO);
                                    rptaNota.setMensaje(mensaje);
                                    break;
                                case IdEstadoPagoN_PENDIENTE:
                                    mensaje = "NOTA PENDIENTE DE PAGO";
                                    TbReciboFacturacion tbRecibodeNotaActual = tbNota.getTbReciboFacturacion();
                                    Long nroReciboAnterior = null;
                                    TbReciboFacturacion tbReciboAnterior = null;
                                    if (tbRecibodeNotaActual != null) {
                                        nroReciboAnterior = administrarPagosLocal.buscarReciboFacturacionAnterior(tbRecibodeNotaActual.getTbSuministro().getNumInscripcion(), tbRecibodeNotaActual.getIdCorrRecfac());
                                        tbReciboAnterior = administrarPagosLocal.buscarReciboFacturacionXIdCorrRecFac(s, nroReciboAnterior);
                                    }

                                    if (tbss != null && tbss.getNumSolicitud() >= 0) {
                                        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo;
                                        tbSeguimientoSolicitudUltimo = bussinessSolicitudesLocal.buscarUltimoSeguimientoSolicitudServicio(tbss.getNumSolicitud());
                                        boolean enRecaudacion = (tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT().compareTo(Parametro.IdArea_RECAUDACION.getVal()) == 0) ? true : false;
                                        if (!enRecaudacion) {
                                            mensaje = "SOLICITUD N° " + tbss.getNumSolicitud() + " NO SE ENCUENTRA EN RECAUDACI&OacuteN";
                                            rptaNota.setId(TO_Respuesta.FRACASO);
                                            rptaNota.setMensaje(mensaje);
                                            break;//jaja yo creo que ni volviendo a nacer lo entenderia
                                        }
                                    }

                                    if (tbReciboAnterior == null) {
                                        Fecha ahora = new Fecha();
                                        int dia_vencimiento = new Fecha(tbNota.getFechaVencimiento()).getAnio() * 365 + new Fecha(tbNota.getFechaVencimiento()).getDiaAnio();
                                        int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                                        if (dia_vencimiento < dia_actual) {
                                            //    mensaje = "LA NOTA HA VENCIDO, SE GENERAR&Aacute UN CARGO POR INTERES DE MORA EN SGTE. RECIBO";
                                            mensaje = "NOTA PENDIENTE DE PAGO"; //no sta generando mora al pagar
                                            rptaNota.setMensaje(mensaje);
                                            rptaNota.setId(TO_Respuesta.EXITO);
                                        } else {
                                            mensaje = "NOTA PENDIENTE DE PAGO";
                                            rptaNota.setMensaje(mensaje);
                                            rptaNota.setId(TO_Respuesta.EXITO);
                                        }
                                    } else {
                                        rptaNota = verificarReciboAnterior(tbReciboAnterior, esRecibo);
                                    }
                                    break;
                                default:
                                    mensaje = "ERROR... ESTADO DE NOTA INESPERADO";
                                    rptaNota.setMensaje(mensaje);
                                    rptaNota.setId(TO_Respuesta.FRACASO);
                            }
                        } else {
                            mensaje = "NOTA HA SIDO CANCELADA POR ANTICIPO " + ((estadoNota == Parametro.IdEstadoPagoN_CANCELADO.getInt()) ? "" : "... ESTADO DIFERENTE A CANCELADO");
                            rptaNota.setMensaje(mensaje);
                            rptaNota.setId(TO_Respuesta.FRACASO);
                        }
                    } else {
                        mensaje = "NO SE PUEDE PAGAR NOTA. NOTA " + ((estadoNota == Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.getInt()) ? "(EN PAGO PARCIAL EN CONVENIO)" : (estadoNota == Parametro.IdEstadoPagoN_PENDIENTE_CONVENIO.getInt()) ? "(PENDIENTE EN CONVENIO)" : (estadoNota == Parametro.IdEstadoPagoN_PAGO_TOTAL_CONVENIO.getInt()) ? "EN PAGO TOTAL EN CONVENIO" : " ESTADO DE NOTA DIFERENTE AL ESPERADO");
                        rptaNota.setMensaje(mensaje);
                        rptaNota.setId(TO_Respuesta.FRACASO);
                    }
                } else {
                    mensaje = "NO SE PUEDE PAGAR NOTA, NOTA SE ENCUENTRA EN PROCESO JUDICIAL";
                    rptaNota.setMensaje(mensaje);
                    rptaNota.setId(TO_Respuesta.FRACASO);
                }
            } else {
                mensaje = (estadoNota == Parametro.IdEstadoPagoN_PENDIENTE.getInt()) ? "NO SE PUEDE PAGAR NOTA POR ENCONTRARSE EN SANEAMIENTO" : ((estadoNota == Parametro.IdEstadoPagoN_CANCELADO.getInt()) ? "NOTA EN SANEAMIENTO CANCELADA" : "NOTA EN SANEAMIENTO CON ESTADO DE RECIBO DIFERENTE A: " + Parametro.getEstadoPagoN((short) Parametro.IdEstadoPagoN_PENDIENTE.getInt()).getDescripcion() + " y " + Parametro.getEstadoPagoN((short) Parametro.IdEstadoPagoN_CANCELADO.getInt()).getDescripcion());
                rptaNota.setMensaje(mensaje);
                rptaNota.setId(TO_Respuesta.FRACASO);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rptaNota;
    }

    public List<TO_ReciboFacturacion> verificaColaterales(Session s, Long numInscripcion) throws Exception {
        ArrayList<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>();
        List<TbReciboColateral> reciboColateral = administrarPagosLocal.buscarReciboColateral(s, numInscripcion);
        String mensaje = "";
        for (TbReciboColateral rC : reciboColateral) {
            if (rC.getFlagEnConvenio()) {
                if (rC.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt() || rC.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                    mensaje = "CLIENTE TIENE RECIBOS EN CONVENIO";
                }
            }

            if (mensaje.isEmpty())//&& rC.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getInt()) {
            {
                if (rC.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PENDIENTE.getInt() || rC.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt() || rC.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt() || rC.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt() || rC.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                    lista.add(Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(rC));
                }
            }
        }
        return lista;
    }

    public void verificarNotaSanearCliente(TbNota tbNota) throws ExceptionAdministrarPagos {
        String mensaje = "";
        if (tbNota != null) {
            if (tbNota.getFlagJudicial()) {
                mensaje = "CLIENTE TIENE NOTA EN PROCESO JUDICIAL, N° DE NOTA: " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion();
            }
            if (tbNota.getFlagEnConvenio()) {
                List<TbConvenioRecibos> tcrs = (List<TbConvenioRecibos>) tbNota.getTbConvenioRecibosCollection();
                if (tcrs.isEmpty()) {
                    mensaje = "CLIENTE TIENE NOTAS EN CONVENIO";
                } else {
                    mensaje = "CLIENTE TIENE NOTAS EN CONVENIO, N° DE CONVENIO: " + tcrs.get(0).getTbConvenio().getIdCorrConvenios();
                }
            }
            if (tbNota.getIdEstadoNotaT() == Parametro.IdEstadoPagoN_CANCELADO.getInt()) {
                mensaje = "CLIENTE TIENE NOTA QUE SE ENCUENTRA CANCELADA, N° DE NOTA: " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion();
            }
            if (tbNota.getFlagSaneado()) {
                mensaje = "CLIENTE TIENE NOTA QUE SE ENCUENTRA SANEADA, N° DE NOTA: " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion();
            }
            if (!mensaje.isEmpty()) {
                throw new ExceptionAdministrarPagos(mensaje);
            }

        }
    }

    @Override
    public List<Long> guardarReciboFacturacionSanearCliente(Long numInscripcion, String numResolucion, Double montoTotal, Date fechaResolucion) throws Exception {
        Session s = null;
        List<Long> listaNumCodigoNotas = new ArrayList<Long>(1);
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministroaSanear(tbSuministro);
            TbPredioDeudasPendientes pendientes = new TbPredioDeudasPendientes();
            pendientes.setTbPredio(tbSuministro.getTbPredio());
            pendientes.setNumInscripcion(numInscripcion);
            pendientes.setIdTipoDocumentoT(tbSuministro.getTbPredio().getTbPredioTitular().getIdTipoDocumentoT());
            pendientes.setIdUsuario(tbSuministro.getTbPredio().getTbPredioTitular().getIdCliente());
            pendientes.setFechaRegistroDeuda(new Fecha().getDate());
            pendientes.setNumResolucion(numResolucion);
            pendientes.setMontoDeudaOriginal(BigDecimal.valueOf(montoTotal));
            pendientes.setMontoDeuda(BigDecimal.valueOf(montoTotal));
            pendientes.setFlagActiva(true);
            pendientes.setIdEstadoDeudaT(Parametro.IdEstadoDeuda_GENERADA.getVal());
            pendientes.setFechaResolucion(fechaResolucion);
            pendientes.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            pendientes.setIdProvincia(tbSuministro.getIdProvincia());
            pendientes.setIdDistrito(tbSuministro.getIdDistrito());

            List<TbPredioDeudasPendientesRecibos> tpdprs = new ArrayList<TbPredioDeudasPendientesRecibos>();
            List<TO_ReciboFacturacion> recibosFacturacionSanearCliente = verificarRecibosFacturacionSanearCliente(s, numInscripcion);
            for (TO_ReciboFacturacion tpdpr : recibosFacturacionSanearCliente) {
                TbPredioDeudasPendientesRecibos recibos = new TbPredioDeudasPendientesRecibos();
                TbNota reciboNota = administrarPagosLocal.buscarReciboNota(s, tpdpr.getNumSerieNota(), tpdpr.getNumCodigoNota(), tpdpr.getNumVerificacionNota());
                if (reciboNota == null) {
                    recibos.setMontoSaneamiento(tpdpr.getMontoPendiente());
                    recibos.setTbNota(null);
                } else {
                    recibos.setMontoSaneamiento(reciboNota.getMontoPendiente());
                    recibos.setTbNota(reciboNota);
                }
                TbReciboFacturacion reciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, tpdpr.getNumSerie(), tpdpr.getNumCodigo(), tpdpr.getNumVerificacion());
                recibos.setTbReciboFacturacion(reciboFacturacion);
                tpdprs.add(recibos);
            }
            listaNumCodigoNotas = administrarPagosLocal.guardarReciboFacturacionSanearCliente(s, pendientes, tpdprs);

        } finally {
            Sesion.cerrarSession(s);
        }
        return listaNumCodigoNotas;
    }

    @Override
    public TO_Respuesta verificarPagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        Session s = null;
        TO_Respuesta rptaRecibo = new TO_Respuesta();
        boolean esRecibo = true;
        int idEstadoRecibo = tbReciboFacturacion.getIdEstadoReciboT();
        rptaRecibo.setId(2);
        String mje;
        Parametro miParam;
        ///***************************
        try {
            s = Sesion.getSesionComercial();
            if (!tbReciboFacturacion.getTbSuministro().getHabilitado() && !tbReciboFacturacion.getFlagSaneado()) {
                mje = ("NO SE PUEDE PAGAR RECIBO, EL SUMINISTRO N° " + tbReciboFacturacion.getTbSuministro().getNumInscripcion() + " ASOCIADO AL RECIBO ESTA ANULADO.");
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (tbReciboFacturacion.getFlagSaneado()) {
                mje = (idEstadoRecibo == Parametro.IdEstadoPagoRF_PENDIENTE.getInt()) ? "NO SE PUEDE PAGAR RECIBO POR ENCONTRARSE EN SANEAMIENTO" : ((idEstadoRecibo == Parametro.IdEstadoPagoRF_CANCELADO.getInt()) ? "RECIBO EN SANEAMIENTO CANCELADO" : "RECIBO EN SANEAMIENTO CON ESTADO DE RECIBO DIFERENTE A 1 Y 2");
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (tbReciboFacturacion.getFlagJudicial()) {
                mje = ("NO SE PUEDE PAGAR RECIBO, POR ENCONTRARSE EN PROCESO JUDICIAL");
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (tbReciboFacturacion.getFlagAfectadoNota()) {
                String codigoReciboNota = getCodigoReciboNotaXIdCorrNota(tbReciboFacturacion.getTbNota() == null ? 0 : tbReciboFacturacion.getTbNota().getIdCorrTbNota());
                if (idEstadoRecibo == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt()) {
                    mje = "NO SE PUEDE PAGAR RECIBO. NOTA DE CREDITO N&deg; " + (codigoReciboNota == null ? "-VALOR NULO PARA RECIBO NOTA-" : codigoReciboNota);
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);
                } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()) {
                    mje = "NO SE PUEDE PAGAR RECIBO. NOTA DE DEBITO N&deg; " + (codigoReciboNota == null ? "-VALOR NULO PARA RECIBO NOTA-" : codigoReciboNota);
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);
                } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_CREDITO.getInt()) {
                    mje = "RECIBO PAGADO CON NOTA DE CREDITO N&deg; " + (codigoReciboNota == null ? "-VALOR NULO PARA RECIBO NOTA-" : codigoReciboNota);
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);

                } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_DEBITO.getInt()) {
                    mje = "RECIBO PAGADO CON NOTA DE DEBITO N&deg; " + (codigoReciboNota == null ? "-VALOR NULO PARA RECIBO NOTA-" : codigoReciboNota);
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);
                } else {
                    mje = "CASO INDEFINIDO. FLAG AFECTADO NOTA ACTIVADO, ESTADO DE RECIBO INESPERADO";
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);
                }
            } else if (tbReciboFacturacion.getFlagEnConvenio()) {
                miParam = Parametro.getEstadoPagoRF((short) idEstadoRecibo);
                mje = "NO SE PUEDE PAGAR RECIBO. RECIBO ESTÁ EN CONVENIO " + "(" + miParam.getDescripcion() + ")";
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_PENDIENTE.getInt()) {
                // List<String> codigoEstadoRecAnt = administrarPagosLocalbuscarReciboFacturacionAnterior(tbReciboFacturacion.getTbSuministro().getNumInscripcion(), tbReciboFacturacion.getIdCorrRecfac());
                Long nroRecibo = administrarPagosLocal.buscarReciboFacturacionAnterior(tbReciboFacturacion.getTbSuministro().getNumInscripcion(), tbReciboFacturacion.getIdCorrRecfac());

                TbReciboFacturacion tbReciboAnterior = administrarPagosLocal.buscarReciboFacturacionXIdCorrRecFac(s, nroRecibo);
                if (tbReciboAnterior == null) {
                    Fecha ahora = new Fecha();
                    int dia_vencimiento = new Fecha(tbReciboFacturacion.getFechaVencimiento()).getAnio() * 365 + new Fecha(tbReciboFacturacion.getFechaVencimiento()).getDiaAnio();
                    int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();

//                        if (dia_vencimiento < dia_actual) {
//                            //mje = "EL RECIBO DE FACTURACI&Oacute;N HA VENCIDO, SE GENERARA UN CARGO POR INTERES DE MORA EN SGTE. RECIBO";
//                            mje = "RECIBO DE FACTURACI&Oacute;N PENDIENTE DE PAGO";//no genera mora si no es el ultimo recibo pendiente
//                            rptaRecibo.setMensaje(mje);
//                            rptaRecibo.setId(TO_Respuesta.EXITO);
//                        } else {
//                            mje = "RECIBO DE FACTURACI&Oacute;N PENDIENTE DE PAGO";
//                            rptaRecibo.setMensaje(mje);
//                            rptaRecibo.setId(TO_Respuesta.EXITO);
//                        }
                    rptaRecibo = verificarCuotaConvenioReciboFacturacionAPagar(tbReciboFacturacion.getIdCorrRecfac(), s); // VERIFICO SI RECIBO TIENE CUOTA DE CONVENIO ANULADO.

                } else {
                    rptaRecibo = verificarCuotaConvenioReciboFacturacionAPagar(tbReciboFacturacion.getIdCorrRecfac(), s); // VERIFICO SI RECIBO TIENE CUOTA DE CONVENIO ANULADO.
                    if (rptaRecibo.getId() == TO_Respuesta.EXITO) { //SI RECIBO NO TIENE CUOTA DE CONVENIO ANULADO ENTONCES VERIFICO SU RECIBO ANTERIOR.
                        rptaRecibo = verificarReciboAnterior(tbReciboAnterior, esRecibo);
                    }
                }

            } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_ANULADO.getInt() || idEstadoRecibo == Parametro.IdEstadoPagoRF_EXONERADO.getInt() || idEstadoRecibo == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                miParam = Parametro.getEstadoPagoRF((short) idEstadoRecibo);
                mje = "NO SE PUEDE PAGAR RECIBO. RECIBO ESTA " + miParam.getDescripcion();
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_CANCELADO.getInt() || idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_TOTAL_CONVENIO.getInt() || idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_CREDITO.getInt() || idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_DEBITO.getInt()) {
                String fechaCancelado = tbReciboFacturacion.getFechaCancelado() == null ? " -NO ESPECIFICADO-" : new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha();
                String modoPago = (idEstadoRecibo == Parametro.IdEstadoPagoRF_CANCELADO.getInt() ? "" : (idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_TOTAL_CONVENIO.getInt() ? "PAGO TOTAL EN CONVENIO" : (idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_CREDITO.getInt() ? "PAGO CON NOTA DE CREDITO" : "PAGO CON NOTA DE DEBITO")));
                mje = "EL RECIBO DE FACTURACI&Oacute;N YA HA SIDO PAGADO EL D&Iacute;A " + fechaCancelado + (("".equals(modoPago)) ? modoPago : (", MEDIANTE " + modoPago));
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (idEstadoRecibo == Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt()) {
                mje = "RECIBO SE ENCUENTRA EN PAGO PARCIAL EN CONVENIO";
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else {
                mje = "CASO INDEFINIDO. VERIFIQUE LOS FLAGS Y ESTADOS DEL RECIBO DE TABLA RECIBO DE FACTURACION";
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        //***************************
        return rptaRecibo;
    }

    public TO_Respuesta verificarCuotaConvenioReciboFacturacionAPagar(Long idCorrRecfac, Session s) {
        TO_Respuesta rptaRecibo = new TO_Respuesta();
        List<TbReciboFacturacionCargos> lista = tbReciboFacturacionCargosFacadeLocal.buscarTbReciboFacturacionCargos(s, idCorrRecfac);
        boolean hayCuotaDeConvenioAnulado = false;
        String mensaje = "RECIBO DE FACTURACI&Oacute;N PENDIENTE DE PAGO";
        if (lista != null && !lista.isEmpty()) {
            for (TbReciboFacturacionCargos temp : lista) {
                if (temp.getIdCorrConvenios() != null) {
                    TbConvenio tbConvenio = (TbConvenio) s.getNamedQuery("TbConvenio.findByIdCorrConvenios").setLong("idCorrConvenios", temp.getIdCorrConvenios()).uniqueResult();
                    if (tbConvenio != null && tbConvenio.getIdEstadoConvenioT().equals(Parametro.IdEstadoConvenio_ANULADO.getVal())) {
                        mensaje = "NO SE PUEDE PAGAR RECIBO. RECIBO CUENTA CON UNA CUOTA DE CONVENIO ANULADO";
                        hayCuotaDeConvenioAnulado = Boolean.TRUE;
                        break;
                    }
                }
            }
        }
        if (hayCuotaDeConvenioAnulado) {
            rptaRecibo.setId(TO_Respuesta.FRACASO);
            rptaRecibo.setMensaje(mensaje);
        } else {
            rptaRecibo.setId(TO_Respuesta.EXITO);
            rptaRecibo.setMensaje(mensaje);
        }
        return rptaRecibo;
    }

    public TO_Respuesta verificarReciboAnterior(TbReciboFacturacion tbReciboAnterior, boolean recibo) {
        TO_Respuesta rptaRecibo = null;
        rptaRecibo = new TO_Respuesta();
        String mje, descripcion;
        descripcion = (recibo) ? "RECIBO DE FACTURACI&Oacute;N" : "NOTA";

        int estadoRecAnt = tbReciboAnterior.getIdEstadoReciboT();
        String codigoRecAnt = tbReciboAnterior.getReccolSerie() + "-" + tbReciboAnterior.getReccolCodigo() + "-" + tbReciboAnterior.getReccolVerificacion();
        if (!tbReciboAnterior.getFlagJudicial() && !tbReciboAnterior.getFlagSaneado()) {
            if (estadoRecAnt == Parametro.IdEstadoPagoRF_PENDIENTE.getInt() || estadoRecAnt == Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                mje = "NO SE PUEDE CANCELAR " + descripcion + ", EL RECIBO ANTERIOR N&deg;" + codigoRecAnt + " AUN ESTA PENDIENTE DE PAGO";
                rptaRecibo.setMensaje(mje);
                rptaRecibo.setId(TO_Respuesta.FRACASO);
            } else if (estadoRecAnt == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt() || estadoRecAnt == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()) {

                TbNota notaReciboAnt = tbReciboAnterior.getTbNota();
                if (notaReciboAnt != null) {
                    int estadoNotaAnt = notaReciboAnt.getIdEstadoNotaT();
                    String nroNotaAnt = notaReciboAnt.getNotaSerie() + "-" + notaReciboAnt.getNotaCodigo() + "-" + notaReciboAnt.getNotaVerificacion();
                    if (!notaReciboAnt.getFlagJudicial() && !notaReciboAnt.getFlagSaneado() && !notaReciboAnt.getFlagEnConvenio()) {
                        if (estadoNotaAnt == Parametro.IdEstadoPagoRF_PENDIENTE.getInt() || estadoNotaAnt == Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                            mje = "NO SE PUEDE CANCELAR " + descripcion + ", NOTA N&deg;" + nroNotaAnt + " DEL RECIBO ANTERIOR N&deg;" + codigoRecAnt + " AUN ESTA PENDIENTE DE PAGO";
                            rptaRecibo.setMensaje(mje);
                            rptaRecibo.setId(TO_Respuesta.FRACASO);
                        } else {
                            mje = "ERROR: NO SE PUEDE CANCELAR " + descripcion + ", NOTA N&deg;" + nroNotaAnt + " DEL RECIBO ANTERIOR N&deg;" + codigoRecAnt + " TIENE FLAG DIFERENTE AL ESPERADO";
                            rptaRecibo.setMensaje(mje);
                            rptaRecibo.setId(TO_Respuesta.FRACASO);
                        }
                    } else {// si nota anterior esta en judicial o saneada usuario puede cancelar el recibo actual
                        mje = descripcion + " PENDIENTE DE PAGO";
                        rptaRecibo.setMensaje(mje);
                        rptaRecibo.setId(TO_Respuesta.EXITO);
                    }
                } else {
                    mje = "ERROR: NO SE PUEDE CANCELAR" + descripcion + ", NOTA DE DE RECIBO ANTERIOR NO SE ENCUENTRA REGISTRADA" + codigoRecAnt;
                    rptaRecibo.setMensaje(mje);
                    rptaRecibo.setId(TO_Respuesta.FRACASO);
                }
            }
        } else {
            mje = descripcion + "PENDIENTE DE PAGO";
            rptaRecibo.setMensaje(mje);
            rptaRecibo.setId(TO_Respuesta.EXITO);
        }
        return rptaRecibo;
    }

    @Override
    public TO_Respuesta verificarPagarReciboColateral(TbReciboColateral tbReciboColateral, TbSolicitudServicio tbss) throws Exception {
        TO_Respuesta rptaColateral = new TO_Respuesta();
        short estadoRecibo = (short) tbReciboColateral.getIdEstadoReciboT();
        String mensaje;

        if (estadoRecibo == Parametro.IdEstadoPagoRC_PENDIENTE.getInt()) {
            Date hoy = Calendar.getInstance().getTime();
            if (Fecha.getDiff(hoy, tbReciboColateral.getFechaVencimiento(), Fecha.CHAR_DAY) > 0) {
                mensaje = "RECIBO COLATERAL VENCIDO EL " + tbReciboColateral.getFechaVencimiento();
                rptaColateral.setMensaje(mensaje);
                rptaColateral.setId(TO_Respuesta.FRACASO);
            } else {

                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo;
                tbSeguimientoSolicitudUltimo = bussinessSolicitudesLocal.buscarUltimoSeguimientoSolicitudServicio(tbReciboColateral.getTbSolicitudServicio().getNumSolicitud());

                if (tbSeguimientoSolicitudUltimo != null) {
                    boolean enRecaudacion = (tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT().compareTo(Parametro.IdArea_RECAUDACION.getVal()) == 0) ? true : false;
                    if (!enRecaudacion) {
                        mensaje = "SOLICITUD ASOCIADA N° " + tbss.getNumSolicitud() + " NO SE ENCUENTRA EN RECAUDACI&OacuteN";
                        rptaColateral.setId(TO_Respuesta.FRACASO);
                        rptaColateral.setMensaje(mensaje);
                    } else {
                        mensaje = "RECIBO COLATERAL PENDIENTE DE PAGO";
                        rptaColateral.setMensaje(mensaje);
                        rptaColateral.setId(TO_Respuesta.EXITO);
                    }
                } else {
                    mensaje = "RECIBO COLATERAL PENDIENTE DE PAGO";
                    rptaColateral.setMensaje(mensaje);
                    rptaColateral.setId(TO_Respuesta.EXITO);
                }
            }
        } else if (estadoRecibo == Parametro.IdEstadoPagoRC_CANCELADO.getInt()) {
            Date fechaCancelado = tbReciboColateral.getFechaCancelado();
            String fecha = "";
            if (fechaCancelado != null) {
                fecha = new Fecha(fechaCancelado).getFecha();
            }
            mensaje = "EL RECIBO COLATERAL YA HA SIDO PAGADO EL D&Iacute;A " + fecha;
            rptaColateral.setMensaje(mensaje);
            rptaColateral.setId(TO_Respuesta.FRACASO);
        } else {
            Parametro estadoPagoRC = Parametro.getEstadoPagoRC(estadoRecibo);
            mensaje = "RECIBO COLATERAL ESTA EN ESTADO " + estadoPagoRC.getDescripcion();
            rptaColateral.setMensaje(mensaje);
            rptaColateral.setId(TO_Respuesta.FRACASO);
        }

        return rptaColateral;
    }

    @Override
    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Long idCorrRecfac) throws Exception {
        Session s = null;
        TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredioDeudasPendientesRecibos = administrarPagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(s, idCorrRecfac);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredioDeudasPendientesRecibos;
    }

    @Override
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(long numInscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingBusquedaAvanzadaRecaudacionDAOLocal.buscarReciboFacturacion_x_numInscripcion(s, numInscripcion, anulados, soloRecibosPendientes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(int opcion, long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingBusquedaAvanzadaRecaudacionDAOLocal.buscarReciboColateralBusquedaAvanzada(s, opcion, numSolicitud, numInscripcion, idTipoDoc, numDoc, nombre, direccion, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(int opcion, long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingBusquedaAvanzadaRecaudacionDAOLocal.buscarNotaPagoBusquedaAvanzada(s, opcion, numSolicitud, numInscripcion, idTipoDoc, numDoc, nombre, direccion, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public TbReciboFacturacion buscarUltimoReciboFacturacionSuministro(long num_inscripcion) throws ExceptionRecaudacion {
        Session s = null;
        TbReciboFacturacion rpta = null;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarPagosLocal.buscarUltimoReciboFacturacionSuministro(s, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    public Long obtenerSecuenciaTbRecaudacionDiaria(Session s) {
        return Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
    }

    @Override
    public Long buscarTbRecaudacionDiariaPorTicket(Long numTicket) throws Exception {
        Session s = null;
        Long idCorrTicket = null;
        try {
            s = Sesion.getSesionComercial();
            idCorrTicket = tbRecaudacionDiariaFacadeLocal.buscarTbRecaudacionDiariaPorTicket(s, numTicket);
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTicket;
    }

    @Override
    public void verificarArchivoBancoHaSidoProcesado(String planillaEntFin, Integer idEntFin) throws Exception {
        Session s = null;
        RecaudacionDiaria recDiaria;
        try {
            s = Sesion.getSesionComercial();
            recDiaria = tbRecaudacionDiariaFacadeLocal.obtenerDatosArchivoBcoProcesado(s, planillaEntFin, idEntFin);
            if (recDiaria != null) {
                throw new ExceptionAdministrarPagos("EL ARCHIVO " + planillaEntFin + ".txt DE " + Parametro.getEntidadFinanciera(idEntFin.toString()).getDescripcion()
                        + " YA HA SIDO PROCESADO EL DIA " + recDiaria.getFecha() + " POR EL RECAUDADOR " + recDiaria.getDniRecaudador());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    /**
     * *
     * Reemplaza al método que existía en las clases implantación a
     * MetodosImportacion.java
     *
     * @param s
     * @param entidadFinanciera
     * @param tbPlanillaBancos
     * @return
     * @throws Exception
     */
    @Override
    public TO_ResultadoArchivoCobradoEntidadFinanciera procesarArchivoEntidadFinanciera(Session s, Parametro entidadFinanciera, TbPlanillaBancos tbPlanillaBancos) throws Exception {
        TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera = null;
        try {
            toResultadoArchivoCobradoEntidadFinanciera = new TO_ResultadoArchivoCobradoEntidadFinanciera();
            List<TbPlanillaBancosDetalle> detallePlanilla = new ArrayList<TbPlanillaBancosDetalle>(tbPlanillaBancos.getTbPlanillaBancosDetalleCollection());
            TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado reciboNoEncontrado;
            for (TbPlanillaBancosDetalle pagoBco : detallePlanilla) {
                List<TbReciboFacturacion> recibosSuministro, recibosAPagar = new ArrayList<TbReciboFacturacion>(), recibosRemove;
                Boolean continuar;
                BigDecimal totalPagado;
                if (!pagoBco.getFlagProcesadoCompleto()) {
                    totalPagado = pagoBco.getMontoActual();
                    reciboNoEncontrado = getReciboNoEncontradoEntidadFinanciera(pagoBco);
                    TbSuministro tbSuministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", pagoBco.getNumInscripcion())).uniqueResult();
                    if (tbSuministro != null) {
                        /*
                         Para procesar los archivos de banco: 
                         1) Pagar los pendientes cuya suma de total pendiente sea igual o menor al total pagado en el banco
                         2) Si no tiene pendientes obtener los 3 ultimos CANCELADOS y detectar pago doble cuya suma de total pendiente sea igual o menor al total pagado
                         3) Otros casos, inconsistencias, informar el monto sobrante (Pagos a cuenta o Anticipos).
                         */
                        recibosSuministro = s.getNamedQuery("TbReciboFacturacion.getRecibosProcEntFinancieras").setLong("numInscripcion", pagoBco.getNumInscripcion())
                                .setInteger("idEstadoReciboT", Parametro.IdEstadoPagoRF_PENDIENTE.getInt()).list();
                        if (recibosSuministro != null && !recibosSuministro.isEmpty()) {
                            totalPagado = filtrarRecibosFacturacionAPagar(totalPagado, recibosSuministro, recibosAPagar, true);
                        }
                        continuar = totalPagado.compareTo(BigDecimal.ZERO) > 0;
                        if (continuar) {
                            recibosSuministro = s.getNamedQuery("TbReciboFacturacion.getUltRecibosXEstSumin").setLong("numInscripcion", pagoBco.getNumInscripcion())
                                    .setInteger("idEstadoReciboT", Parametro.IdEstadoPagoRF_CANCELADO.getInt()).setMaxResults(3).list();/*Los 3 ultmos cancelados*/

                            if (recibosSuministro != null && !recibosSuministro.isEmpty()) {
                                recibosRemove = new ArrayList<TbReciboFacturacion>();
                                for (TbReciboFacturacion rf : recibosSuministro) {
                                    String fechaPagadoEnBancos = new Fecha(pagoBco.getFechaRealPago()).getFecha();
                                    String fechaCancelado = (new Fecha(rf.getFechaCancelado())).getFecha();
                                    TbRecaudacionDiaria recDia = tbRecaudacionDiariaFacadeLocal.buscarTbRecaudacionDiariaPorCodigoRecibo(s, Parametro.IdTipoDocumentoPago_RF.getInt(), rf.getReccolSerie(), rf.getReccolCodigo(), rf.getReccolVerificacion());
                                    if (recDia != null && recDia.getIdEntidadFinanciera() != null && recDia.getIdEntidadFinanciera() == entidadFinanciera.getInt() && fechaCancelado.equals(fechaPagadoEnBancos)) {
                                        //Agregar recibo observado a la lista de recibos no procesados
                                        recibosRemove.add(rf);
                                    }
                                }
                                recibosSuministro.removeAll(recibosRemove);
                                totalPagado = filtrarRecibosFacturacionAPagar(totalPagado, recibosSuministro, recibosAPagar, false);
                            }
                        }
                        if (!recibosAPagar.isEmpty()) {
                            for (TbReciboFacturacion rp : recibosAPagar) {
                                evaluarReciboPagadoEnEntidadFinanciera(s, toResultadoArchivoCobradoEntidadFinanciera, rp, pagoBco);
                            }
                        }
                        if (totalPagado.compareTo(BigDecimal.ZERO) > 0) {
                            reciboNoEncontrado.setMontoRecibo(totalPagado);
                            reciboNoEncontrado.setMotivoObservacion("MONTO NO PROCESADO DE " + totalPagado + ", REGULARIZAR PAGO");
                            toResultadoArchivoCobradoEntidadFinanciera.getListRecibosNoEncontrados().add(reciboNoEncontrado);
                        }
                        /*AGREGAR EN YA PROCESADOS LOS PROCESADOS PARCIALMENTE*/
                        BigDecimal montoParcial = pagoBco.getMontoOriginal().subtract(pagoBco.getMontoActual());
                        if (montoParcial.compareTo(BigDecimal.ZERO) > 0) {
                            TO_ReciboCobradoEntidadFinanciera reciboYaProcesao = getReciboYaProcesadoEntidadFinanciera(pagoBco);
                            reciboYaProcesao.setMotivoObservacion("EL RECIBO YA HA SIDO PROCESADO ANTERIORMENTE. FECHA DE PROCESO: " + new Fecha(pagoBco.getMomentoUltimoProceso()).getFecha() + ".");
                            reciboYaProcesao.setMontoRecibo(montoParcial);
                            toResultadoArchivoCobradoEntidadFinanciera.getListRecibosYaProcesados().add(reciboYaProcesao);
                        }
                    } else {
                        reciboNoEncontrado.setMotivoObservacion("EL SUMINISTRO QUE REALIZO EL PAGO NO EXISTE");
                        toResultadoArchivoCobradoEntidadFinanciera.getListRecibosNoEncontrados().add(reciboNoEncontrado);
                    }
                } else {
                    TO_ReciboCobradoEntidadFinanciera reciboYaProcesao = getReciboYaProcesadoEntidadFinanciera(pagoBco);
                    reciboYaProcesao.setMotivoObservacion("EL RECIBO YA HA SIDO PROCESADO ANTERIORMENTE. FECHA DE PROCESO: " + new Fecha(pagoBco.getMomentoUltimoProceso()).getFecha() + ".");
                    toResultadoArchivoCobradoEntidadFinanciera.getListRecibosYaProcesados().add(reciboYaProcesao);
                }
            }
            /*COMPLETAR RESULTADOS*/
            BigDecimal iPorPagar = BigDecimal.ZERO, iPagosDobles = BigDecimal.ZERO, iNoEncontrados = BigDecimal.ZERO, iYaProcesados = BigDecimal.ZERO, iMontoRedondeo = BigDecimal.ZERO;
            for (TO_ReciboCobradoEntidadFinanciera rs : toResultadoArchivoCobradoEntidadFinanciera.getListRecibosPorPagar()) {
                iPorPagar = iPorPagar.add(rs.getMontoRecibo());
                iMontoRedondeo = iMontoRedondeo.add(rs.getMontoRedondeo() != null ? rs.getMontoRedondeo() : new BigDecimal(0));
            }
            for (TO_ReciboCobradoEntidadFinanciera rs : toResultadoArchivoCobradoEntidadFinanciera.getListRecibosPagosDobles()) {
                iPagosDobles = iPagosDobles.add(rs.getMontoRecibo());
            }
            for (TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado rs : toResultadoArchivoCobradoEntidadFinanciera.getListRecibosNoEncontrados()) {
                iNoEncontrados = iNoEncontrados.add(rs.getMontoRecibo());
            }
            for (TO_ReciboCobradoEntidadFinanciera rs : toResultadoArchivoCobradoEntidadFinanciera.getListRecibosYaProcesados()) {
                iYaProcesados = iYaProcesados.add(rs.getMontoRecibo());
            }
            toResultadoArchivoCobradoEntidadFinanciera.setMontoPorPagar(iPorPagar);
            toResultadoArchivoCobradoEntidadFinanciera.setMontoPagosDobles(iPagosDobles);
            toResultadoArchivoCobradoEntidadFinanciera.setMontoNoEncontrados(iNoEncontrados);
            toResultadoArchivoCobradoEntidadFinanciera.setMontoYaProcesados(iYaProcesados);
            toResultadoArchivoCobradoEntidadFinanciera.setMontoRedondeoNoPagado(iMontoRedondeo);
            toResultadoArchivoCobradoEntidadFinanciera.setTotalPlanilla(iPorPagar.add(iPagosDobles).add(iNoEncontrados).add(iYaProcesados));
        } catch (Exception e) {
            verlog.warn("---------------", e.getMessage());
            throw e;
        }
        return toResultadoArchivoCobradoEntidadFinanciera;
    }

    public TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado getReciboNoEncontradoEntidadFinanciera(TbPlanillaBancosDetalle pagoBco) {
        TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado to_ReciboNoEncontrado = new TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado();
        to_ReciboNoEncontrado.setNumInscripcion(pagoBco.getNumInscripcion());
        to_ReciboNoEncontrado.setFechaPago(new Fecha(pagoBco.getFechaRealPago()).getFecha());
        to_ReciboNoEncontrado.setMontoRecibo(pagoBco.getMontoActual());
        return to_ReciboNoEncontrado;
    }

    public BigDecimal filtrarRecibosFacturacionAPagar(BigDecimal totalPagado, List<TbReciboFacturacion> listaRecibos, List<TbReciboFacturacion> recibosAPagar, Boolean usarRedondeo) {
        boolean flagBuscarRedondeo = false;
        for (TbReciboFacturacion rf : listaRecibos) {
            if (esReciboAPagar(rf, totalPagado)) {//rf.getTotalPendiente <= totalPagado 
                totalPagado = totalPagado.subtract(rf.getTotalPendiente());
                verlog.debug("Se agrego. Total Pagado " + totalPagado);
                recibosAPagar.add(rf);
            } else if (usarRedondeo && ((rf.getTotalPendiente().subtract(totalPagado)).doubleValue() == (0.05))) {//vemos si diferencia es 0.05
                flagBuscarRedondeo = true;
                totalPagado = new BigDecimal(0);
                recibosAPagar.add(rf);
            } else {
                break;
            }
        }
        if (usarRedondeo && flagBuscarRedondeo) {
            for (TbReciboFacturacion recibo : recibosAPagar) {
                if ((recibo.getTotalPendiente().subtract(Funciones.redondeaMonto(recibo.getTotalPendiente()))).doubleValue() == (0.05)) {
                    recibosAPagar.remove(recibo);
                    recibo.setTotalPendiente(Funciones.redondeaMonto(recibo.getTotalPendiente()));
                    recibosAPagar.add(recibo);
                    flagBuscarRedondeo = false;
                    break;
                }
            }
            if (flagBuscarRedondeo && recibosAPagar.size() == 1) {//No se encontró recibo para aplicar redondeo
                TbReciboFacturacion recibo = recibosAPagar.get(0);
                totalPagado = (totalPagado.add(recibo.getTotalPendiente().subtract(new BigDecimal(0.05)))).setScale(2, BigDecimal.ROUND_HALF_UP);
                recibosAPagar.remove(recibo);
            }
        }
        return totalPagado;
    }

    public static Boolean esReciboAPagar(TbReciboFacturacion rf, BigDecimal totalPagado) {
        return (rf.getTotalPendiente().compareTo(totalPagado)) <= 0;
    }

    public void evaluarReciboPagadoEnEntidadFinanciera(Session s, TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera, TbReciboFacturacion tbReciboFacturacion, TbPlanillaBancosDetalle pagoBco) throws Exception {
        Parametro estadoReciboFacturacion = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
        TO_ReciboCobradoEntidadFinanciera reciboEvaluar = getReciboCobradoEntidadFinanciera(tbReciboFacturacion, pagoBco);
        BigDecimal total = BigDecimal.ZERO;
        Query query = s.createSQLQuery("SELECT total_pendiente FROM tb_recibo_facturacion WHERE id_corr_recfac = ?").setParameter(0, reciboEvaluar.getIdCorrRecFac());
        if (query.uniqueResult() != null) {
            total = (BigDecimal) (query.uniqueResult());
        }
        switch (estadoReciboFacturacion) {
            case IdEstadoPagoRF_PENDIENTE://pendiente de pago
                //Agregar recibo a lista de recibos por pagar
                //Verificamos si hay redondeo
                if (total.subtract(reciboEvaluar.getMontoRecibo()).doubleValue() == (0.05)) {
                    reciboEvaluar.setMontoRedondeo(new BigDecimal(-0.05));
                }
                toResultadoArchivoCobradoEntidadFinanciera.getListRecibosPorPagar().add(reciboEvaluar);
                break;
            case IdEstadoPagoRF_CANCELADO://recibo pagado
                if (tbReciboFacturacion.getTbTipoPagoRecibo() != null) {
                    String fechaCancelado = (new Fecha(tbReciboFacturacion.getFechaCancelado())).getFecha();
                    reciboEvaluar.setMotivoObservacion("EL RECIBO YA HA SIDO CANCELADO EL " + fechaCancelado + ". MODALIDAD DE PAGO: " + tbReciboFacturacion.getTbTipoPagoRecibo().getDescripcion());
                    //Agregar recibo pago doble a lista de recibos pagos dobles
                    toResultadoArchivoCobradoEntidadFinanciera.getListRecibosPagosDobles().add(reciboEvaluar);
                }
                break;
            default:
                //Agregar recibo rechazado a la lista de recibos no procesados
                reciboEvaluar.setMotivoObservacion("ESTADO DEL RECIBO: " + estadoReciboFacturacion.getDescripcion());
                toResultadoArchivoCobradoEntidadFinanciera.getListRecibosYaProcesados().add(reciboEvaluar);
                break;
        }
    }

    public TO_ReciboCobradoEntidadFinanciera getReciboCobradoEntidadFinanciera(TbReciboFacturacion tbReciboFacturacion, TbPlanillaBancosDetalle pagoBco) {
        TO_ReciboCobradoEntidadFinanciera to_ReciboCobradoEntidadFinanciera = new TO_ReciboCobradoEntidadFinanciera();
        to_ReciboCobradoEntidadFinanciera.setPeriodo(String.format("%02d", tbReciboFacturacion.getMesFacturacion()) + "/" + tbReciboFacturacion.getAnioFacturacion());
        to_ReciboCobradoEntidadFinanciera.setCodRecibo(tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion());
        to_ReciboCobradoEntidadFinanciera.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
        to_ReciboCobradoEntidadFinanciera.setNumInscripcion(pagoBco.getNumInscripcion());
        to_ReciboCobradoEntidadFinanciera.setFechaPago(new Fecha(pagoBco.getFechaRealPago()).getFecha());
        to_ReciboCobradoEntidadFinanciera.setMontoRecibo(tbReciboFacturacion.getTotalPendiente());
        to_ReciboCobradoEntidadFinanciera.setFechaVencimiento(new Fecha(tbReciboFacturacion.getFechaVencimiento()).getFecha());
        return to_ReciboCobradoEntidadFinanciera;
    }

    public TO_ReciboCobradoEntidadFinanciera getReciboYaProcesadoEntidadFinanciera(TbPlanillaBancosDetalle pagoBco) {
        TO_ReciboCobradoEntidadFinanciera to_ReciboCobradoEntidadFinanciera = new TO_ReciboCobradoEntidadFinanciera();
        to_ReciboCobradoEntidadFinanciera.setNumInscripcion(pagoBco.getNumInscripcion());
        to_ReciboCobradoEntidadFinanciera.setFechaPago(new Fecha(pagoBco.getFechaRealPago()).getFecha());
        to_ReciboCobradoEntidadFinanciera.setMontoRecibo(pagoBco.getMontoOriginal());
        to_ReciboCobradoEntidadFinanciera.setFechaVencimiento(new Fecha(pagoBco.getMomentoUltimoProceso()).getFecha());
        return to_ReciboCobradoEntidadFinanciera;
    }

    public void generarAccionReaperturasPagoCuotaInicial(Session s, TbNota tbNota, String idUsuarioRegistro) throws Exception {
        List<TbConvenioRecibos> colConvenio;
        TbConvenio tbConvenio;
        TbReciboColateral tbReciboColateral;
        Calendar fecConv = new GregorianCalendar();
        Calendar fecCol = new GregorianCalendar();
        TbSolicitudServicio tbSolicitud;
        if (tbNota.getNumInscripcion() != null) {
            for (TbNotaDetalleCargos dnc : tbNota.getTbNotaDetalleCargosCollection()) {
                tbConvenio = dnc.getTbConvenio();
                if (tbConvenio != null && dnc.getNumCuota() == 0) {
                    fecConv.setTime(tbConvenio.getFechaCelebracion());
                    colConvenio = s.createCriteria(TbConvenioRecibos.class).add(Restrictions.eq("tbConvenio", tbConvenio)).add(Restrictions.isNotNull("tbReciboColateral")).list();
                    if (colConvenio != null && !colConvenio.isEmpty()) {
                        for (TbConvenioRecibos cr : colConvenio) {
                            tbReciboColateral = cr.getTbReciboColateral();
                            if (tbReciboColateral != null) {
                                fecCol.setTime(tbReciboColateral.getFechaEmision());
                                if (Fecha.fechasIguales(fecConv, fecCol)) {
                                    tbSolicitud = tbReciboColateral.getTbSolicitudServicio();
                                    registrarAccionReapertura_SS(s, tbSolicitud, idUsuarioRegistro);
                                    administrarPagosLocal.registrarSolicitudCorteAguaPeticion(s, tbSolicitud);
                                }
                            }
                        }
                    }
                    break;
                }
            }
        }
    }

    @Override
    public TbPlanillaBancos obtenerPlanillaBcoProcesado(Session s, String planillaEntFin, String idEntFin) throws Exception {
        TbPlanillaBancos planillaBco = tbPlanillaBancosFacadeLocal.buscarXIdEntFinAndNombre(s, idEntFin, planillaEntFin);
        return planillaBco;
    }

    @Override
    public TbNota buscarNotaXIdCorrTbNota(long idCorrTbNota) throws ExceptionRecaudacion {
        TbNota tbNota = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbNota = this.administrarPagosLocal.buscarNotaXIdCorrTbNota(s, idCorrTbNota);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbNota;
    }

    @Override
    public DatosTicketPago buscarTicketPago(Integer idTipoBusqueda, Long idCorrTicket, String numDocumento) throws Exception {
        DatosTicketPago ticket = null;
        Session s = null;
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        String busqueda;
        try {
            busqueda = (idTipoBusqueda == 1 ? "NUM. " + idCorrTicket : "DE DOCUMENTO NUM. " + numDocumento);
            s = Sesion.getSesionComercial();
            if (idTipoBusqueda == 1) {
                tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarPorTicket(s, idCorrTicket);
            } else if (idTipoBusqueda == 2) {
                String[] partesDocumento = numDocumento.split("-");
                tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarPorDocumento(s, partesDocumento[0], partesDocumento[1], partesDocumento[2]);
            }
            if (tbRecaudacionDiaria == null) {
                throw new ExceptionRecaudacion("TICKET DE PAGO " + busqueda + " NO ENCONTRADO");
            }
            ticket = administrarPagosLocal.getDatosTicketPagoCorregir(s, tbRecaudacionDiaria.getIdCorrTicket());
            setPagoReciboEnTicketPago(ticket, tbRecaudacionDiaria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ticket;
    }

    @Override
    public DatosTicketPago buscarTicketPagoCorregir(Long idCorrTicket) throws Exception {
        DatosTicketPago ticket = null;
        Session s = null;
        TbRecaudacionDiaria tbRecaudacionDiaria;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarPorTicket(s, idCorrTicket);
            validarTicketPagoCorregir(tbRecaudacionDiaria, idCorrTicket);
            ticket = administrarPagosLocal.getDatosTicketPagoCorregir(s, idCorrTicket);
            setPagoReciboEnTicketPago(ticket, tbRecaudacionDiaria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ticket;
    }

    public void validarTicketPagoCorregir(TbRecaudacionDiaria tbRecaudacionDiaria, Long idCorrTicket) throws Exception {
        if (tbRecaudacionDiaria == null) {
            throw new ExceptionRecaudacion("TICKET DE PAGO NUM. " + idCorrTicket + " NO ENCONTRADO");
        }
        TbDepositosComerciales deposito = tbRecaudacionDiaria.getTbDepositosComerciales();
        if (deposito != null) {
            throw new ExceptionRecaudacion("TICKET DE PAGO " + idCorrTicket + " NO PUEDE SER CORREGIDO POR ENCONTRARSE ASIGNADO AL TICKET DEP&Oacute;SITO NUM. " + deposito.getIdCorrDepositosComerciales());
        }
        if (tbRecaudacionDiaria.getTbCierreCajero() != null) {
            throw new ExceptionRecaudacion("TICKET DE PAGO " + idCorrTicket + " NO PUEDE SER CORREGIDO PORQUE RECAUDADOR " + tbRecaudacionDiaria.getDniRecaudador() + " YA EFECTU&Oacute; SU CIERRE DE CAJA");
        }
    }

    public void setPagoReciboEnTicketPago(DatosTicketPago ticketPago, TbRecaudacionDiaria tbRecaudacionDiaria) {
        TbCheque tbCheque = tbRecaudacionDiaria.getTbCheque();
        List<TbRecaudacionDiariaSustento> detalles = new ArrayList<TbRecaudacionDiariaSustento>(tbRecaudacionDiaria.getTbRecaudacionDiariaSustentoCollection());
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setNumOperacionPos(tbRecaudacionDiaria.getNumeroOperacionPos());
        pagoRecibo.setCodCheque(tbCheque != null ? tbCheque.getCodigoGenerado() : "");
        if (!detalles.isEmpty()) {
            List<RecaudacionDiariaSustento> listaDetalles = new ArrayList<RecaudacionDiariaSustento>();
            RecaudacionDiariaSustento detSustento;
            int idTipoPagoT;
            for (TbRecaudacionDiariaSustento rds : detalles) {
                idTipoPagoT = rds.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo();
                detSustento = new RecaudacionDiariaSustento();
                detSustento.setIdTipoPago(idTipoPagoT);
                detSustento.setMonto(rds.getMontoUtilizado());
                detSustento.setDetalle((Parametro.idTipoPagoRecibo_CHEQUE.getInt() == idTipoPagoT || Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt() == idTipoPagoT)
                        ? rds.getTbCheque().getCodigoGenerado() : (Parametro.idTipoPagoRecibo_TARJETA_VISA.getInt() == idTipoPagoT || Parametro.idTipoPagoRecibo_TARJETA_MASTERCARD.getInt() == idTipoPagoT)
                        ? rds.getNumeroOperacionPos().toString() : "");
                listaDetalles.add(detSustento);
            }
            pagoRecibo.setListaDetallesRecaudacion(listaDetalles);
        }
        ticketPago.setPagoRecibo(pagoRecibo);
    }

    @Override
    public synchronized void corregirTipoPagoEnTicket(PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        Transaction tx = null;
        List<TbRecaudacionDiaria> recibosPagados;
        TbRecaudacionDiaria tbRecaudacionDiaria;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            recibosPagados = tbRecaudacionDiariaFacadeLocal.obtenerRecibosPorTicket(s, pagoRecibo.getIdCorrTicket());
            tbRecaudacionDiaria = !recibosPagados.isEmpty() ? recibosPagados.get(0) : null;
            validarTicketPagoCorregir(tbRecaudacionDiaria, pagoRecibo.getIdCorrTicket());
            realizarCorrecionTicketPago(s, pagoRecibo, recibosPagados, tbRecaudacionDiaria);
            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    public void realizarCorrecionTicketPago(Session s, PagoRecibo pagoRecibo, List<TbRecaudacionDiaria> recibosPagados, TbRecaudacionDiaria tbRecaudacionDiaria) throws Exception {
        Parametro tipoPago = Parametro.getTipoPagoRecibo(String.valueOf(pagoRecibo.getIdTipoPagoT()));
        Long numOperacionPOS = null;
        TbCheque tbCheque = null;
        String codChequeActual;
        Long numOperacionActual;
        TbTipoPagoRecibo tipoPagoActual = tbRecaudacionDiaria.getTbTipoPagoRecibo();
        boolean huboCambios = false;
        boolean mismoTipoPago = tipoPagoActual.getIdCorrTipoPagoRecibo().equals(pagoRecibo.getIdTipoPagoT());
        String observaciones = "";
        if (Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == tipoPagoActual.getIdCorrTipoPagoRecibo()) {
            eliminarDetallesPagoMixto(s, new ArrayList(tbRecaudacionDiaria.getTbRecaudacionDiariaSustentoCollection()));
        }
        switch (tipoPago) {
            case idTipoPagoRecibo_DINERO_EN_EFECTIVO:
                huboCambios = !mismoTipoPago;
                break;
            case idTipoPagoRecibo_CHEQUE:
            case idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA:
                codChequeActual = mismoTipoPago ? tbRecaudacionDiaria.getTbCheque().getCodigoGenerado() : "";
                if (pagoRecibo.getCodCheque().compareTo(codChequeActual) != 0) {
                    administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
                    tbCheque = pagoRecibo.getTbCheque();
                    huboCambios = true;
                    observaciones = "SE CAMBIÓ CHEQUE DE " + codChequeActual + " A " + pagoRecibo.getCodCheque();
                }
                break;
            case idTipoPagoRecibo_TARJETA_VISA:
            case idTipoPagoRecibo_TARJETA_MASTERCARD:
                numOperacionActual = mismoTipoPago ? tbRecaudacionDiaria.getNumeroOperacionPos() : null;
                if (!pagoRecibo.getNumOperacionPos().equals(numOperacionActual)) {
                    numOperacionPOS = pagoRecibo.getNumOperacionPos();
                    huboCambios = true;
                    observaciones = "SE CAMBIÓ NÚMERO DE OPERACIÓN POS DE " + numOperacionActual + " A " + pagoRecibo.getNumOperacionPos();
                }
                break;
            case idTipoPagoRecibo_PAGO_MIXTO:
                administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, pagoRecibo.getIdCorrTicket());
                huboCambios = true;
                break;
            default:
                throw new ExceptionAdministrarPagos("TIPO DE PAGO " + tipoPago.getVal() + " - " + tipoPago.getDescripcion() + " INDICADO NO ES V&Aacute;LIDO");
        }
        if (huboCambios) {
            observaciones = mismoTipoPago ? observaciones : "SE CAMBIÓ TIPO DE PAGO DE " + Parametro.getTipoPagoRecibo(tipoPagoActual.getIdCorrTipoPagoRecibo().toString()).getDescripcion()
                    + " A " + tipoPago.getDescripcion();
            for (TbRecaudacionDiaria recibo : recibosPagados) {
                recibo.setTbCheque(tbCheque);
                recibo.setNumeroOperacionPos(numOperacionPOS);
                recibo.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tipoPago.getInt()));
                s.update(recibo);
            }
            cambiarTipoPagoEnDocumentosPagados(s, recibosPagados, tipoPago.getInt());
            registrarMovimientoRecaudacion(s, tbRecaudacionDiaria, pagoRecibo.getTotalAPagar(), observaciones, Parametro.idMovimientoRecaudacion_CORRECCION_TICKET.getVal(), "");
        } else {
            throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; NING&Uacute;N CAMBIO EFECTUADO EN EL TICKET DE PAGO");
        }
    }

    public void cambiarTipoPagoEnDocumentosPagados(Session s, List<TbRecaudacionDiaria> recibosPagados, Integer idTipoPago) throws Exception {
        List<TbReciboFacturacion> listRecFac = new ArrayList<TbReciboFacturacion>();
        List<TbReciboColateral> listRecCol = new ArrayList<TbReciboColateral>();
        List<TbNota> listNota = new ArrayList<TbNota>();
        List<TbNotaCobranza> listNCob = new ArrayList<TbNotaCobranza>();

        for (TbRecaudacionDiaria recibo : recibosPagados) {
            Parametro tipoDocumento = Parametro.getTipoDocumentoPagado(String.valueOf(recibo.getIdTipoDocumentoPagado()));
            switch (tipoDocumento) {
                case IdTipoDocumentoPago_RF:
                    TbReciboFacturacion recFac = administrarPagosLocal.buscarReciboFacturacion(s, recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion());
                    if (recFac != null) {
                        recFac.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
                        listRecFac.add(recFac);
                    } else {
                        throw new ExceptionAdministrarPagos("RECIBO DE FACTURACION " + Funciones.generarCodigoRecibo(recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion()) + " PAGADO NO EXISTE");
                    }
                    break;
                case IdTipoDocumentoPago_RC:
                    TbReciboColateral recCol = administrarPagosLocal.buscarReciboColateral(s, recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion());
                    if (recCol != null) {
                        recCol.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
                        listRecCol.add(recCol);
                    } else {
                        throw new ExceptionAdministrarPagos("RECIBO COLATERAL " + Funciones.generarCodigoRecibo(recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion()) + " PAGADO NO EXISTE");
                    }
                    break;
                case IdTipoDocumentoPago_NOTA:
                    TbNota nota = administrarPagosLocal.buscarReciboNota(s, recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion());
                    if (nota != null) {
                        nota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
                        listNota.add(nota);
                    } else {
                        throw new ExceptionAdministrarPagos("NOTA " + Funciones.generarCodigoRecibo(recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion()) + " PAGADA NO EXISTE");
                    }
                    break;
                case IdTipoDocumentoPago_NOTA_COBRANZA:
                    TbNotaCobranza nCob = administrarPagosLocal.buscarNotaCobranza(s, recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion());
                    if (nCob != null) {
                        nCob.setIdCorrTipoPagoRecibo(idTipoPago);
                        listNCob.add(nCob);
                    } else {
                        throw new ExceptionAdministrarPagos("NOTA DE COBRANZA " + Funciones.generarCodigoRecibo(recibo.getDocumentoSerie(), recibo.getDocumentoCodigo(), recibo.getDocumentoVerificacion()) + " PAGADA NO EXISTE");
                    }
                    break;
            }
        }
        for (TbReciboFacturacion rf : listRecFac) {
            s.update(rf);
        }
        for (TbReciboColateral rc : listRecCol) {
            s.update(rc);
        }
        for (TbNota nt : listNota) {
            s.update(nt);
        }
        for (TbNotaCobranza nc : listNCob) {
            s.update(nc);
        }
    }

    public void eliminarDetallesPagoMixto(Session s, List<TbRecaudacionDiariaSustento> detallesRecaudacion) {
        for (TbRecaudacionDiariaSustento rds : detallesRecaudacion) {
            s.delete(rds);
            s.flush();
        }
    }

    public void registrarMovimientoRecaudacion(Session s, TbRecaudacionDiaria ticketPago, BigDecimal montoTicket, String observaciones, String idMovimientoRecaudacionT, String motivoMovimiento) throws Exception {
        TbRecaudacionMovimientos movimiento = new TbRecaudacionMovimientos();
        movimiento.setIdMovimientoRecaudacionT(idMovimientoRecaudacionT);
        movimiento.setIdCorrTicket(ticketPago.getIdCorrTicket());
        movimiento.setDniRecaudador(ticketPago.getDniRecaudador());
        movimiento.setIdUsuario(servicioUsuario.getDniUsuario());
        movimiento.setFechaMovimiento(new Fecha().getDate());
        movimiento.setNumInscripcion(ticketPago.getNumInscripcion());
        movimiento.setObservaciones(observaciones);
        movimiento.setMontoTicket(montoTicket);
        movimiento.setMotivoMovimiento(motivoMovimiento);
        s.save(movimiento);
    }

    public void regularizarProgramaCorteSuministro(Session s, TbSuministro suministro) {
        if (suministro != null) {
            TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, suministro);
            if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getFechaEjecucion() != null) {
                tbProgramaCorteDetalle.setFlagRegularizar(Boolean.TRUE);
                s.update(tbProgramaCorteDetalle);
                s.flush();
            }
        }
    }

    /**
     * *
     * Método que aplica el saldo a favor de un suministro de manera automática,
     * si el saldo excede al total deuda se genera nota de anticipo por saldo
     * sobrante
     *
     * @param listSuministros
     * @throws Exception
     */
    @Override
    public void aplicarSaldoAFavorMasivo(List<Long> listSuministros) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbUsuario usuario = servicioUsuario.getUsuario();
            Fecha now = new Fecha();
            TbSupervisor supervisor = administrarReciboBusinessLocal.getTbSupervisor_CheckOficinaCierre_Pago(s, usuario.getIdUsuario());
            TbSuministro tbSuministro;
            List<TbReciboColateral> colaterales;
            List<TbReciboFacturacion> recibos;
            List<TbNota> notas;
            List<TbNotaCobranza> notasCobranza;
            List<TbComprobantePago> recibosElectronicos; // RECIBOS ELECTRÓNICOS
            BigDecimal montoAFavor;
            List<PagoRecibo> recibosPagar;
            List<PagoRecibo> recibosAplicar;
            for (Long numInscripcion : listSuministros) {
                recibosPagar = new ArrayList<PagoRecibo>();
                recibosAplicar = new ArrayList<PagoRecibo>();
                tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
                verificarSuministro(tbSuministro);
                colaterales = beanBindingRecaudacionDAOLocal.buscarColaterales_del_SuministroPendiente(s, numInscripcion);
                recibos = beanBindingRecaudacionDAOLocal.buscarRecibos_del_SuministroPendiente(s, numInscripcion);
                notas = beanBindingRecaudacionDAOLocal.buscarNotas_del_SuministroPendiente(s, numInscripcion);
                notasCobranza = beanBindingRecaudacionDAOLocal.buscarNotasCobranza_del_SuministroPendiente(s, numInscripcion);
                recibosElectronicos = beanBindingRecaudacionDAOLocal.buscarRecibosElectronicos_del_SuministroPendiente(s, numInscripcion);
                montoAFavor = getMontoAFavorYRecibosPagar(recibos, colaterales, notas, notasCobranza, recibosElectronicos, recibosPagar, recibosAplicar);
                verlog.info("Suministro_APLICACION_SALDO_FAVOR: " + numInscripcion + ", Saldo: " + montoAFavor);
                realizarAplicacionSaldoAFavor(s, tbSuministro, montoAFavor, usuario, now, supervisor.getTbOficinaRecaudacion(), recibosPagar, recibosAplicar);
            }
        } catch (Exception e) {
            verlog.warn("BusinessPagos, aplicarSaldoAFavorMasivo-------->" + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private BigDecimal getMontoAFavorYRecibosPagar(List<TbReciboFacturacion> recibos, List<TbReciboColateral> colaterales, List<TbNota> notas, List<TbNotaCobranza> notasCobranza, List<TbComprobantePago> recibosElectronicos, List<PagoRecibo> recibosPagar, List<PagoRecibo> recibosAplicar) {
        BigDecimal montoAFavor = BigDecimal.ZERO;
        BigDecimal monto;

        //Colaterales
        if (colaterales != null && !colaterales.isEmpty()) {
            for (TbReciboColateral reccol : colaterales) {
                montoAFavor = montoAFavor.add(reccol.getTotalPendiente());
                recibosPagar.add(getReciboAPagar(reccol));
            }
        }

        if (recibos != null && !recibos.isEmpty()) {
            for (TbReciboFacturacion recfac : recibos) {
                montoAFavor = montoAFavor.add(recfac.getTotalPendiente());
                recibosPagar.add(getReciboAPagar(recfac));
            }
        }

        if (notas != null && !notas.isEmpty()) {
            for (TbNota nota : notas) {
                if (nota.getIdTipoNota() == Parametro.IdTipoNotaT_CREDITO.getInt()) {
                    monto = nota.getTotalNota().negate();
                    recibosAplicar.add(getReciboAPagar(nota));
                } else if (nota.getIdTipoNota() == Parametro.IdTipoNotaT_DEBITO.getInt() || nota.getIdTipoNota() == Parametro.IdTipoNotaT_PAGO.getInt()) {
                    monto = nota.getTotalPagoUsuario();
                    recibosPagar.add(getReciboAPagar(nota));
                } else {
                    monto = BigDecimal.ZERO;
                }
                montoAFavor = montoAFavor.add(monto);
            }
        }

        if (notasCobranza != null && !notasCobranza.isEmpty()) {
            for (TbNotaCobranza ncob : notasCobranza) {
                if (Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(ncob.getIdTipoOrigenNotaCobranzaT())) {
                    monto = ncob.getTotalPendiente();
                    recibosPagar.add(getReciboAPagar(ncob));
                } else {
                    monto = ncob.getTotalPendiente().negate();
                    recibosAplicar.add(getReciboAPagar(ncob));
                }
                montoAFavor = montoAFavor.add(monto);
            }
        }

        if (recibosElectronicos != null && !recibosElectronicos.isEmpty()) {
            for (TbComprobantePago re : recibosElectronicos) {
                if (Parametro.idTipoComprobanteFE_FACTURA.compare(re.getIdTipoComprobanteT()) || Parametro.idTipoComprobanteFE_BOLETA_VENTA.compare(re.getIdTipoComprobanteT()) || Parametro.idTipoComprobanteFE_NOTA_DEBITO.compare(re.getIdTipoComprobanteT())) {
                    //      System.out.println("recibosElectronicos**");
                    monto = re.getTotalPendiente();
                    recibosPagar.add(getReciboAPagar(re));
                } else if (Parametro.idTipoComprobanteFE_NOTA_CREDITO.compare(re.getIdTipoComprobanteT())) {
                    //     System.out.println("recibosElectronicos**");
                    monto = re.getTotalPendiente().negate();
                    recibosAplicar.add(getReciboAPagar(re));
                } else {
                    monto = BigDecimal.ZERO;
                }
                montoAFavor = montoAFavor.add(monto);
            }
        }

        return montoAFavor;
    }

    private void realizarAplicacionSaldoAFavor(Session s, TbSuministro tbSuministro, BigDecimal montoAFavor, TbUsuario usuario, Fecha now, TbOficinaRecaudacion oficina, List<PagoRecibo> recibosPagar, List<PagoRecibo> recibosAplicar) throws Exception {
        Transaction tx = null;
        try {
            verlog.info("Suministro, #recibosPagar, #reciboAplicar: " + tbSuministro.getNumInscripcion() + ", " + recibosPagar.size() + " , " + recibosAplicar.size() + ".");
            if (montoAFavor.compareTo(BigDecimal.ZERO) <= 0 && !recibosPagar.isEmpty() && !recibosAplicar.isEmpty()) {
                tx = s.beginTransaction();
                tx.begin();
                String idUsuario = usuario.getIdUsuario();
                Long numAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
                PagoRecibo ticketPago = new PagoRecibo();
                ordenarRecibosAplicarSaldoAFavor(recibosPagar);
                ordenarRecibosAplicarSaldoAFavor(recibosAplicar);
                pagarRecibosAplicarSaldoAFavor(s, recibosPagar, numAsiento, oficina, idUsuario, now, ticketPago);
                aplicarRecibosAplicacionSaldoAFavor(s, recibosAplicar, ticketPago.getIdCorrTicket(), numAsiento, oficina, idUsuario, now);
                if (montoAFavor.compareTo(BigDecimal.ZERO) < 0) {
                    generarAnticipoPorSaldoAFavor(s, tbSuministro, montoAFavor, ticketPago.getIdCorrTicket(), numAsiento, oficina, now, idUsuario);
                }
                registrarAsientoCajaSaldoAFavor(s, numAsiento, tbSuministro, oficina, ticketPago);
                //registrar ocurrencia exitosa de aplicación;
                registrarComportamientoComercialAplicacionSaldoAFavor(s, tbSuministro, usuario, now, ticketPago.getIdCorrTicket());
                tx.commit();
                s.flush();
                verlog.info("Aplicación exitosa del suministro " + tbSuministro.getNumInscripcion());
            } else {
                verlog.info("Suministro " + tbSuministro.getNumInscripcion() + " no tiene saldo a favor");
                //registrar ocurrencia que suministro no tiene saldo a favor;
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("===realizarAplicacionSaldoAFavor (BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        }
    }

    private void generarAnticipoPorSaldoAFavor(Session s, TbSuministro tbSuministro, BigDecimal montoAFavor, Long idCorrTicket, Long numAsiento, TbOficinaRecaudacion oficina, Fecha now, String idUsuario) throws Exception {
        TbCliente titularSuministro = beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, tbSuministro.getNumInscripcion());
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setNum_inscripcion(tbSuministro.getNumInscripcion());
        pagoRecibo.setTotalAPagar(montoAFavor.abs());
        pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        NotaCobranza ncobranza = administrarReciboBusinessLocal.getNotaCobranzaPorPagoRecibo(Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, pagoRecibo, titularSuministro, idUsuario, tbSuministro, now.getDate());
        ncobranza.setObservacion("GENERADA A PARTIR DE LA APLICACIÓN DEL SALDO A FAVOR EN TICKET DE PAGO " + idCorrTicket);
        TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncobranza);
        TbRecaudacionDiaria tbRecaudacionDiaria = administrarReciboBusinessLocal.getRecaudacionDiaria_Pago(s, tbNotaCobranza, pagoRecibo, idUsuario, oficina.getIdCorrOficinaRecaudacion(), idCorrTicket, Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInteger());
        TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = administrarReciboBusinessLocal.getCuentaCorrienteDetallePorNotaCobranza(s, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, idCorrTicket);
        administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, numAsiento);
    }

    private PagoRecibo getReciboAPagar(TbReciboColateral colateral) {
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setIdCorr(colateral.getIdCorrReccol());
        pagoRecibo.setTotalAPagar(colateral.getTotalPendiente());
        pagoRecibo.setMontoRedondeo(BigDecimal.ZERO); //POR APLICACION SALDO A FAVOR NO SE APLICARÁ REDONDEO
        pagoRecibo.setPeriodoAnio(new Fecha(colateral.getFechaEmision()).getAnio());
        pagoRecibo.setPeriodoMes((new Fecha(colateral.getFechaEmision()).getMes()) + 1);
        pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_RC.getInt());
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        pagoRecibo.setIdMedioPagoT(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInt());
        return pagoRecibo;
    }

    private PagoRecibo getReciboAPagar(TbReciboFacturacion recibo) {
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setIdCorr(recibo.getIdCorrRecfac());
        pagoRecibo.setTotalAPagar(recibo.getTotalPendiente());
        pagoRecibo.setMontoRedondeo(BigDecimal.ZERO); //POR APLICACION SALDO A FAVOR NO SE APLICARÁ REDONDEO
        pagoRecibo.setPeriodoAnio(recibo.getAnioFacturacion());
        pagoRecibo.setPeriodoMes(recibo.getMesFacturacion());
        pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_RF.getInt());
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        pagoRecibo.setIdMedioPagoT(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInt());
        return pagoRecibo;
    }

    private PagoRecibo getReciboAPagar(TbNota nota) {
        int anio = 0, mes = 0;
        TbReciboFacturacion recfac = nota.getTbReciboFacturacion();
        TbReciboColateral reccol = nota.getTbReciboColateral();
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setIdCorr(nota.getIdCorrTbNota());
        if (recfac != null) {
            anio = recfac.getAnioFacturacion();
            mes = recfac.getMesFacturacion();
        } else if (reccol != null) {
            Fecha fecCol = new Fecha(reccol.getFechaEmision());
            anio = fecCol.getAnio();
            mes = fecCol.getMes() + 1;
        }
        pagoRecibo.setPeriodoAnio(anio);
        pagoRecibo.setPeriodoMes(mes);
        if (Parametro.IdTipoNotaGeneradaT_CREDITO.getInt() == nota.getIdTipoNota()) {
            pagoRecibo.setTotalAPagar(nota.getTotalNota().negate());
            pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NC.getInt());
        } else if (Parametro.IdTipoNotaGeneradaT_DEBITO.getInt() == nota.getIdTipoNota()) {
            pagoRecibo.setTotalAPagar(nota.getTotalNota());
            pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_ND.getInt());
        } else {
            pagoRecibo.setTotalAPagar(nota.getTotalPagoUsuario());
            pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NP.getInt());
        }
        pagoRecibo.setMontoRedondeo(BigDecimal.ZERO);
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        pagoRecibo.setIdMedioPagoT(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInt());
        return pagoRecibo;
    }

    private PagoRecibo getReciboAPagar(TbNotaCobranza ncobranza) {
        Fecha fecncob = new Fecha(ncobranza.getFechaEmision());
        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setIdCorr(ncobranza.getIdCorrNcob());
        pagoRecibo.setTotalAPagar((Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(ncobranza.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(ncobranza.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(ncobranza.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(ncobranza.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(ncobranza.getIdTipoOrigenNotaCobranzaT())) ? ncobranza.getTotalPendiente() : ncobranza.getTotalPendiente().negate());
        pagoRecibo.setMontoRedondeo(BigDecimal.ZERO);
        pagoRecibo.setPeriodoAnio(fecncob.getAnio());
        pagoRecibo.setPeriodoMes(fecncob.getMes() + 1);
        pagoRecibo.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        pagoRecibo.setIdMedioPagoT(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInt());
        return pagoRecibo;
    }

    private PagoRecibo getReciboAPagar(TbComprobantePago reciboElectronico) {
        Fecha fecrecele = null;
        BigDecimal totalAPagar = BigDecimal.ZERO;
        Integer idTipoDocumentoSustentoT = null;
        Parametro parametro = Parametro.getTipoComprobanteFacturacionElectronica(reciboElectronico.getIdTipoComprobanteT());
        switch (parametro) {
            case idTipoComprobanteFE_FACTURA:
                fecrecele = new Fecha(reciboElectronico.getFechaEmision());
                totalAPagar = reciboElectronico.getTotalPendiente();
                idTipoDocumentoSustentoT = Parametro.IdTipoDocumentoSustento_RF.getInteger();
                break;
            case idTipoComprobanteFE_BOLETA_VENTA:
                fecrecele = new Fecha(reciboElectronico.getFechaEmision());
                totalAPagar = reciboElectronico.getTotalPendiente();
                idTipoDocumentoSustentoT = Parametro.IdTipoDocumentoSustento_BVE.getInteger();
                break;
            case idTipoComprobanteFE_NOTA_CREDITO:
                //TbComprobantePago reciboElectronicoAfectadoNC = reciboElectronico.getTbComprobantePago();
                //TbComprobantePago reciboElectronicoAfectadoNC = null;
                //fecrecele = new Fecha(reciboElectronicoAfectadoNC.getFechaEmision());
                fecrecele = new Fecha(reciboElectronico.getFechaEmision());
                totalAPagar = reciboElectronico.getTotalPendiente().negate();
                idTipoDocumentoSustentoT = Parametro.IdTipoDocumentoSustento_NCE.getInteger();
                break;
            case idTipoComprobanteFE_NOTA_DEBITO:
                //TbComprobantePago reciboElectronicoAfectadoND = reciboElectronico.getTbComprobantePago();
                //TbComprobantePago reciboElectronicoAfectadoND = null;
                //fecrecele = new Fecha(reciboElectronicoAfectadoND.getFechaEmision());
                fecrecele = new Fecha(reciboElectronico.getFechaEmision());
                totalAPagar = reciboElectronico.getTotalPendiente();
                idTipoDocumentoSustentoT = Parametro.IdTipoDocumentoSustento_NDE.getInteger();
                break;
        }

        PagoRecibo pagoRecibo = new PagoRecibo();
        pagoRecibo.setIdCorr(reciboElectronico.getIdCorrComprobante());
        pagoRecibo.setTotalAPagar(totalAPagar);
        pagoRecibo.setMontoRedondeo(BigDecimal.ZERO);
        pagoRecibo.setPeriodoAnio(fecrecele.getAnio());
        pagoRecibo.setPeriodoMes(fecrecele.getMes() + 1);
        pagoRecibo.setIdTipoDocumentoSustento(idTipoDocumentoSustentoT);
        pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        pagoRecibo.setIdMedioPagoT(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getInt());
        return pagoRecibo;
    }

    private void ordenarRecibosAplicarSaldoAFavor(List<PagoRecibo> recibos) {
        Collections.sort(recibos, new Comparator<PagoRecibo>() {
            @Override
            public int compare(PagoRecibo o1, PagoRecibo o2) {
                if (o1.getPeriodoAnio().equals(o2.getPeriodoAnio())) {
                    return o1.getPeriodoMes().compareTo(o2.getPeriodoMes());
                } else {
                    return o1.getPeriodoAnio().compareTo(o2.getPeriodoAnio());
                }
            }
        });
    }

    private TO_ReciboPagado pagarReciboFacturacionSaldoAFavor(Session s, TbReciboFacturacion tbReciboFacturacion, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        boolean enSaneamiento = false;
        validarRecibo_Pago(tbReciboFacturacion);
        tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        tbReciboFacturacion.setFlagCanceladoAnticipo(true);
        PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoReciboFacturacion(s, tbReciboFacturacion, tbOficinaRecaudacion, enSaneamiento, idCorrTicket, pagoRecibo, null);
        administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento, false);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

//    private TO_ReciboPagado pagarReciboColateralSaldoAFavor(Session s, TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
//        TO_ReciboPagado toReciboPagado;
//        boolean enSaneamiento = false;
//        validarRecibo_Pago(tbReciboColateral);
//        tbReciboColateral = getTbReciboColateral_Pago(tbReciboColateral, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
//        tbReciboColateral.setFlagCanceladoAnticipo(true);        
//        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoReciboColateral(s, tbReciboColateral, tbOficinaRecaudacion, enSaneamiento, idCorrTicket, pagoRecibo);
//        administrarPagosLocal.pagarReciboFacturacion(s, tbReciboColateral, tbRecaudacionDiaria, numeroAsiento, false);
//        toReciboPagado = new TO_ReciboPagado();
//        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
//        return toReciboPagado;
//    }
    private TO_ReciboPagado pagarReciboColateralSaldoAFavor(Session s, TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        validarRecibo_Pago(tbReciboColateral);
        tbReciboColateral = getTbReciboColateral_Pago(tbReciboColateral, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        tbReciboColateral.setFlagCanceladoAnticipo(true);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoReciboColateral(s, tbReciboColateral, tbOficinaRecaudacion, idCorrTicket, pagoRecibo);
        administrarPagosLocal.pagarReciboColateral(s, tbReciboColateral, tbRecaudacionDiaria, numeroAsiento);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    private TO_ReciboPagado pagarNotaDebitoSaldoAFavor(Session s, TbNota tbNota, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        validarRecibo_Pago(tbNota);
        tbNota = getTbNotaDebito_Pago(tbNota, tbOficinaRecaudacion, pagoRecibo, idUsuario, now);
        tbNota.setFlagCanceladoAnticipo(true); // ADD PARA IDENTIFICAR A TODOS LOS RECIBOS COMO LOS RF UE FUERON PAGADOS POR LA OPCION DE APLICACION DE SALDO A FAVOR
        PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbNota);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaDebito(s, tbNota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        SolicitudSeguimiento solicitudUltimoSeguimiento = null;
        administrarPagosLocal.pagarReciboNotaDebito(s, tbNota, tbRecaudacionDiaria, pcc, solicitudUltimoSeguimiento, numeroAsiento);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    private TO_ReciboPagado pagarNotaPagoSaldoAFavor(Session s, TbNota tbNota, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        validarRecibo_Pago(tbNota);
        tbNota = getTbNotaDebito_Pago(tbNota, tbOficinaRecaudacion, pagoRecibo, idUsuario, now);
        tbNota.setFlagCanceladoAnticipo(true); // ADD PARA IDENTIFICAR A TODOS LOS RECIBOS COMO LOS RF UE FUERON PAGADOS POR LA OPCION DE APLICACION DE SALDO A FAVOR
        PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbNota);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaDebito(s, tbNota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        SolicitudSeguimiento solicitudUltimoSeguimiento = null;
        administrarPagosLocal.pagarReciboNotaPago(s, tbNota, tbRecaudacionDiaria, pcc, solicitudUltimoSeguimiento, numeroAsiento);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    private TO_ReciboPagado pagarNotaCobranzaSaldoAFavor(Session s, TbNotaCobranza tbNotaCobranza, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        TO_ReciboPagado toReciboPagado;
        validarRecibo_Pago(tbNotaCobranza);
        tbNotaCobranza = getTbNotaCobranza_Pago(tbNotaCobranza, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCobranzaPorPagar(s, tbNotaCobranza, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.pagarNotaCobranza(s, tbNotaCobranza, tbRecaudacionDiaria, numeroAsiento);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    //private void pagarRecibosAplicarSaldoAFavor(Session s, List<PagoRecibo> recibosPagar, List<TbReciboFacturacion> recibos, List<TbNota> notas, List<TbNotaCobranza> notasCobranza, Long numAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now, PagoRecibo ticketPago) throws Exception{
    private void pagarRecibosAplicarSaldoAFavor(Session s, List<PagoRecibo> recibosPagar, Long numAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now, PagoRecibo ticketPago) throws Exception {
        Parametro idTipoDocPagar;
        Long idCorrTicket = ticketPago.getIdCorrTicket();
        boolean pasoPrimerRecibo = false;
        TO_ReciboPagado toReciboPagado;
        for (PagoRecibo pagoRecibo : recibosPagar) {
            idTipoDocPagar = Parametro.getTipoDocumentoSustento(pagoRecibo.getIdTipoDocumentoSustento().toString());
            switch (idTipoDocPagar) {
                case IdTipoDocumentoSustento_RC:
                    TbReciboColateral tbReciboColateral = administrarPagosLocal.buscarReciboColateralXIdCorrRecCol(s, pagoRecibo.getIdCorr());
                    toReciboPagado = pagarReciboColateralSaldoAFavor(s, tbReciboColateral, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }
                    break;
                case IdTipoDocumentoSustento_RF:
                    TbReciboFacturacion tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacionXIdCorrRecFac(s, pagoRecibo.getIdCorr());
                    toReciboPagado = pagarReciboFacturacionSaldoAFavor(s, tbReciboFacturacion, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }
                    break;
                case IdTipoDocumentoSustento_ND:
                case IdTipoDocumentoSustento_NP:
                    TbNota tbNota = administrarPagosLocal.buscarNotaXIdCorrTbNota(s, pagoRecibo.getIdCorr());
                    if (Parametro.IdTipoDocumentoSustento_ND.getInteger() == idTipoDocPagar.getInteger()) {
                        System.out.println("Es Nota de Debito");
                        toReciboPagado = pagarNotaDebitoSaldoAFavor(s, tbNota, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    } else {
                        System.out.println("Es Nota de Pago");
                        toReciboPagado = pagarNotaPagoSaldoAFavor(s, tbNota, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    }
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }
                    break;
                case IdTipoDocumentoSustento_NCOB:
                    TbNotaCobranza tbNotaCobranza = administrarPagosLocal.buscarNotaCobranzaXIdCorrNcob(s, pagoRecibo.getIdCorr());
                    toReciboPagado = pagarNotaCobranzaSaldoAFavor(s, tbNotaCobranza, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }
                    break;

                // COMPROBANTE ELECTRONICOS QUE NO SE USARARAN HASTA EL MOMENTO (INCOMPLETO SOLO SE APLICARA REBAJA)
                case IdTipoDocumentoSustento_FE:
                    TbComprobantePago tbComprobantePagoFE = administrarPagosLocal.buscarReciboElectonicoXIdCorrRecEle(s, pagoRecibo.getIdCorr());
                    /*toReciboPagado = pagarNotaCobranzaSaldoAFavor(s, tbComprobantePagoFE, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }*/
                    break;
                case IdTipoDocumentoSustento_NDE:
                    TbComprobantePago tbComprobantePagoNDE = administrarPagosLocal.buscarReciboElectonicoXIdCorrRecEle(s, pagoRecibo.getIdCorr());
                    /*toReciboPagado = pagarNotaCobranzaSaldoAFavor(s, tbComprobantePagoFE, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }*/
                    break;
                case IdTipoDocumentoSustento_BVE:
                    TbComprobantePago tbComprobantePagoBVE = administrarPagosLocal.buscarReciboElectonicoXIdCorrRecEle(s, pagoRecibo.getIdCorr());
                    /*toReciboPagado = pagarNotaCobranzaSaldoAFavor(s, tbComprobantePagoFE, pagoRecibo, idCorrTicket, numAsiento, tbOficinaRecaudacion, idUsuario, now);
                    if (!pasoPrimerRecibo) {
                        idCorrTicket = toReciboPagado.getIdCorrTicket();
                        pasoPrimerRecibo = true;
                    }*/
                    break;
            }
        }
        if (idCorrTicket != null) {
            ticketPago.setIdCorrTicket(idCorrTicket);
        }

    }

    //private void aplicarRecibosAplicacionSaldoAFavor(Session s, List<PagoRecibo> recibosAplicar, List<TbNota> notas, List<TbNotaCobranza> notasCobranza, Long idCorrTicket, Long numAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
    private void aplicarRecibosAplicacionSaldoAFavor(Session s, List<PagoRecibo> recibosAplicar, Long idCorrTicket, Long numAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now) throws Exception {
        Parametro idTipoDocPagar;
        for (PagoRecibo pagoRecibo : recibosAplicar) {
            idTipoDocPagar = Parametro.getTipoDocumentoSustento(pagoRecibo.getIdTipoDocumentoSustento().toString());
            switch (idTipoDocPagar) {
                case IdTipoDocumentoSustento_NC:
                    TbNota tbNota = administrarPagosLocal.buscarNotaXIdCorrTbNota(s, pagoRecibo.getIdCorr());
                    aplicarNotaCreditoSaldoAFavor(s, tbNota, numAsiento, tbOficinaRecaudacion, pagoRecibo, idCorrTicket, idUsuario, now);
                    break;
                case IdTipoDocumentoSustento_NCOB:
                    TbNotaCobranza tbNotaCobranza = administrarPagosLocal.buscarNotaCobranzaXIdCorrNcob(s, pagoRecibo.getIdCorr());
                    //METODO USADO TAMBIEN PARA PAGO DE RECIBOS POR SUMINISTRO
                    aplicarNotaCobranzaDesdeRecaudacion(s, tbNotaCobranza, numAsiento, tbOficinaRecaudacion, pagoRecibo, idCorrTicket, idUsuario, now);
                    break;
                case IdTipoDocumentoSustento_NCE:
                    System.out.println("PagoRecibo: " + pagoRecibo.toString());
                    TbComprobantePago tbComprobantePago = administrarPagosLocal.buscarReciboElectonicoXIdCorrRecEle(s, pagoRecibo.getIdCorr());
                    aplicarNotaCreditoElectronicoSaldoAFavor(s, tbComprobantePago, numAsiento, tbOficinaRecaudacion, pagoRecibo, idCorrTicket, idUsuario, now);
                    //toReciboPagado = pagarComprobanteFacturacionElectronica(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, pagoRecibo, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now);
                    break;
            }
        }
    }

    private void aplicarNotaCreditoSaldoAFavor(Session s, TbNota tbNota, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket, String idUsuario, Fecha now) throws Exception {
        tbNota.setFechaCancelado(now.getDate());
        tbNota.setFechaRegistroPago(now.getDate());
        tbNota.setIdUsuarioPago(idUsuario);
        tbNota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
        tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
        tbNota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbNota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbNota.setFlagResponsabilidadPago(Boolean.FALSE);
        tbNota.setFlagCanceladoAnticipo(true);
        s.save(tbNota);
        registrarAsientosContablesAplicacionNCredito(s, tbNota, numeroAsiento);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCredito(s, tbNota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCredito_CuentaCorriente(s, tbNota, tbRecaudacionDiaria);
    }

    //USADO PARA PAGO POR VISA Y POR SISGECO(PAGO RECIBOS SUMINISTRO Y SALDO A FAVOR)
    public BigDecimal aplicarNotaCobranzaDesdeRecaudacion(Session s, TbNotaCobranza nota, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket, String idUsuario, Fecha now) throws Exception {
        nota.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoNotaCobranza_APLICADA.getVal())); //APLICADA
        nota.setFechaCancelado(now.getDate());
        nota.setIdUsuarioPago(idUsuario);
        nota.setIdCorrTipoPagoRecibo(pagoRecibo.getIdTipoPagoT());
        nota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        nota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        s.save(nota);
        TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", nota.getNumInscripcion())).uniqueResult();
        administrarPagosLocal.registrarAsientoAplicacionNotaCobranza(s, nota.getIdConcepto(), 1, new Fecha(nota.getFechaEmision()).getAnio(), new Fecha(nota.getFechaEmision()).getMes() + 1, nota.getNcobSerie(), nota.getNcobCodigo(), nota.getNcobVerificacion(), nota.getTotalPendiente().abs(), tbSuministroDocumento.getIdProvincia(), tbSuministroDocumento.getIdDistrito(), nota.getNumInscripcion(), "", "", "", "", numeroAsiento, nota.getIdProvinciaCancelado(), nota.getIdDistritoCancelado(), new Fecha(nota.getFechaEmision()).getAnio(), new Fecha(nota.getFechaEmision()).getMes() + 1);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCobranzaPorAplicar(s, nota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCobranza_CuentaCorriente(s, nota, tbRecaudacionDiaria);
        return tbRecaudacionDiaria.getMontoRecaudado().negate();
    }

    private void aplicarNotaCreditoElectronicoSaldoAFavor(Session s, TbComprobantePago tbComprobantePago, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, PagoRecibo pagoRecibo, Long idCorrTicket, String idUsuario, Fecha now) throws Exception {

        Parametro tipoComprobante = Parametro.getTipoComprobanteFacturacionElectronica(tbComprobantePago.getIdTipoComprobanteT());
        TbComprobantePago tbComprobanteAfecto = (tbComprobantePago.getTbComprobantePago().getIdCorrComprobante() != null) ? tbComprobantePagoFacadeLocal.find(s, tbComprobantePago.getTbComprobantePago().getIdCorrComprobante()) : null;
        //TbComprobantePago tbComprobanteAfecto = (tbComprobantePago.getIdCorrComprobanteAfectado() != null) ? tbComprobantePagoFacadeLocal.find(s, tbComprobantePago.getIdCorrComprobanteAfectado()) : null;        
        // SE REUTILIZA LA MISMA FUNCION PARA PAGAR RECIBOS DE FACTURACION
        aplicarComprobanteFacturacionElectronica(s, tbComprobantePago, tipoComprobante, tbComprobanteAfecto, pagoRecibo, idCorrTicket, numeroAsiento, tbOficinaRecaudacion, idUsuario, now, null);
        /*
        TO_ReciboPagado toReciboPagado;
        validarPagoComprobanteElectronico(tbComprobante, tipoComprobante);
        tbComprobante = getPagoTbComprobanteElectronico(tbComprobante, tipoComprobante, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiariaPagoComprobElectr(s, tbComprobante, tipoComprobante, tbOficinaRecaudacion, idCorrTicket, pagoRecibo);
        administrarPagosLocal.pagarComprobanteElectronico(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, tbRecaudacionDiaria, numeroAsiento, now);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
         */
 /*        
        tbComprobantePago.setFechaCancelado(now.getDate());
        tbComprobantePago.setFechaRegistroPago(now.getDate());
        tbComprobantePago.setIdUsuarioPago(idUsuario);
        tbComprobantePago.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
        tbComprobantePago.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
        tbComprobantePago.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbComprobantePago.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbComprobantePago.setFlagResponsabilidadPago(Boolean.FALSE);
        tbComprobantePago.setFlagCanceladoAnticipo(true);
        s.save(tbComprobantePago);
        registrarAsientosContablesAplicacionNCredito(s, tbComprobantePago, numeroAsiento);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCredito(s, tbComprobantePago, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCredito_CuentaCorriente(s, tbComprobantePago, tbRecaudacionDiaria);
         */
    }

    private void registrarAsientoCajaSaldoAFavor(Session s, Long numAsiento, TbSuministro suministro, TbOficinaRecaudacion oficina, PagoRecibo ticketPago) throws Exception {
        int provSuministro = suministro.getIdProvincia();
        int distSuministro = suministro.getIdDistrito();
        int provPago = oficina.getIdProvincia();
        int distPago = oficina.getIdDistrito();
        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, -1, "", "", "", BigDecimal.ZERO, provSuministro, distSuministro, suministro.getNumInscripcion(), numAsiento, provPago, distPago);
        DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, ticketPago.getIdCorrTicket(), numAsiento);
    }

    private void registrarComportamientoComercialAplicacionSaldoAFavor(Session s, TbSuministro tbSuministro, TbUsuario usuario, Fecha now, Long idCorrTicket) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE REALIZÓ APLICACIÓN DE SALDO A FAVOR, POR USUARIO " + usuario.getIdUsuario() + " - " + usuario.getNombreCalculado());
        comportamientoComercial.setIdUsuarioRegistro(usuario.getIdUsuario());
        comportamientoComercial.setFechaProceso(now.getDate());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_APLICACION_SALDO_A_FAVOR.getVal());
        comportamientoComercial.setNumAnexo(idCorrTicket.toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }

    @Override
    public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(int idProv, int idDist) throws Exception {
        List<SuministroSaldoFavor> listSuministros = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listSuministros = administrarPagosLocal.obtenerSuministrosSaldoAFavor(s, idProv, idDist);
        } catch (Exception e) {
            verlog.warn("===obtenerSuministrosSaldoAFavor (BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSuministros;
    }

    @Override
    public PagoComprobanteElectronico buscarComprobanteElectronico(String codComprobante) throws Exception {
        PagoComprobanteElectronico comprobante = null;
        String nrocomprobante[];
        String serie, codigo, verificacion;
        TbComprobantePago tbComprobante;
        Session s = null;
        try {
            nrocomprobante = Funciones.getCodigosComprobanteElectronico(codComprobante);
            serie = nrocomprobante[0];
            codigo = nrocomprobante[1];
            verificacion = nrocomprobante[2];
            s = Sesion.getSesionComercial();
            TbUsuario usuario = servicioUsuario.getUsuario();
            getTbRecaudador_CheckOficinaCierre_Pago(s, usuario.getIdUsuario(), Boolean.FALSE);
            tbComprobante = tbComprobantePagoFacadeLocal.buscarComprobantePorCodigo(s, serie, codigo, verificacion);
            verificarComprobanteElectronicoExiste(tbComprobante, nrocomprobante[3]);
            if (tbComprobante.getNumInscripcion() != null) {
                TbSuministro tbSuministro = tbSuministroFacadeLocal.find(s, tbComprobante.getNumInscripcion());
                administrarReciboBusinessLocal.verificarSiSuministroAptoRecaudar(tbSuministro);
            }
            comprobante = getPagoComprobanteElectronico(s, tbComprobante, nrocomprobante[3]);
        } catch (Exception e) {
            verlog.warn("===buscarComprobanteElectronico (BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return comprobante;
    }

    private void verificarComprobanteElectronicoExiste(TbComprobantePago tbComprobante, String codComprobante) {
        if (tbComprobante == null) {
            throw new ExceptionComercial("COMPROBANTE ELECTR&Oacute;NICO " + codComprobante + " NO EXISTE");
        }
    }

    private PagoComprobanteElectronico getPagoComprobanteElectronico(Session s, TbComprobantePago tbComprobante, String nroComprobante) {
        PagoComprobanteElectronico pagoComprobante = new PagoComprobanteElectronico();
        TO_ComprobanteElectronico toComprobante;
        BigDecimal totalAPagar = BigDecimal.ZERO;
        pagoComprobante.setNroComprobante(nroComprobante);
        pagoComprobante.setNombreCliente(tbComprobante.getNombreCompletoCliente());
        pagoComprobante.setTipoComprobante(Parametro.getTipoComprobanteFacturacionElectronica(tbComprobante.getIdTipoComprobanteT()).getDescripcion());
        pagoComprobante.setDireccion(tbComprobante.getDireccionCompleta());
        pagoComprobante.setFechaEmision(new Fecha(tbComprobante.getFechaEmision()).getFecha());
        pagoComprobante.setIdEstadoReciboT(tbComprobante.getIdEstadoReciboT());
        pagoComprobante.setAplicaDetraccion(tbComprobante.getFlagAplicoDetraccion() ? "SI" : "NO");
        pagoComprobante.setFechaCancelado(tbComprobante.getFechaCancelado() != null ? new Fecha(tbComprobante.getFechaCancelado()).getFecha() : null);
        pagoComprobante.setNumInscripcion(tbComprobante.getNumInscripcion());
        pagoComprobante.setComprobantePendiente(Utiles_Convert_Entidad_TO.convierteTbComprobantePagoATO(tbComprobante));
        totalAPagar = totalAPagar.add(tbComprobante.getTotalPendiente());
        if (tbComprobante.getIdCorrComprobanteNota() != null) {
            Parametro estadoComprobante = Parametro.getEstadoPagoComprobanteElectronico(tbComprobante.getIdEstadoReciboT());
            List<TbComprobantePago> listaNotasComprobantePago = s.getNamedQuery("TbComprobantePago.findNotasComprobantePagoByIdCorrComprobanteAfectado")
                    .setLong("idCorrComprobanteAfectado", tbComprobante.getIdCorrComprobante())
                    .list();//tbComprobantePagoFacadeLocal.find(s, tbComprobante.getIdCorrComprobante());
            if (listaNotasComprobantePago != null && !listaNotasComprobantePago.isEmpty()) {
                List<TO_ComprobanteElectronico> listaComprobantesNotas = new ArrayList<TO_ComprobanteElectronico>();
                for (TbComprobantePago tbComprobanteNota : listaNotasComprobantePago) {
                    if (Parametro.idEstadoReciboFE_PENDIENTE.getInt() == tbComprobanteNota.getIdEstadoReciboT()) {
                        Parametro tipoNotaElectronica = Parametro.getTipoComprobanteFacturacionElectronica(tbComprobanteNota.getIdTipoComprobanteT());
                        switch (tipoNotaElectronica) {
                            case idTipoComprobanteFE_NOTA_CREDITO:
                                toComprobante = Utiles_Convert_Entidad_TO.convierteTbComprobantePagoATO(tbComprobanteNota);
                                toComprobante.setTotalPendiente(toComprobante.getTotalPendiente().negate());
                                totalAPagar = totalAPagar.add(toComprobante.getTotalPendiente());
                                listaComprobantesNotas.add(toComprobante);
                                break;
                            case idTipoComprobanteFE_NOTA_DEBITO:
                                toComprobante = Utiles_Convert_Entidad_TO.convierteTbComprobantePagoATO(tbComprobanteNota);
                                totalAPagar = totalAPagar.add(toComprobante.getTotalPendiente());
                                listaComprobantesNotas.add(toComprobante);
                                break;
                        }
                    }
                }
                pagoComprobante.setListaComprobantesNotas(listaComprobantesNotas);
            }
        }
        pagoComprobante.setTotalAPagar(totalAPagar);
        return pagoComprobante;
    }

    @Override
    public TO_ReciboPagado pagarComprobanteElectronico(PagoRecibo pagoRecibo, List<TO_ComprobanteElectronico> comprobantes) throws Exception {
        TO_ReciboPagado toReciboPagado = null;
        Session s = null;
        Transaction tx = null;
        boolean solouncomprobante;
        int cantidadDocumentosAPagar = 0;
        Long idCorrTicketPrimerRecibo = null, numeroAsiento;
        try {
            s = Sesion.getSesionComercial();
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            BigDecimal montoCaja = BigDecimal.ZERO;
            tx = s.beginTransaction();
            tx.begin();
            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
            TbSuministro suministro = null;
            String dniRecaudador = servicioUsuario.getDniUsuario();
            Fecha now = new Fecha();
            TbRecaudador recaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.FALSE);
            TbOficinaRecaudacion oficina = recaudador.getTbOficinaRecaudacion();
            TbComprobantePago tbComprobante, tbComprobanteAfecto = null, tbComprobanteAux = null;
            Parametro tipoComprobante;
            Integer provinciaDoc = null, distritoDoc = null, provinciaPagoDoc = null, distritoPagoDoc = null, idTipoDocSust = -1;
            Long numSolicitud;
            if (comprobantes != null && !comprobantes.isEmpty()) {
                solouncomprobante = comprobantes.size() == 1;
                for (TO_ComprobanteElectronico ce : comprobantes) {
                    tbComprobante = tbComprobantePagoFacadeLocal.find(s, ce.getIdCorrComprobante());
                    if (suministro == null && tbComprobante.getNumInscripcion() != null) {
                        suministro = tbSuministroFacadeLocal.find(s, tbComprobante.getNumInscripcion());
                    }
                    if (tbComprobante.getTbComprobantePago() != null) {
                        tbComprobanteAfecto = tbComprobantePagoFacadeLocal.find(s, tbComprobante.getTbComprobantePago().getIdCorrComprobante());
                    }
                    numSolicitud = tbComprobante.getNumSolicitud();
                    tipoComprobante = Parametro.getTipoComprobanteFacturacionElectronica(tbComprobante.getIdTipoComprobanteT());
                    toReciboPagado = pagarComprobanteFacturacionElectronica(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, pagoRecibo, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now, null);
                    montoCaja = montoCaja.add(tipoComprobante.compare(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) ? tbComprobante.getTotalPendiente().negate() : tbComprobante.getTotalPendiente());
                    if (cantidadDocumentosAPagar == 0) {
                        provinciaDoc = tbComprobante.getIdProvinciaGeneracion();
                        distritoDoc = tbComprobante.getIdDistritoGeneracion();
                        provinciaPagoDoc = tbComprobante.getIdProvinciaCancelado();
                        distritoPagoDoc = tbComprobante.getIdDistritoCancelado();
                        tbComprobanteAux = tbComprobante;
                        switch (tipoComprobante) {
                            case idTipoComprobanteFE_FACTURA:
                                idTipoDocSust = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
                                break;
                            case idTipoComprobanteFE_BOLETA_VENTA:
                                idTipoDocSust = Parametro.idTipoDocumentoSustentoBVELEC_ASIENTOS_CONTABLES.getInt();
                                break;
                            case idTipoComprobanteFE_NOTA_CREDITO:
                                idTipoDocSust = Parametro.idTipoDocumentoSustentoNCELEC_ASIENTOS_CONTABLES.getInt();
                                break;
                            case idTipoComprobanteFE_NOTA_DEBITO:
                                idTipoDocSust = Parametro.idTipoDocumentoSustentoNDELEC_ASIENTOS_CONTABLES.getInt();
                                break;
                        }
                    }
                    idCorrTicketPrimerRecibo = idCorrTicketPrimerRecibo == null ? toReciboPagado.getIdCorrTicket() : idCorrTicketPrimerRecibo;
                    this.actualizarSolicitudServicioFacturaElectronica(s, tbComprobante, tbComprobante.getFechaCancelado(), dniRecaudador, numSolicitud);
                    cantidadDocumentosAPagar++;
                }
                /*Aqui se registra el asiento de caja*/
                if (tbComprobanteAux != null) {
                    //Hay que identificar si es un documento unico o multiples
                    if (solouncomprobante) {
                        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, idTipoDocSust, tbComprobanteAux.getReccolSerie(), tbComprobanteAux.getReccolCodigo(), tbComprobanteAux.getReccolVerificacion(), montoCaja, provinciaDoc, distritoDoc, tbComprobanteAux.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                    } else {
                        administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, idTipoDocSust, "", "", "", montoCaja, provinciaDoc, distritoDoc, tbComprobanteAux.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                    }
                }
                /*Fin del Asiento Caja*/
                if (idCorrTicketPrimerRecibo != null) {
                    DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicketPrimerRecibo, numeroAsiento);
                    administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, idCorrTicketPrimerRecibo);
                }
            }
            tx.commit();
            s.flush();
        } catch (Exception e) {
            verlog.warn("BusinessPagos, pagarComprobanteElectronico-------->" + e.getMessage(), e);
            if (tx != null /*&& !tx.wasCommitted()*/) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    public TO_ReciboPagado pagarComprobanteFacturacionElectronica(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now, Integer idMedioPagoT) throws Exception {
        TO_ReciboPagado toReciboPagado;
        validarPagoComprobanteElectronico(tbComprobante, tipoComprobante);
        tbComprobante = getPagoTbComprobanteElectronico(tbComprobante, tipoComprobante, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiariaPagoComprobElectr(s, tbComprobante, tipoComprobante, tbOficinaRecaudacion, idCorrTicket, pagoRecibo, idMedioPagoT);
        administrarPagosLocal.pagarComprobanteElectronico(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, tbRecaudacionDiaria, numeroAsiento, now);
        toReciboPagado = new TO_ReciboPagado();
        toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        return toReciboPagado;
    }

    //Copiado de pagarComprobanteFacturacionElectronica()
    public void aplicarComprobanteFacturacionElectronica(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, PagoRecibo pagoRecibo, Long idCorrTicket, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, String idUsuario, Fecha now, Integer idMedioPagoT) throws Exception {
        validarPagoComprobanteElectronico(tbComprobante, tipoComprobante);
        tbComprobante = getPagoTbComprobanteElectronico(tbComprobante, tipoComprobante, tbOficinaRecaudacion, pagoRecibo.getIdTipoPagoT(), idUsuario, now);
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiariaPagoComprobElectr(s, tbComprobante, tipoComprobante, tbOficinaRecaudacion, idCorrTicket, pagoRecibo, idMedioPagoT);
        administrarPagosLocal.aplicarComprobanteElectronico(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, tbRecaudacionDiaria, numeroAsiento, now);
    }

    public void validarPagoComprobanteElectronico(TbComprobantePago tbComprobante, Parametro tipoComprobante) {
        if (tbComprobante == null) {
            throw new ExceptionAdministrarPagos("EL COMPROBANTE ELECTR&Oacute;NICO NO EXISTE");
        }
        String fechaCancelado;
        Parametro estadoPagoCE = Parametro.getEstadoPagoComprobanteElectronico(tbComprobante.getIdEstadoReciboT());
        switch (estadoPagoCE) {
            case idEstadoReciboFE_PENDIENTE:
            case idEstadoReciboFE_EN_NOTA_CREDITO:
            case idEstadoReciboFE_EN_NOTA_DEBITO:
                break;
            case idEstadoReciboFE_CANCELADO:
                fechaCancelado = (new Fecha(tbComprobante.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("LA " + tipoComprobante.getDescripcion() + " " + Funciones.generarCodigoRecibo(tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion()) + " YA HA SIDO PAGADA EL " + fechaCancelado);
            case idEstadoReciboFE_APLICADO:
                fechaCancelado = (new Fecha(tbComprobante.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("LA " + tipoComprobante.getDescripcion() + " " + Funciones.generarCodigoRecibo(tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion()) + " YA HA SIDO APLICA EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("LA " + tipoComprobante.getDescripcion() + " " + Funciones.generarCodigoRecibo(tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion()) + " NO PUEDE SER PAGADA POR ENCONTRARSE EN ESTADO " + estadoPagoCE.getDescripcion());
        }
    }

    public TbComprobantePago getPagoTbComprobanteElectronico(TbComprobantePago tbComprobante, Parametro tipoComprobante, TbOficinaRecaudacion tbOficinaRecaudacion, Integer idTipoPagoT, String dniRecaudador, Fecha now) {
        tbComprobante.setIdEstadoReciboT(tipoComprobante.compare(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) ? Parametro.idEstadoReciboFE_APLICADO.getShort() : Parametro.idEstadoReciboFE_CANCELADO.getShort());
        tbComprobante.setFechaCancelado(now.getDate());
        tbComprobante.setFechaRegistroPago(now.getDate());
        tbComprobante.setIdUsuarioPago(dniRecaudador);
        tbComprobante.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        tbComprobante.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        tbComprobante.setIdCorrTipoPagoRecibo(idTipoPagoT.longValue());
        return tbComprobante;
    }

    public TbRecaudacionDiaria getTbRecaudacionDiariaPagoComprobElectr(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbOficinaRecaudacion tbOficinaRecaudacion, Long idCorrTicket, PagoRecibo pagoRecibo, Integer idMedioPagoT) {
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        BigDecimal montoEntregado = pagoRecibo.getMontoEntregado();
        BigDecimal montoVuelto = pagoRecibo.getMontoVuelto();
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        TbRecaudacionDiaria tbRecaudacionDiaria = new TbRecaudacionDiaria();
        tbRecaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        tbRecaudacionDiaria.setDniRecaudador(tbComprobante.getIdUsuarioPago());
        tbRecaudacionDiaria.setDocumentoCodigo(tbComprobante.getReccolCodigo());
        tbRecaudacionDiaria.setDocumentoSerie(tbComprobante.getReccolSerie());
        tbRecaudacionDiaria.setDocumentoVerificacion(tbComprobante.getReccolVerificacion());
        tbRecaudacionDiaria.setFecha(tbComprobante.getFechaCancelado());
        tbRecaudacionDiaria.setHora(tbComprobante.getFechaCancelado());
        tbRecaudacionDiaria.setIdTipoComprobante(tipoComprobante.compare(Parametro.idTipoComprobanteFE_FACTURA.getVal()) ? Parametro.IdTipoComprobante_FACTURA.getInt() : Parametro.IdTipoComprobante_BOLETA.getInt());
        tbRecaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO.getInt());
        tbRecaudacionDiaria.setMontoRecaudado(tipoComprobante.compare(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) ? tbComprobante.getTotalPendiente().negate() : tbComprobante.getTotalPendiente());
        tbRecaudacionDiaria.setNumInscripcion(tbComprobante.getNumInscripcion());
        tbRecaudacionDiaria.setFlagSaneamiento(false);
        tbRecaudacionDiaria.setIdCorrOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        tbRecaudacionDiaria.setMontoEntregado(montoEntregado);
        tbRecaudacionDiaria.setMontoVuelto(montoVuelto);
        tbRecaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        tbRecaudacionDiaria.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tbComprobante.getIdCorrTipoPagoRecibo().intValue()));
        tbRecaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        tbRecaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbComprobante.getIdUsuarioPago());
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        if (idMedioPagoT != null) {
            tbRecaudacionDiaria.setIdMedioPagoT(idMedioPagoT);
        }
        return tbRecaudacionDiaria;
    }

    @Override
    public void autorizarPagoEspecialRecibos(TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
//            System.out.println("tbSuministroAutorizacionPagoEspecial: " + tbSuministroAutorizacionPagoEspecial.toString());
            s.save(tbSuministroAutorizacionPagoEspecial);
            s.flush();
            TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, tbSuministroAutorizacionPagoEspecial.getTbSuministro().getNumInscripcion());
            //tbNegociacion.setTbNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada); //Se guardará cuando se edite la negociacion
            //s.update(tbNegociacion);
            registrarComportamientoComercialAutorizarPagoEspecialRecibos(s, tbSuministro, tbSuministroAutorizacionPagoEspecial, Parametro.IdAnexo_AUTORIZACION_PAGO_ESPECIAL_RECIBOS.getInt());
            s.flush();
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.info("autorizarPagoEspecialRecibos : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    private void registrarComportamientoComercialAutorizarPagoEspecialRecibos(Session s, TbSuministro tbSuministro, TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial, Integer idTipoOperacionPagoEspecialRecibos) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL        
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE " + (idTipoOperacionPagoEspecialRecibos.equals(Parametro.IdAnexo_AUTORIZACION_PAGO_ESPECIAL_RECIBOS.getInt()) ? "AUTORIZÓ" : "REGISTRÓ") + " PAGO ESPECIAL DE RECIBOS A SUMINISTRO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(tbSuministroAutorizacionPagoEspecial.getFechaAutorizacion());
        comportamientoComercial.setIdTipoAnexo(idTipoOperacionPagoEspecialRecibos.equals(Parametro.IdAnexo_AUTORIZACION_PAGO_ESPECIAL_RECIBOS.getInt()) ? Parametro.IdAnexo_AUTORIZACION_PAGO_ESPECIAL_RECIBOS.getVal() : Parametro.IdAnexo_REGISTRO_PAGO_ESPECIAL_RECIBOS.getVal());
        comportamientoComercial.setNumAnexo(tbSuministroAutorizacionPagoEspecial.getIdCorrSuministroAutorizacionPagoEspecial().toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }

    @Override
    public void verificarAccesoUsuarioHost() throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            //String dniRecaudador = servicioUsuario.getDniUsuario();

            //TbRecaudadr tbRecaudador = (TbRecaudador) s.createCriteria(TbRecaudador.class).add(Restrictions.eq("tbRecaudadorPK.dniRecaudador", dniRecaudador)).uniqueResult();            
            //if(tbRecaudador == null) throw new ExceptionComercial("USUARIO NO ES RECAUDADOR");
            TbUsuario tbUsuario = servicioUsuario.getUsuario();
            String ipHostPermitido = tbUsuario.getIpHostPermitido();
            String nombreHostPermitido = tbUsuario.getNombreHostPermitido();

            InetAddress inetAddress = InetAddress.getLocalHost();
            String ipHostActual = inetAddress.getHostAddress();
            String nombreHostActual = inetAddress.getHostName();

            Boolean ipHostAccesoPermitido = Boolean.FALSE;
            Boolean nombreHostAccesoPermitido = Boolean.FALSE;

            if (ipHostPermitido == null) {
                ipHostAccesoPermitido = Boolean.TRUE;
            } else {
                String[] ipHostPermitidoArray = ipHostPermitido.split(",");
                for (String ipHost : ipHostPermitidoArray) {
//                        System.out.println("ip: "+ ipHost);
                    if ((ipHost.trim()).equals(ipHostActual)) {
                        ipHostAccesoPermitido = Boolean.TRUE;
                        break;
                    }
                }
            }
//            System.out.println("ipHostAccesoPermitido : " + ipHostAccesoPermitido + "(" + ipHostActual +")");

            if (nombreHostPermitido == null) {
                nombreHostAccesoPermitido = Boolean.TRUE;
            } else {
                String[] nombreHostPermitidoArray = nombreHostPermitido.split(",");
                for (String nombreHost : nombreHostPermitidoArray) {
//                        System.out.println("nombre: "+ nombreHost);
                    if ((nombreHost.trim()).equals(nombreHostActual)) {
                        nombreHostAccesoPermitido = Boolean.TRUE;
                        break;
                    }
                }
            }
//            System.out.println("nombreHostAccesoPermitido : " + nombreHostAccesoPermitido + "(" + nombreHostActual +")");

            if (!ipHostAccesoPermitido || !nombreHostAccesoPermitido) {
                throw new ExceptionComercial("ACCESO DESDE UBICACIÓN GEOGRÁFICA ACTUAL NO PERMITIDA PARA ESTA OPCIÓN (" + ipHostActual + " - " + nombreHostActual + ")");
            }

            s.flush();
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Long idCorrNcob) throws ExceptionRecaudacion {
        TbNotaCobranza tbNotaCobranza = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbNotaCobranza = this.administrarPagosLocal.buscarNotaCobranzaXIdCorrNcob(s, idCorrNcob);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbNotaCobranza;
    }

    @Override
    public String buscarIdRecaudadorElectronico(String idTipoRecaudadorElectronico) throws Exception {
        Session s = null;
        String idRecaudadorElectronico = null;
        TbRecaudador tbRecaudador;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudador = (TbRecaudador) s.getNamedQuery("TbRecaudador.findByTipoRecaudadorElectronico")
                    .setString("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico)
                    .uniqueResult();
            if (tbRecaudador == null) {
                throw new ExceptionComercial("RECAUDADOR NO ENCONTRADO");
            }

            if (!tbRecaudador.isFlagHabilitado()) {
                throw new ExceptionComercial("RECAUDADOR ELECTRÓNICO NO SE ENCUENTRA HABILITADO");
            }

            if (!tbRecaudador.getFlagRecaudadorElectronico()) {
                throw new ExceptionComercial("NO ES RECAUDADOR ELECTRÓNICO");
            }
            idRecaudadorElectronico = tbRecaudador.getTbRecaudadorPK().getDniRecaudador();
        } finally {
            Sesion.cerrarSession(s);
        }
        return idRecaudadorElectronico;
    }

    @Override
    public void registroPagoElectronico(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception {
        Session s = null;
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        TbSesionPagoVisa tbSesionPagoVisa;
        BigDecimal montoPagoElectronico;
        Long numSuministro;
        List<TbReciboFacturacion> listaRecibosFacturacion = new ArrayList<TbReciboFacturacion>(1);
        List<TbNota> listaNotas = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranza = new ArrayList<TbNotaCobranza>(1);
        try {
            Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
            if (param == null) {
                throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
            }
            Integer tipoPagoRecibo = param.getInt();
            s = Sesion.getSesionComercial();
            cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, idRecaudadorElectronico);
            if (cerroCajaRecaudacion) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }

            tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago").setString("tokenParaPago", tokenParaPago).uniqueResult();

            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            montoPagoElectronico = tbSesionPagoVisa.getTotalDeuda();
            numSuministro = tbSesionPagoVisa.getNumInscripcion();
            Short estadoReciboFacturacionPendiente = Parametro.IdEstadoPagoRF_PENDIENTE.getShort();
            Short estadoReciboFacturacionEnNC = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getShort();
            Short estadoReciboFacturacionEnND = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getShort();
            Short[] arregloEstadosReciboFacturacion = {estadoReciboFacturacionPendiente, estadoReciboFacturacionEnNC, estadoReciboFacturacionEnND};
            Boolean booleanFalse = Boolean.FALSE;
            listaRecibosFacturacion = s.createCriteria(TbReciboFacturacion.class)
                    .add(Restrictions.eq("tbSuministro.numInscripcion", numSuministro))
                    .add(Restrictions.in("idEstadoReciboT", arregloEstadosReciboFacturacion))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                    .addOrder(Order.asc("idCorrRecfac"))
                    .list();
            Short tipoNotaCredito = Parametro.IdTipoNotaT_CREDITO.getShort();
            Short tipoNotaDebito = Parametro.IdTipoNotaT_DEBITO.getShort();
            Short[] arregloTipoNotas = {tipoNotaCredito, tipoNotaDebito};
            listaNotas = s.createCriteria(TbNota.class)
                    .add(Restrictions.eq("numInscripcion", numSuministro))
                    .add(Restrictions.eq("idEstadoNotaT", Short.parseShort(Parametro.IdEstadoPagoN_PENDIENTE.getVal())))
                    .add(Restrictions.in("idTipoNota", arregloTipoNotas))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                    .addOrder(Order.asc("idCorrTbNota"))
                    .list();

            listaNotasCobranza = s.createCriteria(TbNotaCobranza.class)
                    .add(Restrictions.eq("numInscripcion", numSuministro))
                    .add(Restrictions.eq("idEstadoReciboT", Short.parseShort(Parametro.IdEstadoNotaCobranza_PENDIENTE.getVal())))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .addOrder(Order.asc("idCorrNcob"))
                    .list();
            BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
            if (listaRecibosFacturacion != null && !listaRecibosFacturacion.isEmpty()) {
                for (TbReciboFacturacion reciboFacturacion : listaRecibosFacturacion) {
                    montoRecibosAPagar = montoRecibosAPagar.add(reciboFacturacion.getTotalPendiente());
                }
            }
            if (listaNotas != null && !listaNotas.isEmpty()) {
                for (TbNota nota : listaNotas) {
                    if (tipoNotaDebito == nota.getIdTipoNota()) {
                        montoRecibosAPagar = montoRecibosAPagar.add(nota.getTotalNota());
                    } else {
                        montoRecibosAPagar = montoRecibosAPagar.subtract(nota.getTotalNota());
                    }
                }
            }
            String tipoOrigenNCobranzaSaldoPendiente = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal();
            String tipoOrigenNCobranzaRefinanciamiento = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal();
            String tipoOrigenNCobranzaAnulacionPagoFavor = Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal();
            String tipoOrigenNCobranzaAnticipoFacturado = Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal();
            String tipoOrigenNCobranzaTrasladoSaldoCargo = Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal();
            if (listaNotasCobranza != null && !listaNotasCobranza.isEmpty()) {
                for (TbNotaCobranza notaCobranza : listaNotasCobranza) {
                    String idTipoOrigenNotaCobranzaT = notaCobranza.getIdTipoOrigenNotaCobranzaT();
                    if (tipoOrigenNCobranzaSaldoPendiente.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaRefinanciamiento.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnulacionPagoFavor.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnticipoFacturado.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaTrasladoSaldoCargo.equals(idTipoOrigenNotaCobranzaT)) {
                        montoRecibosAPagar = montoRecibosAPagar.add(notaCobranza.getTotalPendiente());
                    } else {
                        montoRecibosAPagar = montoRecibosAPagar.subtract(notaCobranza.getTotalPendiente());
                    }
                }
            }
//            System.out.println("montoPagoElectronico: "+montoPagoElectronico);
//            System.out.println("montoRecibosAPagar: "+montoRecibosAPagar);
            if (montoRecibosAPagar.compareTo(BigDecimal.ZERO) <= 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, idRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
            } else {
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) == 0) {//PAGAR Y/O APLICAR TODOS LOS DOCUMENTOS
                    pagoElectronicoSuministro(s, listaRecibosFacturacion, listaNotas, listaNotasCobranza, idRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo, null);
                }
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) > 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                    generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, idRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
                }
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) < 0) {//GENERAR NOTA DE COBRANZA POR PAGO A CUENTA
                    generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, numSuministro, montoPagoElectronico, idRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private boolean cajeroCerroCajaRecaudacion(Session s, String idRecaudadorElectronico) {
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        TbCierreCajero cierreCajero;
        cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador=? order by o.idCorrCierreOperador desc ")
                .setString(0, idRecaudadorElectronico)
                .setMaxResults(1)
                .uniqueResult();
        if (cierreCajero != null) {
            String fechaActualSistema = new Fecha(Calendar.getInstance().getTime()).getFecha();
            String fechaCierreCajero = new Fecha(cierreCajero.getFecha()).getFecha();
            if (fechaActualSistema.equals(fechaCierreCajero)) {
                cerroCajaRecaudacion = Boolean.TRUE;
            }
        }
        return cerroCajaRecaudacion;
    }

    //PAGO VIA WEB
    private TO_ReciboPagado pagoElectronicoSuministro(Session s, List<TbReciboFacturacion> listaRecibosFacturacion, List<TbNota> listaNotas, List<TbNotaCobranza> listaNotasCobranza, String dniRecaudador, TbSesionPagoVisa tbSesionPagoVisa, Integer tipoPagoRecibo, String idCanal) throws Exception {
        TO_ReciboPagado toReciboPagado = null;
        Transaction tx = null;
        boolean pasoPrimerRecibo = false;
        Long idCorrTicketPrimerRecibo = null;
        Long numeroAsiento;
        try {
            List<PagoRecibo> listaPagoRecibos = getListaRecibosFacturacionPagoElectronico(listaRecibosFacturacion, tipoPagoRecibo);
//            verlog.info("DESPUES DE getListaParaPagarRecibosFacturacion");
            List<PagoRecibo> listaPagoNotas = getListaNotasParaPagoAplicacionPagoElectronico(listaNotas, tipoPagoRecibo, Parametro.IdTipoNotaT_DEBITO.getShort());
//            verlog.info("DESPUES DE getListaParaPagarNotas");
            List<PagoRecibo> listaDocumentosPagados = new ArrayList<PagoRecibo>(1);
            BigDecimal montoCaja = BigDecimal.ZERO;
            /*Unir Listas y ordernar por periodo*/
            List<PagoRecibo> documentosPagar = new ArrayList<PagoRecibo>(1);
            documentosPagar.addAll(listaPagoRecibos);
            documentosPagar.addAll(listaPagoNotas);
            Collections.sort(documentosPagar, new Comparator<PagoRecibo>() {

                @Override
                public int compare(PagoRecibo o1, PagoRecibo o2) {
                    if (o1.getPeriodoAnio().equals(o2.getPeriodoAnio())) {
                        return o1.getPeriodoMes().compareTo(o2.getPeriodoMes());
                    } else {
                        return o1.getPeriodoAnio().compareTo(o2.getPeriodoAnio());
                    }
                }
            });
            tx = s.beginTransaction();
            tx.begin();
            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
            TbSuministro suministro = null;
            Fecha now = new Fecha();
            TbRecaudador recaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.TRUE);
            TbOficinaRecaudacion oficina = recaudador.getTbOficinaRecaudacion();
            for (PagoRecibo documento : documentosPagar) {
                if (suministro == null) {
                    suministro = (TbSuministro) s.get(TbSuministro.class, documento.getNum_inscripcion());
                }
                switch (Parametro.getTipoDocumentoSustento(String.valueOf(documento.getIdTipoDocumentoSustento()))) {
                    case IdTipoDocumentoSustento_RF: {
                        toReciboPagado = pagarRecibosFacturacion(s, documento, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now, idCanal);
                        if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                            idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                            pasoPrimerRecibo = true;
                        }
                        listaDocumentosPagados.add(documento);
                        montoCaja = montoCaja.add(documento.getTotalAPagar());
                        break;
                    }
                    case IdTipoDocumentoSustento_ND: {
                        toReciboPagado = pagarNotaDebito(s, documento, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now);
                        if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                            idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                            pasoPrimerRecibo = true;
                        }
                        listaDocumentosPagados.add(documento);
                        montoCaja = montoCaja.add(documento.getTotalAPagar());
                        break;
                    }
                }
            }
            /*Aqui se empieza la parte para el pago de las notas de cobranza pendientes*/
            verlog.debug("Se procedera a manipular las notas de cobranza");
            List<PagoRecibo> notasCobranzaParaPago;
            List<PagoRecibo> notasCobranzaParaAplicacion;
            notasCobranzaParaPago = getListaParaPagarNotasCobranzaPagoElectronico(listaNotasCobranza, tipoPagoRecibo);
            notasCobranzaParaAplicacion = getListaParaAplicarNotasCobranzaPagoElectronico(listaNotasCobranza, tipoPagoRecibo);
            verlog.debug("Se pagaran " + notasCobranzaParaPago.size() + " notas de cobranza");
            for (PagoRecibo ncobpago : notasCobranzaParaPago) {
                if (suministro == null) {
                    suministro = (TbSuministro) s.get(TbSuministro.class, ncobpago.getNum_inscripcion());
                }
                toReciboPagado = pagarNotaCobranza(s, ncobpago, idCorrTicketPrimerRecibo, numeroAsiento, oficina, dniRecaudador, now);
                if (pasoPrimerRecibo == false) { // SI ES LA PRIMERA RECAUDACIÓN OBTENGO EL idCorrTicket. LAS SIGUIENTES RECAUDACIONES TENDRÁN EL MISMO idCorrTicket
                    idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
                    pasoPrimerRecibo = true;
                }
                montoCaja = montoCaja.add(ncobpago.getTotalAPagar());
                listaDocumentosPagados.add(ncobpago);
            }
            /*Aqui se empieza la parte para la aplicación de las notas de crédito*/
 /*-La logica sera que para aplicar una nota de credito se usaran los asientos del momento 3 Nota Credito*/
            List<PagoRecibo> notasCreditoParaAplicacion;
            notasCreditoParaAplicacion = getListaNotasParaPagoAplicacionPagoElectronico(listaNotas, tipoPagoRecibo, Parametro.IdTipoNotaT_CREDITO.getShort());;
            for (PagoRecibo pr : notasCreditoParaAplicacion) {
                BigDecimal rebaja = aplicarNotaCreditoDesdePagoElectronico(s, (TbNota) s.get(TbNota.class, pr.getIdCorr()), numeroAsiento, oficina, idCorrTicketPrimerRecibo, dniRecaudador, now, tipoPagoRecibo);
                montoCaja = montoCaja.subtract(rebaja);
            }
            /**/
 /*Aqui se empieza la parte para la aplicación de las notas de cobranza*/
 /**/
            for (PagoRecibo pr : notasCobranzaParaAplicacion) {
                BigDecimal rebaja = aplicarNotaCobranzaDesdePagoElectronico(s, (TbNotaCobranza) s.get(TbNotaCobranza.class, pr.getIdCorr()), numeroAsiento, oficina, idCorrTicketPrimerRecibo, dniRecaudador, now, tipoPagoRecibo);
                montoCaja = montoCaja.subtract(rebaja);
            }
            /**/
 /*Aqui se registra el asiento de caja*/
            Integer provinciaDoc = null;
            Integer distritoDoc = null;
            Integer provinciaPagoDoc = null;
            Integer distritoPagoDoc = null;
            TbSuministro tbSuministroDocumento;
            Object documentoBD;
            PagoRecibo dp = null;
            if (!listaDocumentosPagados.isEmpty()) {
                dp = listaDocumentosPagados.get(0);
                switch (Parametro.getTipoDocumentoSustento(String.valueOf(dp.getIdTipoDocumentoSustento()))) {
                    case IdTipoDocumentoSustento_RF: {
                        documentoBD = s.get(TbReciboFacturacion.class, dp.getIdCorr());
                        provinciaDoc = ((TbReciboFacturacion) documentoBD).getTbSuministro().getIdProvincia();
                        distritoDoc = ((TbReciboFacturacion) documentoBD).getTbSuministro().getIdDistrito();
                        provinciaPagoDoc = ((TbReciboFacturacion) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbReciboFacturacion) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                    case IdTipoDocumentoSustento_ND:
                    case IdTipoDocumentoSustento_NC: {
                        documentoBD = s.get(TbNota.class, dp.getIdCorr());
                        tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", ((TbNota) documentoBD).getNumInscripcion()))
                                .uniqueResult();
                        provinciaDoc = tbSuministroDocumento.getIdProvincia();
                        distritoDoc = tbSuministroDocumento.getIdDistrito();
                        provinciaPagoDoc = ((TbNota) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbNota) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                    case IdTipoDocumentoSustento_NCOB: {
                        documentoBD = s.get(TbNotaCobranza.class, dp.getIdCorr());
                        tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", ((TbNotaCobranza) documentoBD).getNumInscripcion()))
                                .uniqueResult();
                        provinciaDoc = tbSuministroDocumento.getIdProvincia();
                        distritoDoc = tbSuministroDocumento.getIdDistrito();
                        provinciaPagoDoc = ((TbNotaCobranza) documentoBD).getIdProvinciaCancelado();
                        distritoPagoDoc = ((TbNotaCobranza) documentoBD).getIdDistritoCancelado();
                        break;
                    }
                }
            }
            if (dp != null) {
                if (listaDocumentosPagados.size() == 1) { //Hay que identificar si es un documento unico o multiples
                    administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, dp.getIdTipoDocumentoSustento(),
                            dp.getSerie(), dp.getCodigo(), dp.getVerficacion(), montoCaja, provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                } else {
                    administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, -1,
                            "", "", "", montoCaja, provinciaDoc, distritoDoc, suministro.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
                }
            }
            DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicketPrimerRecibo, numeroAsiento);
            /*Fin del Asiento Caja*/
            //FINALIZANDO SESIÓN DE PAGO VISA
            if (tbSesionPagoVisa != null) {
                tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                tbSesionPagoVisa.setFlagPagoRealizado(Boolean.TRUE);
                tbSesionPagoVisa.setFechaPagoTransaccion(now.getDate());
                tbSesionPagoVisa.setIdCorrTicket(idCorrTicketPrimerRecibo);
                s.update(tbSesionPagoVisa);
            }

            tx.commit();
            s.flush();
        } catch (Exception e) {
            e.printStackTrace();
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return toReciboPagado;
    }

    //PAGO CON VISA
    private List<PagoRecibo> getListaRecibosFacturacionPagoElectronico(List<TbReciboFacturacion> listaRecibosFacturacion, Integer tipoPago) throws Exception {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(1);
        for (TbReciboFacturacion recibo : listaRecibosFacturacion) {
            PagoRecibo pr = new PagoRecibo();
            pr.setIdCorr(recibo.getIdCorrRecfac());
            pr.setCodigo(recibo.getReccolCodigo());
            pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getReccolSerie(), recibo.getReccolCodigo(), recibo.getReccolVerificacion()));
            pr.setIdTipoPagoT(tipoPago);
            pr.setSerie(recibo.getReccolSerie());
            pr.setVerficacion(recibo.getReccolVerificacion());
            pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_RF.getInt());
            pr.setPeriodoAnio(recibo.getAnioFacturacion());
            pr.setPeriodoMes(recibo.getMesFacturacion());
            pr.setNum_inscripcion(recibo.getTbSuministro().getNumInscripcion());
            pr.setTotalAPagar(recibo.getTotalPendiente());
            pr.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA NO SE REALIZARÁ CON REDONDEO NUEVO
            pr.setIdMedioPagoT(Parametro.idMedioPagoT_WEB.getInteger());
            lista.add(pr);
        }
        return lista;
    }

    private List<PagoRecibo> getListaNotasParaPagoAplicacionPagoElectronico(List<TbNota> listaNotas, Integer tipoPago, short idTipoNotaT) throws Exception {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(1);
        for (TbNota nota : listaNotas) {
            if (nota.getIdTipoNota() == idTipoNotaT) {
                TbReciboFacturacion fact = nota.getTbReciboFacturacion();
                TbReciboColateral col = nota.getTbReciboColateral();
                PagoRecibo pr = new PagoRecibo();
                pr.setIdCorr(nota.getIdCorrTbNota());
                pr.setCodigo(nota.getNotaCodigo());
                pr.setCodigoRecibo(Funciones.generarCodigoRecibo(nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion()));
                pr.setIdTipoPagoT(tipoPago);
                pr.setSerie(nota.getNotaSerie());
                pr.setVerficacion(nota.getNotaVerificacion());
                pr.setNum_inscripcion(nota.getNumInscripcion());
                if (fact != null) {
                    pr.setPeriodoAnio(nota.getTbReciboFacturacion().getAnioFacturacion());
                    pr.setPeriodoMes(nota.getTbReciboFacturacion().getMesFacturacion());
                } else if (col != null) {
                    Fecha fecCol = new Fecha(col.getFechaEmision());
                    pr.setPeriodoAnio(fecCol.getAnio());
                    pr.setPeriodoMes(fecCol.getMes() + 1);
                }
                switch (nota.getIdTipoNota()) {
                    case 1: {
                        pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NC.getInt());
                        break;
                    }
                    case 2: {
                        pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_ND.getInt());
                        break;
                    }
                }
                pr.setTotalAPagar(nota.getTotalNota());
                pr.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA NO SE REALIZARÁ CON REDONDEO NUEVO
                pr.setIdMedioPagoT(Parametro.idMedioPagoT_WEB.getInteger());
                lista.add(pr);
            }
        }
        return lista;
    }

    private List<PagoRecibo> getListaParaPagarNotasCobranzaPagoElectronico(List<TbNotaCobranza> listaNotasCobranza, Integer tipoPago) throws Exception {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(1);
        Calendar calendario = Calendar.getInstance();
        for (TbNotaCobranza recibo : listaNotasCobranza) {
            if (Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR || Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) == Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO) {
                PagoRecibo pr = new PagoRecibo();
                pr.setIdCorr(recibo.getIdCorrNcob());
                pr.setCodigo(recibo.getNcobCodigo());
                pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getNcobSerie(), recibo.getNcobCodigo(), recibo.getNcobVerificacion()));
                pr.setIdTipoPagoT(tipoPago);
                pr.setSerie(recibo.getNcobSerie());
                pr.setVerficacion(recibo.getNcobVerificacion());
                pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
                calendario.setTime(recibo.getFechaEmision());
                pr.setPeriodoAnio(calendario.get(Calendar.YEAR));
                pr.setPeriodoMes(calendario.get(Calendar.MONTH));
                pr.setNum_inscripcion(recibo.getNumInscripcion());
                pr.setTotalAPagar(recibo.getTotalPendiente());
                pr.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA NO SE REALIZARÁ CON REDONDEO NUEVO
                pr.setIdMedioPagoT(Parametro.idMedioPagoT_WEB.getInteger());
                lista.add(pr);
            }
        }
        return lista;
    }

    private List<PagoRecibo> getListaParaAplicarNotasCobranzaPagoElectronico(List<TbNotaCobranza> listaNotasCobranza, Integer tipoPago) throws Exception {
        List<PagoRecibo> lista = new ArrayList<PagoRecibo>(1);
        Calendar calendario = Calendar.getInstance();
        for (TbNotaCobranza recibo : listaNotasCobranza) {
            if (Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR && Parametro.getTipoOrigenNotaCobranza(recibo.getIdTipoOrigenNotaCobranzaT()) != Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO) {
                PagoRecibo pr = new PagoRecibo();
                pr.setIdCorr(recibo.getIdCorrNcob());
                pr.setCodigo(recibo.getNcobCodigo());
                pr.setCodigoRecibo(Funciones.generarCodigoRecibo(recibo.getNcobSerie(), recibo.getNcobCodigo(), recibo.getNcobVerificacion()));
                pr.setIdTipoPagoT(tipoPago);
                pr.setSerie(recibo.getNcobSerie());
                pr.setVerficacion(recibo.getNcobVerificacion());
                pr.setIdTipoDocumentoSustento(Parametro.IdTipoDocumentoSustento_NCOB.getInt());
                calendario.setTime(recibo.getFechaEmision());
                pr.setPeriodoAnio(calendario.get(Calendar.YEAR));
                pr.setPeriodoMes(calendario.get(Calendar.MONTH));
                pr.setNum_inscripcion(recibo.getNumInscripcion());
                pr.setTotalAPagar(recibo.getTotalPendiente());
                pr.setMontoRedondeo(BigDecimal.ZERO); //´PARA PAGO CON VISA NO SE REALIZARÁ CON REDONDEO NUEVO
                pr.setIdMedioPagoT(Parametro.idMedioPagoT_WEB.getInteger());
                lista.add(pr);
            }
        }
        return lista;
    }

    //METODO USADO PARA PAGO POR VISA Y POR SISGECO
    private BigDecimal aplicarNotaCobranzaDesdePagoElectronico(Session s, TbNotaCobranza notaCobranza, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, Long idCorrTicket, String idUsuario, Fecha now, Integer tipoPago) throws Exception {
        notaCobranza.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoNotaCobranza_APLICADA.getVal())); //APLICADA
        notaCobranza.setFechaCancelado(now.getDate());
        notaCobranza.setIdUsuarioPago(idUsuario);
        notaCobranza.setIdCorrTipoPagoRecibo(tipoPago);
        notaCobranza.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        notaCobranza.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        s.save(notaCobranza);
        TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", notaCobranza.getNumInscripcion())).uniqueResult();
        administrarPagosLocal.registrarAsientoAplicacionNotaCobranza(s, notaCobranza.getIdConcepto(), 1, new Fecha(notaCobranza.getFechaEmision()).getAnio(), new Fecha(notaCobranza.getFechaEmision()).getMes() + 1, notaCobranza.getNcobSerie(), notaCobranza.getNcobCodigo(), notaCobranza.getNcobVerificacion(), notaCobranza.getTotalPendiente().abs(), tbSuministroDocumento.getIdProvincia(), tbSuministroDocumento.getIdDistrito(), notaCobranza.getNumInscripcion(), "", "", "", "", numeroAsiento, notaCobranza.getIdProvinciaCancelado(), notaCobranza.getIdDistritoCancelado(), new Fecha(notaCobranza.getFechaEmision()).getAnio(), new Fecha(notaCobranza.getFechaEmision()).getMes() + 1);
        PagoRecibo pagoRecibo = new PagoRecibo(Parametro.idMedioPagoT_WEB.getInteger());
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCobranzaPorAplicar(s, notaCobranza, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCobranza_CuentaCorriente(s, notaCobranza, tbRecaudacionDiaria);
        return notaCobranza.getTotalPendiente();
    }

    private BigDecimal aplicarNotaCreditoDesdePagoElectronico(Session s, TbNota nota, Long numeroAsiento, TbOficinaRecaudacion tbOficinaRecaudacion, Long idCorrTicket, String idUsuario, Fecha now, Integer tipoPago) throws Exception {
        nota.setFechaCancelado(now.getDate());
        nota.setFechaRegistroPago(now.getDate());
        nota.setIdUsuarioPago(idUsuario);
        nota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tipoPago));
        nota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
        nota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
        nota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
        s.save(nota);
        registrarAsientosContablesAplicacionNCredito(s, nota, numeroAsiento);
        PagoRecibo pagoRecibo = new PagoRecibo(Parametro.idMedioPagoT_WEB.getInteger());
        TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_PagoNotaCredito(s, nota, tbOficinaRecaudacion, pagoRecibo, idCorrTicket);
        administrarPagosLocal.registrarAplicacionNotaCredito_CuentaCorriente(s, nota, tbRecaudacionDiaria);
        return nota.getTotalNota();
    }

    private Long generarNotaCobranzaPagoElectronico(Session s, Parametro parametroIdTipoOrigenNotaCobranza, Parametro parametroIdConceptoCTACTE_NOTA_COBRANZA, Long numInscripcion, BigDecimal montoPagoElectronico, String dniRecaudador, Integer tipoPagoRecibo, TbSesionPagoVisa tbSesionPagoVisa, String idCanal) throws Exception {
        Transaction tx = null;
        TbSuministro tbSuministro = null;
        TbCliente titularSuministro = null;
        Fecha now = new Fecha();
        Long idCorrTicket;
        try {
            tx = s.beginTransaction();
            tx.begin();
            TbRecaudador recaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, dniRecaudador, Boolean.TRUE);
            TbOficinaRecaudacion oficina = recaudador.getTbOficinaRecaudacion();
            tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            titularSuministro = beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, tbSuministro.getNumInscripcion());
            PagoRecibo pagoRecibo = new PagoRecibo();
            pagoRecibo.setNum_inscripcion(tbSuministro.getNumInscripcion());
            pagoRecibo.setIdTipoPagoT(tipoPagoRecibo);
            pagoRecibo.setTotalAPagar(montoPagoElectronico);
            NotaCobranza ncPagoACuenta = getNotaCobranzaParaPagoElectronico(parametroIdTipoOrigenNotaCobranza, pagoRecibo, titularSuministro, dniRecaudador, tbSuministro, now.getDate());
            TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncPagoACuenta);
            TbRecaudacionDiaria tbRecaudacionDiaria = getRecaudacionDiaria_PagoElectronico(s, tbNotaCobranza, dniRecaudador, oficina.getIdCorrOficinaRecaudacion(), null, idCanal);
            TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = getCuentaCorrienteDetallePorNotaCobranza_PagoElectronico(s, tbNotaCobranza, parametroIdConceptoCTACTE_NOTA_COBRANZA, tbRecaudacionDiaria.getIdCorrTicket());
            administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
            if (tbSesionPagoVisa != null) {
                tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                tbSesionPagoVisa.setFlagPagoRealizado(Boolean.TRUE);
                tbSesionPagoVisa.setFechaPagoTransaccion(now.getDate());
                tbSesionPagoVisa.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
                s.update(tbSesionPagoVisa);
            }
            tx.commit();
            s.flush();
            idCorrTicket = tbRecaudacionDiaria.getIdCorrTicket();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return idCorrTicket;
    }

    private NotaCobranza getNotaCobranzaParaPagoElectronico(Parametro parametroIdTipoOrigenNotaCobranza, PagoRecibo pagoRecibo, TbCliente titularSuministro, String usuarioFacturacion, TbSuministro tbSuministro, Date fechaPago) throws Exception {
        TbClientePK pkTitular = titularSuministro.getTbClientePK();
        NotaCobranza notaCobranza = new NotaCobranza();
        Date fecha = Calendar.getInstance().getTime();
        notaCobranza.setIdEstadoReciboT((short) Parametro.IdEstadoNotaCobranza_PENDIENTE.getInt());
        notaCobranza.setFechaEmision(fecha);
        notaCobranza.setTotalPendiente(pagoRecibo.getTotalAPagar());
        notaCobranza.setRedondeo(BigDecimal.ZERO);
        notaCobranza.setIdTipoDocumentoT(pkTitular.getIdTipoDocumentoT());
        notaCobranza.setIdCliente(pkTitular.getIdCliente());
        notaCobranza.setNombreCompletoCliente(Funciones.getNombreCompletoApellidosNombre(titularSuministro.getNombreCliente(), titularSuministro.getApellidoPaterno(), titularSuministro.getApellidoMaterno()));
        notaCobranza.setIdUsuarioFacturacion(usuarioFacturacion);
        notaCobranza.setNumInscripcion(pagoRecibo.getNum_inscripcion());
        notaCobranza.setIdTipoOrigenNotaCobranzaT(parametroIdTipoOrigenNotaCobranza.getVal());
        notaCobranza.setIdCorrTipoPagoRecibo(pagoRecibo.getIdTipoPagoT());
        notaCobranza.setDireccionCompleta(tbSuministro.getDireccionPredio());
        notaCobranza.setIdProvincia(tbSuministro.getIdProvincia());
        notaCobranza.setIdDistrito(tbSuministro.getIdDistrito());
        notaCobranza.setFechaRegistroPago(fechaPago != null ? fechaPago : fecha);
        switch (parametroIdTipoOrigenNotaCobranza) {
            case IdTipoOrigenNotaCobranza_PAGO_ANTICIPO:
                notaCobranza.setIdConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_ANTICIPO.getInt());
                notaCobranza.setDescripcionConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_ANTICIPO.getDescripcion());
                break;
            case IdTipoOrigenNotaCobranza_PAGO_A_CUENTA:
                notaCobranza.setIdConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_PAGO_A_CUENTA.getInt());
                notaCobranza.setDescripcionConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_PAGO_A_CUENTA.getDescripcion());
                break;
        }
        return notaCobranza;
    }

    private TbRecaudacionDiaria getRecaudacionDiaria_PagoElectronico(Session s, TbNotaCobranza tbNotaCobranza, String dniRecaudador, Long idCorrOficina, Long idCorrTicket, String idCanal) {
        Fecha now = new Fecha();
        Long secuencia = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setDniRecaudador(dniRecaudador);
        recaudacionDiaria.setDocumentoCodigo(tbNotaCobranza.getNcobCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNotaCobranza.getNcobSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNotaCobranza.getNcobVerificacion());
        recaudacionDiaria.setFecha(now.getDate());
        recaudacionDiaria.setHora(now.getDate());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente());
        recaudacionDiaria.setNumInscripcion(tbNotaCobranza.getNumInscripcion());
        recaudacionDiaria.setFlagSaneamiento(Boolean.FALSE);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(idCorrOficina);
        recaudacionDiaria.setIdCorrTicket(idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tbNotaCobranza.getIdCorrTipoPagoRecibo()));
        recaudacionDiaria.setIdCanal(idCanal);
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        return recaudacionDiaria;
    }

    private TbCuentaCorrienteDetalle getCuentaCorrienteDetallePorNotaCobranza_PagoElectronico(Session s, TbNotaCobranza tbNotaCobranza, Parametro idConceptoCtaCteNotCob, Long idCorrTicket) {
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        TbCuentaCorrienteDetalle corrienteDetalleActual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1")
                .setLong(0, tbNotaCobranza.getNumInscripcion()).setMaxResults(1).uniqueResult();
        BigDecimal abono = BigDecimal.ZERO, cargo = BigDecimal.ZERO, saldo;
        Fecha now = new Fecha();
        if (idConceptoCtaCteNotCob.getInt() == Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_SALDO_PENDIENTE.getInt()) {
            cargo = tbNotaCobranza.getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().add(cargo);
        } else {
            abono = tbNotaCobranza.getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().subtract(abono);
        }
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(tbNotaCobranza.getNumInscripcion()));
        ccd.setMontoAbono(abono);
        ccd.setTbNotaCobranza(tbNotaCobranza);
        ccd.setIdCorrConceptoCuentaCorriente(idConceptoCtaCteNotCob.getInt());
        ccd.setMontoCargo(cargo);
        ccd.setFecha(now.getDate());
        ccd.setHora(now.getDate());
        ccd.setMontoSaldo(saldo);
        ccd.setIdCorrTicket(idCorrTicket);
        return ccd;
    }

    @Override
    public Long registroPagoCajeroElectronicoSinSession(Session s, Long numSuministro, BigDecimal montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion) throws Exception {
//        Session s = null;
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        BigDecimal montoPagoElectronico;
        List<TbReciboFacturacion> listaRecibosFacturacion = new ArrayList<TbReciboFacturacion>(1);
        List<TbNota> listaNotas = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranza = new ArrayList<TbNotaCobranza>(1);
        Long idCorrTicket = null;
        /*try{*/
        Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
        if (param == null) {
            throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
        }
        Integer tipoPagoRecibo = param.getInt();
//            s = Sesion.getSesionComercial();
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                .setLong("numInscripcion", numSuministro).uniqueResult();
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        }
        cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, dniRecaudadorElectronico);
        if (cerroCajaRecaudacion) {
            throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
        }
        montoPagoElectronico = montoDeuda;
        Short estadoReciboFacturacionPendiente = Parametro.IdEstadoPagoRF_PENDIENTE.getShort();
        Short estadoReciboFacturacionEnNC = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getShort();
        Short estadoReciboFacturacionEnND = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getShort();
        Short[] arregloEstadosReciboFacturacion = {estadoReciboFacturacionPendiente, estadoReciboFacturacionEnNC, estadoReciboFacturacionEnND};
        Boolean booleanFalse = Boolean.FALSE;
        listaRecibosFacturacion = s.createCriteria(TbReciboFacturacion.class)
                .add(Restrictions.eq("tbSuministro.numInscripcion", numSuministro))
                .add(Restrictions.in("idEstadoReciboT", arregloEstadosReciboFacturacion))
                .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                .add(Restrictions.eq("flagJudicial", booleanFalse))
                .add(Restrictions.eq("flagSaneado", booleanFalse))
                .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                .addOrder(Order.asc("idCorrRecfac"))
                .list();
        Short tipoNotaCredito = Parametro.IdTipoNotaT_CREDITO.getShort();
        Short tipoNotaDebito = Parametro.IdTipoNotaT_DEBITO.getShort();
        Short[] arregloTipoNotas = {tipoNotaCredito, tipoNotaDebito};
        listaNotas = s.createCriteria(TbNota.class)
                .add(Restrictions.eq("numInscripcion", numSuministro))
                .add(Restrictions.eq("idEstadoNotaT", Short.parseShort(Parametro.IdEstadoPagoN_PENDIENTE.getVal())))
                .add(Restrictions.in("idTipoNota", arregloTipoNotas))
                .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                .add(Restrictions.eq("flagJudicial", booleanFalse))
                .add(Restrictions.eq("flagSaneado", booleanFalse))
                .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                .addOrder(Order.asc("idCorrTbNota"))
                .list();

        listaNotasCobranza = s.createCriteria(TbNotaCobranza.class)
                .add(Restrictions.eq("numInscripcion", numSuministro))
                .add(Restrictions.eq("idEstadoReciboT", Short.parseShort(Parametro.IdEstadoNotaCobranza_PENDIENTE.getVal())))
                .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                .add(Restrictions.eq("flagJudicial", booleanFalse))
                .add(Restrictions.eq("flagSaneado", booleanFalse))
                .addOrder(Order.asc("idCorrNcob"))
                .list();
        BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
        if (listaRecibosFacturacion != null && !listaRecibosFacturacion.isEmpty()) {
            for (TbReciboFacturacion reciboFacturacion : listaRecibosFacturacion) {
                montoRecibosAPagar = montoRecibosAPagar.add(reciboFacturacion.getTotalPendiente());
            }
        }
        if (listaNotas != null && !listaNotas.isEmpty()) {
            for (TbNota nota : listaNotas) {
                if (tipoNotaDebito == nota.getIdTipoNota()) {
                    montoRecibosAPagar = montoRecibosAPagar.add(nota.getTotalNota());
                } else {
                    montoRecibosAPagar = montoRecibosAPagar.subtract(nota.getTotalNota());
                }
            }
        }
        String tipoOrigenNCobranzaSaldoPendiente = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal();
        String tipoOrigenNCobranzaRefinanciamiento = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal();
        String tipoOrigenNCobranzaAnulacionPagoFavor = Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal();
        String tipoOrigenNCobranzaAnticipoFacturado = Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal();
        String tipoOrigenNCobranzaTrasladoSaldoCargo = Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal();
        if (listaNotasCobranza != null && !listaNotasCobranza.isEmpty()) {
            for (TbNotaCobranza notaCobranza : listaNotasCobranza) {
                String idTipoOrigenNotaCobranzaT = notaCobranza.getIdTipoOrigenNotaCobranzaT();
                if (tipoOrigenNCobranzaSaldoPendiente.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaRefinanciamiento.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnulacionPagoFavor.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnticipoFacturado.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaTrasladoSaldoCargo.equals(idTipoOrigenNotaCobranzaT)) {
                    montoRecibosAPagar = montoRecibosAPagar.add(notaCobranza.getTotalPendiente());
                } else {
                    montoRecibosAPagar = montoRecibosAPagar.subtract(notaCobranza.getTotalPendiente());
                }
            }
        }
//            System.out.println("montoPagoElectronico: "+montoPagoElectronico);
//            System.out.println("montoRecibosAPagar: "+montoRecibosAPagar);
        TbSesionPagoVisa tbSesionPagoVisa = null;
        if (montoRecibosAPagar.compareTo(BigDecimal.ZERO) <= 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
            idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
        } else {
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) == 0) {//PAGAR Y/O APLICAR TODOS LOS DOCUMENTOS
                TO_ReciboPagado tO_ReciboPagado = pagoElectronicoSuministro(s, listaRecibosFacturacion, listaNotas, listaNotasCobranza, dniRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo, null);
                if (tO_ReciboPagado != null) {
                    idCorrTicket = tO_ReciboPagado.getIdCorrTicket();
                }
            }
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) > 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
            }
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) < 0) {//GENERAR NOTA DE COBRANZA POR PAGO A CUENTA
                idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, null);
            }
        }
        actualizarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, idCorrTicket, tipoPagoRecibo, s, false);
        /*} finally{
            Sesion.cerrarSession(s);  
        }*/
        return idCorrTicket;
    }

    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception {
        Session s = null;
        List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantes = null;
        TbRecaudacionDiaria tbRecaudacionDiaria;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiaria = (TbRecaudacionDiaria) s.getNamedQuery("TbRecaudacionDiaria.findByIdCorrTicket")
                    .setLong("idCorrTicket", nroTicket)
                    .setMaxResults(1)
                    .uniqueResult();
            validadRecaudacionDiariaParaAnulacionTicket(tbRecaudacionDiaria);
            transaccion = s.beginTransaction();
            transaccion.begin();
            listaComprobantes = this.administrarPagosLocal.anularPagoTicketRecaudacion(s, nroTicket, idUsuarioAnulacion, motivoAnulacion);
            if (tbRecaudacionDiariaAnulacionAutorizada != null) {
                s.update(tbRecaudacionDiariaAnulacionAutorizada);
                s.flush();
            }
            if (tbRecaudacionDiaria.getNumInscripcion() != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                TbUsuario tbUsuario = this.servicioUsuario.getUsuario(idUsuarioAnulacion);
                comportamientoComercial.setDescripcion("ANULACIÓN DE TICKET DE PAGO N° " + tbRecaudacionDiaria.getIdCorrTicket() + ", POR USUARIO " + tbUsuario.getIdUsuario() + " - " + tbUsuario.getNombreCalculado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ANULACION_TICKET_PAGO.getVal());
                comportamientoComercial.setNumAnexo("" + tbRecaudacionDiaria.getIdCorrTicket());
                comportamientoComercial.setTbSuministro(new TbSuministro(tbRecaudacionDiaria.getNumInscripcion()));
                comportamientoComercial.setIdUsuarioRegistro(tbUsuario.getIdUsuario());
                s.save(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaComprobantes;
    }

    @Override
    public void autorizarAnulacionPagoTicketRecaudacion(TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecaudacionDiaria tbRecaudacionDiaria;
            tbRecaudacionDiaria = (TbRecaudacionDiaria) s.getNamedQuery("TbRecaudacionDiaria.findByIdCorrTicket")
                    .setLong("idCorrTicket", tbRecaudacionDiariaAnulacionAutorizada.getIdCorrTicket())
                    .setMaxResults(1)
                    .uniqueResult();
            validadRecaudacionDiariaParaAnulacionTicket(tbRecaudacionDiaria);
            transaccion = s.beginTransaction();
            transaccion.begin();
            tbRecaudacionDiariaAnulacionAutorizada.setNumInscripcion(tbRecaudacionDiaria.getNumInscripcion());
            s.save(tbRecaudacionDiariaAnulacionAutorizada);
            s.flush();
            Long numSuministro = tbRecaudacionDiariaAnulacionAutorizada.getNumInscripcion();
            if (numSuministro != null) {
                TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                        .setLong("numInscripcion", numSuministro)
                        .uniqueResult();
                if (tbSuministro != null) {
                    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                    comportamientoComercial.setDescripcion("AUTORIZACIÓN DE ANULACIÓN DE TICKET DE PAGO N° " + tbRecaudacionDiaria.getIdCorrTicket() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                    comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ANULACION_TICKET_PAGO.getVal());
                    comportamientoComercial.setNumAnexo("" + tbRecaudacionDiaria.getIdCorrTicket());
                    comportamientoComercial.setTbSuministro(tbSuministro);
                    comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    s.save(comportamientoComercial);
                    s.flush();
                }
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbRecaudacionDiariaAnulacionAutorizada buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(Long idCorrTicket) throws Exception {
        Session s = null;
        TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiariaAnulacionAutorizada = (TbRecaudacionDiariaAnulacionAutorizada) s.createCriteria(TbRecaudacionDiariaAnulacionAutorizada.class)
                    .add(Restrictions.eq("idCorrTicket", idCorrTicket)).addOrder(Order.desc("idCorrRecaudacionDiariaAnulacionAutorizada"))
                    .setMaxResults(1)
                    .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecaudacionDiariaAnulacionAutorizada;
    }

    private void validadRecaudacionDiariaParaAnulacionTicket(TbRecaudacionDiaria tbRecaudacionDiaria) throws ExceptionComercial {
        String mensajeExcepcion;
        Date fechaActual = Calendar.getInstance().getTime();
        mensajeExcepcion = "NO SE PUEDE ANULAR TICKET DE PAGO: ";
        if (tbRecaudacionDiaria == null) {
            mensajeExcepcion += "\"TICKET DE PAGO NO ENCONTRADO\"";
            throw new ExceptionComercial(mensajeExcepcion);
        }
        if (tbRecaudacionDiaria.getTbDepositosComerciales() != null) {
            mensajeExcepcion += "\"TICKET ESTÁ EN PLANILLA DE DEPÓSITO\"";
            throw new ExceptionComercial(mensajeExcepcion);
        }
        if (tbRecaudacionDiaria.getTbCierreCajero() != null) {
            mensajeExcepcion += "\"TICKET ESTÁ EN PLANILLA DE CIERRE\"";
            throw new ExceptionComercial(mensajeExcepcion);
        }
        String miFechaActual = new Fecha(fechaActual).getFecha();
        String fechaRecaudacion = new Fecha(tbRecaudacionDiaria.getFecha()).getFecha();
        if (!miFechaActual.equals(fechaRecaudacion)) {
            mensajeExcepcion += "\"FECHA DE RECAUDACIÓN DE TICKET FUE EL " + fechaRecaudacion + "\"";
            throw new ExceptionComercial(mensajeExcepcion);
        }
    }

    @Override
    public DatosTicketPago buscarTicketPagoParaAnulacion(Long idCorrTicket) throws Exception {
        DatosTicketPago ticket = null;
        Session s = null;
        TbRecaudacionDiaria tbRecaudacionDiaria;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarPorTicket(s, idCorrTicket);
            validadRecaudacionDiariaParaAnulacionTicket(tbRecaudacionDiaria);
            ticket = administrarPagosLocal.getDatosTicketPagoCorregir(s, idCorrTicket);
            setPagoReciboEnTicketPago(ticket, tbRecaudacionDiaria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ticket;
    }

    @Override
    public Boolean pagarSuministrosPagoProgramado() throws Exception {
        Session s = null;
        Boolean resp = false;
        List<TbAfiliadoPagoProgramadoVisanet> listaTbAfiliadoPagoProgramadoVisanet;
        List<TbAfiliadoPagoProgramadoVisanetAutorizacion> listaAutorizacionesPendientesPago = null;
        Fecha hoy = null;
        System.out.println("Intentamos pagar pago programado");
        try {
            s = Sesion.getSesionComercial();
            hoy = new Fecha();
            //Inicia Pago Programado
            TbDatosConexionPagoProgramado tbDatosConexionPagoProgramado = (TbDatosConexionPagoProgramado) s.createCriteria(TbDatosConexionPagoProgramado.class).add(Restrictions.eq("flagHabilitado", Boolean.TRUE)).uniqueResult();
            if (tbDatosConexionPagoProgramado == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ DATOS DE CONEXIÓN PAGO PROGRAMADO");
            }
            //buscamos si hay pagos pendientes y los pagamos
            listaAutorizacionesPendientesPago = s.createCriteria(TbAfiliadoPagoProgramadoVisanetAutorizacion.class).add(Restrictions.eq("flagProcesoCompleto", Boolean.FALSE)).list();
            if (listaAutorizacionesPendientesPago != null) {
                resp = pagarPagoProgramadoPendientes(s, tbDatosConexionPagoProgramado.getUrlSecurity(), tbDatosConexionPagoProgramado.getAccessKey(), tbDatosConexionPagoProgramado.getSecretKey(), tbDatosConexionPagoProgramado.getUrlConsultarPedido() + tbDatosConexionPagoProgramado.getMerchant());
            }
            //Primero listamos los afiliados activos
            Integer diaMesActual = hoy.getDiaMes();

            listaTbAfiliadoPagoProgramadoVisanet = s.createCriteria(TbAfiliadoPagoProgramadoVisanet.class).add(Restrictions.eq("idEstadoAfiliacionT", Parametro.idEstadoAfiliacionVisanetPagoProgramado_AFILIADO.getVal())).add(
                    Restrictions.disjunction()
                            .add(Restrictions.eq("diaPago", diaMesActual + ""))
                            .add(Restrictions.eq("diaPago", Funciones.lpad(diaMesActual + "", '0', 2)))
                            .add(Restrictions.eq("diaPago", (diaMesActual - 2) + ""))
                            .add(Restrictions.eq("diaPago", Funciones.lpad((diaMesActual - 2) + "", '0', 2)))
                            .add(Restrictions.eq("diaPago", (diaMesActual - 4) + ""))
                            .add(Restrictions.eq("diaPago", Funciones.lpad((diaMesActual - 4) + "", '0', 2)))
                            .add(Restrictions.eq("diaPago", (diaMesActual - 6) + ""))
                            .add(Restrictions.eq("diaPago", Funciones.lpad((diaMesActual - 6) + "", '0', 2)))
                            .add(Restrictions.eq("diaPago", (diaMesActual - 8) + ""))
                            .add(Restrictions.eq("diaPago", Funciones.lpad((diaMesActual - 8) + "", '0', 2)))
            ).addOrder(Order.asc("numInscripcion")).list();

            for (TbAfiliadoPagoProgramadoVisanet afiliado : listaTbAfiliadoPagoProgramadoVisanet) {
                TbAfiliadoPagoProgramadoVisanetAutorizacion autorizacion = new TbAfiliadoPagoProgramadoVisanetAutorizacion();
                autorizacion.setIdCorrAfiliadoPagoProgramadoVisanet(afiliado);
                autorizacion.setFechaRegistro(hoy.getDate());
                autorizacion.setIdUsuarioRegistro("99999999");
                System.out.println("NUM_INSCRIPCION " + afiliado.getNumInscripcion() + " DIA " + afiliado.getDiaPago());
                //Verificamos Token Tarjeta
                String tokenVisa = VisanetUtil.crearTokenSeguridad(tbDatosConexionPagoProgramado.getUrlSecurity(), tbDatosConexionPagoProgramado.getAccessKey(), tbDatosConexionPagoProgramado.getSecretKey());
//                        System.out.println(" tokenVisa = |" + tokenVisa + "|");
                ResponseVerificarToken verificacion = VisanetUtil.verificarTokenTarjetaPagoProgramado(tbDatosConexionPagoProgramado.getUrlVerificarToken() + tbDatosConexionPagoProgramado.getMerchant(), afiliado.getToken(), tokenVisa);
                if (verificacion.getCard() != null) {
                    JSONObject card = verificacion.getCard();
                    String cardNumber = card.getString("cardNumber");
//                            Integer expirationMonth = card.getInt("expirationMonth");
//                            Integer expirationYear = card.getInt("expirationYear");
//                            JSONObject vault = verificacion.getVault();
//                            String expireOn = vault.getString("expireOn");
                    String ultimosCardRecibido = cardNumber.substring(cardNumber.length() - 4, cardNumber.length());
                    String ultimosCardGuardado = afiliado.getNumeroTarjeta().substring(afiliado.getNumeroTarjeta().length() - 4, afiliado.getNumeroTarjeta().length());
//                            System.out.println("ultimosCardRecibido = " + ultimosCardRecibido + " ultimosCardGuardado " + ultimosCardGuardado);
                    //Verificamos que la tarjeta no este vencida
                    Fecha fechaInicioMesFTA = new Fecha("01/" + Funciones.lpad(String.valueOf(afiliado.getMesVencimiento()), '0', 2) + "/" + afiliado.getAnioVencimiento());
                    Date diaInicioMesFTA = fechaInicioMesFTA.getDate();
                    Date diaFinMesFTA = fechaInicioMesFTA.sumarMesesFecha(diaInicioMesFTA, 1);
                    if ((hoy.getDate()).before(diaFinMesFTA)) {
                        if (ultimosCardRecibido.equals(ultimosCardGuardado)) {//Preguntamos si ultimos 4 digitos de tarjet es igual a guardado
                            //Procedemos a calcular deuda actual y enviar peticion de debito
                            BigDecimal deudaSuministro = (BigDecimal) s.createSQLQuery("SELECT f_get_deuda_suministro(?);").setLong(0, afiliado.getNumInscripcion()).uniqueResult();
                            String tokenTarjeta = afiliado.getToken();
                            String email = afiliado.getCorreoTarjetahabiente();
                            BigDecimal montoMaximo = (afiliado.getMontoMaximo() != null ? afiliado.getMontoMaximo() : BigDecimal.ZERO);
                            Boolean deudaClienteMayorCero = (deudaSuministro.compareTo(BigDecimal.ZERO) > 0);
                            System.out.println("deudaClienteMayorCero = " + (deudaClienteMayorCero ? "SI" : "NO"));
                            Boolean montoMaximoSuperiorADeuda = ((montoMaximo.compareTo(BigDecimal.ZERO) > 0) ? (montoMaximo.compareTo(deudaSuministro) >= 0) : true);
                            System.out.println("montoMaximoSuperiorADeuda = " + (montoMaximoSuperiorADeuda ? "SI" : "NO"));
                            //Buscamos si ya fue debitado en el mes
                            Integer mesActual = hoy.getMes();
                            Integer anioActual = hoy.getAnio();
                            Fecha fechaInicioMes = new Fecha("01/" + Funciones.lpad(String.valueOf(mesActual + 1), '0', 2) + "/" + anioActual);
                            Date diaInicioMes = fechaInicioMes.getDate();
                            Date diaFinMes = Fecha.sumarDiasToFecha(fechaInicioMes.sumarMesesFecha(diaInicioMes, 1), -1);
                            TbAfiliadoPagoProgramadoVisanetAutorizacion autorizadoMesActual = (TbAfiliadoPagoProgramadoVisanetAutorizacion) s.createCriteria(TbAfiliadoPagoProgramadoVisanetAutorizacion.class).add(Restrictions.eq("idCorrAfiliadoPagoProgramadoVisanet", afiliado)).add(Restrictions.eq("flagProcesoCompleto", Boolean.TRUE)).add(Restrictions.ge("fechaRegistroPago", diaInicioMes)).add(Restrictions.le("fechaRegistroPago", diaFinMes)).setMaxResults(1).uniqueResult();
                            Boolean noDebitadoMesEnCurso = (autorizadoMesActual == null);
                            System.out.println("SE HA DEBITADO EN EL MES EN CURSO = " + (!noDebitadoMesEnCurso ? "SI" : "NO"));
                            TbAfiliadoPagoProgramadoVisanetAutorizacion autorizacionIntentoAutorizadoHoy = (TbAfiliadoPagoProgramadoVisanetAutorizacion) s.createCriteria(TbAfiliadoPagoProgramadoVisanetAutorizacion.class).add(Restrictions.eq("idCorrAfiliadoPagoProgramadoVisanet", afiliado)).add(Restrictions.eq("flagProcesoCompleto", Boolean.TRUE)).add(Restrictions.ge("fechaRegistro", Fecha.obtenerInicioDia(hoy.getDate()))).setMaxResults(1).uniqueResult();
                            Boolean sinIntentoHoy = (autorizacionIntentoAutorizadoHoy == null);
                            System.out.println("SE HA REALIZADO PEDIDO HOY = " + (!sinIntentoHoy ? "SI" : "NO"));
                            if (deudaClienteMayorCero && montoMaximoSuperiorADeuda && noDebitadoMesEnCurso && sinIntentoHoy) {
                                //Generamos idpedido
                                Long idPedido = Long.parseLong(s.createSQLQuery("SELECT nextval('tb_afiliado_pago_programado_v_id_corr_afiliado_pago_progra_seq1')").uniqueResult().toString());
                                System.out.println("idPedido = " + idPedido);
                                autorizacion.setIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(idPedido);
                                ResponsePagoAutorizacion respuesta = null;
                                try {
                                    respuesta = VisanetUtil.autorizarCargoConToken(tbDatosConexionPagoProgramado.getUrlAutorizacion() + tbDatosConexionPagoProgramado.getMerchant(),
                                            tokenTarjeta, email, deudaSuministro, tokenVisa, idPedido);
                                    if (respuesta.getOrder() != null) {
                                        JSONObject order = respuesta.getOrder();
                                        String purchaseNumber = order.getString("purchaseNumber");
                                        System.out.println("purchaseNumber = " + purchaseNumber);
                                        Double authorizedAmount = order.getDouble("authorizedAmount");
                                        String authorizationCode = order.getString("authorizationCode");
                                        String actionCode = order.getString("actionCode");
                                        String traceNumber = order.getString("traceNumber");
                                        String transactionDate = order.getString("transactionDate");
                                        String transactionId = order.getString("transactionId");
                                        JSONObject dataMap = respuesta.getDataMap();
                                        String status = dataMap.getString("STATUS");
                                        String descripcionAccion = dataMap.getString("ACTION_DESCRIPTION");
                                        //Guardamos autorizacion para luego hacer seguimiento                                                                                
                                        autorizacion.setCodigoAutorizacion(authorizationCode);
                                        autorizacion.setCodigoAccion(actionCode);
                                        autorizacion.setNumeroRastreo(traceNumber);
                                        autorizacion.setFechaTransaccion(transactionDate);
                                        autorizacion.setIdTransaccion(transactionId);
                                        autorizacion.setMonto(new BigDecimal(authorizedAmount));
                                        autorizacion.setFlagProcesoCompleto(Boolean.FALSE);
                                        autorizacion.setStatus(status);
                                        autorizacion.setDescripcionAccion(descripcionAccion);
                                        s.save(autorizacion);
                                        s.flush();
                                    }
                                } catch (HttpClientErrorException hcee) {
                                    if (HttpStatus.BAD_REQUEST.equals(hcee.getStatusCode())) {
                                        JSONObject json = JSONObject.fromObject(hcee.getResponseBodyAsString());
                                        System.out.println("json = " + json);
                                        ResponsePagoAutorizacion rr = (ResponsePagoAutorizacion) JSONObject.toBean(json, ResponsePagoAutorizacion.class);

                                        JSONObject data = rr.getData();
                                        Double amount = data.getDouble("AMOUNT");
//                                                String authorizationCode = order.getString("authorizationCode");
                                        String actionCode = data.getString("ACTION_CODE");
                                        String traceNumber = data.optString("TRACE_NUMBER");
                                        String transactionDate = data.optString("TRANSACTION_DATE");
                                        String transactionId = data.optString("TRANSACTION_ID");
                                        String status = data.getString("STATUS");
                                        String descripcionAccion = data.getString("ACTION_DESCRIPTION");
                                        //Guardamos autorizacion para luego hacer seguimiento                                                                                
//                                                autorizacion.setCodigoAutorizacion(authorizationCode);
                                        autorizacion.setCodigoAccion(actionCode);
                                        autorizacion.setNumeroRastreo(traceNumber);
                                        autorizacion.setFechaTransaccion(transactionDate);
                                        autorizacion.setIdTransaccion(transactionId);
                                        autorizacion.setMonto(new BigDecimal(amount));//
                                        autorizacion.setFlagProcesoCompleto(Boolean.TRUE);//Se coloca true para que no vuelva a preguntar
                                        autorizacion.setStatus(status);
                                        autorizacion.setDescripcionAccion(descripcionAccion);
                                        s.save(autorizacion);
                                        s.flush();
                                        enviarEmailDebitoAutomaticoNiubiz(s, Parametro.idTipoAsuntoEmailNiubiz_ERROR_AL_DEBITAR, autorizacion, null);
                                    } else {
                                        System.out.println("CASO NO CONTEMPLADO");
                                    }
                                }
                            } else {
                                System.out.println("NO SE REALIZÓ EL PAGO PROGRAMADO: " + (!deudaClienteMayorCero ? "DEUDA CLIENTE MENOR O IGUAL A CERO(0) " : (!montoMaximoSuperiorADeuda ? "DEUDA SUPERA EL MONTO MÁXIMO" : (!noDebitadoMesEnCurso ? "YA SE HA DEBITADO EN EL MES EN CURSO" : (!sinIntentoHoy ? "YA SE HA REALIZADO UN INTENTO HOY" : "ERROR DESCONOCIDO")))));
                                if (noDebitadoMesEnCurso && sinIntentoHoy) {
                                    if (!deudaClienteMayorCero) {
//                                        enviarEmailDebitoAutomaticoNiubiz(s, Parametro.idTipoAsuntoEmailNiubiz_CLIENTE_SIN_DEUDA, autorizacion, null);
                                    } else if (!montoMaximoSuperiorADeuda) {
                                        enviarEmailDebitoAutomaticoNiubiz(s, Parametro.idTipoAsuntoEmailNiubiz_DEUDA_SUPERA_MONTO_MAXIMO, autorizacion, deudaSuministro.toString());
                                    } else {
                                        System.out.println("NO SE ENVIO CORREO");
                                    }
                                }
                            }
                        } else {
                            System.out.println("TOKEN PERTENECE A TARJETA DIFERENTE A TARJETA REGISTRADA");
                        }
                    } else {
                        enviarEmailDebitoAutomaticoNiubiz(s, Parametro.idTipoAsuntoEmailNiubiz_TARJETA_VENCIDA, autorizacion, diaFinMesFTA.toString());
                        System.out.println("TARJETA SE ENCUENTRA VENCIDA");
                    }
                } else {
                    System.out.println("NO SE PUEDE OBTENER TARJETA TOKENIZADA A PARTIR DE TOKEN");
                }
            }
            //Procedemos a dar por cancelado los montos 
            resp = pagarPagoProgramadoPendientes(s, tbDatosConexionPagoProgramado.getUrlSecurity(), tbDatosConexionPagoProgramado.getAccessKey(), tbDatosConexionPagoProgramado.getSecretKey(), tbDatosConexionPagoProgramado.getUrlConsultarPedido() + tbDatosConexionPagoProgramado.getMerchant());
//            resp=true;
            //Fin pago Programado
        } catch (Exception e) {
            verlog.warn("===pagarSuministrosPagoProgramado(BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return resp;
    }

    @Override
    public void registrarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico, Long numSuministro, BigDecimal montoDeuda) throws Exception {
        Session s = null;
        TbTransaccionPagoExterna tbTransaccionPagoExterna;
        try {
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                Fecha now = new Fecha();
                s = Sesion.getSesionComercial();
                TbTransaccionPagoExternaPK tbTransaccionPagoExternaPK = new TbTransaccionPagoExternaPK(idTransaccion, dniRecaudadorElectronico);
                tbTransaccionPagoExterna = new TbTransaccionPagoExterna();
                tbTransaccionPagoExterna.setTbTransaccionPagoExternaPK(tbTransaccionPagoExternaPK);
                tbTransaccionPagoExterna.setFechaRegistro(now.getDate());
                tbTransaccionPagoExterna.setHoraRegistro(now.getDate());
                tbTransaccionPagoExterna.setNumInscripcion(numSuministro);
                tbTransaccionPagoExterna.setMontoDeuda(montoDeuda);
                tbTransaccionPagoExterna.setReversoPago(Boolean.FALSE);
                s.save(tbTransaccionPagoExterna);
                s.flush();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void actualizarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudador, Long idTicketPago, Integer idTipoPago, Session s, boolean isPagoGenerico) throws Exception {
        TbTransaccionPagoExterna tbTransaccionPagoExterna;
        if (s != null) {
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                Fecha now = new Fecha();
                tbTransaccionPagoExterna = (TbTransaccionPagoExterna) s.getNamedQuery("TbTransaccionPagoExterna.findByPkTransaccionPagoExterna")
                        .setString("idTransaccionPagoExterna", idTransaccion)
                        .setString("dniRecaudador", dniRecaudador)
                        .uniqueResult();
                if (tbTransaccionPagoExterna == null) {
                    throw new ExceptionComercial("ID DE TRANSACCIÓN NO ENCONTRADO");
                }
                tbTransaccionPagoExterna.setFechaPago(now.getDate());
                tbTransaccionPagoExterna.setHoraPago(now.getDate());
                tbTransaccionPagoExterna.setIdCorrTicket(idTicketPago);
                tbTransaccionPagoExterna.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
                tbTransaccionPagoExterna.setEsPagoGenerico(isPagoGenerico);
                s.update(tbTransaccionPagoExterna);
                s.flush();
            }
        }
    }

    @Override
    public TbTransaccionPagoExterna buscarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico) throws Exception {
        Session s = null;
        TbTransaccionPagoExterna tbTransaccionPagoExterna = null;
        try {
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                s = Sesion.getSesionComercial();
                tbTransaccionPagoExterna = (TbTransaccionPagoExterna) s.getNamedQuery("TbTransaccionPagoExterna.findByPkTransaccionPagoExterna")
                        .setString("idTransaccionPagoExterna", idTransaccion)
                        .setString("dniRecaudador", dniRecaudadorElectronico)
                        .uniqueResult();
                if (tbTransaccionPagoExterna == null) {
                    throw new ExceptionComercial("ID DE TRANSACCIÓN NO ENCONTRADO");
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbTransaccionPagoExterna;
    }

    private Boolean pagarPagoProgramadoPendientes(Session s, String urlSecurity, String accessKey, String secretKey, String urlConsultarPedido) throws Exception {
        Boolean exito = false;
        Map condicionesUsuariosAutorizados;
        List<TbAfiliadoPagoProgramadoVisanetAutorizacion> listaTbAfiliadoPagoProgramadoVisanetAutorizacionSinCodAccion;
        List<TbAfiliadoPagoProgramadoVisanetAutorizacion> listaTbAfiliadoPagoProgramadoVisanetAutorizacionAutorizados;
        condicionesUsuariosAutorizados = new HashMap();
        condicionesUsuariosAutorizados.put("flagProcesoCompleto", Boolean.FALSE);
        listaTbAfiliadoPagoProgramadoVisanetAutorizacionSinCodAccion = s.createCriteria(TbAfiliadoPagoProgramadoVisanetAutorizacion.class).add(Restrictions.allEq(condicionesUsuariosAutorizados)).list();
        if (listaTbAfiliadoPagoProgramadoVisanetAutorizacionSinCodAccion != null) {
            //recorremos for para verificar si una autorizacion con codigoAccion 000 no se ha actualizado 
            String tokenVisa = VisanetUtil.crearTokenSeguridad(urlSecurity, accessKey, secretKey);
            if (tokenVisa != null) {
                for (TbAfiliadoPagoProgramadoVisanetAutorizacion autorizado : listaTbAfiliadoPagoProgramadoVisanetAutorizacionSinCodAccion) {
                    if (!("000".equals(autorizado.getCodigoAccion()))) {
                        ResponsePagoAutorizacion pagoAutorizado = VisanetUtil.consultarPedidoPagoProgramado(urlConsultarPedido + "/" + autorizado.getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(), tokenVisa, autorizado.getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion() + "");
                        if (pagoAutorizado.getDataMap() != null) {
                            System.out.println("getDataMap = " + pagoAutorizado.getDataMap());
                            JSONObject dataMap = pagoAutorizado.getDataMap();
                            String authorizationCode = dataMap.getString("AUTHORIZATION_CODE");
                            String actionCode = dataMap.getString("ACTION_CODE");
                            String traceNumber = dataMap.getString("TRACE_NUMBER");
                            String status = dataMap.getString("STATUS");
                            Double authorizedAmount = dataMap.getDouble("AMOUNT");
                            String transactionDate = dataMap.getString("TRANSACTION_DATE");
                            String transactionId = dataMap.getString("TRANSACTION_ID");
                            String descripcionAccion = dataMap.getString("ACTION_DESCRIPTION");
                            autorizado.setCodigoAutorizacion(authorizationCode);
                            autorizado.setCodigoAccion(actionCode);
                            autorizado.setNumeroRastreo(traceNumber);
                            autorizado.setFechaTransaccion(transactionDate);
                            autorizado.setIdTransaccion(transactionId);
                            autorizado.setMonto(new BigDecimal(authorizedAmount));
                            autorizado.setStatus(status);
                            autorizado.setDescripcionAccion(descripcionAccion);
                            s.update(autorizado);
                            s.flush();
                        }
                    }
                }
            }
        }
        //Solo buscamos los que esten autorizadas y pendiente de proceso
        condicionesUsuariosAutorizados.put("codigoAccion", "000");
        listaTbAfiliadoPagoProgramadoVisanetAutorizacionAutorizados = s.createCriteria(TbAfiliadoPagoProgramadoVisanetAutorizacion.class).add(Restrictions.allEq(condicionesUsuariosAutorizados)).list();
        if (listaTbAfiliadoPagoProgramadoVisanetAutorizacionAutorizados != null) {
            //recorremos for para realizar lo pagos
            for (TbAfiliadoPagoProgramadoVisanetAutorizacion autorizado : listaTbAfiliadoPagoProgramadoVisanetAutorizacionAutorizados) {
                Long idCorrTicket = registroPagoCajeroElectronicoSinSession(s, autorizado.getIdCorrAfiliadoPagoProgramadoVisanet().getNumInscripcion(),
                        autorizado.getMonto().setScale(2, RoundingMode.HALF_UP), Parametro.codRecaudadorPAGOPROGRAMADOVISANET.getVal(), Parametro.idTipoPagoRecibo_TARJETA_VISA.getVal(), null);
                if (idCorrTicket != null) {
                    autorizado.setFlagProcesoCompleto(Boolean.TRUE);
                    autorizado.setFechaRegistroPago(new Fecha().getDate());
                    autorizado.setIdUsuarioRegistroPago("99999999");
                    autorizado.setIdCorrTicket(idCorrTicket);
                    s.update(autorizado);
                    s.flush();
                    enviarEmailDebitoAutomaticoNiubiz(s, Parametro.idTipoAsuntoEmailNiubiz_DEBITO_EXITOSO, autorizado, null);
                }
            }
        }
        exito = true;
        return exito;
    }

    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada, TbTransaccionPagoExterna tbTransaccionPagoExterna) throws Exception {
        Session s = null;
        List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantes = null;
        TbRecaudacionDiaria tbRecaudacionDiaria;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiaria = (TbRecaudacionDiaria) s.getNamedQuery("TbRecaudacionDiaria.findByIdCorrTicket")
                    .setLong("idCorrTicket", nroTicket)
                    .setMaxResults(1)
                    .uniqueResult();
            validadRecaudacionDiariaParaAnulacionTicket(tbRecaudacionDiaria);
            transaccion = s.beginTransaction();
            transaccion.begin();
            listaComprobantes = this.administrarPagosLocal.anularPagoTicketRecaudacionNoTRACE(s, nroTicket, idUsuarioAnulacion, motivoAnulacion);
            if (tbTransaccionPagoExterna != null) {
                tbTransaccionPagoExterna.setReversoPago(Boolean.TRUE);
                s.update(tbTransaccionPagoExterna);
                s.flush();
            }
            if (tbRecaudacionDiariaAnulacionAutorizada != null) {
                s.update(tbRecaudacionDiariaAnulacionAutorizada);
                s.flush();
            }
            if (tbRecaudacionDiaria.getNumInscripcion() != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                TbUsuario tbUsuario = this.servicioUsuario.getUsuario(idUsuarioAnulacion);
                comportamientoComercial.setDescripcion("ANULACIÓN DE TICKET DE PAGO N° " + tbRecaudacionDiaria.getIdCorrTicket() + ", POR USUARIO " + tbUsuario.getIdUsuario() + " - " + tbUsuario.getNombreCalculado() + ", MOTIVO: " + motivoAnulacion.toUpperCase());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ANULACION_TICKET_PAGO.getVal());
                comportamientoComercial.setNumAnexo("" + tbRecaudacionDiaria.getIdCorrTicket());
                comportamientoComercial.setTbSuministro(new TbSuministro(tbRecaudacionDiaria.getNumInscripcion()));
                comportamientoComercial.setIdUsuarioRegistro(tbUsuario.getIdUsuario());
                s.save(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaComprobantes;
    }

    public void enviarEmailDebitoAutomaticoNiubiz(Session s, Parametro idTipoAsunto, TbAfiliadoPagoProgramadoVisanetAutorizacion autorizacion, String campoAdicional) throws ParseException {
        TbEmailDebitoAutomatico tbEmailDebitoAutomatico = new TbEmailDebitoAutomatico();
        Fecha hoy = new Fecha();
        Boolean flagIntentoDebito = false;
        /*
        Integer mesActual = hoy.getMes();
        Integer anioActual = hoy.getAnio();
        Fecha fechaInicioMes = new Fecha("01/" + Funciones.lpad(String.valueOf(mesActual + 1), '0', 2) + "/" + anioActual);

        Date diaInicioMes = fechaInicioMes.getDate();
        System.out.println("diaInicioMes = "+diaInicioMes);
        Date diaHoy = Fecha.obtenerInicioDia(diaInicioMes);
        System.out.println("diaHoy = "+diaHoy);
        System.out.println("diaInicioMes");
        //Verificamos que no haya sido enviado Correo de Debito Exitoso durante el mes hasta el dia anterior
        TbEmailDebitoAutomatico enviadoEmailAntesDeHoy = (TbEmailDebitoAutomatico) s.createCriteria(TbEmailDebitoAutomatico.class)
                .add(Restrictions.eq("numInscripcion", autorizacion.getIdCorrAfiliadoPagoProgramadoVisanet().getNumInscripcion()))
                .add(Restrictions.ge("fechaEnvio", diaInicioMes)).add(Restrictions.le("fechaEnvio", diaHoy))
                .add(Restrictions.eq("debitoRealizado", Boolean.TRUE)).setMaxResults(1).uniqueResult();
         */
        String asuntoEmail = "";
        String mensajeMailIntermedio = "";
        String inicioDocumento = "<!DOCTYPE html><html lang='es'><head><meta charset='utf-8'></head><body style='font-family: Candara;'>";
        String inicioContainer = "<div style='margin:0 auto;text-align:center;'>";
        String finContainer = "</div>";
        String finDocumento = " </body></html>";
        String color = "#337ab7";
        TbAfiliadoPagoProgramadoVisanet afiliado = autorizacion.getIdCorrAfiliadoPagoProgramadoVisanet();

        tbEmailDebitoAutomatico.setNumInscripcion(afiliado.getNumInscripcion());
        tbEmailDebitoAutomatico.setFechaEnvio(hoy.getDate());
        tbEmailDebitoAutomatico.setEmailDestinatario(afiliado.getCorreoTarjetahabiente());
        tbEmailDebitoAutomatico.setTarjetaAfiliada(afiliado.getNumeroTarjeta());
        tbEmailDebitoAutomatico.setIdTipoAsuntoEmailNiubizT(idTipoAsunto.getVal());
        tbEmailDebitoAutomatico.setIdUsuarioEnvio("99999999");
        tbEmailDebitoAutomatico.setIdCorrAfiliadoPagoProgramadoVisanet(afiliado.getIdCorrAfiliadoPagoProgramadoVisanet());
        switch (idTipoAsunto) {
            case idTipoAsuntoEmailNiubiz_DEBITO_EXITOSO:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.TRUE);
                tbEmailDebitoAutomatico.setMontoDebitado(autorizacion.getMonto());
                tbEmailDebitoAutomatico.setTicketPago(autorizacion.getIdCorrTicket());
                tbEmailDebitoAutomatico.setFechaPago(autorizacion.getFechaRegistroPago());
                tbEmailDebitoAutomatico.setIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(autorizacion.getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion());
                color = "#008F39";//Verde
                asuntoEmail = "DÉBITO AUTOMÁTICO PROCESADO CORRECTAMENTE - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>MONTO DEBITADO: " + "S/ " + (autorizacion.getMonto()).setScale(2, BigDecimal.ROUND_HALF_UP);
                mensajeMailIntermedio += "<br><br>TICKET DE PAGO: " + autorizacion.getIdCorrTicket();
                mensajeMailIntermedio += "<br><br>FECHA PAGO: " + Fecha.cambiarFormatoInmediato(autorizacion.getFechaRegistroPago(), "dd/MM/YYYY hh:mm:ss a");
                flagIntentoDebito = true;
                break;
            case idTipoAsuntoEmailNiubiz_ERROR_AL_DEBITAR:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                tbEmailDebitoAutomatico.setMontoDebitado(autorizacion.getMonto());
                tbEmailDebitoAutomatico.setIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(autorizacion.getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion());
                color = "#CB3234";//Rojo
                asuntoEmail = "ERROR AL DEBITAR DEUDA ACTUAL - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>MOTIVO:  Al intentar debitar se obtuvo el siguiente error: " + autorizacion.getDescripcionAccion() + ". Cuando no es posible debitar se realizan hasta cinco(5) intentos, cada dos(2) días, durante el mes, el próximo intento se realizará " + calcularProximoIntentoDebitoAutomatico(Integer.parseInt(afiliado.getDiaPago())) + (autorizacion.getMonto() != null ? ". Saldo actual S/ " + (autorizacion.getMonto()).setScale(2, BigDecimal.ROUND_HALF_UP) : "") + ". Recuerda tener saldo suficiente en tu tarjeta afiliada y que esté habilitada para pagos por internet.";
                flagIntentoDebito = true;
                break;
            case idTipoAsuntoEmailNiubiz_TARJETA_VENCIDA:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                asuntoEmail = "ERROR AL DEBITAR DEUDA ACTUAL - EPS GRAU S.A. ";
                color = "#CB3234";//Rojo
                mensajeMailIntermedio += "<br><br>MOTIVO:  La tarjeta afiliada al débito automático se encuentra vencida, por ello se ha procedido a desafiliarla automáticamente. Puede volver a afiliarse con otra tarjeta en el siguiente enlace: https://sisgeco.epsgrau.pe/sisgeco-ws/tokenizacion/solicitud_afiliacion. Recuerda que puedes pagar tu deuda por nuestra página web https://epsgrau.pe/webpage/oficinavirtual/pagos-digitales/ o por cualquiera de nuestros canales de recaudación.";
                afiliado.setIdEstadoAfiliacionT(Parametro.idEstadoAfiliacionVisanetPagoProgramado_DESAFILIADO.getVal());
                afiliado.setFechaBaja(hoy.getDate());
                s.update(afiliado);
                s.flush();
                flagIntentoDebito = true;
                break;
            case idTipoAsuntoEmailNiubiz_CLIENTE_SIN_DEUDA:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                color = "#474B4E";//Gris
                asuntoEmail = "NO SE REALIZÓ EL DÉBITO AUTOMÁTICO - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>MOTIVO:  No tiene deuda.";
                flagIntentoDebito = true;
                break;
            case idTipoAsuntoEmailNiubiz_DEUDA_SUPERA_MONTO_MAXIMO:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                color = "#CB3234";
                asuntoEmail = "NO SE REALIZÓ EL DÉBITO AUTOMÁTICO - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>MOTIVO:  Usted especificó como monto máximo S/ " + autorizacion.getIdCorrAfiliadoPagoProgramadoVisanet().getMontoMaximo() + " y su deuda actual es S/ " + campoAdicional + ". Si desea modificar el monto máximo puede enviar un correo a atencionclientegraupiura@epsgrau.com.pe con asunto SOLICITO INCREMENTAR MONTO MÁXIMO DE DEBITO AUTOMÁTICO y especifique cuál es nuevo monto que desea asignar, debe indicar su número de suministro y los últimos cuatro(4) dígitos de su tarjeta afiliada. Recuerda que puedes pagar tu deuda por nuestra página web https://epsgrau.pe/webpage/oficinavirtual/pagos-digitales/ o por cualquiera de nuestros canales de recaudación.";
                flagIntentoDebito = true;
                break;
            case idTipoAsuntoEmailNiubiz_DESAFILIACION_DEBITO_AUTOMATICO:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                color = "#1678A9";
                asuntoEmail = "DESAFILIACIÓN A DÉBITO AUTOMÁTICO - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>" + campoAdicional;
                tbEmailDebitoAutomatico.setDescripcion(campoAdicional);
                break;
            case idTipoAsuntoEmailNiubiz_ACTUALIZACION_AFILIACION_DEBITO_AUTOMATICO:
                tbEmailDebitoAutomatico.setDebitoRealizado(Boolean.FALSE);
                color = "#1678A9";
                asuntoEmail = "ACTUALIZACIÓN DE AFILIACIÓN A DÉBITO AUTOMÁTICO - EPS GRAU S.A. ";
                mensajeMailIntermedio += "<br><br>" + campoAdicional;
                tbEmailDebitoAutomatico.setDescripcion(campoAdicional);
                break;
            default:
                System.out.println("CASO NO CONTEMPLADO");
        }
        s.save(tbEmailDebitoAutomatico);
        s.flush();

        //Obtenemos correo de afiliacion                    
        /*
        TbEmailDebitoAutomatico tbEmailDebitoAutomatico = (TbEmailDebitoAutomatico) s.createCriteria(TbEmailDebitoAutomatico.class)
                .add(Restrictions.eq("numInscripcion", autorizacion.getIdCorrAfiliadoPagoProgramadoVisanet().getNumInscripcion()))
                .add(Restrictions.eq("numInscripcion", autorizacion.getIdCorrAfiliadoPagoProgramadoVisanet().getNumInscripcion()))
                .uniqueResult();*/
        //Enviamos Mensaje de Pago al correo
        String mensajeMail = "";

        mensajeMail += inicioDocumento;
        mensajeMail += inicioContainer;
        mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20518.png'/>";
        mensajeMail += "<br><br><p style='color: #071877;font-family:Candara;font-size:14px;'>HOLA " + afiliado.getNombreTarjetahabiente().toUpperCase() + ",";
        mensajeMail += "<br><br><p style='color: " + color + ";display: inline;font-family:Candara;font-size:16px;'>" + (flagIntentoDebito ? (!Parametro.idTipoAsuntoEmailNiubiz_DEBITO_EXITOSO.equals(idTipoAsunto) ? "NO " : "") + "SE HA REALIZADO EL DÉBITO AUTOMÁTICO DE SU TARJETA AFILIADA" : idTipoAsunto.getDescripcion()) + "</p>";
        mensajeMail += "<br><br><p style='color: #071877;font-family:Candara;font-size:14px;'>SUMINISTRO: " + afiliado.getNumInscripcion();
        mensajeMail += mensajeMailIntermedio;
        mensajeMail += "<br><br>TARJETA AFILIADA: " + afiliado.getNumeroTarjeta() + "</p>";
        if (flagIntentoDebito) {
            mensajeMail += "<br><br>Si deseas desafiliarte de débito automático o modificar el día de pago(Día en que se debita tu deuda de tu tarjeta afiliada) o el monto máximo(monto máximo a debitar por mes), escribe un correo a atencionclientegraupiura@epsgrau.com.pe indicando tu suministro y los últimos cuatro(4) dígitos de tu tarjeta afiliada. Si deseas realizar una modificación de la afiliación debes también indicar el nuevo día y/o el nuevo monto máximo</p>";
        }
        mensajeMail += "<br><br><p><img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20523.png'/></p>";
        mensajeMail += "<br><br><p style='font-family:Candara;font-size:13px;'><strong style='font-family:Candara;font-size:13px;'>Este correo es enviado automáticamente, por favor no respondas a este correo electrónico.</strong> Esta comunicación ha sido enviada por EPS GRAU S.A. El contenido de este email es confidencial, si lo ha recibido por error ignórelo.";
        mensajeMail += "<br><br>" + Fecha.cambiarFormatoInmediato(new Date(), "dd/MM/YYYY hh:mm:ss a") + "</p>";
        mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20519.png'/>";
        mensajeMail += finContainer;//fin de container
        mensajeMail += finDocumento;//fin de documento

        if (mensajero.conectarServidorMail()) {
            mensajero.completaDatos(mensajero.getUsuario(), afiliado.getCorreoTarjetahabiente(), asuntoEmail, mensajeMail, null, null, null, null);
            mensajero.ejecutarEnvio();
        }

    }

    private String calcularProximoIntentoDebitoAutomatico(Integer dia) throws ParseException {
        Fecha hoy = new Fecha();

        String proximoIntento = "";
        Integer numDiaActual = hoy.getDiaMes();
        System.out.println("DIA ACTUAL = " + numDiaActual);

        Integer mesActual = hoy.getMes();
        Integer anioActual = hoy.getAnio();
        Fecha fechaInicioMes = new Fecha("01/" + Funciones.lpad(String.valueOf(mesActual + 1), '0', 2) + "/" + anioActual);
        Fecha fechaInicioDebito = new Fecha(Funciones.lpad(String.valueOf(dia), '0', 2) + "/" + Funciones.lpad(String.valueOf(mesActual + 1), '0', 2) + "/" + anioActual);

        Date diaInicioMes = fechaInicioMes.getDate();
        Date diaFinMes = Fecha.sumarDiasToFecha(fechaInicioMes.sumarMesesFecha(diaInicioMes, 1), -1);

        Integer numDiaInicioDebito = fechaInicioDebito.getDiaMes();
        System.out.println("DIA INICIO DEBITO = " + numDiaInicioDebito);
        Integer numDiaFinMes = new Fecha(diaFinMes).getDiaMes();
        System.out.println("DIA FIN MES = " + numDiaFinMes);
        Integer numDiaAux = numDiaInicioDebito;
        for (int i = 0; i < 5; i++) {
            if (numDiaAux > numDiaActual && numDiaAux <= numDiaFinMes) {
                break;
            }
            numDiaAux += 2;
        }
        if (numDiaAux > numDiaFinMes) {
            proximoIntento = "el próximo mes, el día " + Fecha.cambiarFormatoInmediato(fechaInicioDebito.sumarMesesFecha(fechaInicioDebito.getDate(), 1), "dd/MM/YYYY");
        } else {
            proximoIntento = "el día " + Fecha.cambiarFormatoInmediato((new Fecha(Funciones.lpad(String.valueOf(numDiaAux), '0', 2) + "/" + Funciones.lpad(String.valueOf(mesActual + 1), '0', 2) + "/" + anioActual)).getDate(), "dd/MM/YYYY");
        }
        return proximoIntento;
    }

    @Override
    public void registrarTbTransaccionPagoExternaReversoNoTerminado(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion) throws Exception {
        Session s = null;
        TbTransaccionPagoExternaReversoNoTerminado tbTransaccionPagoExternaReversoNoTerminado;
        try {
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                Fecha now = new Fecha();
                s = Sesion.getSesionComercial();
                tbTransaccionPagoExternaReversoNoTerminado = new TbTransaccionPagoExternaReversoNoTerminado();
                tbTransaccionPagoExternaReversoNoTerminado.setIdTransaccionPagoExterna(idTransaccion);
                tbTransaccionPagoExternaReversoNoTerminado.setFechaRegistro(now.getDate());
                tbTransaccionPagoExternaReversoNoTerminado.setHoraRegistro(now.getDate());
                tbTransaccionPagoExternaReversoNoTerminado.setDniUsuarioReverso(idUsuarioAnulacion);
                tbTransaccionPagoExternaReversoNoTerminado.setMotivoReverso(motivoAnulacion);
                s.save(tbTransaccionPagoExternaReversoNoTerminado);
                s.flush();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registroPagoElectronico_Especial(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception {
        Session s = null;
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        TbSesionPagoVisa tbSesionPagoVisa;
        BigDecimal montoPagoElectronico;
        List<TbReciboFacturacion> listaRecibosFacturacion = new ArrayList<TbReciboFacturacion>(1);
        List<TbNota> listaNotas = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranza = new ArrayList<TbNotaCobranza>(1);
        Short tipoNotaDebito = Parametro.IdTipoNotaT_DEBITO.getShort();
        String tipoOrigenNCobranzaSaldoPendiente = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal();
        String tipoOrigenNCobranzaRefinanciamiento = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal();
        String tipoOrigenNCobranzaAnulacionPagoFavor = Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal();
        String tipoOrigenNCobranzaAnticipoFacturado = Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal();
        String tipoOrigenNCobranzaTrasladoSaldoCargo = Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal();
        try {
            Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
            if (param == null) {
                throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
            }
            Integer tipoPagoRecibo = param.getInt();
            s = Sesion.getSesionComercial();
            cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, idRecaudadorElectronico);
            if (cerroCajaRecaudacion) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }

            tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago")
                    .setString("tokenParaPago", tokenParaPago)
                    .uniqueResult();

            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos = s.getNamedQuery("TbSesionPagoVisaDetalleRecibos.findByIdTbSesionPagoVisa")
                    .setLong("idCorrSesionPagoVisa", tbSesionPagoVisa.getIdCorrSesionPagoVisa())
                    .list();
            if (listaSesionPagoVisaDetalleRecibos == null || listaSesionPagoVisaDetalleRecibos.isEmpty()) {
                throw new ExceptionComercial("NO SE ENCONTRARON RECIBOS A PAGAR EN LA SESIÓN DE PAGO VISA");
            }
            montoPagoElectronico = tbSesionPagoVisa.getMontoPagado();
            BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
            for (TbSesionPagoVisaDetalleRecibos tbSesionPagoVisaDetalleRecibos : listaSesionPagoVisaDetalleRecibos) {
                Parametro parametroTipoDocumentoSustento = Parametro.getTipoDocumentoSustento(tbSesionPagoVisaDetalleRecibos.getIdTipoDocumentoSustentoT());
                switch (parametroTipoDocumentoSustento) {
                    case IdTipoDocumentoSustento_RF:
                        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac")
                                .setLong("idCorrRecfac", tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo())
                                .uniqueResult();
                        if (tbReciboFacturacion == null) {
                            throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
                        }
                        montoRecibosAPagar = montoRecibosAPagar.add(tbReciboFacturacion.getTotalPendiente());
                        listaRecibosFacturacion.add(tbReciboFacturacion);
                        break;
                    case IdTipoDocumentoSustento_ND:
                    case IdTipoDocumentoSustento_NC:
                        TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota")
                                .setLong("idCorrTbNota", tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo())
                                .uniqueResult();
                        if (tbNota == null) {
                            throw new ExceptionComercial("NOTA NO ENCONTRADA");
                        }
                        if (tipoNotaDebito == tbNota.getIdTipoNota()) {
                            montoRecibosAPagar = montoRecibosAPagar.add(tbNota.getTotalNota());
                        } else {
                            montoRecibosAPagar = montoRecibosAPagar.subtract(tbNota.getTotalNota());
                        }
                        listaNotas.add(tbNota);
                        break;
                    case IdTipoDocumentoSustento_NCOB:
                        TbNotaCobranza tbNotaCobranza = (TbNotaCobranza) s.getNamedQuery("TbNotaCobranza.findByIdCorrNcob")
                                .setLong("idCorrNcob", tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo())
                                .uniqueResult();
                        if (tbNotaCobranza == null) {
                            throw new ExceptionComercial("NOTA DE COBRANZA NO ENCONTRADA");
                        }
                        String idTipoOrigenNotaCobranzaT = tbNotaCobranza.getIdTipoOrigenNotaCobranzaT();
                        if (tipoOrigenNCobranzaSaldoPendiente.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaRefinanciamiento.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnulacionPagoFavor.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnticipoFacturado.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaTrasladoSaldoCargo.equals(idTipoOrigenNotaCobranzaT)) {
                            montoRecibosAPagar = montoRecibosAPagar.add(tbNotaCobranza.getTotalPendiente());
                        } else {
                            montoRecibosAPagar = montoRecibosAPagar.subtract(tbNotaCobranza.getTotalPendiente());
                        }
                        listaNotasCobranza.add(tbNotaCobranza);
                        break;
                }
            }

            if (montoPagoElectronico.compareTo(montoRecibosAPagar) != 0) {
                throw new ExceptionComercial("MONTO DE PAGO ELECTRÓNICO: " + montoPagoElectronico + ", NO COINCIDE CON LA SUMATORIA DE LOS MONTOS DE RECIBOS A PAGAR: " + montoRecibosAPagar);
            }
            pagoElectronicoSuministro(s, listaRecibosFacturacion, listaNotas, listaNotasCobranza, idRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo, null);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception {
        Session s = null;
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        TbSesionPagoVisa tbSesionPagoVisa;
        BigDecimal montoPagoElectronico;
        try {
            Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
            if (param == null) {
                throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
            }
            Integer tipoPagoRecibo = param.getInt();
            s = Sesion.getSesionComercial();
            cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, idRecaudadorElectronico);
            if (cerroCajaRecaudacion) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }

            tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago")
                    .setString("tokenParaPago", tokenParaPago)
                    .uniqueResult();

            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos = s.getNamedQuery("TbSesionPagoVisaDetalleRecibos.findByIdTbSesionPagoVisa")
                    .setLong("idCorrSesionPagoVisa", tbSesionPagoVisa.getIdCorrSesionPagoVisa())
                    .list();
            if (listaSesionPagoVisaDetalleRecibos == null || listaSesionPagoVisaDetalleRecibos.isEmpty()) {
                throw new ExceptionComercial("NO SE ENCONTRARON RECIBOS A PAGAR EN LA SESIÓN DE PAGO VISA");
            }
            montoPagoElectronico = tbSesionPagoVisa.getMontoPagado();
            for (TbSesionPagoVisaDetalleRecibos tbSesionPagoVisaDetalleRecibos : listaSesionPagoVisaDetalleRecibos) {
                Parametro parametroTipoDocumentoSustento = Parametro.getTipoDocumentoSustento(tbSesionPagoVisaDetalleRecibos.getIdTipoDocumentoSustentoT());
                switch (parametroTipoDocumentoSustento) {
                    case IdTipoDocumentoSustento_NP:
                        pagarNota_WS(s, tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo(), montoPagoElectronico, idRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo);
                        break;
                    case IdTipoDocumentoSustento_RC:
                        pagarReciboColateral_WS(s, tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo(), montoPagoElectronico, idRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo);
                        break;
                    case IdTipoDocumentoSustento_FE:
                    case IdTipoDocumentoSustento_NDE:
                        pagarComprobanteElectronico_WS(s, tbSesionPagoVisaDetalleRecibos.getIdCorrRecibo(), montoPagoElectronico, idRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo);
                        break;
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void pagarNota_WS(Session s, Long idNotaPago, BigDecimal montoPagoElectronico, String idRecaudadorElectronico, TbSesionPagoVisa tbSesionPagoVisa, Integer tipoPagoRecibo) throws Exception {
        Transaction tx = null;
        Short tipoNotaPago = Parametro.IdTipoNotaT_PAGO.getShort();
        BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
        Date now = Calendar.getInstance().getTime();
        try {
            TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota")
                    .setLong("idCorrTbNota", idNotaPago)
                    .uniqueResult();
            if (tbNota == null) {
                throw new ExceptionComercial("NOTA NO ENCONTRADA");
            }
            if (tipoNotaPago != tbNota.getIdTipoNota()) {
                throw new ExceptionComercial("NO ES NOTA DE PAGO");
            }
            montoRecibosAPagar = montoRecibosAPagar.add(tbNota.getTotalPagoUsuario());
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) != 0) {
                throw new ExceptionComercial("MONTO DE PAGO ELECTRÓNICO: " + montoPagoElectronico + ", NO COINCIDE CON LA SUMATORIA DE LOS MONTOS DE RECIBOS A PAGAR: " + montoRecibosAPagar);
            }

            TbRecaudador tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, idRecaudadorElectronico, Boolean.TRUE);
            TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
            tbNota.setIdEstadoNotaT(Short.parseShort(Parametro.IdEstadoPagoN_CANCELADO.getVal())); //CANCELADO
            tbNota.setFechaCancelado(now);
            tbNota.setFechaRegistroPago(now);
            tbNota.setIdUsuarioPago(idRecaudadorElectronico);
            tbNota.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
            tbNota.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
            tbNota.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tipoPagoRecibo));
            PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbNota);
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_NotaPago_WS(s, tbNota, tbRecaudador);
            SolicitudSeguimiento solicitudUltimoSeguimiento = getTbSolicitudServicio_RecaudacionNotaPago_WS(s, tbNota, idRecaudadorElectronico);
            tx = s.beginTransaction();
            tx.begin();
            administrarPagosLocal.pagarReciboNota(s, tbNota, tbRecaudacionDiaria, pcc, solicitudUltimoSeguimiento);
            /*GENERAR ACCION DE REAPERTURA SI COLATERAL FUE PUESTO EN CONVENIO*/
            generarAccionReaperturasPagoCuotaInicial(s, tbNota, idRecaudadorElectronico);
            //FINALIZANDO SESIÓN DE PAGO VISA
            if (tbSesionPagoVisa != null) {
                tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                tbSesionPagoVisa.setFlagPagoRealizado(Boolean.TRUE);
                tbSesionPagoVisa.setFechaPagoTransaccion(now);
                tbSesionPagoVisa.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
                s.update(tbSesionPagoVisa);
            }
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private SolicitudSeguimiento getTbSolicitudServicio_RecaudacionNotaPago_WS(Session s, TbNota tbNota, String dniUsuario) throws Exception {
        SolicitudSeguimiento solicitudUltimoSeguimiento = null;
        Long numSolicitud = tbNota.getNumSolicitud();
        TbSolicitudServicio tbSolicitudServicio;
        if (numSolicitud != null && numSolicitud > 0) {
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                return null;
            }
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo;
            tbSeguimientoSolicitudUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudUltimo == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SEGUIMIENTO DE SOLICITUD");
            }
            Date now = Calendar.getInstance().getTime();
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudNuevo;
            tbSeguimientoSolicitudNuevo = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudNuevo.setFechaSeguimiento(now);
            tbSeguimientoSolicitudNuevo.setFechaTareaRealizada(now);
            tbSeguimientoSolicitudNuevo.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitudNuevo.setTareaAreaActual("RECAUDACION DE NOTA DE PAGO");
            tbSeguimientoSolicitudNuevo.setTareaAreaSiguiente("CONTINUAR PROCESO");
            tbSeguimientoSolicitudNuevo.setIdAreaSiguienteT(tbNota.getIdAreaSiguienteT());
            tbSeguimientoSolicitudNuevo.setIdUsuario(dniUsuario);
            tbSeguimientoSolicitudNuevo.setTbSolicitudServicio(tbSolicitudServicio);

            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.toString());
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt());
            tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitudNuevo.getFechaSeguimiento());
            solicitudUltimoSeguimiento = new SolicitudSeguimiento();
            solicitudUltimoSeguimiento.setTbSeguimientoSolicitudServicio(tbSeguimientoSolicitudNuevo);
            solicitudUltimoSeguimiento.setTbSolicitudServicio(tbSolicitudServicio);
        }
        return solicitudUltimoSeguimiento;
    }

    private TbRecaudacionDiaria getTbRecaudacionDiaria_NotaPago_WS(Session s, TbNota tbNota, TbRecaudador tbRecaudador) {
        Long secuencia = obtenerSecuenciaTbRecaudacionDiaria(s);
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbRecaudador.getTbRecaudadorPK().getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(tbNota.getIdUsuarioPago());
        recaudacionDiaria.setDocumentoCodigo(tbNota.getNotaCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNota.getNotaSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNota.getNotaVerificacion());
        recaudacionDiaria.setFecha(tbNota.getFechaCancelado());
        recaudacionDiaria.setHora(tbNota.getFechaCancelado());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA.getInt());
        if ((short) Parametro.IdTipoNotaT_CREDITO.getInt() == tbNota.getIdTipoNota()) {
            recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario().negate());
        } else {
            recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario());
        }
        recaudacionDiaria.setNumInscripcion(tbNota.getNumInscripcion());
        recaudacionDiaria.setMontoEntregado(tbNota.getTotalPagoUsuario());
        recaudacionDiaria.setTbTipoPagoRecibo(tbNota.getTbTipoPagoRecibo());
        Long idCorrTicketInsertar = secuencia;
        recaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(Parametro.idMedioPagoT_WEB.getInteger());
        return recaudacionDiaria;
    }

    private void pagarReciboColateral_WS(Session s, Long idRecibo, BigDecimal montoPagoElectronico, String idRecaudadorElectronico, TbSesionPagoVisa tbSesionPagoVisa, Integer tipoPagoRecibo) throws Exception {
        Transaction tx = null;
        BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
        Date now = Calendar.getInstance().getTime();
        PagoRecibo pagoRecibo = new PagoRecibo();
        try {
            TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol")
                    .setLong("idCorrReccol", idRecibo)
                    .uniqueResult();
            if (tbReciboColateral == null) {
                throw new ExceptionComercial("RECIBO COLATERAL NO ENCONTRADO");
            }

            montoRecibosAPagar = montoRecibosAPagar.add(tbReciboColateral.getTotalPendiente());
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) != 0) {
                throw new ExceptionComercial("MONTO DE PAGO ELECTRÓNICO: " + montoPagoElectronico + ", NO COINCIDE CON LA SUMATORIA DE LOS MONTOS DE RECIBOS A PAGAR: " + montoRecibosAPagar);
            }

            TbRecaudador tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, idRecaudadorElectronico, Boolean.TRUE);
            TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
            tbReciboColateral.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRC_CANCELADO.getVal())); //CANCELADO
            tbReciboColateral.setFechaCancelado(now);
            tbReciboColateral.setIdUsuarioPago(idRecaudadorElectronico);
            tbReciboColateral.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
            tbReciboColateral.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
            tbReciboColateral.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tipoPagoRecibo));
            Integer idMedioPagoT = Parametro.idMedioPagoT_WEB.getInteger();
            pagoRecibo.setMontoEntregado(tbReciboColateral.getTotalPendiente());
            tx = s.beginTransaction();
            tx.begin();
            TO_ReciboPagado toReciboPagado = administrarPagosLocal.pagarReciboColateral(s, tbReciboColateral, pagoRecibo, tbRecaudador, tbRecaudador.getTbRecaudadorPK().getDniRecaudador(), idMedioPagoT);
            TbSolicitudServicio solicitudServicio = (TbSolicitudServicio) s.createQuery("from TbSolicitudServicio as o where o.numSolicitud=?")
                    .setLong(0, tbReciboColateral.getTbSolicitudServicio().getNumSolicitud())
                    .uniqueResult();
            if (solicitudServicio.getTbSuministro() != null) {
                registrarActividadComercialReciboColateral(s, solicitudServicio, tbReciboColateral, tbRecaudador);
                registrarAccionReapertura_SS(s, solicitudServicio, tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
                administrarPagosLocal.regularizarSituacionConexionCortada(s, solicitudServicio.getTbSuministro());
            }
            //FINALIZANDO SESIÓN DE PAGO VISA
            if (tbSesionPagoVisa != null) {
                tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                tbSesionPagoVisa.setFlagPagoRealizado(Boolean.TRUE);
                tbSesionPagoVisa.setFechaPagoTransaccion(now);
                tbSesionPagoVisa.setIdCorrTicket(toReciboPagado.getIdCorrTicket());
                s.update(tbSesionPagoVisa);
            }
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    public void registrarActividadComercialReciboColateral(Session s, TbSolicitudServicio solicitudServicio, TbReciboColateral tbReciboColateral, TbRecaudador tbRecaudador) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("PAGO DE RECIBO COLATERAL, POR USUARIO " + tbRecaudador.getTbRecaudadorPK().getDniRecaudador() + " - " + tbRecaudador.getNombres());
        comportamientoComercial.setIdUsuarioRegistro(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
        comportamientoComercial.setFechaProceso(tbReciboColateral.getFechaCancelado());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_PAGOS_RECIBOS.getVal());
        comportamientoComercial.setNumAnexo("" + tbReciboColateral.getReccolSerie() + "-" + tbReciboColateral.getReccolCodigo() + "-" + tbReciboColateral.getReccolVerificacion());
        comportamientoComercial.setTbSuministro(solicitudServicio.getTbSuministro());
        s.save(comportamientoComercial);
    }

    private void pagarComprobanteElectronico_WS(Session s, Long idRecibo, BigDecimal montoPagoElectronico, String idRecaudadorElectronico, TbSesionPagoVisa tbSesionPagoVisa, Integer tipoPagoRecibo) throws Exception {
        Transaction tx = null;
        BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
        TbComprobantePago tbComprobante, tbComprobanteAfecto = null, tbComprobanteAux = null;
        Long idCorrTicketPrimerRecibo = null, numeroAsiento;
        BigDecimal montoCaja = BigDecimal.ZERO;
        PagoRecibo pagoRecibo = new PagoRecibo();
        Long numSolicitud;
        try {
            tbComprobante = tbComprobantePagoFacadeLocal.find(s, idRecibo);
            if (tbComprobante == null) {
                throw new ExceptionComercial("COMPROBANTE ELECTRÓNICO NO ENCONTRADO");
            }
            montoRecibosAPagar = montoRecibosAPagar.add(tbComprobante.getTotalPendiente());
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) != 0) {
                throw new ExceptionComercial("MONTO DE PAGO ELECTRÓNICO: " + montoPagoElectronico + ", NO COINCIDE CON LA SUMATORIA DE LOS MONTOS DE RECIBOS A PAGAR: " + montoRecibosAPagar);
            }
            Fecha now = new Fecha();
            TbRecaudador tbRecaudador = getTbRecaudador_CheckOficinaCierre_Pago(s, idRecaudadorElectronico, Boolean.TRUE);
            TbOficinaRecaudacion oficina = tbRecaudador.getTbOficinaRecaudacion();
            tx = s.beginTransaction();
            tx.begin();
            numSolicitud = tbComprobante.getNumSolicitud();
            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
            Parametro tipoComprobante = Parametro.getTipoComprobanteFacturacionElectronica(tbComprobante.getIdTipoComprobanteT());
            Integer provinciaDoc = null, distritoDoc = null, provinciaPagoDoc = null, distritoPagoDoc = null, idTipoDocSust = -1;
            pagoRecibo.setMontoEntregado(tbComprobante.getTotalPendiente());
            pagoRecibo.setIdTipoPagoT(tipoPagoRecibo);
            Integer idMedioPagoT = Parametro.idMedioPagoT_WEB.getInteger();
            if (tbComprobante.getTbComprobantePago() != null) {
                tbComprobanteAfecto = tbComprobantePagoFacadeLocal.find(s, tbComprobante.getTbComprobantePago().getIdCorrComprobante());
            }
            TO_ReciboPagado toReciboPagado = pagarComprobanteFacturacionElectronica(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, pagoRecibo, idCorrTicketPrimerRecibo, numeroAsiento, oficina, tbRecaudador.getTbRecaudadorPK().getDniRecaudador(), now, idMedioPagoT);
            montoCaja = montoCaja.add(tipoComprobante.compare(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) ? tbComprobante.getTotalPendiente().negate() : tbComprobante.getTotalPendiente());
            provinciaDoc = tbComprobante.getIdProvinciaGeneracion();
            distritoDoc = tbComprobante.getIdDistritoGeneracion();
            provinciaPagoDoc = tbComprobante.getIdProvinciaCancelado();
            distritoPagoDoc = tbComprobante.getIdDistritoCancelado();
            tbComprobanteAux = tbComprobante;
            switch (tipoComprobante) {
                case idTipoComprobanteFE_FACTURA:
                    idTipoDocSust = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
                    break;
                case idTipoComprobanteFE_NOTA_DEBITO:
                    idTipoDocSust = Parametro.idTipoDocumentoSustentoNDELEC_ASIENTOS_CONTABLES.getInt();
                    break;
                default:
                    throw new ExceptionComercial("TIPO DE COMPROBANTE: " + tipoComprobante.getDescripcion() + " NO SE PUEDE CANCELAR POR ESTA OPCIÓN");
            }
            idCorrTicketPrimerRecibo = toReciboPagado.getIdCorrTicket();
            if (tbComprobanteAux != null) {
                //Hay que identificar si es un documento unico o multiples
                administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, idTipoDocSust, tbComprobanteAux.getReccolSerie(), tbComprobanteAux.getReccolCodigo(), tbComprobanteAux.getReccolVerificacion(), montoCaja, provinciaDoc, distritoDoc, tbComprobanteAux.getNumInscripcion(), numeroAsiento, provinciaPagoDoc, distritoPagoDoc);
            }
            /*Fin del Asiento Caja*/
            if (idCorrTicketPrimerRecibo != null) {
                DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicketPrimerRecibo, numeroAsiento);
            }
            //FINALIZANDO SESIÓN DE PAGO VISA
            if (tbSesionPagoVisa != null) {
                tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                tbSesionPagoVisa.setFlagPagoRealizado(Boolean.TRUE);
                tbSesionPagoVisa.setFechaPagoTransaccion(now.getDate());
                tbSesionPagoVisa.setIdCorrTicket(idCorrTicketPrimerRecibo);
                s.update(tbSesionPagoVisa);
            }
            actualizarSolicitudServicioFacturaElectronica(s, tbComprobante, tbComprobante.getFechaCancelado(), idRecaudadorElectronico, numSolicitud);
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public DatosAfiliacionDebitoAutomatico buscarDatosAfiliacionDebitoAutomatico(Long numInscripcion) throws Exception {
        DatosAfiliacionDebitoAutomatico afiliacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            afiliacion = administrarPagosLocal.getDatosAfiliacionDebitoAutomatico(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return afiliacion;
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception {
        TbAfiliadoPagoProgramadoVisanet afiliacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            afiliacion = administrarPagosLocal.getAfiliadoDebitoAutomatico(s, idCorrAfiliadoPagoProgramadoVisanet);
        } finally {
            Sesion.cerrarSession(s);
        }
        return afiliacion;
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet, String idAsuntoEmail, String descripcion) throws Exception {
        TbAfiliadoPagoProgramadoVisanet afiliacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            afiliacion = administrarPagosLocal.actualizarAfiliadoPagoProgramadoVisanet(s, tbAfiliadoPagoProgramadoVisanet);
            TbAfiliadoPagoProgramadoVisanetAutorizacion a = new TbAfiliadoPagoProgramadoVisanetAutorizacion();
            a.setIdCorrAfiliadoPagoProgramadoVisanet(afiliacion);
            enviarEmailDebitoAutomaticoNiubiz(s, Parametro.getIdTipoAsuntoEmailNiubiz(idAsuntoEmail), a, descripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return afiliacion;
    }

    @Override
    public DatosPedidoPagoWeb buscarDatosPedidoPagoWeb(Long numPedido) throws Exception {
        DatosPedidoPagoWeb pedido = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            pedido = administrarPagosLocal.getDatosPedidoPagoWeb(s, numPedido);
        } finally {
            Sesion.cerrarSession(s);
        }
        return pedido;
    }

    private void actualizarSolicitudServicioFacturaElectronica(Session s, TbComprobantePago tbComprobante, Date ahora, String dniUsuario, Long numSolicitud) throws Exception {
        if (numSolicitud != null) {
            TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.getNamedQuery("TbSolicitudServicio.findByNumSolicitud")
                    .setLong("numSolicitud", numSolicitud)
                    .uniqueResult();
            if (tbSolicitudServicio == null) {
                throw new ExceptionComercial("SOLICITUD N° " + numSolicitud + " NO ENCONTRADA");
            }
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt());
            if (tbSolicitudServicio.getIdTipoServicioT() != null && (tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal()) || tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_DESAGUE.getVal()))) {
                tbSolicitudServicio.setFlagD4(true);
            }
            s.update(tbSolicitudServicio);
            s.flush();
            registrarSeguimientoSolicitudFacturaElectronica(s, tbComprobante, tbSolicitudServicio, ahora, dniUsuario);
        }
    }

    private void registrarSeguimientoSolicitudFacturaElectronica(Session s, TbComprobantePago tbComprobante, TbSolicitudServicio tbSolicitudServicio, Date ahora, String dniUsuario) {
        Integer numServicio = (Integer) s.createSQLQuery("select * from f_get_num_servicio_por_solicitud(?);").setLong(0, tbSolicitudServicio.getNumSolicitud()).uniqueResult();
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitud, tbSeguimientoSolicitudUltimo;
        Query q = s.createQuery("from TbSeguimientoSolicitudServicio as o where o.tbSolicitudServicio.numSolicitud=?  order by o.numSeguimiento desc").setLong(0, tbSolicitudServicio.getNumSolicitud());
        tbSeguimientoSolicitudUltimo = (TbSeguimientoSolicitudServicio) q.list().get(0);
        tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitud.setFechaSeguimiento(ahora);
        tbSeguimientoSolicitud.setFechaTareaRealizada(ahora);
        tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitud.setTareaAreaActual("RECAUDACION DE MONTO POR CONCEPTO DE PAGO");
        tbSeguimientoSolicitud.setTareaAreaSiguiente("CONTINUAR PROCESO");
        if (Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInteger().equals(numServicio)) {
            tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.toString());
        } else {
            tbSeguimientoSolicitud.setIdAreaSiguienteT(tbComprobante.getIdAreaSiguienteT());
        }
        tbSeguimientoSolicitud.setIdUsuario(dniUsuario);
        tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
        s.save(tbSeguimientoSolicitud);
        if (tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.toString())) {
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.toString());
        } else {
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.toString());
        }
        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
        s.update(tbSolicitudServicio);
        s.flush();
        if (Parametro.SERVICIO_LucroCesante.getInteger().equals(numServicio)) {
            tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitud.setFechaSeguimiento(ahora);
            tbSeguimientoSolicitud.setFechaTareaRealizada(ahora);
            tbSeguimientoSolicitud.setIdAreaActualT(Parametro.IdAreaCas_Comercializacion.toString());
            tbSeguimientoSolicitud.setTareaAreaActual("ATENDIDO (DERIVACION AUTOMATICA).");
            tbSeguimientoSolicitud.setTareaAreaSiguiente("ARCHIVAR.");
            tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.toString());
            tbSeguimientoSolicitud.setIdUsuario("99999999");
            tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
            s.save(tbSeguimientoSolicitud);
            s.flush();
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.toString());
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
            tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
            s.update(tbSolicitudServicio);
            s.flush();

        }
    }

    @Override
    public DatosPedidoPagoQR buscarDatosPedidoPagoQR(Long numPedido) throws Exception {
        DatosPedidoPagoQR pedido = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            pedido = administrarPagosLocal.getDatosPedidoPagoQR(s, numPedido);
        } finally {
            Sesion.cerrarSession(s);
        }
        return pedido;
    }

    @Override
    public Long registroPagoEspecialCajeroElectronicoSinSession(Session s, DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        BigDecimal montoPagoElectronico;
        List<TbReciboFacturacion> listaRecibosFacturacion = new ArrayList<TbReciboFacturacion>(1);
        List<TbNota> listaNotas = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranza = new ArrayList<TbNotaCobranza>(1);
        Long idCorrTicket = null;
        if (datosParaPagoEspecialSinSesion == null) {
            throw new ExceptionComercial("NO HAY DATOS PARA PAGO ESPECIAL.");
        }
        Long numSuministro = datosParaPagoEspecialSinSesion.getNumSuministro();
        BigDecimal montoDeudaPagar = datosParaPagoEspecialSinSesion.getMontoDeudaAPagar();
        String dniRecaudadorElectronico = datosParaPagoEspecialSinSesion.getDniRecaudadorElectronico();
        String tipoPagoElectronicoRecibo = datosParaPagoEspecialSinSesion.getTipoPagoElectronicoRecibo();
        String idTransaccion = datosParaPagoEspecialSinSesion.getIdTransaccion();
        List<Long> listaIdRecibosAPagar = datosParaPagoEspecialSinSesion.getArrayIdsRecibosFacturacion();
        Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
        String idCanal = datosParaPagoEspecialSinSesion.getIdCanal();
        if (param == null) {
            throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
        }
        Integer tipoPagoRecibo = param.getInt();
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                .setLong("numInscripcion", numSuministro).uniqueResult();
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        }
        cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, dniRecaudadorElectronico);
        if (cerroCajaRecaudacion) {
            throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
        }
        montoPagoElectronico = montoDeudaPagar;
        for (Long idRecibo : listaIdRecibosAPagar) {
            TbReciboFacturacion tbReciboFacturacionAPagar = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", idRecibo).uniqueResult();
            if (tbReciboFacturacionAPagar == null) {
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO.");
            }
            Parametro parametroEstadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacionAPagar.getIdEstadoReciboT());
            if (parametroEstadoPagoRF == null) {
                throw new ExceptionComercial("ESTADO DE RECIBO NO ENCONTRADO.");
            }
            boolean reciboTieneNota = Boolean.FALSE;
            switch (parametroEstadoPagoRF) {
                case IdEstadoPagoRF_PENDIENTE:
                    break;
                case IdEstadoPagoRF_EN_NOTA_CREDITO:
                case IdEstadoPagoRF_EN_NOTA_DEBITO:
                    reciboTieneNota = Boolean.TRUE;
                    break;
                default:
                    throw new ExceptionComercial("RECIBO SE ENCUENTRA EN ESTADO: " + parametroEstadoPagoRF.getDescripcion() + ", POR LO TANTO NO PUEDE SEGUIR CON EL PROCESO DE PAGO.");
            }
            listaRecibosFacturacion.add(tbReciboFacturacionAPagar);
            //SI EL RECIBO TIENE NOTAS PENDIENTES HAY QUE INCLUIRLAS
            if (reciboTieneNota) {
                List<TbNota> listaNotasPagarOAplicar = s.getNamedQuery("TbNota.findByIdCorrRecfac").setLong("idCorrRecfac", idRecibo).list();
                if (listaNotasPagarOAplicar != null && !listaNotasPagarOAplicar.isEmpty()) {
                    for (TbNota tbNotaPagarOAplicar : listaNotasPagarOAplicar) {
                        Parametro parametroTipoNota = Parametro.getTipoNota(tbNotaPagarOAplicar.getIdTipoNota());
                        if (parametroTipoNota == null) {
                            throw new ExceptionComercial("TIPO DE NOTA NO ENCONTRADO.");
                        }
                        switch (parametroTipoNota) {
                            case IdTipoNotaT_CREDITO:
                            case IdTipoNotaT_DEBITO:
                                Parametro parametroEstadoPagoNota = Parametro.getEstadoPagoN(tbNotaPagarOAplicar.getIdEstadoNotaT());
                                if (parametroEstadoPagoNota == null) {
                                    throw new ExceptionComercial("ESTADO DE NOTA NO ENCONTRADO.");
                                }
                                switch (parametroEstadoPagoNota) {
                                    case IdEstadoPagoN_PENDIENTE:
                                        listaNotas.add(tbNotaPagarOAplicar);
                                        break;
                                }
                                break;
                        }
                    }
                }
            }
        }
        Short tipoNotaDebito = Parametro.IdTipoNotaT_DEBITO.getShort();
        BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
        if (listaRecibosFacturacion != null && !listaRecibosFacturacion.isEmpty()) {
            for (TbReciboFacturacion reciboFacturacion : listaRecibosFacturacion) {
                montoRecibosAPagar = montoRecibosAPagar.add(reciboFacturacion.getTotalPendiente());
            }
        }
        if (listaNotas != null && !listaNotas.isEmpty()) {
            for (TbNota nota : listaNotas) {
                if (tipoNotaDebito == nota.getIdTipoNota()) {
                    montoRecibosAPagar = montoRecibosAPagar.add(nota.getTotalNota());
                } else {
                    montoRecibosAPagar = montoRecibosAPagar.subtract(nota.getTotalNota());
                }
            }
        }

        TbSesionPagoVisa tbSesionPagoVisa = null;
        if (montoRecibosAPagar.compareTo(BigDecimal.ZERO) <= 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
            idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
        } else {
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) == 0) {//PAGAR Y/O APLICAR TODOS LOS DOCUMENTOS
                TO_ReciboPagado tO_ReciboPagado = pagoElectronicoSuministro(s, listaRecibosFacturacion, listaNotas, listaNotasCobranza, dniRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo, idCanal);
                if (tO_ReciboPagado != null) {
                    idCorrTicket = tO_ReciboPagado.getIdCorrTicket();
                }
            }
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) > 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
            }
            if (montoPagoElectronico.compareTo(montoRecibosAPagar) < 0) {//GENERAR NOTA DE COBRANZA POR PAGO A CUENTA
                idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
            }
        }
        actualizarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, idCorrTicket, tipoPagoRecibo, s, false);

        return idCorrTicket;
    }

    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico() {
        Session s = null;
        List<TbTipoPagoRecibo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.buscarTbTipoPagoReciboRecaudadorElectronico(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbRecaudador> buscarTbRecaudadoresElectronicos() {
        Session s = null;
        List<TbRecaudador> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPagosLocal.buscarTbRecaudadoresElectronicos(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Long registroPagoElectronicoGenericoDeRecaudadoresE(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        Session s = null;
        boolean cerroCajaRecaudacion = Boolean.FALSE;
        Long idCorrTicket = null;
        BigDecimal montoPagoElectronico;
        List<TbReciboFacturacion> listaRecibosFacturacion = new ArrayList<TbReciboFacturacion>(1);
        List<TbNota> listaNotas = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranza = new ArrayList<TbNotaCobranza>(1);
        Long numSuministro = datosParaPagoEspecialSinSesion.getNumSuministro();
        String dniRecaudadorElectronico = datosParaPagoEspecialSinSesion.getDniRecaudadorElectronico();
        String tipoPagoElectronicoRecibo = datosParaPagoEspecialSinSesion.getTipoPagoElectronicoRecibo();
        String idTransaccion = datosParaPagoEspecialSinSesion.getIdTransaccion();
        String idCanal = datosParaPagoEspecialSinSesion.getIdCanal();
        try {
            Parametro param = Parametro.getTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
            if (param == null) {
                throw new ExceptionComercial("TIPO DE PAGO ELECTRÓNICO NO ENCONTRADO.");
            }
            Integer tipoPagoRecibo = param.getInt();
            s = Sesion.getSesionComercial();
            cerroCajaRecaudacion = this.cajeroCerroCajaRecaudacion(s, dniRecaudadorElectronico);
            if (cerroCajaRecaudacion) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }

            montoPagoElectronico = datosParaPagoEspecialSinSesion.getMontoDeudaAPagar();
            Short estadoReciboFacturacionPendiente = Parametro.IdEstadoPagoRF_PENDIENTE.getShort();
            Short estadoReciboFacturacionEnNC = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getShort();
            Short estadoReciboFacturacionEnND = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getShort();
            Short[] arregloEstadosReciboFacturacion = {estadoReciboFacturacionPendiente, estadoReciboFacturacionEnNC, estadoReciboFacturacionEnND};
            Boolean booleanFalse = Boolean.FALSE;
            listaRecibosFacturacion = s.createCriteria(TbReciboFacturacion.class)
                    .add(Restrictions.eq("tbSuministro.numInscripcion", numSuministro))
                    .add(Restrictions.in("idEstadoReciboT", arregloEstadosReciboFacturacion))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                    .addOrder(Order.asc("idCorrRecfac"))
                    .list();
            Short tipoNotaCredito = Parametro.IdTipoNotaT_CREDITO.getShort();
            Short tipoNotaDebito = Parametro.IdTipoNotaT_DEBITO.getShort();
            Short[] arregloTipoNotas = {tipoNotaCredito, tipoNotaDebito};
            listaNotas = s.createCriteria(TbNota.class)
                    .add(Restrictions.eq("numInscripcion", numSuministro))
                    .add(Restrictions.eq("idEstadoNotaT", Short.parseShort(Parametro.IdEstadoPagoN_PENDIENTE.getVal())))
                    .add(Restrictions.in("idTipoNota", arregloTipoNotas))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                    .addOrder(Order.asc("idCorrTbNota"))
                    .list();

            listaNotasCobranza = s.createCriteria(TbNotaCobranza.class)
                    .add(Restrictions.eq("numInscripcion", numSuministro))
                    .add(Restrictions.eq("idEstadoReciboT", Short.parseShort(Parametro.IdEstadoNotaCobranza_PENDIENTE.getVal())))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .addOrder(Order.asc("idCorrNcob"))
                    .list();
            BigDecimal montoRecibosAPagar = BigDecimal.ZERO;
            if (listaRecibosFacturacion != null && !listaRecibosFacturacion.isEmpty()) {
                for (TbReciboFacturacion reciboFacturacion : listaRecibosFacturacion) {
                    montoRecibosAPagar = montoRecibosAPagar.add(reciboFacturacion.getTotalPendiente());
                }
            }
            if (listaNotas != null && !listaNotas.isEmpty()) {
                for (TbNota nota : listaNotas) {
                    if (tipoNotaDebito == nota.getIdTipoNota()) {
                        montoRecibosAPagar = montoRecibosAPagar.add(nota.getTotalNota());
                    } else {
                        montoRecibosAPagar = montoRecibosAPagar.subtract(nota.getTotalNota());
                    }
                }
            }
            String tipoOrigenNCobranzaSaldoPendiente = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.getVal();
            String tipoOrigenNCobranzaRefinanciamiento = Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.getVal();
            String tipoOrigenNCobranzaAnulacionPagoFavor = Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.getVal();
            String tipoOrigenNCobranzaAnticipoFacturado = Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.getVal();
            String tipoOrigenNCobranzaTrasladoSaldoCargo = Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.getVal();
            if (listaNotasCobranza != null && !listaNotasCobranza.isEmpty()) {
                for (TbNotaCobranza notaCobranza : listaNotasCobranza) {
                    String idTipoOrigenNotaCobranzaT = notaCobranza.getIdTipoOrigenNotaCobranzaT();
                    if (tipoOrigenNCobranzaSaldoPendiente.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaRefinanciamiento.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnulacionPagoFavor.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaAnticipoFacturado.equals(idTipoOrigenNotaCobranzaT) || tipoOrigenNCobranzaTrasladoSaldoCargo.equals(idTipoOrigenNotaCobranzaT)) {
                        montoRecibosAPagar = montoRecibosAPagar.add(notaCobranza.getTotalPendiente());
                    } else {
                        montoRecibosAPagar = montoRecibosAPagar.subtract(notaCobranza.getTotalPendiente());
                    }
                }
            }
//            System.out.println("montoPagoElectronico: "+montoPagoElectronico);
//            System.out.println("montoRecibosAPagar: "+montoRecibosAPagar);
            TbSesionPagoVisa tbSesionPagoVisa = null;
            if (montoRecibosAPagar.compareTo(BigDecimal.ZERO) <= 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
            } else {
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) == 0) {//PAGAR Y/O APLICAR TODOS LOS DOCUMENTOS
                    TO_ReciboPagado tO_ReciboPagado = pagoElectronicoSuministro(s, listaRecibosFacturacion, listaNotas, listaNotasCobranza, dniRecaudadorElectronico, tbSesionPagoVisa, tipoPagoRecibo, idCanal);
                    if (tO_ReciboPagado != null) {
                        idCorrTicket = tO_ReciboPagado.getIdCorrTicket();
                    }
                }
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) > 0) {//GENERAR NOTA DE COBRANZA POR PAGO ANTICIPADO
                    idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
                }
                if (montoPagoElectronico.compareTo(montoRecibosAPagar) < 0) {//GENERAR NOTA DE COBRANZA POR PAGO A CUENTA
                    idCorrTicket = generarNotaCobranzaPagoElectronico(s, Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, numSuministro, montoPagoElectronico, dniRecaudadorElectronico, tipoPagoRecibo, tbSesionPagoVisa, idCanal);
                }
            }
            actualizarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, idCorrTicket, tipoPagoRecibo, s, true);
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTicket;
    }

    @Override
    public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Long numSuministro) throws Exception {
        SuministroSaldoFavor suministroSaldoFavor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            suministroSaldoFavor = administrarPagosLocal.obtenerSuministrosSaldoAFavorPorSuministro(s, numSuministro);
        } catch (Exception e) {
            verlog.warn("===obtenerSuministrosSaldoAFavor (BussinesPagos.java)==> " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroSaldoFavor;
    }

    @Override
    public DatosTicketPago buscarTicketPagoCambioRecaudador(Long idCorrTicket) throws Exception {
        DatosTicketPago ticket = null;
        Session s = null;
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        Boolean cerroCajaRecaudacion, oficinaRecaudacionCerrada;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarPorTicket(s, idCorrTicket);
            if (tbRecaudacionDiaria == null) {
                throw new ExceptionRecaudacion("TICKET DE PAGO NO ENCONTRADO");
            }
            System.out.println("");
            oficinaRecaudacionCerrada = this.isOficinaCerrada(Integer.parseInt(tbRecaudacionDiaria.getIdCorrOficinaRecaudacion() + ""), tbRecaudacionDiaria.getFecha());
            if (oficinaRecaudacionCerrada) {
                throw new ExceptionComercial("LA OFICINA DE RECAUDACIÓN YA HA SIDO CERRADA");
            }  //
            cerroCajaRecaudacion = this.isCajeroCerradoFecha(tbRecaudacionDiaria.getDniRecaudador(), tbRecaudacionDiaria.getFecha());
            if (cerroCajaRecaudacion) {
                throw new ExceptionComercial("EL RECAUDADOR DEL TICKET N° " + idCorrTicket + " YA CERRO SU CAJA.");
            }  //
            ticket = administrarPagosLocal.getDatosTicketPagoCorregir(s, tbRecaudacionDiaria.getIdCorrTicket());
            setPagoReciboEnTicketPago(ticket, tbRecaudacionDiaria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ticket;
    }

    @Override
    public void cambiarTicketPagoCambioRecaudador(Long idCorrTicket, String dniRecaudador) throws Exception {
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        TbRecaudacionDiaria tbRecaudacionDiaria2 = null;
        Session s = null;
        Boolean cerroCajaRecaudacion;
        List<TbRecaudacionDiaria> recibosPagados;
        try {
            s = Sesion.getSesionComercial();
            recibosPagados = tbRecaudacionDiariaFacadeLocal.obtenerRecibosPorTicket(s, idCorrTicket);
            if (recibosPagados == null) {
                throw new ExceptionRecaudacion("TICKET DE PAGO NO ENCONTRADO");
            }
            System.out.println(recibosPagados.size()+".....................ooooooooooo......................-" + dniRecaudador);
//            cerroCajaRecaudacion = this.isCajeroCerradoFecha(tbRecaudacionDiaria.getDniRecaudador(), tbRecaudacionDiaria.getFecha());
//            if (cerroCajaRecaudacion) {
//                throw new ExceptionComercial("EL RECAUDADOR SELECCIONADO YA CERRO SU CAJA.");
//            }  //
            //OBTENIDO DATOS NECESARIOS 
            tbRecaudacionDiaria2 = (TbRecaudacionDiaria) s.getNamedQuery("TbRecaudacionDiaria.findByDniRecaudador").setString("dniRecaudador", dniRecaudador).setMaxResults(1).uniqueResult();
            if (tbRecaudacionDiaria2 == null) {
                throw new ExceptionRecaudacion("EL RECAUDADOR SELECCIONADO NO TIENE RECAUDACION ALGUNA");
            }
            System.out.println(recibosPagados.size()+" tipo de pago=>" + tbRecaudacionDiaria2.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo() + " id_grupo_recaudador ==>" + tbRecaudacionDiaria2.getIdGrupoRecaudadorT() + " id_medio_pago ==>" + tbRecaudacionDiaria2.getIdMedioPagoT());
            for (TbRecaudacionDiaria recibo : recibosPagados) {
                System.out.println("..................--qwdwq--------"+recibo.getIdCorrRecaudacionDiaria());
                recibo.setTbTipoPagoRecibo(tbRecaudacionDiaria2.getTbTipoPagoRecibo());
                recibo.setIdGrupoRecaudadorT(tbRecaudacionDiaria2.getIdGrupoRecaudadorT());
                recibo.setIdMedioPagoT(tbRecaudacionDiaria2.getIdMedioPagoT());
                recibo.setDniRecaudador(tbRecaudacionDiaria2.getDniRecaudador());
                s.update(recibo);
            }
            for (int i = 0; i < 10; i++) {
                System.out.println("ssss===>"+i);
            }
              s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

}
