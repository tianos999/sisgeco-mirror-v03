/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.remoting;
/**
 *
 * @author cmop
 */
public interface ControladorSpringHttpRemotoInterface {

    public String buscarCuentaCorrienteSuministro(String numInscripcion);

    public String listarProvincias();

    public String buscarDistritos(Integer provincia);

    public String obtenerZonasPorProvinciaDistrito(String idProvincia, String idDistrito);

    public String obtenerViasPorProvinciaDistrito(String idProvincia, String idDistrito);

    public byte[] duplicadoReciboFacturacionByIdCorrRecfac(String numReciboFacturacion);
    
    public String obtenerInformacionRecaudacionByIdCtaCteDetalleWS(String idCorrCtaCteDetalle);
    
    public String listaRecorridoReclamoWS(String numReclamo);
    
    public String listaRecorridoProblemaWS(String numProblema);
    
    public String buscarDatosProblemaAtencionWS(String numProblema,String idArea);
    
    public String listaAreasSISGECO_WS();
    
    public String atenderProblemaWS(String numProblema, String fechaTareaRealizada, String idAreaActual, String tareaAreaActual, String idAreaSiguiente, String tareaAreaSiguiente, String idusuario);
    
    public String logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario,String password);
    
    public String obtenerSectoresComerciales(String idProvincia, String idDistrito);
    
    public String obtenerManzanas(String idProvincia, String idDistrito, String idSector);
    
    public String obtenerCiclos(String idProvincia, String idDistrito);
    
    public String buscar_Rutas_Lectura(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String idSector);
    
    public String buscarPeriodoWS();
    
    public String obtenerTO_InfoSuministroParaPagoElectronico(String numSuministro, String idTipoRecaudadorElectronico);
    
    public String obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago);
    
    public String actualizarFechaFinalizacionSesion(String tokenParaPago, String fechaFinalizacionSesion);
    
    public String envioDataPadronLecturasWS(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String numRuta);
    
    public String registroPagoElectronico(String tokenParaPago, String idTipoRecaudadorElectronico);
    
    public String registroPagoElectronico(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo);
    
    public String listaImpedimentosLecturaMedicion();
    
    public String listaObservacionesLecturaMedicion();
    
    public String listaLecturaNormalMedicion();
    
    public String ingresarLecturaSuministroWS(String numHistoricoLectura, String numInscripcion, String lecturaDiametroMayor, String lecturaDiametroMenor, String fechaLectura, String idImpedimento, String idObservacion, String latitud, String longitud, String dniUsuario, String listaUrls, String idTipoCritica, String lecturaCriticada);
    
    public String listaTipoCritica();
    
    public String obtenerTO_InfoSuministroParaPagoElectronicoDNIRecaudador(String numSuministro, String dniRecaudadorElectronico);
    
    public String registroPagoCajeroElectronicoSinSession(String numSuministro, String montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion);
    
    public String anularPagoTicketRecaudacion(String nroTicket, String idUsuarioAnulacion, String motivoAnulacion);
    
    public String buscarSuministroParaConsulta(String numInscripcion);
    
    public String calcularImporteSimuladoAPartirDeConsumo(String numInscripcion, String consumo);
    
    public String generarFacturacionSuministroEspecifico(String numInscripcion, String anio, String mes, String usuarioGeneracion);
    
    public String bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(String numInscripcion, String anio, String mes);
    
    public String actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, String fechaFinalizacionSesionLong);
    
    public String buscarInfoValeDespacho(String numCorrVale, String dniUsuarioDespachador);
    
    public String despacharValeAgua(String numCorrVale, String codigoMedidor, String fechaDespacho, String volumenInicial, String volumenFinal, String horaInicial, String horaFinal, String observaciones, String nombreConductor_Mac, String dniConductor_Mac, String dniUsuarioDespachador);
    
    public String obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, String idProvincia, String idDistrito, String fechaDespacho);
    
    public String buscarDatosPozoADespachar(String idCorrPozo);
    
    public String liquidarDespachosDeAguaWS(String idCorrPozo, String descPozo, String dniDespachador, String nombreDespachador, String lecturaInicial, String lecturaFinal);
    
    public String obtenerTO_Informacion_Suministro(String numSuministro);
    
    public String obtenerTableLecturasTelemetriaSuministro(String numSuministro, String fecha_inicio, String fecha_final, String variable, String unidad_medida);
    
    public String consultarCobranzaActual();
    
    public String buscarTicketPagoParaAutorizarAnulacion(String idCorrTicket);
    
    public String autorizarAnulacionPagoTicketRecaudacion(String idCorrTicket, String observacion, String dniUsuarioGeneraAutorizacion);
    
    public String obtenerTO_IngresosDiariosMetasPorZonales(String anio, String mes);
    
    public String obtenerTO_Informacion_Suministro_x_Medidor(String idMedidor);
    
    public String anularPagoTicketRecaudacionByIdTransaccion(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion);

    public String buscarTitularSuministro(String numInscripcion);
    
    public String registroUsuario(String numInscripcion,String nombres,String dni,String condicion,String descripcionCondicion,String telefono,String celular,String email);
    
    public String registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, String numInscripcion, String diaPago, String montoMaximo);

    public String registrarAfiliadoPagoProgramado(String idPedido, String token, String numTarjeta, String mesVencimiento, String anioVencimiento);
    
    public String envioDocumentoElectronicoNubeFact(String idComprobanteGenerado);
    
    public String obtenerTO_InfoDeudaTotalSuministro(String numSuministro);
    
    public String obtenerInformacionSuministroParaPagoElectronico_Especial(String numSuministro, String idTipoRecaudadorElectronico);
    
    public String actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, String fechaFinalizacionSesionLong, String recibos, String montoTotalAPagar);
    
    public String registroPagoElectronico_Especial(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo);
    
    public String verificarReciboFacturacionBySuministroPeriodoWS(String numSuministro, String idPeriodoAnio, String idPeriodoMes);
    
    public byte[] duplicadoReciboFacturacionBySuministroPeriodo(String numSuministro, String idPeriodoAnio, String idPeriodoMes);
    
    public String evaluarRefinanciamientoConvenioDecretoUrgencia(String numInscripcion, String titularSuministro, String numeroRUC);
    
    public String listaTipoSolicitanteConvenio();
    
    public String listaTipoFiliacion();
    
    public String listaTipoDocumento();
    
    public String registrarSolicitudYConvenioPorDecretoUrgencia(String numInscripcion, String idTipoSolicitanteConvenio, String datosSolicitante, String datosCuotasConvenio, String recibos, String notas);
    
    public byte[] generarRepMacConvenioPorDecretoUrgencia(String idCorrConvenio);
    
    public String listaTipoComprobantePagarWEB();
    
    public String consultarComprobanteAPagar_WS(String numComprobante, String idTipoRecaudadorElectronico, String tipoComprobante);
    
    public String registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo);
    
    public String registrarSolicitudAfiliacionReciboDigital(String datosSolicitanteReciboDigital);
    
    public String afiliarClienteAReciboDigital(String tokenParaAfiliacion);
    
    public String buscarTbSuministroReciboDigitalParaDesafiliar(String numInscripcion);
    
    public String desafiliarClienteAReciboDigital(String tokenParaDesafiliacion);
    
    public String validarSuministroParaSolicitudConvenio(String numInscripcion, String titularSuministro, String numeroRUC);
    
    public String registrarSolicitudConvenio(String idTipoSolicitanteConvenioT, String datosComplementariosSolicitanteRepresentante, String datosSolictudConvenio, String recibos, String listaDocumentosAdjuntos);
    
    public byte[] generarReporteSolicitudConvenio(String numSolicitud, String idProvincia);
    
    public String confirmarSolicitudConvenio(String tokenConfirmacion);
    
    public String buscarTipologiaPorAlcanceProblema(String numAlcance);
    
    public String buscarSuministroProblema(String numSuministro);
    
    public String registroProblema(String idAlcanceProblema,String idTipologiaProblema,String idTipoSolicitanteProblema, String numInscripcion, String nombreTitular, String direccionSuministro, String nombreSolicitante, String apellidoPaterno,String apellidoMaterno,String idTipoDocumento, String dniSolicitante, String celular, String email,String idProvinciaProblema,String idDistritoProblema,String idZonaProblema,String descZonaProblema, String idViaProblema,String descViaProblema, String descManzanaMunicipalProblema,String numeroMunicipalProblema,String loteProblema,String direccionProblema,String descripcionProblema,String referencia1,String referencia2,String solicitudNoAtendida,String listaDocumentosAdjuntos);
        
    public String listaManzanasSISGECO_WS();
    
    public String listaTipologiasProblemasSISGECO_WS();
    
    public String listaTipologiasProblemasGeneralesSISGECO_WS();
    
    public String listaTipologiasProblemasParticularesSISGECO_WS();
    
    //GIS
    public byte[] generarRepMacProblema(String idCorrProblema);

    public String confirmaClienteConformidadProblema(String tokenParaConfirmacion);

    public byte[] getReporteGisParalizacionPorZonal(String fechaInicio, String fechaFin);

    public byte[] getReporteGisParalizacionPorTipoFuente(String fechaInicio, String fechaFin, String idTipoIncidencia);

    public byte[] getReporteGisMotivosParalizaciones(String fechaInicio, String fechaFin, String idZonal);

    //RECLAMOS 
    public String validarSuministroParaSolicitudReclamo(String numInscripcion, String titularSuministro, String numeroRUC);
    
    public String registrarSolicitudReclamo(String idTipoSolicitanteReclamoT, String datosComplementariosSolicitanteRepresentante, String datosSolictudReclamo, String recibos, String listaDocumentosAdjuntos);
    
    public byte[] generarReporteSolicitudReclamo(String numSolicitud, String idProvincia);
    
    public String confirmarSolicitudReclamo(String tokenConfirmacion);
    
    public String confirmarEmailReclamo(String tokenConfirmacion);
    
    public String listaTipoReclamoProblema();
    
    //FACTIBILIDAD
    public String validarSuministroParaSolicitudFactibilidad(String numInscripcion, String titularSuministro, String numeroRUC);
    
    public String registrarSolicitudFactibilidad(String idTipoSolicitanteFactibilidadT, String datosComplementariosSolicitanteRepresentante, String datosSolictudFactibilidad, String listaDocumentosAdjuntos);
    
    public byte[] generarReporteSolicitudFactibilidad(String numSolicitud, String idProvincia);
    
    public String confirmarSolicitudFactibilidad(String tokenConfirmacion);        
    
    public String listaTipoDiametroConexionAgua();
    
    public String listaTipoDiametroConexionDesague();
    
    public String listaDocumentosAdjuntosFactibilidad();
    
    public String parametrosFormularioOficinaVirtual();
    
    public String listasParaDireccion(); // SE REUSA LA FUNCION listarProvincias Y buscarProvinvias
    
    public String listaTipoUnidadUso();           
        
    //IMPUGNACIÓN
    public String validarReclamoParaSolicitudImpugnacion(String numReclamo);
    
    public String registrarSolicitudImpugnacion(String idTipoSolicitanteImpugnacionT, String datosComplementariosSolicitanteRepresentante, String datosSolictudImpugnacion, String recibos, String listaDocumentosAdjuntos);
    
    public byte[] generarReporteSolicitudImpugnacion(String numSolicitud, String idProvincia);
    
    public String confirmarSolicitudImpugnacion(String tokenConfirmacion);
        
    public String obtenerTokenNotificacionSMS(String numeroTelefono);
    
    public String registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm);
    
    public String obtenerSuministrosParaEnvioReciboPorSMS();
    
    public String registrarEnvioReciboFacturacionPorSMS(String idCorRecFac, String numeroTelefono);
    
    public String obtenerSuministroParaEnvioReciboPorSMS(String numSuministro);
    
    //QUEJA
    
    public String validarReclamoParaQueja(String numReclamo, String tipoProblemaReclamo);
    
    public String registrarQueja(String datosQueja);
    
    public String obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(String numSuministro, String cantidadRecibosAConsultar, String isBCP);
    
    public String registroPagoEspecialCajeroElectronicoSinSession(String numSuministro, String montoDeudaAPagar, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion, String recibos, String idCanal);
    
    //INCIDENCIA GIZ
    
    public String registrarIncidenciaGIZ(String idOpcion, Double longitud, Double latitud, String direccionFormateada, String areaAdministrativaNivel2, String enlaceGoogleMaps, String observacion, String nombreImagen, String fecha, String androidId, String url, String contentType, String extension);
    
    public String registrarPresionContinuidadGIZ(String numInscripcion,Double presion, Double continuidad,String fecha,String hora,String usuario,String observacion,String ubicacionRegistro);

    public String logeoUsuarioGis(String usuario,String contrasenia); 
    
    public String listarPresionContinuidadPorUsuario(String usuario);
    
    public String registrarSolicitudServicioWeb(String idTipoSolicitanteReclamoT, String datosComplementariosSolicitanteRepresentante, String datosSolictudServicioWeb, String listaDocumentosAdjuntos);
    
    public String confirmarSolicitudServicioWeb(String tokenConfirmacion);
    
    public String obtenerInfoSuministroParaSubirLectura(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String numRuta);
    
    public String validarSuministroParaSolicitudCambioTitularPendiente(String numInscripcion);
    
    public String obternerIngresosDiariosPorZonalDiaAnterior();
    
    public byte[] generarReporteSolicitudCambioTitular(String numSolicitud, String idProvincia);
    
    public String obtenerInfoSuministroParaSubirLecturaWS(String numSuministro, String anio, String mes);
    
    public String registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro);
    
    public String obtenerSectoresComercialesPorProvinciaDistritoCiclo(String idProvincia, String idDistrito, String idCiclo);
    
    public String buscarLecturaSuministroPeriodoParaLevantar(String numInscripcion, String anio, String mes);
    
    public String levantarCriticaLecturaIndividual_WS(String numHistoricoLectura, String nuevaLectura, String fechaNuevaLectura, String idImpedimento, String idObservacion, String listaUrls, String latitud, String longitud, String dniUsuario);
    
    // EMPADRONAMIENTO UND
    
    public String validarSuministroParaEmpadronamientoClienteUND(String numInscripcion, String titularSuministro, String numeroRUC);
    
    public String listaTipoActividadNoDomestica();
    
    public String guardarClienteEmpadronado(String numInscripion, String idTipoActividadNoDomesticaT, String nombreActividadNoDomestica, String datosEmpadronamientoCliente);
    
    public String buscarSuministroBasico_Tipo_Documento(String idTipoDocumento, String numeroDocumento);
    
    // APP GOTITA
    
    public String obtenerTerminosYCondiciones();
    
    public String obtenerCliente(String nroinscripcion); 
    
    public String obtenerRecibos(String nroinscripcion); 
    
    public String obtenerPagos(String nroinscripcion);         
    
    public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario, String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto);
    
    // =============== PROCESO RECLAMO
    
    // REGISTRO CLIENTE OFICINA VIRTUAL
    
    public String validarSuministroParaRegistroClienteOficinaVirtual(String numInscripcion, String titularSuministro);
    
    public String registrarClienteOficinaVirtual(String numInscripion, String datosEmpadronamientoCliente);
    
    public String confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion);
    
    // REGISTRO DE RECLAMO
    
    public String validarSuministroParaRegistroReclamo(String numInscripcion, String idTipoDocumento, String numDocumento);

    public String registrarReclamo(String idTipoSolicitanteReclamoT, String datoSolicitanteReclamo, String datosRegistroReclamo, String recibos, String listaDocumentosAdjuntos);
    
    //RECURSO RECONSIDERACION
    
    public String validarReclamoParaRecursoReconsideracion(String numReclamo, String idTipoDocumento, String numDocumento);
    
    public String registrarRecursoReconsideracion(String datosRegistroRecursoReconsideracion, String listaDocumentosAdjuntos);    

            
    //RECURSO APELACION
    
    public String validarReclamoParaRecursoApelacion(String numReclamo, String idTipoDocumento, String numDocumento);
    
    public String registrarRecursoApelacion(String datosRegistroRecursoApelacion, String listaDocumentosAdjuntos);    
    
    // ================================
    
    public String obtenerFechaDiasHabiles(String fechaBase, String dias);
    
    public String obtenerNombreTitularSuministro(String numSuministro);
}
