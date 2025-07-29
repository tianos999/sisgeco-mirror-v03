/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.web.multipart.MultipartFile;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import pojo.CargosSuministro;
import pojo.DatosBasicosSuministro;
import pojo.DetalleServConc;
import pojo.MontosSuministro;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.entity.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_Documento;
import pojo.entity.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_buscarConvenio;
import pojo.entity.mac_TableBeanBinding_buscarSuministro_Avanzada;
import to.TO_CartaRoturaPavimento;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_Consulta_Contrato;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_EstadoArticulo;
import to.TO_Nota;
import to.TO_ReciboColateral;
import to.TO_RecursoApelacion;
import to.TO_Servicio;
import to.TO_ServiciosFactibilidad;

/**
 *
 * @author pablojesus
 */
public interface ConsultaMACDAOLocal {

	public List<TbServicio> buscarServicios(Session s) throws HibernateException;

	public List<TbServicio> buscarServiciosSolicitudSimple(Session s) throws HibernateException;

	public List<TbServicio> buscarServiciosClaseSinCosto(Session s) throws HibernateException;

	public List<TbServicio> buscarServiciosClaseConCosto(Session s) throws HibernateException;

	public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s) throws HibernateException;

	public List<TbServicio> buscarServiciosClaseColateral(Session s) throws HibernateException;

	public List<TbServicio> buscarServiciosClaseActividad(Session s) throws HibernateException;

	public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio) throws HibernateException;

	public TbServicio buscarServicio(Session s, int numServicio) throws Exception;

	public List<DetalleServConc> buscarDetalleServSol(Session s, Long numSolicitud) throws RuntimeException;

	public TbSolicitudServicio buscarSolicitud(Session s, Long numSolicitud);

	public Long buscarSolicitudConOficioRespuesta(Session s, Long numOficioRespuesta, int anio);

	public TbContratoSuministro buscarTbContratoSuministro(Session s, Integer idCorrNumContrato) throws Exception;

	public TbOficioRpta buscarOficioRpta(Session s, long numOficio, int anio) throws RuntimeException;

	public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(Session s, int numFactibilidad) throws Exception;

	public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(Session s, int numFactibilidad) throws Exception;

	public TbSolicitudServicio buscarTbSolicitudServicio(Session s, Long numSolicitud) throws Exception;

	public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarioses(Session s, Long numSolicitud)
			throws Exception;

	public List<TbSolicitudServiciosSolicitados> buscarTbSolicitudServiciosSolicitadoses(Session s, Long numSolicitud)
			throws Exception;

	public List<TbSolicitudServicioTipoUso> buscarTbSolicitudTiposUso(Session s, Long numSolicitud) throws Exception;

	public TbZona buscarTbZona(Session s, Integer numZona) throws Exception;

	public TbVia buscarTbVia(Session s, Integer numVia) throws Exception;

	public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, Integer oficioAnio) throws Exception;

	public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, int anio, Long idCorrZonal) throws Exception;// busca
																														// tbOficioRpta
																														// con
																														// numero_local,
																														// anio
																														// y
																														// corrZonal

	public TbOficioRpta buscarTbOficioRptaJoinSolicitud(Session s, Long oficioNumero, int anio, Long idCorrZonal)
			throws Exception;

	public List<TbOficioRptaDetalleServicios> buscarTbOficioRptaDetalleServicios(Session s, Long oficioNumero, int anio)
			throws Exception;

	public TbReciboColateral buscarReciboColateral(Session s, Long numSolicitud) throws Exception;

	public Long getNumServicioByNumSolicitud(Session s, Long numSolicitud) throws Exception;

	public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorFecha(Session s, Date fechaInicio, Date fechaFin)
			throws RuntimeException;

	public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Session s, Long numReclamo)
			throws Exception;

	public Long getReclamoByRecursoApelacion(Session s, Long id_corr_reclamo_resolucion) throws RuntimeException;

	public Long getIdCorrRecursoApelacion(Session s, long resolucionApelada) throws RuntimeException;

	public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorDocumento(Session s, String idTipoDoc, String doc)
			throws RuntimeException;

	public List<TO_EstadoArticulo> listAllEstadoArticulo(Session s) throws RuntimeException;

	public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorNombreSolicitante(Session s,
			String nombreSolicitante) throws RuntimeException;

	public List<TbSolicitudDatosComplementarios> buscarSolicitudes(Session s, String idTipoDoc, String doc,
			Date fechaInicio, Date fechaFin) throws RuntimeException;

	public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarListaRecibos_x_Suministro(Session s,
			Long num_inscripcion, Date fecha1, Date fecha2) throws RuntimeException;

	public TbReciboFacturacion buscarReciboFacturacion(Session s, Long id_corr_recfac) throws RuntimeException;

	public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Session s, Long id_corr_recfac)
			throws RuntimeException;

	public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Session s,
			Long id_corr_recfac) throws RuntimeException;

	public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Session s, Long id_corrTbNota)
			throws RuntimeException;

	public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(Session s, String nombre,
			String via, String zona, String direccion, int idProvincia, int idDistrito) throws RuntimeException;

	public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(Session s,
			String tipoDocumento, String numeroDocumento) throws RuntimeException;

	public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(Session s, int tipoBusqueda,
			String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor,
			Integer limite, Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(Session s, int tipoBusqueda, String nombre,
			String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite,
			Boolean anulados);

	public List<TbServicio> buscarServicios_filtroFactibilidad(Session s, TbFactibilidad factibilidad) throws Exception;

	public TO_ServiciosFactibilidad buscarServiciosFactibilidad(Session s, TbFactibilidad tbFactibilidad)
			throws Exception;

	public TbContratoSuministroPendiente buscarContratoPendiente(Session s, Integer numContrato)
			throws RuntimeException;

	public TbOficioRptaPK buscarOficioRpta(Session s, Integer idCorrNumContratoPendiente) throws RuntimeException;

	public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Session s, Long numSolicitud)
			throws RuntimeException;

	public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(Session s, int tipoBusqueda,
			String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite) throws RuntimeException;

	public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(Session s, int tipoBusqueda,
			String idTipoDoc, String numDoc, String solicitante, int limite) throws RuntimeException;

	public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(Session s, String nombre,
			String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

	public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(Session s, long numInscripcion,
			int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

	public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(Session s,
			String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual)
			throws Exception;

	public List<TO_ReciboColateral> buscarColateralCRC__MAC(Session s, Integer opcBusqueda, String recColSerie,
			String recColCodigo, String recColVerificacion, Long numSolicitud, String idTipoDoc, String numDoc)
			throws Exception;

	public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Session s, Long suministro) throws Exception;

	public List<TO_Nota> buscarNotaCNP__MAC(Session s, Integer opcBusqueda, String notaSerie, String notaCodigo,
			String notaVerificacion, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception;

	public TbConvenioDeudaParametrosAutorizados buscarConvenioDeudaParametrosAutorizadosXSuministro(Session s,
			Long numInscripcion) throws RuntimeException;

	public Long obtenerCorrelativoDocumento(Session s, String opcionCorr, Long idCorrZonal, Integer anio)
			throws RuntimeException;

	public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Session s, Long corrCartaMunicipalidadRoturaPavimento,
			int cartaAnio, Long idCorrZonal) throws Exception;

	public List<TbServicio> buscarServicios(Session s, Integer... numServicios);

	public MontosSuministro obtenerMontosSuministroCtaCte(Session s, Long numInscripcion);

	public List<CargosSuministro> buscarCargosPorSuministro(Session s, Long numInscripcion, String idEstCargoT,
			Long idConcepto, Boolean flagAnulados) throws Exception;

	public CargosSuministro buscarCargoDeProgramaCorte(Session s, Long idCorrCargosSuministro) throws Exception;

	public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Session s,
			Long num_inscripcion);

	public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Session s,
			Long num_inscripcion);

	public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(Session s, String tipoDocumento,
			String numeroDocumento) throws Exception;

	public void registrarNotificacionRespuestaSunass(Session s, Long numInscripcion,
			String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion,
			String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro,
			MultipartFile archivoDocumentoSunass) throws Exception;
}
