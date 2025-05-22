/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import to.TO_ObjetoTipo;

/**
 *
 * @author pablojesus
 */
public class SolicitudServicio implements Serializable {
    // AHORA SE USA mac_TableBeanBinding_Solicitud_Reclamo PARA CARGAR LAS SOLICITUDES DESDE LA BS Y NO POR HIBERNATE
    private String idTipoDocumentoT;
    private String codigoCliente;
    private String nombreCompleto;
    private String nombreCompletoTitular;
    private Long numSolicitud;
    private Integer idProvincia;
    private Integer idDistrito;
    private TO_ObjetoTipo estadoAtencion;
    private String fecha;
    private Long numInscripcion;        
    private String estadoSolicitud;    
    private String telefonoCelular;    
    private String telefonoFijo;    
    private String email;
    private Boolean flagHabilitado;    
    private String desTipoSolicitanteReclamo;
    //RECLAMO
    private Long numSolicitudReclamo;
    private Long idCorrTipoReclamoProblema;
    private String tipoReclamoProblema;    
    private String fundamentoReclamo;
    private String idCorrReclamoGenerado;
    private String fechaReclamoGenerado;
    private String idCorrTipoReclamoProblemaFinal;
    private String direccionPredio;
    private String observacionAdicional;
    private String requiereInspeccionFinal;    
    
    public SolicitudServicio() {
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public TO_ObjetoTipo getEstadoAtencion() {
        return estadoAtencion;
    }

    public void setEstadoAtencion(TO_ObjetoTipo estadoAtencion) {
        this.estadoAtencion = estadoAtencion;
    }

    public void setNombreCompleto(String nombre, String apellidoPaterno, String apellidoMaterno) {
        String aP = apellidoPaterno == null || apellidoPaterno.trim().isEmpty() ? "" : " " + apellidoPaterno.trim();
        String aM = apellidoMaterno == null || apellidoMaterno.trim().isEmpty() ? "" : " " + apellidoMaterno.trim();
        this.nombreCompleto = nombre + aP + aM;
    }
    
    public void setNombreCompleto(String nombreCompleto) {        
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }    

    public String getNombreCompletoTitular() {
        return nombreCompletoTitular;
    }

    public void setNombreCompletoTitular(String nombreCompletoTitular) {
        this.nombreCompletoTitular = nombreCompletoTitular;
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

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        
    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getDesTipoSolicitanteReclamo() {
        return desTipoSolicitanteReclamo;
    }

    public void setDesTipoSolicitanteReclamo(String desTipoSolicitanteReclamo) {
        this.desTipoSolicitanteReclamo = desTipoSolicitanteReclamo;
    }
    
    public Long getNumSolicitudReclamo() {
        return numSolicitudReclamo;
    }

    public void setNumSolicitudReclamo(Long numSolicitudReclamo) {
        this.numSolicitudReclamo = numSolicitudReclamo;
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
