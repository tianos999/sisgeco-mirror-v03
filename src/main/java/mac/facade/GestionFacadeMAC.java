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
import mac.business.BussinessSolicitudesLocal;
import mac.business.ConsultaMACBusinessLocal;
import mac.business.ContratoBusinessLocal;
import mac.business.ConvenioBusinessLocal;
import mac.business.RegistroSolicitudesLocal;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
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
public class GestionFacadeMAC implements GestionFacadeMACRemote {

    private BussinessSolicitudesLocal bussinessSolicitudesLocal;
    private ConsultaMACBusinessLocal consultaMACBusinessLocal;
    private ContratoBusinessLocal contratoBusinessLocal;
    @Autowired
    private ConvenioBusinessLocal convenioBusinessLocal;
    @Autowired
    private RegistroSolicitudesLocal registroSolicitudesLocal;

    @Override
    public void registrarSolicitudServicioFact(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioFact(objetoRegistrarSolicitudServicio);
    }

    @Override
    public void registrarSolicitudServicioColateral(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioColateral(objetoRegistrarSolicitudServicio);
    }

    @Override
    public void registrarSolicitudServicioSinCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioSinCosto(objetoRegistrarSolicitudServicio);
    }

    @Override
    public void registrarSolicitudServicioConCosto(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioConCosto(objetoRegistrarSolicitudServicio);
    }

    @Override
    public void registrarSolicitudServicioCambioTitular(ObjetoRegistrarSolicitudServicio orss) throws Exception {
        registroSolicitudesLocal.registrarSolicitudServicioCambioTitular(orss);
    }
    
    @Override
    public void registrarSolicitudConvenio(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudConvenio(objetoRegistrarSolicitudServicio);
    }
    
    @Override
    public void registrarSolicitudServicioReclamo(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioReclamo(objetoRegistrarSolicitudServicio);
    }
    
    @Override
    public void registrarSolicitudServicioFactibilidad(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioFactibilidad(objetoRegistrarSolicitudServicio);
    }
    
    @Override
    public void registrarSolicitudServicioImpugnacion(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ExceptionAdministrarSolicitudes, Exception {
        registroSolicitudesLocal.registrarSolicitudServicioImpugnacion(objetoRegistrarSolicitudServicio);
    }
    
    @Override
    public List<TbServicio> buscarServicios() throws Exception {
        return consultaMACBusinessLocal.buscarServicios();
    }

    @Override
    public List<TbServicio> buscarServiciosSolicitudSimple() throws Exception {
        return consultaMACBusinessLocal.buscarServiciosSolicitudSimple();
    }

    @Override
    public List<TbServicio> buscarServiciosClaseSinCosto() throws Exception {
        return consultaMACBusinessLocal.buscarServiciosClaseSinCosto();
    }

    @Override
    public List<TbServicio> buscarServiciosClaseConCosto() throws Exception {
        return consultaMACBusinessLocal.buscarServiciosClaseConCosto();
    }

    @Override
    public List<TbServicio> buscarServiciosClaseColateral() throws Exception {
        return consultaMACBusinessLocal.buscarServiciosClaseColateral();
    }

    @Override
    public List<TbServicio> buscarServiciosClaseActividad() throws Exception {
        return consultaMACBusinessLocal.buscarServiciosClaseActividad();
    }

    @Override
    public TbServicio buscarServicio(int numServicio) throws Exception {
        return consultaMACBusinessLocal.buscarServicio(numServicio);
    }

    @Override
    public void registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception {
        contratoBusinessLocal.registrarContratoNuevoSuministro(tbContratoSuministroPendiente, tbOficioRpta);
    }

    @Override
    public List<TbContratoSuministro> buscarByNumSolicitud(Long numSolicitud) throws Exception {
        return this.contratoBusinessLocal.buscarByNumSolicitud(numSolicitud);
    }

    @Override
    public Long buscarInscripcionContrato(Long numSolicitud) throws Exception {
        return this.contratoBusinessLocal.buscarInscripcionContrato(numSolicitud);
    }

    @Override
    public TO_TableBeanBinding_ContratoRegSuministro buscarSolicitudContrato(long numContrato, int tipo_busqueda) throws Exception {
        return this.contratoBusinessLocal.buscarSolicitudContrato(numContrato, tipo_busqueda);
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarReciboColateral(numSolicitud);
    }

    @Override
    public Long getNumServicioByNumSolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.getNumServicioByNumSolicitud(numSolicitud);
    }

    @Override
    public List<TO_ReciboColateral> buscarColateralCRC__MAC(Integer opcBusqueda, String numRecibo, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        return consultaMACBusinessLocal.buscarColateralCRC__MAC(opcBusqueda, numRecibo, numSolicitud, idTipoDoc, numDoc);
    }

    @Override
    public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Long suministro) throws Exception {
        return consultaMACBusinessLocal.detalleVMAImporteFacturado(suministro);
    }

    @Override
    public List<TO_Nota> buscarNotaCNP__MAC(Integer opcBusqueda, String numNota, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        return consultaMACBusinessLocal.buscarNotaCNP__MAC(opcBusqueda, numNota, numSolicitud, idTipoDoc, numDoc);
    }

    @Override
    public TbOficioRpta buscarOficioRpta(long numOficio, int anio) throws Exception {
        return this.consultaMACBusinessLocal.buscarOficioRpta(numOficio, anio);
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, int anio, Long idCorrZonal) throws Exception {
        return this.consultaMACBusinessLocal.buscarTbOficioRpta(oficioNumero, anio, idCorrZonal);
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, Integer oficioAnio) throws Exception {
        return this.consultaMACBusinessLocal.buscarTbOficioRpta(oficioNumero, oficioAnio);
    }

    @Override
    public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(int numFactibilidad) throws Exception {
        return this.consultaMACBusinessLocal.buscarListaUnidadesUsoFactibilidad(numFactibilidad);
    }

    @Override
    public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(int numFactibilidad) throws Exception {
        return this.consultaMACBusinessLocal.buscarListaMaterialesFactibilidad(numFactibilidad);
    }

    public void setConsultaMACBusinessLocal(ConsultaMACBusinessLocal consultaMACBusinessLocal) {
        this.consultaMACBusinessLocal = consultaMACBusinessLocal;
    }

    public ConsultaMACBusinessLocal getConsultaMACBusinessLocal() {
        return consultaMACBusinessLocal;
    }

    public ContratoBusinessLocal getContratoBusinessLocal() {
        return contratoBusinessLocal;
    }

    public void setContratoBusinessLocal(ContratoBusinessLocal contratoBusinessLocal) {
        this.contratoBusinessLocal = contratoBusinessLocal;
    }

    @Override
    public TbContratoSuministro buscarContrato(Integer numContrato) throws Exception {
        return contratoBusinessLocal.buscarContrato(numContrato);
    }
    
    @Override
    public TbContratoSuministro buscarContratoPorIdConvenio(Long idCorrConvenio) throws Exception  {
        return contratoBusinessLocal.buscarContratoPorIdConvenio(idCorrConvenio);
    }

    @Override
    public TO_OficioRptaSolicitud buscarTO_OficioRptaSolicitud(Long oficioNumero, int anio, Long idCorrZonal) throws ExceptionComercial, Exception {
        return consultaMACBusinessLocal.buscarTO_OficioRptaSolicitud(oficioNumero, anio, idCorrZonal);
    }

    @Override
    public TO_SolicitudAnterior buscarTO_SolicitudAnterior(long numSolicitud) throws ExceptionComercial, Exception {
        return consultaMACBusinessLocal.buscarTO_SolicitudAnterior(numSolicitud);
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorFecha(Date fechaInicio, Date fechaFin) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSolicitudesPorFecha(fechaInicio, fechaFin);
    }

    @Override
    public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Long numReclamo) throws Exception {
        return consultaMACBusinessLocal.buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(numReclamo);
    }

    @Override
    public Long getReclamoByRecursoApelacion(Long id_corr_reclamo_resolucion) throws RuntimeException {
        return consultaMACBusinessLocal.getReclamoByRecursoApelacion(id_corr_reclamo_resolucion);
    }

    @Override
    public Long getIdCorrRecursoApelacion(long resolucionApelada) throws RuntimeException {
        return consultaMACBusinessLocal.getIdCorrRecursoApelacion(resolucionApelada);
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorDocumento(String idTipoDoc, String doc) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSolicitudesPorDocumento(idTipoDoc, doc);
    }

    @Override
    public List<TO_EstadoArticulo> listAllEstadoArticulo() throws RuntimeException {
        return consultaMACBusinessLocal.listAllEstadoArticulo();
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorNombreSolicitante(String nombreSolicitante) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSolicitudesPorNombreSolicitante(nombreSolicitante);
    }

    @Override
    public List<Solicitud> buscarSolicitudes(String idTipoDoc, String doc, Date fechaInicio, Date fechaFin) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSolicitudes(idTipoDoc, doc, fechaInicio, fechaFin);
    }

    @Override
    public boolean registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministro) throws Exception {
        return contratoBusinessLocal.registrarContratoNuevoSuministro(tbContratoSuministro);
    }

    @Override
    public boolean registrarOficioRespuestaFactibilidad(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        return bussinessSolicitudesLocal.registrarOficioRespuestaFactibilidad(tbOficioRpta, listaOficioRptaDetalleServicios);
    }

    public BussinessSolicitudesLocal getBussinessSolicitudesLocal() {
        return bussinessSolicitudesLocal;
    }

    public void setBussinessSolicitudesLocal(BussinessSolicitudesLocal bussinessSolicitudesLocal) {
        this.bussinessSolicitudesLocal = bussinessSolicitudesLocal;
    }

    @Override
    public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarRecibos_x_Suministro(Long num_inscripcion, Date fecha1, Date fecha2) throws Exception {
        return consultaMACBusinessLocal.buscarlistaRecibos_x_Suministro(num_inscripcion, fecha1, fecha2);
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Long id_corr_recfac) throws Exception {
        return consultaMACBusinessLocal.buscarReciboFacturacion(id_corr_recfac);
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Long id_corr_recfac) throws Exception {
        return consultaMACBusinessLocal.buscarDetalleReciboFacturacion(id_corr_recfac);
    }

    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Long id_corr_recfac) throws Exception {
        return consultaMACBusinessLocal.buscarDetalleReciboFacturacion_Pojo(id_corr_recfac);
    }
    
    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Long id_corrTbNota) throws Exception {
        return consultaMACBusinessLocal.buscarDetalleNota_Pojo(id_corrTbNota);
    }
    @Override
    public boolean actualizarSolicitud(TbSolicitudServicio tbSolicitudServicio) throws Exception {
        return this.bussinessSolicitudesLocal.actualizarSolicitud(tbSolicitudServicio);
    }

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(String nombre, String via, String zona, String direccion,int idProvincia, int idDistrito) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSuministro_Avanzada(nombre, via, zona, direccion,idProvincia,idDistrito);
    }

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws RuntimeException {
        return consultaMACBusinessLocal.buscarSuministro_Tipo_Documento(tipoDocumento, numeroDocumento);
    }

    @Override
    public List<TbServicio> buscarServicios_filtroFactibilidad(TbFactibilidad factibilidad) throws Exception {
        return consultaMACBusinessLocal.buscarServicios_filtroFactibilidad(factibilidad);
    }

    @Override
    public TO_ServiciosFactibilidad buscarServiciosFactibilidad(TbFactibilidad factibilidad) throws Exception {
        return consultaMACBusinessLocal.buscarServiciosFactibilidad(factibilidad);
    }

    @Override
    public TbOficioRptaPK buscarOficioRpta(Integer idCorrNumContratoPendiente) throws Exception {
        return consultaMACBusinessLocal.buscarOficioRpta(idCorrNumContratoPendiente);
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendiente(Integer numContrato) throws Exception {
        return consultaMACBusinessLocal.buscarContratoPendiente(numContrato);
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarContratoPendienteNumeroSolicitud(numSolicitud);
    }

    @Override
    public void actualizarContratoFirmado(TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente) throws Exception {
        contratoBusinessLocal.actualizarContratoFirmado(tO_ContratoSuministroPendiente);
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Long numSuministro) throws Exception {
        return contratoBusinessLocal.buscarConvenioFactibilidad_NumInscripcion(numSuministro);
    }

    @Override
    public TbOficioRpta registrarOficioRespuestaCambioTitular(long numSolicitud, String Observacion) throws RuntimeException {
        return bussinessSolicitudesLocal.registrarOficioRespuestaCambioTitular(numSolicitud, Observacion);
    }

    @Override
    public TbSolicitudServicio registrarSolicitudConfirmacionCambioTitular(long oficioNumero, int oficioAnio, String observacion, TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante) throws Exception {
        return bussinessSolicitudesLocal.registrarSolicitudConfirmacionCambioTitular(oficioNumero, oficioAnio, observacion, tbSolicitudDatosComplementariosRepresentante);
    }

    @Override
    public boolean suministroTieneConvenioActual(Long numInscripcion, String idTipoConvenioT) throws ExceptionComercial, Exception {
        return contratoBusinessLocal.suministroTieneConvenioActual(numInscripcion, idTipoConvenioT);
    }

    @Override
    public RespuestaData verificarDisponibilidadConvenio(long numInscripcion, int idTipoConvenio) throws RuntimeException {
        return convenioBusinessLocal.verificarDisponibilidadConvenio(numInscripcion, idTipoConvenio);
    }

    @Override
    public RespuestaData getListaCategoriasSuministro(long numInscripcion) throws RuntimeException {
        return convenioBusinessLocal.getListaCategoriasSuministro(numInscripcion);
    }

    @Override
    public List<TableBeanBinding_ConveniosAnular> obtenerConveniosAnularAutomatico(int idProvincia, int idDistrito, int idCiclo, int anioPeriodo, int mesPeriodo, String idSituacionConexion) throws ExceptionConvenio, Exception {
        return convenioBusinessLocal.obtenerConveniosAnularAutomatico(idProvincia, idDistrito, idCiclo, anioPeriodo, mesPeriodo, idSituacionConexion);
    }

    @Override
    public boolean anularConvenioIndividual(long numconvenio) throws Exception {
        return convenioBusinessLocal.anularConvenioIndividual(numconvenio);
    }

    @Override
    public boolean anularConvenioAutomatico(List<Long> listaConveniosAnular, String idMotivoAnulacionConvenioT) throws Exception {
        return convenioBusinessLocal.anularConvenioAutomatico(listaConveniosAnular, idMotivoAnulacionConvenioT);
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Long num_inscripcion) throws Exception {
        return consultaMACBusinessLocal.buscarConsultaCuentaCorrienteDatos(num_inscripcion);
    }
    
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Long num_inscripcion) throws Exception {
        return consultaMACBusinessLocal.buscarConsultaCuentaCorrienteDatosPojo(num_inscripcion);
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> buscarConsultaCuentaCorrienteDetalle(Long num_inscripcion) throws Exception {
        return consultaMACBusinessLocal.buscarConsultaCuentaCorrienteDetalle(num_inscripcion);
    }

    @Override
    public TbConvenio registrarConvenio(ObjetoRegistrarConvenio orc) throws Exception {
        return convenioBusinessLocal.registrarConvenio(orc);
    }

    @Override
    public TbConvenio buscarConvenio(Long id_corr_convenio) throws RuntimeException {
        return convenioBusinessLocal.buscarConvenio(id_corr_convenio);
    }

    @Override
    public TO_ParametroCarteraDetalle buscarTO_CarteraDetalle(long idCategoria, int nroRecibos, Boolean flagPermiteUnRecibo, BigDecimal totalDeuda) throws Exception {
        return convenioBusinessLocal.buscarTO_CarteraDetalle(idCategoria, nroRecibos, flagPermiteUnRecibo, totalDeuda);
    }

    @Override
    public TbCarteraDetalle buscarTbCarteraDetalle(Long idCorrCarteraDetalle) throws Exception {
        return convenioBusinessLocal.buscarTbCarteraDetalle(idCorrCarteraDetalle);
    }

    @Override
    public List<TbCartera> getListaTbCartera() throws Exception {
        return convenioBusinessLocal.getListaTbCartera();
    }

    @Override
    public List<ConvenioEncargatura> buscarListaTbConvenioEncargadura() {
        return convenioBusinessLocal.buscarListaTbConvenioEncargadura();
    }

    @Override
    public List<DesagueIndustrial> buscarListaTbDesagueIndustrial() throws Exception {
        return convenioBusinessLocal.buscarListaTbDesagueIndustrial();
    }

    @Override
    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Long idCartera) throws Exception {
        return convenioBusinessLocal.buscarTbCarteraDetalleXIdCartera(idCartera);
    }

    @Override
    public TbCartera buscarTbCarteraXIdCartera(Long idCartera) throws Exception {
        return convenioBusinessLocal.buscarTbCarteraXIdCartera(idCartera);
    }

    @Override
    public TbConvenioEncargatura registrarConvenioEncargatura(ConvenioEncargatura convenioEncargatura) {
        return convenioBusinessLocal.registrarConvenioEncargatura(convenioEncargatura);
    }

    @Override
    public Long registrarRecursoApelacionResolucionSunass(RecursoApelacionResolucionSunass r) throws Exception{
        return convenioBusinessLocal.registrarRecursoApelacionResolucionSunass(r);
    }
    /*
    @Override
    public boolean registrarRecursoApelacionResolucionSunassArticulos(RecursoApelacionResolucionSunassArticulos r) {
        return convenioBusinessLocal.registrarRecursoApelacionResolucionSunassArticulos(r);
    }
    */
    @Override
    public boolean eliminarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return convenioBusinessLocal.eliminarCarteraDetalle(tbCarteraDetalle);
    }

    @Override
    public boolean actualizarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return convenioBusinessLocal.actualizarCarteraDetalle(tbCarteraDetalle);
    }

    @Override
    public boolean registrarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        return convenioBusinessLocal.registrarCarteraDetalle(tbCarteraDetalle);
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> buscarCuotasConvenios(Long id_convenio) throws Exception {
        return convenioBusinessLocal.buscarCuotasConvenios(id_convenio);
    }

    @Override
    public ArrayList<String> generarNota_Pago_Adelanto_Convenios(Long id_convenio, Integer cantidad_cuotas) throws Exception {
        return convenioBusinessLocal.generarNota_Pago_Adelanto_Convenios(id_convenio, cantidad_cuotas);
    }

    @Override
    public boolean is_existeDeclaracionJuradaConvenio(Long num_convenio) throws Exception {
        return consultaMACBusinessLocal.is_existeDeclaracionJuradaConvenio(num_convenio);
    }

    @Override
    public MontosSuministro obtenerMontosSuministro(long numInscripcion) {
        return consultaMACBusinessLocal.obtenerMontosSuministro(numInscripcion);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosApelacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosAplicacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosReconsideracion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosReclamo(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosProblema(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosSolicitud(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite) {
        return consultaMACBusinessLocal.buscarContratoPendienteDniSolicitante(tipoBusqueda, idTipoDocumentoT, numDocumento, nombreSolicitante, limite);
    }

    @Override
    public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite) {
        return consultaMACBusinessLocal.buscarOficioRespuesta(tipoBusqueda, idTipoDoc, numDoc, solicitante, limite);
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        return consultaMACBusinessLocal.buscarDocumentosNegociacion(tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
    }

    @Override
    public SolicitudAtencion buscarSolicitudPorConfirmar(long numSolicitud) {
        return consultaMACBusinessLocal.buscarSolicitudPorConfirmar(numSolicitud);
    }

    @Override
    public void confirmarSolicitudServicio(SolicitudServicioConfirmacionRespuesta solicitudServicioConfirmacionRespuesta) throws Exception {
        registroSolicitudesLocal.registrarSolicitudServicioConfirmación(solicitudServicioConfirmacionRespuesta);
    }

    @Override
    public void parametrizarContratoConvenio(long numContrato, boolean autorizaInicial, boolean autorizaCuotas) {
        consultaMACBusinessLocal.parametrizarContratoConvenio(numContrato, autorizaInicial, autorizaCuotas);
    }

    @Override
    public void parametrizarConvenioPorDeuda(SuministroParametroConvenioPorDeuda spcpd) {
        consultaMACBusinessLocal.parametrizarConvenioPorDeuda(spcpd);
    }

    @Override
    public void autorizarVentaAguaAlCredito(ObjetoAutorizaVentaAguaCredito oavac) {
        consultaMACBusinessLocal.autorizarVentaAguaAlCredito(oavac);
    }

    @Override
    public ContratoParametroConvenio buscarContratoParametrizarConvenio(long numContrato) {
        return consultaMACBusinessLocal.buscarContratoParametrizarConvenio(numContrato);
    }

    @Override
    public SuministroParametroConvenioPorDeuda buscarSuministroParametrizarConvenioPorDeuda(Long numInscripcion) {
        return consultaMACBusinessLocal.buscarSuministroParametrizarConvenioPorDeuda(numInscripcion);
    }

    @Override
    public TO_SuministroHeader buscarSuministroAutorizarVentaAguaCredito(Long numInscripcion) {
        return consultaMACBusinessLocal.buscarSuministroAutorizarVentaAguaCredito(numInscripcion);
    }

    @Override
    public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal) throws Exception {
        return consultaMACBusinessLocal.buscarCartaRoturaPavimento(corrCartaMunicipalidadRoturaPavimento, cartaAnio, idCorrZonal);
    }

    @Override
    public void registrarRespuestaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, Long oficioNumero, Integer oficioAnio, Boolean flagAutorizaRoturaPavimento, String documentoMunicipalidadRoturaPavimento, Date fechaDocumentoMunicipalidad, String observacion) throws Exception {
        consultaMACBusinessLocal.registrarRespuestaRoturaPavimento(corrCartaMunicipalidadRoturaPavimento, oficioNumero, oficioAnio, flagAutorizaRoturaPavimento, documentoMunicipalidadRoturaPavimento, fechaDocumentoMunicipalidad, observacion);
    }

    @Override
    public List<TbServicio> buscarActividadesPorServicio(int numServicio) {
        return consultaMACBusinessLocal.buscarActividadesPorServicio(numServicio);
    }

    @Override
    public List<TbServicio> buscarServiciosFactibilidad() {
        return consultaMACBusinessLocal.buscarServiciosFactibilidad();
    }
    
    @Override
    public List<TbCuentaCorrienteDetalleAvanzado> buscarDetalleCuentaCorriente(Long correlativo){
        return consultaMACBusinessLocal.buscarDetalleCuentaCorriente(correlativo);
    }
    
    @Override
    public List<CargosSuministro> buscarCargosPorSuministro(Long numInscripcion, String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception {
        return consultaMACBusinessLocal.buscarCargosPorSuministro(numInscripcion, idEstCargoT, idConcepto, flagAnulados);
    }
    
    @Override
    public boolean solicitudServiciosTieneActividadColateral(Long numSolicitud) throws Exception{
        return consultaMACBusinessLocal.solicitudServiciosTieneActividadColateral(numSolicitud);
    }
    
    @Override
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio(long numInscripcion, int idTipoConvenio) throws Exception{
        return convenioBusinessLocal.verificarDisponibilidadRefinanciamientoConvenio(numInscripcion, idTipoConvenio);
    }
    
    @Override
    public TbReclamoMedioProbatorio buscarTbReclamoMedioProbatorio(Long idMedioProbatorio) throws Exception{
        return consultaMACBusinessLocal.buscarTbReclamoMedioProbatorio(idMedioProbatorio);
    }
    
    @Override
    public TbReclamoMedioProbatorio guardarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception{
        return consultaMACBusinessLocal.guardarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
    }
    
    @Override
    public TbReclamoMedioProbatorio actualizarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception{
        return consultaMACBusinessLocal.actualizarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
    }

    @Override
    public TO_SolicitudFactibilidadOficioRpta buscarOficioBySolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarOficioBySolicitud(numSolicitud);
    }
    
    @Override
    public TO_SolicitudFactibilidadOficioRpta buscarFactibilidadBySolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarFactibilidadBySolicitud(numSolicitud);
    }
    
    @Override
    public void autorizarAnulacionOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        consultaMACBusinessLocal.autorizarAnulacionOficioRpta(tbOficioRptaAnulacionAutorizada, numInscripcion);
    }

    @Override
    public void autorizarAnulacionFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        consultaMACBusinessLocal.autorizarAnulacionFactibilidad(tbFactibilidadAnulacionAutorizada, numInscripcion);
    }

    @Override
    public TbFactibilidadAnulacionAutorizada buscarTbFactibilidadAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarTbFactibilidadAnulacionAutorizadaBySolicitud(numSolicitud);
    }

    @Override
    public TbOficioRptaAnulacionAutorizada buscarTbOficioRptaAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        return consultaMACBusinessLocal.buscarTbOficioRptaAnulacionAutorizadaBySolicitud(numSolicitud);
    }

    @Override
    public void anularFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        consultaMACBusinessLocal.anularFactibilidad(tbFactibilidadAnulacionAutorizada, numInscripcion);
    }

    @Override
    public void anularOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        consultaMACBusinessLocal.anularOficioRpta(tbOficioRptaAnulacionAutorizada, numInscripcion);
    }

    @Override
    public List<TO_Servicio> obtenerServiciosParaComprobantePago() throws Exception {
         return consultaMACBusinessLocal.obtenerServiciosParaComprobantePago();
    }
    
    @Override
    public DatosDocumentoNotificar buscarDatosDocumentoNotificar(Integer idTipoDocumentoNotificarT, Long numDocumento, boolean esParaImprimirDuplicado) throws Exception, ExceptionComercial {
        return consultaMACBusinessLocal.buscarDatosDocumentoNotificar(idTipoDocumentoNotificarT, numDocumento, esParaImprimirDuplicado);
    }
    
    @Override
    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, int idProvincia, int idDistrito, String fechaDespacho) throws Exception{
        return consultaMACBusinessLocal.obtenerPozosAguaNoLiquidadosPorDespachador(dniDespachador, idProvincia, idDistrito, fechaDespacho);
    }

    @Override
    public TbDatosUsuarioWeb registrarUsuario(Long numInscripcion, String nombreCliente, String dni, Integer condicion, String descripcionCondicion, String telefono, String celular, String email) throws Exception {
        return consultaMACBusinessLocal.registrarUsuario(numInscripcion, nombreCliente, dni, condicion, descripcionCondicion, telefono, celular, email);
    }
    
    @Override
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(long numInscripcion, String titularSuministro, String numeroRUC) throws Exception{
        return convenioBusinessLocal.verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(numInscripcion, titularSuministro, numeroRUC);
    }
    @Override
    public TbConvenio registrarSolicitudYConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc) throws Exception{
        return convenioBusinessLocal.registrarSolicitudYConvenioPorDecretoUrgencia(orc);
    }
    
   @Override
    public RespuestaData confirmarSolicitudConvenio(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarSolicitudConvenio(tokenConfirmacion);
    }
    
   @Override
    public DataSuministroReclamo confirmarSolicitudReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarSolicitudReclamo(tokenConfirmacion);
    }
    
   @Override
    public DataReclamoEmailConfirmacion confirmarEmailReclamo(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarEmailReclamo(tokenConfirmacion);
    }
    
    @Override
    public DataSuministroFactibilidad confirmarSolicitudFactibilidad(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarSolicitudFactibilidad(tokenConfirmacion);
    }
    
    @Override
    public DataSolicitudImpugnacion confirmarSolicitudImpugnacion(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarSolicitudImpugnacion(tokenConfirmacion);
    }
    
    @Override
    public void verificarSiEsTitularDelSuministro(Long numInscripcion, String titularSuministro) throws Exception {
        consultaMACBusinessLocal.verificarSiEsTitularDelSuministro(numInscripcion, titularSuministro);
    }
    
    @Override
    public void verificarSiTieneSolicitudConvenioPendiente(Long numInscripcion) throws Exception{
        consultaMACBusinessLocal.verificarSiTieneSolicitudConvenioPendiente(numInscripcion);
    }
    
    @Override
    public void verificarSiTieneSolicitudReclamoPendiente(Long numInscripcion) throws Exception{
        consultaMACBusinessLocal.verificarSiTieneSolicitudReclamoPendiente(numInscripcion);    
    }
    
    @Override
    public void verificarSiTieneSolicitudFactibilidadPendiente(Long numInscripcion) throws Exception{
        consultaMACBusinessLocal.verificarSiTieneSolicitudFactibilidadPendiente(numInscripcion);    
    }
    
    @Override
    public void verificarSiTieneSolicitudImpugnacionPendiente(Long numReclamo) throws Exception{
        consultaMACBusinessLocal.verificarSiTieneSolicitudImpugnacionPendiente(numReclamo);    
    }
    
    @Override
    public List<SolicitudServicio> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito) throws Exception{
        return consultaMACBusinessLocal.buscarSolicitudesReclamos(idProvincia, idDistrito);
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception{
        return consultaMACBusinessLocal.buscarSolicitudesReclamos(idProvincia, idDistrito, idEstadoAtencion);
    }
    
    @Override
    public void enviarEmailSolicitanteSolicitudReclamo(String emailOrigen, String passwordEmailOrigen, String emailDestino, String asunto, String mensaje, Long numSolicitud, Boolean flagDenegarSolicitud) throws Exception{
        consultaMACBusinessLocal.enviarEmailSolicitanteSolicitudReclamo(emailOrigen, passwordEmailOrigen, emailDestino, asunto, mensaje, numSolicitud, flagDenegarSolicitud);
    }
    
    @Override
    public ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual()throws Exception{
        return consultaMACBusinessLocal.parametrosFormularioOficinaVirtual();
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception{
        return consultaMACBusinessLocal.buscarSolicitudImpugnacion(idProvincia, idDistrito, idEstadoAtencion);
    }

    @Override
    public String anularFraccionamiento(Long numConvenio, String dniUsuarioAnulacion, String nombreUsuarioAnulacion, String motivoAnulacion) throws Exception{
        return consultaMACBusinessLocal.anularFraccionamiento(numConvenio, dniUsuarioAnulacion,nombreUsuarioAnulacion,motivoAnulacion);
    }
    
    @Override
    public RespuestaData evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(long numInscripcion) throws Exception {
          return convenioBusinessLocal.evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(numInscripcion);
     }
    
    @Override
    public TbConvenio agregandoReciboNotasAFraccionamientoPorDU(ObjetoRegistrarConvenio orc) throws Exception {
        return convenioBusinessLocal.agregandoReciboNotasAFraccionamientoPorDU(orc);
    }

    @Override
    public String registrarPresionContinuidadGIZ(Long numInscripcion, Double presion, Double continuidad, String fecha, String hora,String usuario,String observacion,String ubicacionRegistro) throws Exception {
         return consultaMACBusinessLocal.registrarPresionContinuidadGIZ(numInscripcion,presion,continuidad,fecha,hora,usuario,observacion,ubicacionRegistro);
    }
    
    @Override
    public String logeoUsuarioGis(String usuario, String contrasenia) throws Exception {
         return consultaMACBusinessLocal.logeoUsuarioGis(usuario,contrasenia);
    }

    @Override
    public List<mac_TableBeanBinding_Presion_Continuidad> listarPresionContinuidadPorUsuario(String usuario) throws Exception {
         return consultaMACBusinessLocal.listarPresionContinuidadPorUsuario(usuario);
    }
    
    @Override
    public DataSolicitudServicioWeb confirmarSolicitudServicioWeb(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return this.registroSolicitudesLocal.confirmarSolicitudServicioWeb(tokenConfirmacion);
    }
    
    @Override
    public DataSolicitudServicioWeb buscarDataSuministroSolicitudWeb(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception {
        return this.bussinessSolicitudesLocal.buscarDataSuministroSolicitudWeb(numInscripcion, idTipoSolicitante, idTipoPlataforma);
    }
    
    @Override
    public void verificarSiTieneSolicitudCambioTitularPendiente(Long numInscripcion) throws Exception {
        this.consultaMACBusinessLocal.verificarSiTieneSolicitudCambioTitularPendiente(numInscripcion);
    }
    
    @Override
    public DataSuministroEmpadronamientoCliente buscarDataSuministroEmpadronamientoCliente(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception {
        return this.bussinessSolicitudesLocal.buscarDataSuministroEmpadronamientoCliente(numInscripcion, idTipoSolicitante, idTipoPlataforma);
    }
    
    @Override
    public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws Exception {
        return this.consultaMACBusinessLocal.buscarSuministroBasico_Tipo_Documento(tipoDocumento, numeroDocumento);
    }
    
    public void registrarNotificacionRespuestaSunass(Long numInscripcion, String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion, String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception {
        consultaMACBusinessLocal.registrarNotificacionRespuestaSunass(numInscripcion, idTipoAsuntoNotificacionRespuestaSunassT, numApelacion, numDocumentoNotificacionRespuestaSunass, idUsuarioRegistro, nombreUsuarioRegistro, archivoDocumentoSunass);
    }
    
    @Override
    public DataSuministroClienteOficinaVirtual validarSuministroParaRegistroClienteOficinaVirtual(long numInscripcion, String titularSuministro, int idTipoPlataforma) throws Exception{
        return this.bussinessSolicitudesLocal.validarSuministroParaRegistroClienteOficinaVirtual(numInscripcion, titularSuministro, idTipoPlataforma);
    }
    
    @Override
    public DataSuministroClienteOficinaVirtual confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) throws ExceptionAdministrarSolicitudes, Exception {
        return registroSolicitudesLocal.confirmarRegistroClienteOficinaVirtual(tokenConfirmacion);
    }
}
