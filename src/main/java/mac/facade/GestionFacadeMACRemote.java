/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbDatosUsuarioWeb;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAnulacionAutorizada;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaAnulacionAutorizada;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPozo;
import comercial.entity.TbPresionContinuidad;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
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
import pojo.RecursoApelacionResolucionSunass;
import pojo.RespuestaData;
import pojo.Solicitud;
import pojo.SolicitudAtencion;
import pojo.SolicitudServicio;
import pojo.SolicitudServicioConfirmacionRespuesta;
import pojo.SuministroParametroConvenioPorDeuda;
import pojo.TableBeanBinding_ConveniosAnular;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import pojo.mac_TableBeanBinding_Consulta_Cuotas_Convenio;
import pojo.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Documento;
import pojo.mac_TableBeanBinding_Presion_Continuidad;
import pojo.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.mac_TableBeanBinding_Solicitudes_Reclamos;
import pojo.mac_TableBeanBinding_buscarSuministro_Avanzada;
import to.TO_CartaRoturaPavimento;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_Consulta_Contrato;
import to.TO_ContratoSuministroPendiente;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_EstadoArticulo;
import to.TO_Nota;
import to.TO_OficioRptaSolicitud;
import to.TO_ParametroCarteraDetalle;
import to.TO_ReciboColateral;
import to.TO_RecursoApelacion;
import to.TO_Servicio;
import to.TO_ServiciosFactibilidad;
import to.TO_SolicitudAnterior;
import to.TO_SolicitudFactibilidadOficioRpta;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_ContratoRegSuministro;
import to.TO_presion_continuidad;
import to.TbCuentaCorrienteDetalleAvanzado;

/**
 *
 * @author pablojesus
 */
public interface GestionFacadeMACRemote {

    public void registrarSolicitudServicioFact(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;

    public void registrarSolicitudServicioColateral(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;

    public void registrarSolicitudServicioSinCosto(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;

    public void registrarSolicitudServicioConCosto(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;

    public void registrarSolicitudServicioCambioTitular(ObjetoRegistrarSolicitudServicio orss) throws Exception;
    
    public void registrarSolicitudConvenio(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;
    
    public void registrarSolicitudServicioReclamo(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;
    
    public void registrarSolicitudServicioFactibilidad(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;
    
    public void registrarSolicitudServicioImpugnacion(ObjetoRegistrarSolicitudServicio orss) throws NullPointerException, IllegalArgumentException, Exception;

    public List<TbServicio> buscarServicios() throws Exception;

    public List<TbServicio> buscarServiciosSolicitudSimple() throws Exception;

    public List<TbServicio> buscarServiciosClaseSinCosto() throws Exception;

    public List<TbServicio> buscarServiciosClaseConCosto() throws Exception;
    
    public List<TO_Servicio> obtenerServiciosParaComprobantePago() throws Exception;

    public List<TbServicio> buscarServiciosClaseColateral() throws Exception;

    public List<TbServicio> buscarServiciosClaseActividad() throws Exception;

    public TbServicio buscarServicio(int numServicio) throws Exception;

    public void registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception;

    public List<TbContratoSuministro> buscarByNumSolicitud(Long numSolicitud) throws Exception;

    public Long buscarInscripcionContrato(Long numSolicitud) throws Exception;

    public TbContratoSuministro buscarContrato(Integer numContrato) throws Exception;
    
    public TbContratoSuministro buscarContratoPorIdConvenio(Long idCorrConvenio) throws Exception;

    public TbOficioRpta buscarOficioRpta(long numOficio, int anio) throws Exception;

    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, int anio, Long idCorrZonal) throws Exception;

    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, Integer oficioAnio) throws Exception;

    public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(int numFactibilidad) throws Exception;

    public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(int numFactibilidad) throws Exception;

    public TO_TableBeanBinding_ContratoRegSuministro buscarSolicitudContrato(long numSolicitud, int tipo_busqueda) throws Exception;

    public TO_OficioRptaSolicitud buscarTO_OficioRptaSolicitud(Long oficioNumero, int anio, Long idCorrZonal) throws ExceptionComercial, Exception;

    public TO_SolicitudAnterior buscarTO_SolicitudAnterior(long numSolicitud) throws ExceptionComercial, Exception;

    public TbReciboColateral buscarReciboColateral(Long numSolicitud) throws Exception;

    public Long getNumServicioByNumSolicitud(Long numSolicitud) throws Exception;

    public List<TO_ReciboColateral> buscarColateralCRC__MAC(Integer opcBusqueda, String numRecibo, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception;

    public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Long suministro) throws Exception;

    public List<TO_Nota> buscarNotaCNP__MAC(Integer opcBusqueda, String numNota, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception;

    public List<Solicitud> buscarSolicitudesPorFecha(Date fechaInicio, Date fechaFin) throws RuntimeException;

    public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Long numReclamo) throws Exception;

    public Long getReclamoByRecursoApelacion(Long gid_corr_reclamo_resolucion) throws RuntimeException;

    public Long getIdCorrRecursoApelacion(long resolucionApelada) throws RuntimeException;

    public List<Solicitud> buscarSolicitudesPorDocumento(String idTipoDoc, String doc) throws RuntimeException;

    public List<TO_EstadoArticulo> listAllEstadoArticulo() throws RuntimeException;

    public List<Solicitud> buscarSolicitudesPorNombreSolicitante(String nombreSolicitante) throws RuntimeException;

    public List<Solicitud> buscarSolicitudes(String idTipoDoc, String doc, Date fechaInicio, Date fechaFin) throws RuntimeException;

    public boolean registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministro) throws Exception;

    public boolean registrarOficioRespuestaFactibilidad(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception;

    public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarRecibos_x_Suministro(Long num_inscripcion, Date fecha1, Date fecha2) throws Exception;

    public TbReciboFacturacion buscarReciboFacturacion(Long id_corr_recfac) throws Exception;

    public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Long id_corr_recfac) throws Exception;

    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Long id_corr_recfac) throws Exception;
    
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Long id_corrTbNota) throws Exception;

    public boolean actualizarSolicitud(TbSolicitudServicio tbSolicitudServicio) throws Exception;

    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(String nombre, String via, String zona, String direccion,int idProvincia, int idDistrito) throws RuntimeException;

    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws RuntimeException;

    public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite);

    public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite);

