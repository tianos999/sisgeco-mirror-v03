/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pablojesus
 */
public class SolicitudSuministro {

    private Long numSolicitud;
    private Long numInscripcion;
    private String nombreCliente;
    private String nombreSolicitante;
    private String documentoCliente;
    private String documentoSolicitante;
    private String tipoDocumentoCliente;
    private String tipoDocumentoSolicitante;
    private String idTipoDocumentoCliente;
    private String idTipoDocumentoSolicitante;
    private String codigoCatastral;
    private String direccionPredio;
    private String direccionSolicitante;
    private String establecimiento;
    private Boolean flagRespuestaSimple;
    private Long oficioNumero;
    private String tareaARealizar;
    public SolicitudSuministro() {
    }

    public String getTareaARealizar() {
        return tareaARealizar;
    }

    public void setTareaARealizar(String tareaARealizar) {
        this.tareaARealizar = tareaARealizar;
    }

    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getDocumentoCliente() {
        return documentoCliente;
    }

    public void setDocumentoCliente(String documentoCliente) {
        this.documentoCliente = documentoCliente;
    }

    public String getDocumentoSolicitante() {
        return documentoSolicitante;
    }

    public void setDocumentoSolicitante(String documentoSolicitante) {
        this.documentoSolicitante = documentoSolicitante;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Boolean getFlagRespuestaSimple() {
        return flagRespuestaSimple;
    }

    public void setFlagRespuestaSimple(Boolean flagRespuestaSimple) {
        this.flagRespuestaSimple = flagRespuestaSimple;
    }

    public String getTipoDocumentoSolicitante() {
        return tipoDocumentoSolicitante;
    }

    public void setTipoDocumentoSolicitante(String tipoDocumentoSolicitante) {
        this.tipoDocumentoSolicitante = tipoDocumentoSolicitante;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public String getIdTipoDocumentoSolicitante() {
        return idTipoDocumentoSolicitante;
    }

    public void setIdTipoDocumentoSolicitante(String idTipoDocumentoSolicitante) {
        this.idTipoDocumentoSolicitante = idTipoDocumentoSolicitante;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getTipoDocumentoCliente() {
        return tipoDocumentoCliente;
    }

    public void setTipoDocumentoCliente(String tipoDocumentoCliente) {
        this.tipoDocumentoCliente = tipoDocumentoCliente;
    }

    public String getIdTipoDocumentoCliente() {
        return idTipoDocumentoCliente;
    }

    public void setIdTipoDocumentoCliente(String idTipoDocumentoCliente) {
        this.idTipoDocumentoCliente = idTipoDocumentoCliente;
    }
    
}
