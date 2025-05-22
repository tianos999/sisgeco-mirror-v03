/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.delegate;

import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbCompraVales;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioSuspendido;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbDatosUsuarioWeb;
import comercial.entity.TbEncuestador;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAnulacionAutorizada;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbModelosCartasUsuario;
import comercial.entity.TbNotificador;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaAnulacionAutorizada;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPozo;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTasaMunicipal;
import comercial.entity.TbTasaMunicipalHistorico;
import comercial.entity.TbTipoReclamoProblema;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import mac.facade.FacadeAdministrarTablasLocal;
import mac.facade.FacadeClienteLocal;
import mac.facade.FacadeConveniosLocal;
import mac.facade.FacadeSolicitudesLocal;
import mac.facade.GestionFacadeMACRemote;
import mac.facade.NotificacionesSunassFacadeLocal;
import mac.facade.VentaAguaFacadeLocal;
import mac.recurso.InfoSolicitudEmisionVales;
import mac.recurso.InfoSuministroVentaAgua;
import mac.recurso.InfoValeDespacho;
import mac.recurso.ObjetoRegistrarEmisionVales;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import mac.recurso.ObjetoRegistrarSolicitudVentaAgua;
import mac.recurso.SimulacionConvenio;
import net.sf.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import pojo.CargosSuministro;
import pojo.ContratoParametroConvenio;
import pojo.ConvenioEncargatura;
import pojo.DataReclamoEmailConfirmacion;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSolicitudServicioWeb;
import pojo.DataSuministroEmpadronamientoCliente;
import pojo.DataSuministroFactibilidad;
import pojo.DataSuministroReclamo;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.DatosBasicosSuministro;
import pojo.DatosDocumentoNotificar;
import pojo.DesagueIndustrial;
import pojo.MontosSuministro;
import pojo.ObjetoAutorizaVentaAguaCredito;
import pojo.ObjetoRegistrarConvenio;
import pojo.ParametrosFormularioOficinaVirtual;
import pojo.RecuperoMasivoVentaAgua;
import pojo.RecuperoVentaAgua;
import pojo.RecursoApelacionResolucionSunass;
import pojo.RespuestaData;
import pojo.Solicitud;
import pojo.SolicitudAtencion;
import pojo.SolicitudServicio;
import pojo.SolicitudServicioConfirmacionRespuesta;
import pojo.SuministroParametroConvenioPorDeuda;
import pojo.TableBeanBinding_ConveniosAnular;
import pojo.TableBeanBinding_RecuperosPendientes;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import pojo.mac_TableBeanBinding_Consulta_Cuotas_Convenio;
import pojo.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Deudas_Cliente;
import pojo.mac_TableBeanBinding_Documento;
import pojo.mac_TableBeanBinding_Presion_Continuidad;
import pojo.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.mac_TableBeanBinding_Solicitudes_Reclamos;
import pojo.mac_TableBeanBinding_TasasMunicipales;
import pojo.mac_TableBeanBinding_buscarConvenio;
import pojo.mac_TableBeanBinding_buscarSuministro_Avanzada;
import to.TO_BasesEnVenta;
import to.TO_CartaRoturaPavimento;
import to.TO_ChoferCisterna;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_CisternaPlacas;
import to.TO_Consulta_Contrato;
import to.TO_ContratoSuministroPendiente;
import to.TO_Convenio;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_DataConvenio;
import to.TO_DatosDespachoAgua;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_DocumentoAdjuntosSolicitud;
import to.TO_EstadoArticulo;
import to.TO_Nota;
import to.TO_Notificador;
import to.TO_ObjetoTipo;
import to.TO_OficioRptaSolicitud;
import to.TO_ParametroCarteraDetalle;
import to.TO_ReciboColateral;
import to.TO_RecorridoSolicitud;
import to.TO_RecursoApelacion;
import to.TO_ProblemaResponsable;
import to.TO_Servicio;
import to.TO_ServiciosFactibilidad;
import to.TO_SimuladorConvenio;
import to.TO_SolicitudAnterior;
import to.TO_SolicitudFactibilidadOficioRpta;
import to.TO_SolicitudServicioComprobante;
import to.TO_SolicitudServicioMin;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_ContratoRegSuministro;
import to.TbCuentaCorrienteDetalleAvanzado;

/**
 *
 * @author pablojesus
 */
public class DelegateMAC {

    private GestionFacadeMACRemote gestionFacadeMACRemote;
    private FacadeSolicitudesLocal facadeSolicitudesLocal;
    private FacadeAdministrarTablasLocal facadeAdministrarTablasLocal;
    @Autowired
    private FacadeConveniosLocal facadeConveniosLocal;
    @Autowired
    private VentaAguaFacadeLocal ventaAguaFacadeLocal;
    private FacadeClienteLocal facadeClienteLocal;
    private NotificacionesSunassFacadeLocal notificacionesSunassFacadeLocal;

    public List<TbCuentaCorrienteDetalleAvanzado> buscarDetalleCuentaCorriente(Long correlativo) {
        return gestionFacadeMACRemote.buscarDetalleCuentaCorriente(correlativo);
    }

    public void registrarSolicitudServicioFact(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioFact(objetoRegistrarSolicitudServicio);
    }

    public void registrarSolicitudServicioColateral(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioColateral(objetoRegistrarSolicitudServicio);
    }

    public void registrarSolicitudServicioSinCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioSinCosto(objetoRegistrarSolicitudServicio);
    }

    public void registrarSolicitudServicioConCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioConCosto(objetoRegistrarSolicitudServicio);
    }
    
    public void registrarSolicitudConvenio(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudConvenio(objetoRegistrarSolicitudServicio);
    }
    
    public void registrarSolicitudServicioReclamo(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioReclamo(objetoRegistrarSolicitudServicio);
    }
    
    public void registrarSolicitudServicioFactibilidad(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioFactibilidad(objetoRegistrarSolicitudServicio);
    }
    
    public void registrarSolicitudServicioImpugnacion(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioImpugnacion(objetoRegistrarSolicitudServicio);
    }

    public void registrarSolicitudServicioCambioTitular(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        gestionFacadeMACRemote.registrarSolicitudServicioCambioTitular(orss);
    }

    public List<TbServicio> buscarServicios() throws Exception {
        return gestionFacadeMACRemote.buscarServicios();
    }

    public Long getNGuiaRemision() throws Exception {
        return ventaAguaFacadeLocal.getNGuiaRemision();
    }

    public List<TbServicio> buscarServiciosSolicitudSimple() throws Exception {
        return gestionFacadeMACRemote.buscarServiciosSolicitudSimple();
    }

    public List<TbServicio> buscarServiciosClaseSinCosto() throws Exception {
        return gestionFacadeMACRemote.buscarServiciosClaseSinCosto();
    }

    public List<TbServicio> buscarServiciosClaseConCosto() throws Exception {
        return gestionFacadeMACRemote.buscarServiciosClaseConCosto();
    }

    public List<TO_Servicio> obtenerServiciosParaComprobantePago() throws Exception {
        return gestionFacadeMACRemote.obtenerServiciosParaComprobantePago();
    }

    public List<TbServicio> buscarServiciosClaseColateral() throws Exception {
        return gestionFacadeMACRemote.buscarServiciosClaseColateral();
    }

    public List<TbServicio> buscarServiciosClaseActividad() throws Exception {
        return gestionFacadeMACRemote.buscarServiciosClaseActividad();
    }

    public List<TbServicio> buscarActividadesPorServicio(int numServicio) {
        return gestionFacadeMACRemote.buscarActividadesPorServicio(numServicio);
    }

    public TbServicio buscarServicio2(int numServicio) throws Exception {
        return gestionFacadeMACRemote.buscarServicio(numServicio);
    }

    public void registrarContratoNuevoSuministro(TbContratoSuministroPendiente contrato, TbOficioRpta tbOficioRpta) throws Exception {
        gestionFacadeMACRemote.registrarContratoNuevoSuministro(contrato, tbOficioRpta);
    }

    public List<TbContratoSuministro> buscarByNumSolicitud(Long numSolicitud) throws Exception {
        return this.gestionFacadeMACRemote.buscarByNumSolicitud(numSolicitud);
    }

    public Long buscarInscripcionContrato(Long numSolicitud) throws Exception {
        return this.gestionFacadeMACRemote.buscarInscripcionContrato(numSolicitud);
    }

    public TbContratoSuministro buscarContrato(Integer numContrato) throws Exception {
        return gestionFacadeMACRemote.buscarContrato(numContrato);
    }

    public TbContratoSuministro buscarContratoPorIdConvenio(Long idCorrConvenio) throws Exception {
        return gestionFacadeMACRemote.buscarContratoPorIdConvenio(idCorrConvenio);
    }

    public TbOficioRpta buscarOficioRpta(long numOficio, int anio) throws Exception {
        return this.gestionFacadeMACRemote.buscarOficioRpta(numOficio, anio);
    }

    public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(int numFactibilidad) throws Exception {
        return this.gestionFacadeMACRemote.buscarListaUnidadesUsoFactibilidad(numFactibilidad);
    }

    public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(int numFactibilidad) throws Exception {
        return this.gestionFacadeMACRemote.buscarListaMaterialesFactibilidad(numFactibilidad);
    }

    public TO_TableBeanBinding_ContratoRegSuministro buscarSolicitudContrato(long numSolicitud, int tipo_busqueda) throws Exception {
        return this.gestionFacadeMACRemote.buscarSolicitudContrato(numSolicitud, tipo_busqueda);
    }

    public TO_OficioRptaSolicitud buscarTO_OficioRptaSolicitud(Long oficioNumero, int anio, Long idCorrZonal) throws ExceptionComercial, Exception {
        return gestionFacadeMACRemote.buscarTO_OficioRptaSolicitud(oficioNumero, anio, idCorrZonal);
    }

    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, int anio, Long idCorrZonal) throws Exception {
        return gestionFacadeMACRemote.buscarTbOficioRpta(oficioNumero, anio, idCorrZonal);
    }

    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, Integer oficioAnio) throws Exception {
        return gestionFacadeMACRemote.buscarTbOficioRpta(oficioNumero, oficioAnio);
    }

    public TO_SolicitudAnterior buscarTO_SolicitudAnterior(long numSolicitud) throws ExceptionComercial, Exception {
        return gestionFacadeMACRemote.buscarTO_SolicitudAnterior(numSolicitud);
    }

    public TbReciboColateral buscarReciboColateral(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarReciboColateral(numSolicitud);
    }

    public Long getNumServicioByNumSolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.getNumServicioByNumSolicitud(numSolicitud);
    }

    public List<Solicitud> buscarSolicitudesPorFecha(Date fechaInicio, Date fechaFin) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSolicitudesPorFecha(fechaInicio, fechaFin);
    }

    public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Long numReclamo) throws Exception {
        return gestionFacadeMACRemote.buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(numReclamo);
    }

    public Long getReclamoByRecursoApelacion(Long id_corr_reclamo_resolucion) throws RuntimeException {
        return gestionFacadeMACRemote.getReclamoByRecursoApelacion(id_corr_reclamo_resolucion);
    }

    public Long getIdCorrRecursoApelacion(long resolucionApelada) throws RuntimeException {
        return gestionFacadeMACRemote.getIdCorrRecursoApelacion(resolucionApelada);
    }

    public List<Solicitud> buscarSolicitudesPorDocumento(String idTipoDoc, String doc) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSolicitudesPorDocumento(idTipoDoc, doc);
    }

    public List<TO_EstadoArticulo> listAllEstadoArticulo() throws RuntimeException {
        return gestionFacadeMACRemote.listAllEstadoArticulo();
    }

    public List<Solicitud> buscarSolicitudesPorNombreSolicitante(String nombreSolicitante) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSolicitudesPorNombreSolicitante(nombreSolicitante);
    }

    public List<Solicitud> buscarSolicitudes(String idTipoDoc, String doc, Date fechaInicio, Date fechaFin) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSolicitudes(idTipoDoc, doc, fechaInicio, fechaFin);
    }

    public boolean registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministro) throws Exception {
        return gestionFacadeMACRemote.registrarContratoNuevoSuministro(tbContratoSuministro);
    }

    public boolean registrarOficioRespuestaFactibilidad(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        return gestionFacadeMACRemote.registrarOficioRespuestaFactibilidad(tbOficioRpta, listaOficioRptaDetalleServicios);
    }

    public TbOficioRpta registrarOficioRespuestaCambioTitular(long numSolicitud, String Observacion) throws RuntimeException {
        return gestionFacadeMACRemote.registrarOficioRespuestaCambioTitular(numSolicitud, Observacion);
    }

    public boolean derivarSolicitud(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception {
        return facadeSolicitudesLocal.derivarSolicitud(tbSeguimientoSolicitudServicio);
    }

    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitudes(int numSolicitud) throws Exception {
        return facadeSolicitudesLocal.buscarRecorridoSolicitudes(numSolicitud);
    }

    public TO_RecorridoSolicitud buscarRecorridoSolicitud(Long numSolicitud) throws Exception {
        return facadeSolicitudesLocal.buscarRecorridoSolicitud(numSolicitud);
    }

    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Long numSolicitud, String idAreaSig, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws Exception {
        return facadeSolicitudesLocal.alertarSolicitudesPendientes(numSolicitud, idAreaSig, idProvincia, idDistrito, fechaInicial, fechaFinal);
    }

    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(String idAreaSig) throws Exception {
        return facadeSolicitudesLocal.alertarSolicitudesPendientes(idAreaSig);
    }

    public TbSolicitudServicio buscarSolicitudServicio(long num_solicitud) throws Exception {
        return facadeSolicitudesLocal.buscarSolicitudServicio(num_solicitud);
    }

    public TbInformeTecnicoOperacional buscarInformeOperacional(long num_informe) throws Exception {
        return facadeSolicitudesLocal.buscarInformeOperacional(num_informe);
    }

    public TO_SolicitudServicioMin buscarSolicitudServicioAnular(long num_solicitud) {
        return facadeSolicitudesLocal.buscarSolicitudServicioAnular(num_solicitud);
    }

    public TbSolicitudServicio buscarSolicitudServicio_DC(long num_solicitud) throws Exception {
        return facadeSolicitudesLocal.buscarSolicitudServicio_DC(num_solicitud);
    }
    
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(long num_solicitud) throws Exception {
        return facadeSolicitudesLocal.buscarSolicitudServicioReclamo(num_solicitud);
    }
    
    public void solicitudHabilitadaParaConvertirseReclamo(long num_solicitud_reclamo, String id_estado_atencion_t) throws Exception{
        facadeSolicitudesLocal.solicitudHabilitadaParaConvertirseReclamo(num_solicitud_reclamo, id_estado_atencion_t);
    }
    
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(long num_solicitud_reclamo) throws Exception {    
        return facadeSolicitudesLocal.buscarSolicitudServicioReclamoDocumentosAdjuntos(num_solicitud_reclamo);
    }
        
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(long num_solicitud_reclamo) throws Exception {    
        return facadeSolicitudesLocal.buscarSolicitudServicioReclamoRecibos(num_solicitud_reclamo);
    }

    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(long num_solicitud) throws Exception {
        return facadeSolicitudesLocal.buscarUltimoSeguimientoSolicitudServicio(num_solicitud);
    }

    public int buscarIdAreaActual_Solicitud(int num_solicitud) throws ExceptionComercial, Exception {
        return facadeSolicitudesLocal.buscarIdAreaActual_Solicitud(num_solicitud);
    }

    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(long num_solicitud) throws Exception {
        return facadeSolicitudesLocal.buscarServicios_Solicitud(num_solicitud);
    }

    public TbServicio buscarServicio(int num_servicio) throws Exception {
        return facadeSolicitudesLocal.buscarServicio(num_servicio);
    }

    public void actualizarServicio(TbServicio servicio) throws Exception {
        facadeSolicitudesLocal.actualizarServicio(servicio);
    }

    public void buscarTodosServicios() throws Exception {
        facadeSolicitudesLocal.buscarTodosServicios();
    }

    public void registrarServicio(TbServicio servicio) throws Exception {
        facadeSolicitudesLocal.registrarServicio(servicio);
    }

    public void guardarServicio(TbServicio tbServicio) throws Exception {
        facadeAdministrarTablasLocal.registrarServicio(tbServicio);
    }

    //==============================================================================================
    public void setGestionFacadeMACRemote(GestionFacadeMACRemote gestionFacadeMACRemote) {
        this.gestionFacadeMACRemote = gestionFacadeMACRemote;
    }

    public GestionFacadeMACRemote getGestionFacadeMACRemote() {
        return gestionFacadeMACRemote;
    }

    public FacadeSolicitudesLocal getFacadeSolicitudesLocal() {
        return facadeSolicitudesLocal;
    }

    public void setFacadeSolicitudesLocal(FacadeSolicitudesLocal facadeSolicitudesLocal) {
        this.facadeSolicitudesLocal = facadeSolicitudesLocal;
    }

    public FacadeAdministrarTablasLocal getFacadeAdministrarTablasLocal() {
        return facadeAdministrarTablasLocal;
    }

    public void setFacadeAdministrarTablasLocal(FacadeAdministrarTablasLocal facadeAdministrarTablasLocal) {
        this.facadeAdministrarTablasLocal = facadeAdministrarTablasLocal;
    }

    public FacadeClienteLocal getFacadeClienteLocal() {
        return facadeClienteLocal;
    }

    public void setFacadeClienteLocal(FacadeClienteLocal facadeClienteLocal) {
        this.facadeClienteLocal = facadeClienteLocal;
    }

    public NotificacionesSunassFacadeLocal getNotificacionesSunassFacadeLocal() {
        return notificacionesSunassFacadeLocal;
    }

    public void setNotificacionesSunassFacadeLocal(NotificacionesSunassFacadeLocal notificacionesSunassFacadeLocal) {
        this.notificacionesSunassFacadeLocal = notificacionesSunassFacadeLocal;
    }
    
    public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarRecibos_x_Suministro(Long num_inscripcion, Date fecha1, Date fecha2) throws Exception {
        return gestionFacadeMACRemote.buscarRecibos_x_Suministro(num_inscripcion, fecha1, fecha2);
    }

    public TbReciboFacturacion buscarReciboFacturacion(Long id_corr_recfac) throws Exception {
        return gestionFacadeMACRemote.buscarReciboFacturacion(id_corr_recfac);
    }

    public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Long id_corr_recfac) throws Exception {
        return gestionFacadeMACRemote.buscarDetalleReciboFacturacion(id_corr_recfac);
    }

    public SolicitudAtencion buscarDatosSolicitudAtencion(int idArea, Long numSolicitud) throws RuntimeException {
        return this.facadeSolicitudesLocal.buscarDatosSolicitudAtencion(idArea, numSolicitud);
    }

    public SolicitudAtencion buscarDatosSolicitudDerivadaAlCliente(Long numSolicitud, Integer areasPermitidas) throws RuntimeException {
        return this.facadeSolicitudesLocal.buscarDatosSolicitudDerivadaAlCliente(numSolicitud, areasPermitidas);
    }

    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Long id_corr_recfac) throws Exception {
        return gestionFacadeMACRemote.buscarDetalleReciboFacturacion_Pojo(id_corr_recfac);
    }

    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Long id_corrTbNota) throws Exception {
        return gestionFacadeMACRemote.buscarDetalleNota_Pojo(id_corrTbNota);
    }

    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(long numSolicitud) throws Exception {
        return facadeSolicitudesLocal.buscarSolicitudServiciosSolicitados(numSolicitud);
    }

    public boolean actualizarSolicitud(TbSolicitudServicio tbSolicitudServicio) throws Exception {
        return this.gestionFacadeMACRemote.actualizarSolicitud(tbSolicitudServicio);
    }

    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(String nombre, String via, String zona, String direccion, int idProvincia, int idDistrito) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSuministro_Avanzada(nombre, via, zona, direccion, idProvincia, idDistrito);
    }

    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws RuntimeException {
        return gestionFacadeMACRemote.buscarSuministro_Tipo_Documento(tipoDocumento, numeroDocumento);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosApelacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosAplicacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosReconsideracion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosReclamo(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosProblema(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosSolicitud(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite) {
        return gestionFacadeMACRemote.buscarContratoPendienteDniSolicitante(tipoBusqueda, idTipoDocumentoT, numDocumento, nombreSolicitante, limite);
    }

    public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite) {
        return gestionFacadeMACRemote.buscarOficioRespuesta(tipoBusqueda, idTipoDoc, numDoc, solicitante, limite);
    }

    public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return gestionFacadeMACRemote.buscarDocumentosNegociacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    public List<TbServicio> buscarServicios_filtroFactibilidad(TbFactibilidad factibilidad) throws Exception {
        return gestionFacadeMACRemote.buscarServicios_filtroFactibilidad(factibilidad);
    }

    public TO_ServiciosFactibilidad buscarServiciosFactibilidad(TbFactibilidad factibilidad) throws Exception {
        return gestionFacadeMACRemote.buscarServiciosFactibilidad(factibilidad);
    }

    public TbOficioRptaPK buscarOficioRpta(Integer idCorrNumContratoPendiente) throws Exception {
        return gestionFacadeMACRemote.buscarOficioRpta(idCorrNumContratoPendiente);
    }

    public TbContratoSuministroPendiente buscarContratoPendiente(Integer numContrato) throws Exception {
        return gestionFacadeMACRemote.buscarContratoPendiente(numContrato);
    }

    public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarContratoPendienteNumeroSolicitud(numSolicitud);
    }

    public void actualizarContratoFirmado(TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente) throws Exception {
        gestionFacadeMACRemote.actualizarContratoFirmado(tO_ContratoSuministroPendiente);
    }

    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Long numSuministro) throws Exception {
        return gestionFacadeMACRemote.buscarConvenioFactibilidad_NumInscripcion(numSuministro);
    }

    public void registrarSolicitudServicioVentaAgua(ObjetoRegistrarSolicitudVentaAgua orsva) throws ExceptionComercial, Exception {
        ventaAguaFacadeLocal.registrarSolicitudServicioVentaAgua(orsva);
    }

    public TbSolicitudServicio registrarSolicitudConfirmacionCambioTitular(long oficioNumero, int oficioAnio, String observacion, TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante) throws Exception {
        return gestionFacadeMACRemote.registrarSolicitudConfirmacionCambioTitular(oficioNumero, oficioAnio, observacion, tbSolicitudDatosComplementariosRepresentante);
    }

    public boolean suministroTieneConvenioActual(Long numInscripcion, String idTipoConvenioT) throws ExceptionComercial, Exception {
        return gestionFacadeMACRemote.suministroTieneConvenioActual(numInscripcion, idTipoConvenioT);
    }

    public RespuestaData verificarDisponibilidadConvenio(long numInscripcion, int idTipoConvenio) throws RuntimeException {
        return gestionFacadeMACRemote.verificarDisponibilidadConvenio(numInscripcion, idTipoConvenio);
    }

    public RespuestaData getListaCategoriasSuministro(long numInscripcion) throws RuntimeException {
        return gestionFacadeMACRemote.getListaCategoriasSuministro(numInscripcion);
    }

    public List<TableBeanBinding_ConveniosAnular> obtenerConveniosAnularAutomatico(int idProvincia, int idDistrito, int idCiclo, int anioPeriodo, int mesPeriodo, String idSituacionConexion) throws ExceptionConvenio, Exception {
        return gestionFacadeMACRemote.obtenerConveniosAnularAutomatico(idProvincia, idDistrito, idCiclo, anioPeriodo, mesPeriodo, idSituacionConexion);
    }

    public boolean anularConvenioAutomatico(List<Long> listaConveniosAnular, String idMotivoAnulacionConvenioT) throws Exception {
        return gestionFacadeMACRemote.anularConvenioAutomatico(listaConveniosAnular, idMotivoAnulacionConvenioT);
    }

    public boolean anularConvenioIndividual(long numconvenio) throws Exception {
        return gestionFacadeMACRemote.anularConvenioIndividual(numconvenio);
    }

    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Long num_inscripcion) throws Exception {
        return gestionFacadeMACRemote.buscarConsultaCuentaCorrienteDatos(num_inscripcion);
    }

    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Long num_inscripcion) throws Exception {
        return gestionFacadeMACRemote.buscarConsultaCuentaCorrienteDatosPojo(num_inscripcion);
    }

    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> buscarConsultaCuentaCorrienteDetalle(Long num_inscripcion) throws Exception {
        return gestionFacadeMACRemote.buscarConsultaCuentaCorrienteDetalle(num_inscripcion);
    }

    public TbConvenio registrarConvenio(ObjetoRegistrarConvenio orc) throws Exception {
        return gestionFacadeMACRemote.registrarConvenio(orc);
    }

    public TbConvenio buscarConvenio(Long id_corr_convenio) throws RuntimeException {
        return gestionFacadeMACRemote.buscarConvenio(id_corr_convenio);
    }

    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        facadeAdministrarTablasLocal.guardarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
    }

    public void eliminarTipoReclamoProblema(long id) throws Exception {
        facadeAdministrarTablasLocal.eliminarTipoReclamoProblema(id);
    }

    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        facadeAdministrarTablasLocal.actualizarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
    }

    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception {
        return facadeSolicitudesLocal.verificarNumeroSuministroPasarProblemaAReclamo(numSuministro, idProvincia, idDistrito);
    }

    public TO_ParametroCarteraDetalle buscarTO_CarteraDetalle(long idCategoria, int nroRecibos, Boolean flagPermiteUnRecibo, BigDecimal totalDeuda) throws Exception {
        return gestionFacadeMACRemote.buscarTO_CarteraDetalle(idCategoria, nroRecibos, flagPermiteUnRecibo, totalDeuda);
    }

    public TbCarteraDetalle buscarTbCarteraDetalle(Long idCorrCarteraDetalle) throws Exception {
        return gestionFacadeMACRemote.buscarTbCarteraDetalle(idCorrCarteraDetalle);
    }

    public List<TbCartera> getListaTbCartera() throws Exception {
        return gestionFacadeMACRemote.getListaTbCartera();
    }

    public List<ConvenioEncargatura> buscarListaTbConvenioEncargadura() {
        return gestionFacadeMACRemote.buscarListaTbConvenioEncargadura();
    }

    public List<DesagueIndustrial> buscarListaTbDesagueIndustrial() throws Exception {
        return gestionFacadeMACRemote.buscarListaTbDesagueIndustrial();
    }

    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Long idCartera) throws Exception {
        return gestionFacadeMACRemote.buscarTbCarteraDetalleXIdCartera(idCartera);
    }

    public TbCartera buscarTbCarteraXIdCartera(Long idCartera) throws Exception {
        return gestionFacadeMACRemote.buscarTbCarteraXIdCartera(idCartera);
    }

    public TbConvenioEncargatura registrarConvenioEncargatura(ConvenioEncargatura convenioEncargatura) throws Exception {
        return gestionFacadeMACRemote.registrarConvenioEncargatura(convenioEncargatura);
    }

    public Long registrarRecursoApelacionResolucionSunass(RecursoApelacionResolucionSunass r) throws Exception {
        return gestionFacadeMACRemote.registrarRecursoApelacionResolucionSunass(r);
    }

    /*
     public boolean registrarRecursoApelacionResolucionSunassArticulos(RecursoApelacionResolucionSunassArticulos r) throws Exception {
     return gestionFacadeMACRemote.registrarRecursoApelacionResolucionSunassArticulos(r);
     }
     */

    public boolean eliminarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return gestionFacadeMACRemote.eliminarCarteraDetalle(tbCarteraDetalle);
    }

    public boolean actualizarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return gestionFacadeMACRemote.actualizarCarteraDetalle(tbCarteraDetalle);
    }

    public boolean registrarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return gestionFacadeMACRemote.registrarCarteraDetalle(tbCarteraDetalle);
    }

    public TO_ConveniosPorSuministro obtenerConveniosPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        return facadeConveniosLocal.obtenerConveniosPorSuministro(numInscripcion);
    }

    public TbConveniosSuministro obtenerConvenioActivoPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        return facadeConveniosLocal.obtenerConvenioActivoPorSuministro(numInscripcion);
    }

    public TO_DataConvenio obtenerDataConvenioPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        return facadeConveniosLocal.obtenerDataConvenioPorSuministro(numInscripcion);
    }

    public TO_DataConvenio obtenerDataConvenioPorConvenio(long numConvenio) throws ExceptionComercial, RuntimeException {
        return facadeConveniosLocal.obtenerDataConvenioPorConvenio(numConvenio);
    }

    public List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> buscarCuotasConvenios(Long id_convenio) throws Exception {
        return gestionFacadeMACRemote.buscarCuotasConvenios(id_convenio);
    }

    public ArrayList<String> generarNota_Pago_Adelanto_Convenios(Long id_convenio, Integer cantidad_cuotas) throws Exception {
        return gestionFacadeMACRemote.generarNota_Pago_Adelanto_Convenios(id_convenio, cantidad_cuotas);
    }

    public TO_SuministroHeader buscarTitularSuministroReclamo(long num_inscripcion) throws ExceptionComercial, Exception {
        return facadeSolicitudesLocal.buscarTitularSuministroReclamo(num_inscripcion);
    }

    public boolean is_existeDeclaracionJuradaConvenio(Long num_convenio) throws Exception {
        return gestionFacadeMACRemote.is_existeDeclaracionJuradaConvenio(num_convenio);
    }

    public void guardarTbPozo(TbPozo pozo) {
        facadeAdministrarTablasLocal.guardarTbPozo(pozo);
    }

    public TbPozo buscarTbPozo(Long idPozo) {
        return facadeAdministrarTablasLocal.buscarTbPozo(idPozo);
    }

    public InfoSuministroVentaAgua buscarInfoSuministroVentaAgua(long numInscripcion, int idObjetoVenta) {
        return ventaAguaFacadeLocal.buscarInfoSuministroVentaAgua(numInscripcion, idObjetoVenta);
    }

    public BigDecimal getPrecioM3EnDistritoCategoria(int idProvincia, int idDistrito, long idCategoria) {
        return ventaAguaFacadeLocal.getPrecioM3EnDistritoCategoria(idProvincia, idDistrito, idCategoria);
    }

    public InfoSolicitudEmisionVales buscarInfoSolicitudVentaAgua(long numSolicitud) {
        return ventaAguaFacadeLocal.buscarInfoSolicitudVentaAgua(numSolicitud);
    }

    public void registrarEmisionVales(List<ObjetoRegistrarEmisionVales> listOrev) {
        ventaAguaFacadeLocal.registrarEmisionVales(listOrev);
    }

    public TO_DatosDespachoAgua buscarDatosPozoADespachar(Long idCorrPozo) {
        return ventaAguaFacadeLocal.buscarDatosPozoADespachar(idCorrPozo);
    }

    public TO_DatosDespachoAgua liquidarDespachosDeAgua(Long idCorrPozo) {
        return ventaAguaFacadeLocal.liquidarDespachosDeAgua(idCorrPozo);
    }

    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc, String numDoc) throws Exception {
        return facadeClienteLocal.buscarDeudasCliente(tipoDoc, numDoc);
    }

    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(String tipoDoc, String numDoc) throws Exception {
        return facadeClienteLocal.buscarDeudasClientes(tipoDoc, numDoc);
    }

    public Boolean buscarClienteReportadoInfocorp(String tipoDoc, String numDoc) throws Exception {
        return facadeClienteLocal.buscarClienteReportadoInfocorp(tipoDoc, numDoc);
    }

    public TbCompraVales buscarTbCompraValesPorVale(long idCorrVale) {
        return ventaAguaFacadeLocal.buscarTbCompraValesPorVale(idCorrVale);
    }

    public String buscarValesAImprimir(Long numSolicitud) throws Exception {
        return ventaAguaFacadeLocal.buscarValesAImprimir(numSolicitud);
    }

    public TbCisternaPlacas buscarTbCisternaPlacas(long idCorrCisternaPlacas) {
        return facadeAdministrarTablasLocal.buscarTbCisternaPlacas(idCorrCisternaPlacas);
    }

    public TbCisternaPlacas registrarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        return facadeAdministrarTablasLocal.registrarTbCisternaPlacas(cisterna);
    }

    public TbCisternaPlacas actualizarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        return facadeAdministrarTablasLocal.actualizarTbCisternaPlacas(cisterna);
    }

    public TO_CisternaPlacas buscarCisternaPorPlaca(String placa) throws Exception {
        return facadeAdministrarTablasLocal.buscarCisternaPorPlaca(placa);
    }

    public List<TO_CisternaPlacas> obtenerTodasCisternas() throws Exception {
        return facadeAdministrarTablasLocal.obtenerTodasCisternas();
    }

    public InfoValeDespacho buscarInfoValeDespacho(long numCorrVale, String dniUsuarioDespachador) {
        return ventaAguaFacadeLocal.buscarInfoValeDespacho(numCorrVale, dniUsuarioDespachador);
    }

    public String buscarInfoZonal(long id_corr_vale) {
        return ventaAguaFacadeLocal.buscarInfoZonal(id_corr_vale);
    }

    public void despacharValeAgua(long numCorrVale, int volumenInicial, int volumenFinal, String codigoMedidor, Date horaInicial, Date horaFinal, String observaciones, String nombreConductor, String dniConductor, Date fechaDespacho, String dniUsuarioDespachador, Boolean flagRegistroExterno) {
        ventaAguaFacadeLocal.despacharValeAgua(numCorrVale, volumenInicial, volumenFinal, codigoMedidor, horaInicial, horaFinal, observaciones, nombreConductor, dniConductor, fechaDespacho, dniUsuarioDespachador, flagRegistroExterno);
    }

    public TbLocalidadParametros registrarTbLocalidadParametros(TbLocalidadParametros tbLocalidadParametros) {
        return facadeAdministrarTablasLocal.registrarTbLocalidadParametros(tbLocalidadParametros);
    }

    public TbLocalidadParametros buscarTbLocalidadParametros(long idCorrLocalidadParametro) {
        return facadeAdministrarTablasLocal.buscarTbLocalidadParametros(idCorrLocalidadParametro);
    }

    public void anularSolicitudServicio(long numSolicitud, String motivo) {
        facadeSolicitudesLocal.anularSolicitudServicio(numSolicitud, motivo);
    }    

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, double tam, double amortizacion, int cant_cuotas, double cuotaFija, String periodo_inicial) {
        return facadeConveniosLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio, tam, amortizacion, cant_cuotas, cuotaFija, periodo_inicial);
    }

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, int cant_cuotas_pagar) {
        return facadeConveniosLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio, cant_cuotas_pagar);
    }

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio) throws RuntimeException, Exception {
        return facadeConveniosLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio);
    }

    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecupero(int tipoDoc, long numDocumento) {
        return ventaAguaFacadeLocal.buscarDataCompraVentaAguaRecupero(tipoDoc, numDocumento);
    }

    public void ejecutarRecupero(long codigoVenta) {
        ventaAguaFacadeLocal.ejecutarRecupero(codigoVenta);
    }

    public boolean validarAsientoDeServicio(int numServicio) {
        return facadeSolicitudesLocal.validarAsientoDeServicio(numServicio);
    }

    public List<TableBeanBinding_RecuperosPendientes> buscarListaRecuperosPendientes(int idProvincia, int idDistrito) {
        return ventaAguaFacadeLocal.buscarListaRecuperosPendientes(idProvincia, idDistrito);
    }

    public List<RecuperoMasivoVentaAgua> buscarListaRecuperosMasivoPendientes(int idProvincia, int idDistrito, int idCiclo) throws Exception {
        return ventaAguaFacadeLocal.buscarListaRecuperosMasivoPendientes(idProvincia, idDistrito, idCiclo);
    }

    public void actualizarDocumentosAdjuntosSolicitud(TO_DocumentoAdjuntosSolicitud todas) {
        facadeSolicitudesLocal.actualizarDocumentosAdjuntosSolicitud(todas);
    }

    public SolicitudAtencion buscarDatosSolicitudAtencion(Long numSolicitud) throws RuntimeException {
        return facadeSolicitudesLocal.buscarDatosSolicitudAtencion(numSolicitud);
    }

    public MontosSuministro obtenerMontosSuministro(long numInscripcion) {
        return gestionFacadeMACRemote.obtenerMontosSuministro(numInscripcion);
    }

    public SolicitudAtencion buscarSolicitudPorConfirmar(long numSolicitud) {
        return gestionFacadeMACRemote.buscarSolicitudPorConfirmar(numSolicitud);
    }

    public void confirmarSolicitudServicio(SolicitudServicioConfirmacionRespuesta solicitudServicioConfirmacionRespuesta) throws Exception {
        gestionFacadeMACRemote.confirmarSolicitudServicio(solicitudServicioConfirmacionRespuesta);
    }

    public void parametrizarContratoConvenio(long numContrato, boolean autorizaInicial, boolean autorizaCuotas) {
        gestionFacadeMACRemote.parametrizarContratoConvenio(numContrato, autorizaInicial, autorizaCuotas);
    }

    public void parametrizarConvenioPorDeuda(SuministroParametroConvenioPorDeuda spcpd) {
        gestionFacadeMACRemote.parametrizarConvenioPorDeuda(spcpd);
    }

    public void autorizarVentaAguaAlCredito(ObjetoAutorizaVentaAguaCredito oavac) {
        gestionFacadeMACRemote.autorizarVentaAguaAlCredito(oavac);
    }

    public ContratoParametroConvenio buscarContratoParametrizarConvenio(long numContrato) {
        return gestionFacadeMACRemote.buscarContratoParametrizarConvenio(numContrato);
    }

    public SuministroParametroConvenioPorDeuda buscarSuministroParametrizarConvenioPorDeuda(Long numInscripcion) {
        return gestionFacadeMACRemote.buscarSuministroParametrizarConvenioPorDeuda(numInscripcion);
    }

    public TO_SuministroHeader buscarSuministroAutorizarVentaAguaCredito(Long numInscripcion) {
        return gestionFacadeMACRemote.buscarSuministroAutorizarVentaAguaCredito(numInscripcion);
    }

    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(long numIncripcion) throws Exception {
        return facadeConveniosLocal.buscarConvenio_NumInscripcion(numIncripcion);
    }

    public List<TO_Convenio> buscarConvenioPorNumInscripcion(long numIncripcion) throws Exception {
        return facadeConveniosLocal.buscarConvenioPorNumInscripcion(numIncripcion);
    }

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        return facadeConveniosLocal.buscarConvenioNombreDireccionPaginado(nombre, direccion, numRegistrosDevolver, inicioPaginaActual);
    }

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(long numInscripcion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        return facadeConveniosLocal.buscarConvenioNumIncripcionPaginado(numInscripcion, numRegistrosDevolver, inicioPaginaActual);
    }

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
        return facadeConveniosLocal.buscarConvenioNumeroDocumentoTitularSuministroPaginado(idTipoDocumento, numDocumento, numRegistroDevolver, inicioPaginaActual);
    }

    public List<TO_ReciboColateral> buscarColateralCRC__MAC(Integer opcBusqueda, String numRecibo, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        return gestionFacadeMACRemote.buscarColateralCRC__MAC(opcBusqueda, numRecibo, numSolicitud, idTipoDoc, numDoc);
    }

    public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Long suministro) throws Exception {
        return gestionFacadeMACRemote.detalleVMAImporteFacturado(suministro);
    }

    public List<TO_Nota> buscarNotaCNP__MAC(Integer opcBusqueda, String numNota, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        return gestionFacadeMACRemote.buscarNotaCNP__MAC(opcBusqueda, numNota, numSolicitud, idTipoDoc, numDoc);
    }

    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecuperoXSuministro(long numSuministro) throws Exception {
        return ventaAguaFacadeLocal.buscarDataCompraVentaAguaRecuperoXSuministro(numSuministro);
    }

    public void ejecutarRecuperoMasivo(List<Long> listSuministros) throws Exception {
        ventaAguaFacadeLocal.ejecutarRecuperoMasivo(listSuministros);
    }

    public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal) throws Exception {
        return gestionFacadeMACRemote.buscarCartaRoturaPavimento(corrCartaMunicipalidadRoturaPavimento, cartaAnio, idCorrZonal);
    }

    public void registrarRespuestaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, Long oficioNumero, Integer oficioAnio, Boolean flagAutorizaRoturaPavimento, String documentoMunicipalidadRoturaPavimento, Date fechaDocumentoMunicipalidad, String observacion) throws Exception {
        gestionFacadeMACRemote.registrarRespuestaRoturaPavimento(corrCartaMunicipalidadRoturaPavimento, oficioNumero, oficioAnio, flagAutorizaRoturaPavimento, documentoMunicipalidadRoturaPavimento, fechaDocumentoMunicipalidad, observacion);
    }

    public List<TO_BasesEnVenta> getListaBasesVenta(boolean todos) {
        return facadeAdministrarTablasLocal.buscarBasesEnVenta(todos);
    }

    public TO_BasesEnVenta getBasesVenta(Long idCorrBasesEnVenta) {
        return facadeAdministrarTablasLocal.getBasesVenta(idCorrBasesEnVenta);
    }

    public void guardarBaseVenta(TO_BasesEnVenta tbBasesEnVenta) {
        facadeAdministrarTablasLocal.guardarBaseVenta(tbBasesEnVenta);
    }

    public void actualizarBaseVenta(TO_BasesEnVenta tbBasesEnVenta) {
        facadeAdministrarTablasLocal.actualizarBaseVenta(tbBasesEnVenta);
    }

    public List<TbServicio> buscarServiciosFactibilidad() {
        return gestionFacadeMACRemote.buscarServiciosFactibilidad();
    }

    public List<TbModelosCartasUsuario> getListaTbModelosCartasUsuario() throws Exception {
        return facadeClienteLocal.getListaTbModelosCartasUsuario();
    }

    public ObjetoRegistrarSolicitudServicio solicitudReaperturaSimple(long numInscripcion, long[] servicios) {
        return facadeSolicitudesLocal.registrarSolicitudReaperturaSimple(numInscripcion, servicios);
    }

    public ObjetoRegistrarSolicitudServicio solicitudReaperturaProxMes(long numInscripcion, long[] servicios) {
        return facadeSolicitudesLocal.registrarSolicitudReaperturaProxMes(numInscripcion, servicios);
    }

    public ObjetoRegistrarSolicitudServicio facturarCargosCtaCte(long suministro, long[] cargos) throws Exception, ExceptionComercial {
        return facadeSolicitudesLocal.facturarCargosCtaCte(suministro, cargos);
    }

    public ObjetoRegistrarSolicitudServicio facturarCorteReaperturaParaConvenio(long suministro, long[] servicios) throws Exception {
        return facadeSolicitudesLocal.facturarCorteReaperturaParaConvenio(suministro, servicios);
    }

    public List<CargosSuministro> buscarCargosPorSuministro(Long numInscripcion, String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception {
        return gestionFacadeMACRemote.buscarCargosPorSuministro(numInscripcion, idEstCargoT, idConcepto, flagAnulados);
    }

    public boolean solicitudServiciosTieneActividadColateral(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.solicitudServiciosTieneActividadColateral(numSolicitud);
    }

    public TO_ChoferCisterna buscarChoferPorCodigo(String idTipoDocT, String idChofer) throws Exception {
        return facadeAdministrarTablasLocal.buscarChoferPorCodigo(idTipoDocT, idChofer);
    }

    public List<TO_ChoferCisterna> buscarTodosChoferes() throws Exception {
        return facadeAdministrarTablasLocal.buscarTodosChoferes();
    }

    public void registrarChofer(TO_ChoferCisterna chofer) throws Exception {
        facadeAdministrarTablasLocal.registrarChofer(chofer);
    }

    public void actualizarChofer(TO_ChoferCisterna chofer) throws Exception {
        facadeAdministrarTablasLocal.actualizarChofer(chofer);
    }

    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(String idMedioDespachoT) throws Exception {
        return facadeAdministrarTablasLocal.obtenerCisternasPorMedioDespacho(idMedioDespachoT);
    }

    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio(long numInscripcion, int idTipoConvenio) throws Exception {
        return gestionFacadeMACRemote.verificarDisponibilidadRefinanciamientoConvenio(numInscripcion, idTipoConvenio);
    }

    public TbReclamoMedioProbatorio buscarTbReclamoMedioProbatorio(Long idMedioProbatorio) throws Exception {
        return gestionFacadeMACRemote.buscarTbReclamoMedioProbatorio(idMedioProbatorio);
    }

    public TbReclamoMedioProbatorio guardarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception {
        return gestionFacadeMACRemote.guardarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
    }

    public TbReclamoMedioProbatorio actualizarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception {
        return gestionFacadeMACRemote.actualizarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
    }

    public TO_SolicitudFactibilidadOficioRpta buscarOficioBySolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarOficioBySolicitud(numSolicitud);
    }

    public TO_SolicitudFactibilidadOficioRpta buscarFactibilidadBySolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarFactibilidadBySolicitud(numSolicitud);
    }

    public TO_SimuladorConvenio generarSimulacionCuotasConvenio(BigDecimal cuotaInicial, BigDecimal saldoFinanciar, BigDecimal numCuotas, BigDecimal cuotaFija, BigDecimal tasa, Long numSuministro) throws Exception {
        return facadeConveniosLocal.generarSimulacionCuotasConvenio(cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa, numSuministro);
    }

    public void autorizarAnulacionOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        gestionFacadeMACRemote.autorizarAnulacionOficioRpta(tbOficioRptaAnulacionAutorizada, numInscripcion);
    }

    public void autorizarAnulacionFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        gestionFacadeMACRemote.autorizarAnulacionFactibilidad(tbFactibilidadAnulacionAutorizada, numInscripcion);
    }

    public TO_ConveniosPorSuministroCliente obtenerConveniosPorSuministroCliente(long numInscripcion) throws ExceptionComercial, RuntimeException {
        return facadeConveniosLocal.obtenerConveniosPorSuministroCliente(numInscripcion);
    }

    public void guardarSuspensionDeConvenio(TbConvenioSuspendido tbConvenioAplazado) throws Exception {
        facadeConveniosLocal.guardarSuspensionDeConvenio(tbConvenioAplazado);
    }

    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio() throws Exception {
        return facadeAdministrarTablasLocal.getListaTbReclamoMedioProbatorio();
    }

    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio(Integer idTipoReclamoProblema) throws Exception {
        return facadeAdministrarTablasLocal.getListaTbReclamoMedioProbatorio(idTipoReclamoProblema);
    }

    public List<TbNotificador> getListaTbNotificador() throws Exception {
        return facadeAdministrarTablasLocal.getListaTbNotificador();
    }

    public List<TbEncuestador> getListaTbEncuestador() throws Exception {
        return facadeAdministrarTablasLocal.getListaTbEncuestador();
    }

    public List<TbSupervisorEncuesta> getListaTbSupervisorEncuesta() throws Exception {
        return facadeAdministrarTablasLocal.getListaTbSupervisorEncuesta();
    }

    public List<TbNotificador> getListaTbNotificadorPorProvincia(Integer idProvincia) throws Exception {
        return facadeAdministrarTablasLocal.getListaTbNotificadorPorProvincia(idProvincia);
    }

    public TbFactibilidadAnulacionAutorizada buscarTbFactibilidadAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarTbFactibilidadAnulacionAutorizadaBySolicitud(numSolicitud);
    }

    public TbOficioRptaAnulacionAutorizada buscarTbOficioRptaAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        return gestionFacadeMACRemote.buscarTbOficioRptaAnulacionAutorizadaBySolicitud(numSolicitud);
    }

    public void anularFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        gestionFacadeMACRemote.anularFactibilidad(tbFactibilidadAnulacionAutorizada, numInscripcion);
    }

    public void anularOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        gestionFacadeMACRemote.anularOficioRpta(tbOficioRptaAnulacionAutorizada, numInscripcion);
    }

    public DatosDocumentoNotificar buscarDatosDocumentoNotificar(Integer idTipoDocumentoNotificarT, Long numDocumento, boolean esParaImprimirDuplicado) throws Exception, ExceptionComercial {
        return gestionFacadeMACRemote.buscarDatosDocumentoNotificar(idTipoDocumentoNotificarT, numDocumento, esParaImprimirDuplicado);
    }

    public TO_Notificador buscarNotificador_TO(String idTipoDocumentoT, String dni_notificador) throws Exception {
        return facadeAdministrarTablasLocal.buscarNotificador_TO(idTipoDocumentoT, dni_notificador);
    }

    public TbNotificador buscarNotificador(String idTipoDocumentoT, String dni_notificador) throws Exception {
        return facadeAdministrarTablasLocal.buscarNotificador(idTipoDocumentoT, dni_notificador);
    }

    public void guardarTbNotificador(TbNotificador notificador) throws Exception {
        facadeAdministrarTablasLocal.guardarTbNotificador(notificador);
    }

    public List<TO_Notificador> buscarTodosNotificadores_TO() throws Exception {
        return facadeAdministrarTablasLocal.buscarTodosNotificadores_TO();
    }

    public List<TO_ObjetoTipo> pozosHabilitadosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        return ventaAguaFacadeLocal.pozosHabilitadosByProvinciaDistrito(idProvincia, idDistrito);
    }

    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, int idProvincia, int idDistrito, String fechaDespacho) throws Exception {
        return this.gestionFacadeMACRemote.obtenerPozosAguaNoLiquidadosPorDespachador(dniDespachador, idProvincia, idDistrito, fechaDespacho);
    }

    public TbDatosUsuarioWeb registrarUsuario(Long numInscripcion, String nombreCliente, String dni, Integer condicion, String descripcionCondicion, String telefono, String celular, String email) throws Exception {
        return gestionFacadeMACRemote.registrarUsuario(numInscripcion, nombreCliente, dni, condicion, descripcionCondicion, telefono, celular, email);
    }

    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(long numInscripcion, String titularSuministro, String numeroRUC) throws Exception {
        return gestionFacadeMACRemote.verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(numInscripcion, titularSuministro, numeroRUC);
    }

    public TbConvenio registrarSolicitudYConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc) throws Exception {
        return gestionFacadeMACRemote.registrarSolicitudYConvenioPorDecretoUrgencia(orc);
    }

    public List<TO_ProblemaResponsable> buscarProblemasResponsablesTodos_TO() throws Exception {
        return facadeAdministrarTablasLocal.buscarProblemasResponsablesTodos_TO();
    }

    public TO_ProblemaResponsable buscarProblemaResponsable_TO(Long idCorrProblemaResponsable) throws Exception {
        return facadeAdministrarTablasLocal.buscarProblemaResponsable_TO(idCorrProblemaResponsable);
    }
    
    public TbProblemaResponsable buscarProblemaResponsable(Long idCorrResponsable) throws Exception {
        return facadeAdministrarTablasLocal.buscarProblemaResponsable(idCorrResponsable);
    }
    
    public TbProblemaResponsable restriccionProblemaResponsable(Long idTipoReclamoProblema,Integer idProvincia,Integer idDistrito) throws Exception {
        return facadeAdministrarTablasLocal.restriccionProblemaResponsable(idTipoReclamoProblema,idProvincia,idDistrito);
    }
    
    public void guardarActualizarTbProblemaResponsable(TbProblemaResponsable responsable, Boolean isUpdate) throws Exception {
        facadeAdministrarTablasLocal.guardarActualizarTbProblemaResponsable(responsable,isUpdate);
    }
    
    public void actualizarTbResponsableReclamosProblemas(TbResponsableReclamosProblemas responsable) throws Exception {
        facadeAdministrarTablasLocal.actualizarTbResponsableReclamosProblemas(responsable);
    }
               
    public RespuestaData confirmarSolicitudConvenio(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarSolicitudConvenio(tokenConfirmacion);
    }
    
    public DataSuministroReclamo confirmarSolicitudReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarSolicitudReclamo(tokenConfirmacion);
    }
    
    public DataReclamoEmailConfirmacion confirmarEmailReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarEmailReclamo(tokenConfirmacion);
    }
    
    public DataSuministroFactibilidad confirmarSolicitudFactibilidad(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarSolicitudFactibilidad(tokenConfirmacion);
    }
    
    public DataSolicitudImpugnacion confirmarSolicitudImpugnacion(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarSolicitudImpugnacion(tokenConfirmacion);
    }
        
    public void verificarSiEsTitularDelSuministro(Long numInscripcion, String titularSuministro) throws Exception {
        gestionFacadeMACRemote.verificarSiEsTitularDelSuministro(numInscripcion, titularSuministro);
    }
        
    public void verificarSiTieneSolicitudConvenioPendiente(Long numInscripcion) throws Exception{
        gestionFacadeMACRemote.verificarSiTieneSolicitudConvenioPendiente(numInscripcion);
    }
    
    public void verificarSiTieneSolicitudReclamoPendiente(Long numInscripcion) throws Exception{
        gestionFacadeMACRemote.verificarSiTieneSolicitudReclamoPendiente(numInscripcion);
    }
    
    public void verificarSiTieneSolicitudFactibilidadPendiente(Long numInscripcion) throws Exception{
        gestionFacadeMACRemote.verificarSiTieneSolicitudFactibilidadPendiente(numInscripcion);
    }
    
    public void verificarSiTieneSolicitudImpugnacionPendiente(Long numInscripcion) throws Exception{
        gestionFacadeMACRemote.verificarSiTieneSolicitudImpugnacionPendiente(numInscripcion);
    }
    
    public List<SolicitudServicio> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito) throws Exception {
        return gestionFacadeMACRemote.buscarSolicitudesReclamos(idProvincia, idDistrito);
    }
    
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception {
        return gestionFacadeMACRemote.buscarSolicitudesReclamos(idProvincia, idDistrito, idEstadoAtencion);
    }
    
    public void enviarEmailSolicitanteSolicitudReclamo(String emailOrigen, String passwordEmailOrigen, String emailDestino, String asunto, String mensaje, Long numSolicitud, Boolean flagDenegarSolicitud) throws Exception{
        gestionFacadeMACRemote.enviarEmailSolicitanteSolicitudReclamo(emailOrigen, passwordEmailOrigen, emailDestino, asunto, mensaje, numSolicitud, flagDenegarSolicitud);
    }                
                
    public ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual()throws Exception{
        return gestionFacadeMACRemote.parametrosFormularioOficinaVirtual();
    }
    
    public List<mac_TableBeanBinding_TasasMunicipales> buscarTasasMunicipalesByProvinciaDistrito(Integer idProvincia, Integer idDistrito) throws Exception {
        return facadeAdministrarTablasLocal.buscarTasasMunicipalesByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    public TbTasaMunicipal buscarTasaMunicipalById(Long idCorrTasaMunicipal) throws Exception {
        return facadeAdministrarTablasLocal.buscarTasaMunicipalById(idCorrTasaMunicipal);
    }
    
    public TbTasaMunicipal guardarTasaMunicipal(TbTasaMunicipal tbTasaMunicipal, TbTasaMunicipalHistorico tbTasaMunicipalHistorico) throws Exception {
        return facadeAdministrarTablasLocal.guardarTasaMunicipal(tbTasaMunicipal, tbTasaMunicipalHistorico);
    }
    
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception {
        return gestionFacadeMACRemote.buscarSolicitudImpugnacion(idProvincia, idDistrito, idEstadoAtencion);
    }  
     
    public TO_SolicitudServicioComprobante buscarSolicitudServicioComprobante(long num_solicitud) {
        return facadeSolicitudesLocal.buscarSolicitudServicioComprobante(num_solicitud);
    }

    public String anularFraccionamiento(Long numConvenio, String dniUsuarioAnulacion, String nombreUsuarioAnulacion, String motivoAnulacion) throws Exception{
        return gestionFacadeMACRemote.anularFraccionamiento(numConvenio, dniUsuarioAnulacion,nombreUsuarioAnulacion,motivoAnulacion);    
    }
    
    public RespuestaData evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(long numInscripcion) throws Exception {
        return gestionFacadeMACRemote.evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(numInscripcion);
    }
    
    public TbConvenio agregandoReciboNotasAFraccionamientoPorDU(ObjetoRegistrarConvenio orc) throws Exception {
        return gestionFacadeMACRemote.agregandoReciboNotasAFraccionamientoPorDU(orc);
    }

    public String registrarPresionContinuidadGIZ(Long numInscripcion, Double presion, Double continuidad, String fecha, String hora, String usuario,String observacion,String ubicacionRegistro)throws Exception {
        return gestionFacadeMACRemote.registrarPresionContinuidadGIZ(numInscripcion, presion, continuidad, fecha, hora,usuario,observacion,ubicacionRegistro);
    }
    
    public String logeoUsuarioGis(String usuario, String contrasenia)throws Exception {
        return gestionFacadeMACRemote.logeoUsuarioGis(usuario,contrasenia );
    }
    
    public List<mac_TableBeanBinding_Presion_Continuidad> listarPresionContinuidadPorUsuario(String usuario) throws Exception {
        return this.gestionFacadeMACRemote.listarPresionContinuidadPorUsuario(usuario);
    }
    
    public DataSolicitudServicioWeb confirmarSolicitudServicioWeb(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return this.gestionFacadeMACRemote.confirmarSolicitudServicioWeb(tokenConfirmacion);
    }
    
    public DataSolicitudServicioWeb buscarDataSuministroSolicitudWeb(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception {
        return this.gestionFacadeMACRemote.buscarDataSuministroSolicitudWeb(numInscripcion, idTipoSolicitante, idTipoPlataforma);
    }
    
    public void verificarSiTieneSolicitudCambioTitularPendiente(Long numInscripcion) throws Exception {
        this.gestionFacadeMACRemote.verificarSiTieneSolicitudCambioTitularPendiente(numInscripcion);
    }
    
    public DataSuministroEmpadronamientoCliente buscarDataSuministroEmpadronamientoCliente(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception{
        return this.gestionFacadeMACRemote.buscarDataSuministroEmpadronamientoCliente(numInscripcion, idTipoSolicitante, idTipoPlataforma);
    }
    
    public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws Exception {
        return this.gestionFacadeMACRemote.buscarSuministroBasico_Tipo_Documento(tipoDocumento, numeroDocumento);
    }
    
    public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario, String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception {
        return this.notificacionesSunassFacadeLocal.enviarNotificacionSunassCorreo(idUsuario, correoElectronicoDestinatario, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto);
    }
    
    public void registrarNotificacionRespuestaSunass(Long numInscripcion, String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion, String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception {
        gestionFacadeMACRemote.registrarNotificacionRespuestaSunass(numInscripcion, idTipoAsuntoNotificacionRespuestaSunassT, numApelacion, numDocumentoNotificacionRespuestaSunass, idUsuarioRegistro, nombreUsuarioRegistro, archivoDocumentoSunass);
    }
    
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(long numReclamo) throws Exception {
        return this.facadeSolicitudesLocal.buscarInformeOperacionalByNumReclamo(numReclamo);
    }
    
    public void validandoCierreOficinaDeRecaudacion(int idProvincia, int idDistrito) throws Exception {
        this.facadeSolicitudesLocal.validandoCierreOficinaDeRecaudacion(idProvincia, idDistrito);
    }
    
    public DataSuministroClienteOficinaVirtual validarSuministroParaRegistroClienteOficinaVirtual(long numInscripcion, String titularSuministro, int idTipoPlataforma) throws Exception{
        return this.gestionFacadeMACRemote.validarSuministroParaRegistroClienteOficinaVirtual(numInscripcion, titularSuministro, idTipoPlataforma);
    }
    
    public DataSuministroClienteOficinaVirtual confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return gestionFacadeMACRemote.confirmarRegistroClienteOficinaVirtual(tokenConfirmacion);
    }
}