    public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados);

    public List<TbServicio> buscarServicios_filtroFactibilidad(TbFactibilidad factibilidad) throws Exception;

    public TO_ServiciosFactibilidad buscarServiciosFactibilidad(TbFactibilidad factibilidad) throws Exception;

    public TbOficioRptaPK buscarOficioRpta(Integer idCorrNumContratoPendiente) throws Exception;

    public TbContratoSuministroPendiente buscarContratoPendiente(Integer numContrato) throws Exception;

    public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Long numSolicitud) throws Exception;

    public void actualizarContratoFirmado(TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente) throws Exception;

    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Long numSuministro) throws Exception;

    public TbOficioRpta registrarOficioRespuestaCambioTitular(long numSolicitud, String Observacion) throws RuntimeException;

    public TbSolicitudServicio registrarSolicitudConfirmacionCambioTitular(long oficioNumero, int oficioAnio, String observacion, TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante) throws Exception;

    public boolean suministroTieneConvenioActual(Long numInscripcion, String idTipoConvenioT) throws ExceptionComercial, Exception;

    public RespuestaData verificarDisponibilidadConvenio(long numInscripcion, int idTipoConvenio) throws RuntimeException;

    public RespuestaData getListaCategoriasSuministro(long numInscripcion) throws RuntimeException;

    public List<TableBeanBinding_ConveniosAnular> obtenerConveniosAnularAutomatico(int idProvincia, int idDistrito, int idCiclo, int anioPeriodo, int mesPeriodo, String idSituacionConexion) throws ExceptionConvenio, Exception;

    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Long num_inscripcion) throws Exception;
    
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Long num_inscripcion) throws Exception;

    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> buscarConsultaCuentaCorrienteDetalle(Long num_inscripcion) throws Exception;

    public boolean anularConvenioAutomatico(List<Long> listaConveniosAnular, String idMotivoAnulacionConvenioT) throws Exception;

    public boolean anularConvenioIndividual(long numconvenio) throws Exception;

    public TbConvenio registrarConvenio(ObjetoRegistrarConvenio orc) throws Exception;

    public TbConvenio buscarConvenio(Long id_corr_convenio) throws RuntimeException;

    public TO_ParametroCarteraDetalle buscarTO_CarteraDetalle(long idCategoria, int nroRecibos, Boolean flagPermiteUnRecibo, BigDecimal totalDeuda) throws Exception;

    public TbCarteraDetalle buscarTbCarteraDetalle(Long idCorrCarteraDetalle) throws Exception;

    public List<TbCartera> getListaTbCartera() throws Exception;

    public List<ConvenioEncargatura> buscarListaTbConvenioEncargadura();

    public List<DesagueIndustrial> buscarListaTbDesagueIndustrial() throws Exception;

    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Long idCartera) throws Exception;

    public TbCartera buscarTbCarteraXIdCartera(Long idCartera) throws Exception;

    public TbConvenioEncargatura registrarConvenioEncargatura(ConvenioEncargatura convenioEncargatura) throws Exception;

    public Long registrarRecursoApelacionResolucionSunass(RecursoApelacionResolucionSunass r) throws Exception;

    //public boolean registrarRecursoApelacionResolucionSunassArticulos(RecursoApelacionResolucionSunassArticulos r) throws Exception;

    public boolean eliminarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public boolean actualizarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public boolean registrarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> buscarCuotasConvenios(Long id_convenio) throws Exception;

    public ArrayList<String> generarNota_Pago_Adelanto_Convenios(Long id_convenio, Integer cantidad_cuotas) throws Exception;

    public boolean is_existeDeclaracionJuradaConvenio(Long num_convenio) throws Exception;

    public MontosSuministro obtenerMontosSuministro(long numInscripcion);

    public SolicitudAtencion buscarSolicitudPorConfirmar(long numSolicitud);

    public void confirmarSolicitudServicio(SolicitudServicioConfirmacionRespuesta solicitudServicioConfirmacionRespuesta) throws Exception;

    public void parametrizarContratoConvenio(long numContrato, boolean autorizaInicial, boolean autorizaCuotas);

    public void parametrizarConvenioPorDeuda(SuministroParametroConvenioPorDeuda spcpd);

    public void autorizarVentaAguaAlCredito(ObjetoAutorizaVentaAguaCredito oavac);

    public ContratoParametroConvenio buscarContratoParametrizarConvenio(long numContrato);

    public SuministroParametroConvenioPorDeuda buscarSuministroParametrizarConvenioPorDeuda(Long numInscripcion);

    public TO_SuministroHeader buscarSuministroAutorizarVentaAguaCredito(Long numInscripcion);

    public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal) throws Exception;

    public void registrarRespuestaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, Long oficioNumero, Integer oficioAnio, Boolean flagAutorizaRoturaPavimento, String documentoMunicipalidadRoturaPavimento, Date fechaDocumentoMunicipalidad, String observacion) throws Exception;

    public List<TbServicio> buscarActividadesPorServicio(int numServicio);

    public List<TbServicio> buscarServiciosFactibilidad();
    
    public List<TbCuentaCorrienteDetalleAvanzado> buscarDetalleCuentaCorriente(Long correlativo); 
    
    public List<CargosSuministro> buscarCargosPorSuministro(Long numInscripcion, String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception;
    
    public boolean solicitudServiciosTieneActividadColateral(Long numSolicitud) throws Exception;
    
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio(long numInscripcion, int idTipoConvenio) throws Exception;
    
    public TbReclamoMedioProbatorio buscarTbReclamoMedioProbatorio(Long idMedioProbatorio) throws Exception;
        
    public TbReclamoMedioProbatorio guardarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception;
    
    public TbReclamoMedioProbatorio actualizarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception;
    
    public TO_SolicitudFactibilidadOficioRpta buscarOficioBySolicitud(Long numSolicitud) throws Exception;
    
    public TO_SolicitudFactibilidadOficioRpta buscarFactibilidadBySolicitud(Long numSolicitud) throws Exception;
    
    public void autorizarAnulacionOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception;

    public void autorizarAnulacionFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception;

    public TbFactibilidadAnulacionAutorizada buscarTbFactibilidadAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception;

    public TbOficioRptaAnulacionAutorizada buscarTbOficioRptaAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception;

    public void anularFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception;

    public void anularOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception;
    
    public DatosDocumentoNotificar buscarDatosDocumentoNotificar(Integer idTipoDocumentoNotificarT, Long numDocumento, boolean esParaImprimirDuplicado) throws Exception, ExceptionComercial;
    
    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, int idProvincia, int idDistrito, String fechaDespacho) throws Exception;
    
    public TbDatosUsuarioWeb registrarUsuario(Long numInscripcion, String nombreCliente,String dni, Integer condicion,String descripcionCondicion,String telefono, String celular, String email ) throws Exception;
    
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(long numInscripcion, String titularSuministro, String numeroRUC) throws Exception;
    
    public TbConvenio registrarSolicitudYConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc) throws Exception;    
    
    public RespuestaData confirmarSolicitudConvenio(String tokenConfirmacion)throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSuministroReclamo confirmarSolicitudReclamo(String tokenConfirmacion)throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataReclamoEmailConfirmacion confirmarEmailReclamo(String tokenConfirmacion)throws ExceptionAdministrarSolicitudes, Exception;

    public DataSuministroFactibilidad confirmarSolicitudFactibilidad(String tokenConfirmacion)throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSolicitudImpugnacion confirmarSolicitudImpugnacion(String tokenConfirmacion)throws ExceptionAdministrarSolicitudes, Exception;
    
    public void verificarSiEsTitularDelSuministro(Long numInscripcion, String titularSuministro) throws Exception;
        
    public void verificarSiTieneSolicitudConvenioPendiente(Long numInscripcion) throws Exception;        
    
    public void verificarSiTieneSolicitudReclamoPendiente(Long numInscripcion) throws Exception;
    
    public void verificarSiTieneSolicitudFactibilidadPendiente(Long numInscripcion) throws Exception;        
    
    public void verificarSiTieneSolicitudImpugnacionPendiente(Long numInscripcion) throws Exception;
    
    public List<SolicitudServicio> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito) throws Exception;
    
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception;
    
    public void enviarEmailSolicitanteSolicitudReclamo(String emailOrigen, String passwordEmailOrigen, String emailDestino, String asunto, String mensaje, Long numSolicitud, Boolean flagDenegarSolicitud) throws Exception;        
    
    public ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual()throws Exception;
    
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception;

    public String anularFraccionamiento(Long numConvenio, String dniUsuarioAnulacion, String nombreUsuarioAnulacion, String motivoAnulacion)throws Exception;
    
    public RespuestaData evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(long numInscripcion) throws Exception;
    
    public TbConvenio agregandoReciboNotasAFraccionamientoPorDU(ObjetoRegistrarConvenio orc) throws Exception;

    public String registrarPresionContinuidadGIZ(Long numInscripcion, Double presion, Double continuidad, String fecha,String hora,String usuario,String observacion,String ubicacionRegistro)throws Exception;

    public String logeoUsuarioGis(String usuario, String contrasenia)throws Exception;
    
    public List<mac_TableBeanBinding_Presion_Continuidad> listarPresionContinuidadPorUsuario(String usuario) throws Exception;
    
    public DataSolicitudServicioWeb confirmarSolicitudServicioWeb(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception;
    
    public DataSolicitudServicioWeb buscarDataSuministroSolicitudWeb(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception;
    
    public void verificarSiTieneSolicitudCambioTitularPendiente(Long numInscripcion) throws Exception;
    
    public DataSuministroEmpadronamientoCliente buscarDataSuministroEmpadronamientoCliente(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception;
    
    public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws Exception;
    
    public void registrarNotificacionRespuestaSunass(Long numInscripcion, String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion, String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception;

    public DataSuministroClienteOficinaVirtual validarSuministroParaRegistroClienteOficinaVirtual(long numInscripcion, String titularSuministro, int idTipoPlataforma) throws Exception;
    
    public DataSuministroClienteOficinaVirtual confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception;
    
}
