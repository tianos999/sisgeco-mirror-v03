/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author denyl
 */
public class TO_ProyectoOtassPadronDetalleVisita {
    private Long idPadronDetalleVisita;
    private Long numInscripcion;
    private Integer idProvincia;
    private Integer idDistrito;
    private String idPersona;
    private String nombreCompleto;
    private String idPersonaGasfitero;    
    private Integer idEstadoVisitaT;   
    private String desEstadoVisitaT;   
    private Integer idAccionSugeridaRealizarT;   
    private String desAccionSugeridaRealizarT;   
    private Integer idRespuestaSuministroTieneAguaT;   
    private String desRespuestaSuministroTieneAguaT;   
    private Date fechaVisita;
    private Date fechaRegistro;
    private String desActividad;
    private Integer lectura;
    private String numNotificacion;
    private Long numCompromisoPago;
    private Long numPapeleta;
    private String idTipoDocumentoResponsablePredioT;
    private String numDocumentoResponsablePredio;
    private String nombreCompletoResponsablePredio;
    private String numCelularResponsablePredio;
    private String emailResponsablePredio;
    private Boolean flagUsoQr;
    private String observacion;
    private short numVisita;
    private String longitud;
    private String latitud;    
    private String urls;         
    private Integer numDocumentosAdjuntos;            
    private String idSituacionConaguaTMomentoVisita;    
    private String desSituacionConaguaTMomentoVisita; 
    private Integer numMesesDeudaMomentoVisita;
    private BigDecimal montoDeudaMomentoVisita;    
    private BigDecimal saldoCtaCteMomentoVisita;     
    private Boolean flagAnulado;
    private Date fechaAnulacion;
    private String idPersonaAnulacion;
    private Date fechaEdicionUltima;
    private String idPersonaEdicionUltima;    
    private Integer numEdiciones;

    public Long getIdPadronDetalleVisita() {
        return idPadronDetalleVisita;
    }

