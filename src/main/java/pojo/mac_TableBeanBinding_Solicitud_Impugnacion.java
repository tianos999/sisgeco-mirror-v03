/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Solicitud_Impugnacion.getSolicitudImpugnacion",
query = "select * from sp_mac_solicitud_impugnacion(?,?,?)",
resultSetMapping = "mac_TableBeanBinding_getSolicitudImpugnacion")
@SqlResultSetMapping(name = "mac_TableBeanBinding_getSolicitudImpugnacion", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Solicitud_Impugnacion.class)})

public class mac_TableBeanBinding_Solicitud_Impugnacion implements Serializable {
       
    private String nombreCompleto;
    @Id
    private Long numSolicitud;
    private Integer idProvincia;
    private Integer idDistrito;
    private String fecha;
    private Long numInscripcion;        
    private String estadoSolicitud;    
    private String telefonoCelular;    
    private String email;
    private Boolean flagHabilitado;    
    private Long numSolicitudImpugnacion;
    private Long idCorrTipoReclamoProblema;
    @Transient
    private String tipoReclamoProblema;    
    @Transient
    private String fundamentoReclamo;
    @Transient
    private String idCorrReclamoGenerado;
    @Transient
    private String fechaReclamoGenerado;
    @Transient
    private String idCorrTipoReclamoProblemaFinal;
    @Transient
    private String direccionPredio;
    @Transient
    private String observacionAdicional;
    @Transient
    private String requiereInspeccionFinal;

    public mac_TableBeanBinding_Solicitud_Impugnacion() {
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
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

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Long getNumSolicitudImpugnacion() {
        return numSolicitudImpugnacion;
    }

    public void setNumSolicitudImpugnacion(Long numSolicitudImpugnacion) {
        this.numSolicitudImpugnacion = numSolicitudImpugnacion;
    }
    
    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getTipoReclamoProblema() {
        return tipoReclamoProblema;
    }

    public void setTipoReclamoProblema(String tipoReclamoProblema) {
        this.tipoReclamoProblema = tipoReclamoProblema;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public String getIdCorrReclamoGenerado() {
        return idCorrReclamoGenerado;
    }

    public void setIdCorrReclamoGenerado(String idCorrReclamoGenerado) {
        this.idCorrReclamoGenerado = idCorrReclamoGenerado;
    }

    public String getFechaReclamoGenerado() {
        return fechaReclamoGenerado;
    }

    public void setFechaReclamoGenerado(String fechaReclamoGenerado) {
        this.fechaReclamoGenerado = fechaReclamoGenerado;
    }

    public String getIdCorrTipoReclamoProblemaFinal() {
        return idCorrTipoReclamoProblemaFinal;
    }

    public void setIdCorrTipoReclamoProblemaFinal(String idCorrTipoReclamoProblemaFinal) {
        this.idCorrTipoReclamoProblemaFinal = idCorrTipoReclamoProblemaFinal;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }

    public String getRequiereInspeccionFinal() {
        return requiereInspeccionFinal;
    }

    public void setRequiereInspeccionFinal(String requiereInspeccionFinal) {
        this.requiereInspeccionFinal = requiereInspeccionFinal;
    }
    
}
