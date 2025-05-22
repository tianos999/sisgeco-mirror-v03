/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Visita.sp_ota_visitas", query = "select * from sp_ota_visitas(?,?,?,?,?,?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getPadronVisita"),       
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Visita.sp_ota_visitas_avance_id_persona", query = "select * from sp_ota_visitas_avance_id_persona(?, ?, ?)", resultSetMapping = "Ota_TableBeanBinding_getPadronVisita")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPadronVisita", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Padron_Visitas.class)})

public class Ota_TableBeanBinding_Padron_Visitas implements Serializable {       
    
    @Id
    private Long idPadronDetalleVisita;
    private Long numInscripcion;            
    private String provincia;
    private String distrito;
    private String titular;
    private String direccion;
    private String fechaVisita;        
    private String idPersona;
    private String nombreCompleto;    
    private Integer idActividad;
    private String desActividad;  
    // NUEVO
    private String idPersonaGasfitero;
    
    private Integer idEstadoVisitaT;
    private String desEstadoVisitaT;
    // NUEVO
    private Integer idAccionSugeridaRealizarT;
    private String desAccionSugeridaRealizarT;
    private Integer idRespuestaSuministroTieneAguaT;
    private String desRespuestaSuministroTieneAguaT;
    private String idTipoDocumentoResponsablePredioT;
    private String numDocumentoResponsablePredio;
    private String nombreCompletoResponsablePredio;
    private String numCelularResponsablePredio;
    private String emailResponsablePredio;
    
    private String desSituacionConaguaTMomentoVisita;
    private Integer numMesesDeudaMomentoVisita;
    private BigDecimal montoDeudaMomentoVisita;
    private BigDecimal saldoCtaCteMomentoVisita;    
    private String numNotificacion;
    private Integer numCompromisoPago;
    private Integer numPapeleta;
    private String observacion;
    private String longitud;
    private String latitud;
    private String url;  
    private Integer numEdiciones;  


    public Ota_TableBeanBinding_Padron_Visitas() {
    }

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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaVisita() {
        return fechaVisita;
    }

    public void setFechaVisita(String fechaVisita) {
        this.fechaVisita = fechaVisita;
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

    public Integer getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Integer idActividad) {
        this.idActividad = idActividad;
    }
    
    public String getDeActividad() {
        return desActividad;
    }

    public void setActividad(String desActividad) {
        this.desActividad = desActividad;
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

    public String getNumNotificacion() {
        return numNotificacion;
    }

    public void setNumNotificacion(String numNotificacion) {
        this.numNotificacion = numNotificacion;
    }

    public Integer getNumCompromisoPago() {
        return numCompromisoPago;
    }

    public void setNumCompromisoPago(Integer numCompromisoPago) {
        this.numCompromisoPago = numCompromisoPago;
    }

    public Integer getNumPapeleta() {
        return numPapeleta;
    }

    public void setNumPapeleta(Integer numPapeleta) {
        this.numPapeleta = numPapeleta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDesActividad() {
        return desActividad;
    }

    public void setDesActividad(String desActividad) {
        this.desActividad = desActividad;
    }

    public Integer getNumEdiciones() {
        return numEdiciones;
    }

    public void setNumEdiciones(Integer numEdiciones) {
        this.numEdiciones = numEdiciones;
    }
}