    public void setIdPadronDetalleVisita(Long idPadronDetalleVisita) {
        this.idPadronDetalleVisita = idPadronDetalleVisita;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getIdPersonaGasfitero() {
        return idPersonaGasfitero;
    }

    public void setIdPersonaGasfitero(String idPersonaGasfitero) {
        this.idPersonaGasfitero = idPersonaGasfitero;
    }

    public Integer getIdEstadoVisitaT() {
        return idEstadoVisitaT;
    }

    public void setIdEstadoVisitaT(Integer idEstadoVisitaT) {
        this.idEstadoVisitaT = idEstadoVisitaT;
    }

    public String getDesEstadoVisitaT() {
        return desEstadoVisitaT;
    }

    public void setDesEstadoVisitaT(String desEstadoVisitaT) {
        this.desEstadoVisitaT = desEstadoVisitaT;
    }

    public Integer getIdAccionSugeridaRealizarT() {
        return idAccionSugeridaRealizarT;
    }

    public void setIdAccionSugeridaRealizarT(Integer idAccionSugeridaRealizarT) {
        this.idAccionSugeridaRealizarT = idAccionSugeridaRealizarT;
    }

    public String getDesAccionSugeridaRealizarT() {
        return desAccionSugeridaRealizarT;
    }

    public void setDesAccionSugeridaRealizarT(String desAccionSugeridaRealizarT) {
        this.desAccionSugeridaRealizarT = desAccionSugeridaRealizarT;
    }

    public Integer getIdRespuestaSuministroTieneAguaT() {
        return idRespuestaSuministroTieneAguaT;
    }

    public void setIdRespuestaSuministroTieneAguaT(Integer idRespuestaSuministroTieneAguaT) {
        this.idRespuestaSuministroTieneAguaT = idRespuestaSuministroTieneAguaT;
    }

    public String getDesRespuestaSuministroTieneAguaT() {
        return desRespuestaSuministroTieneAguaT;
    }

    public void setDesRespuestaSuministroTieneAguaT(String desRespuestaSuministroTieneAguaT) {
        this.desRespuestaSuministroTieneAguaT = desRespuestaSuministroTieneAguaT;
    }

    public Date getFechaVisita() {
        return fechaVisita;
    }

    public void setFechaVisita(Date fechaVisita) {
        this.fechaVisita = fechaVisita;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDesActividad() {
        return desActividad;
    }

    public void setDesActividad(String desActividad) {
        this.desActividad = desActividad;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public String getNumNotificacion() {
        return numNotificacion;
    }

    public void setNumNotificacion(String numNotificacion) {
        this.numNotificacion = numNotificacion;
    }

    public Long getNumCompromisoPago() {
        return numCompromisoPago;
    }

    public void setNumCompromisoPago(Long numCompromisoPago) {
        this.numCompromisoPago = numCompromisoPago;
    }

    public Long getNumPapeleta() {
        return numPapeleta;
    }

    public void setNumPapeleta(Long numPapeleta) {
        this.numPapeleta = numPapeleta;
    }

    public String getIdTipoDocumentoResponsablePredioT() {
        return idTipoDocumentoResponsablePredioT;
    }

    public void setIdTipoDocumentoResponsablePredioT(String idTipoDocumentoResponsablePredioT) {
        this.idTipoDocumentoResponsablePredioT = idTipoDocumentoResponsablePredioT;
    }

    public String getNumDocumentoResponsablePredio() {
        return numDocumentoResponsablePredio;
    }

    public void setNumDocumentoResponsablePredio(String numDocumentoResponsablePredio) {
        this.numDocumentoResponsablePredio = numDocumentoResponsablePredio;
    }

    public String getNombreCompletoResponsablePredio() {
        return nombreCompletoResponsablePredio;
    }

    public void setNombreCompletoResponsablePredio(String nombreCompletoResponsablePredio) {
        this.nombreCompletoResponsablePredio = nombreCompletoResponsablePredio;
    }

    public String getNumCelularResponsablePredio() {
        return numCelularResponsablePredio;
    }

    public void setNumCelularResponsablePredio(String numCelularResponsablePredio) {
        this.numCelularResponsablePredio = numCelularResponsablePredio;
    }

    public String getEmailResponsablePredio() {
        return emailResponsablePredio;
    }

    public void setEmailResponsablePredio(String emailResponsablePredio) {
        this.emailResponsablePredio = emailResponsablePredio;
    }

    public Boolean getFlagUsoQr() {
        return flagUsoQr;
    }

    public void setFlagUsoQr(Boolean flagUsoQr) {
        this.flagUsoQr = flagUsoQr;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public short getNumVisita() {
        return numVisita;
    }

    public void setNumVisita(short numVisita) {
        this.numVisita = numVisita;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getUrls() {
        return urls;
    }

    public void setUrls(String urls) {
        this.urls = urls;
    }

    public Integer getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(Integer numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public String getIdSituacionConaguaTMomentoVisita() {
        return idSituacionConaguaTMomentoVisita;
    }

    public void setIdSituacionConaguaTMomentoVisita(String idSituacionConaguaTMomentoVisita) {
        this.idSituacionConaguaTMomentoVisita = idSituacionConaguaTMomentoVisita;
    }

    public String getDesSituacionConaguaTMomentoVisita() {
        return desSituacionConaguaTMomentoVisita;
    }

    public void setDesSituacionConaguaTMomentoVisita(String desSituacionConaguaTMomentoVisita) {
        this.desSituacionConaguaTMomentoVisita = desSituacionConaguaTMomentoVisita;
    }

    public Integer getNumMesesDeudaMomentoVisita() {
        return numMesesDeudaMomentoVisita;
    }

    public void setNumMesesDeudaMomentoVisita(Integer numMesesDeudaMomentoVisita) {
        this.numMesesDeudaMomentoVisita = numMesesDeudaMomentoVisita;
    }

    public BigDecimal getMontoDeudaMomentoVisita() {
        return montoDeudaMomentoVisita;
    }

    public void setMontoDeudaMomentoVisita(BigDecimal montoDeudaMomentoVisita) {
        this.montoDeudaMomentoVisita = montoDeudaMomentoVisita;
    }

    public BigDecimal getSaldoCtaCteMomentoVisita() {
        return saldoCtaCteMomentoVisita;
    }

    public void setSaldoCtaCteMomentoVisita(BigDecimal saldoCtaCteMomentoVisita) {
        this.saldoCtaCteMomentoVisita = saldoCtaCteMomentoVisita;
    }

    public Boolean getFlagAnulado() {
        return flagAnulado;
    }

    public void setFlagAnulado(Boolean flagAnulado) {
        this.flagAnulado = flagAnulado;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdPersonaAnulacion() {
        return idPersonaAnulacion;
    }

    public void setIdPersonaAnulacion(String idPersonaAnulacion) {
        this.idPersonaAnulacion = idPersonaAnulacion;
    }

    public Date getFechaEdicionUltima() {
        return fechaEdicionUltima;
    }

    public void setFechaEdicionUltima(Date fechaEdicionUltima) {
        this.fechaEdicionUltima = fechaEdicionUltima;
    }

    public String getIdPersonaEdicionUltima() {
        return idPersonaEdicionUltima;
    }

    public void setIdPersonaEdicionUltima(String idPersonaEdicionUltima) {
        this.idPersonaEdicionUltima = idPersonaEdicionUltima;
    }

    public Integer getNumEdiciones() {
        return numEdiciones;
    }

    public void setNumEdiciones(Integer numEdiciones) {
        this.numEdiciones = numEdiciones;
    }

    
}
