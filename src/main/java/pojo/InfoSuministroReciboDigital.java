/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacos
 */
public class InfoSuministroReciboDigital implements Serializable {
    private Long idSuministroReciboDigital;
    private Long numSuministro;
    private String nombreTitularSuministro;
    private String direccionSuministro;
    private String fechaAfiliacion;
    private String horaAfiliacion;
    private String tokenParaDesafiliacion;
    private String correoElectronico;
    private String fechaDesafiliacion;
    private String horaDesafiliacion;
    private String tipoSolicitante;
    private String tipoDocumentoSolicitante;
    private String numeroDocumentoSolicitante;
    private String solicitante;
    private String descripcionOtroSolicitante;

    public InfoSuministroReciboDigital() {
    }

    public Long getIdSuministroReciboDigital() {
        return idSuministroReciboDigital;
    }

    public void setIdSuministroReciboDigital(Long idSuministroReciboDigital) {
        this.idSuministroReciboDigital = idSuministroReciboDigital;
    }
    
    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public String getFechaAfiliacion() {
        return fechaAfiliacion;
    }

    public void setFechaAfiliacion(String fechaAfiliacion) {
        this.fechaAfiliacion = fechaAfiliacion;
    }

    public String getHoraAfiliacion() {
        return horaAfiliacion;
    }

    public void setHoraAfiliacion(String horaAfiliacion) {
        this.horaAfiliacion = horaAfiliacion;
    }

    public String getTokenParaDesafiliacion() {
        return tokenParaDesafiliacion;
    }

    public void setTokenParaDesafiliacion(String tokenParaDesafiliacion) {
        this.tokenParaDesafiliacion = tokenParaDesafiliacion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getFechaDesafiliacion() {
        return fechaDesafiliacion;
    }

    public void setFechaDesafiliacion(String fechaDesafiliacion) {
        this.fechaDesafiliacion = fechaDesafiliacion;
    }

    public String getHoraDesafiliacion() {
        return horaDesafiliacion;
    }

    public void setHoraDesafiliacion(String horaDesafiliacion) {
        this.horaDesafiliacion = horaDesafiliacion;
    }

    public String getTipoSolicitante() {
        return tipoSolicitante;
    }

    public void setTipoSolicitante(String tipoSolicitante) {
        this.tipoSolicitante = tipoSolicitante;
    }

    public String getTipoDocumentoSolicitante() {
        return tipoDocumentoSolicitante;
    }

    public void setTipoDocumentoSolicitante(String tipoDocumentoSolicitante) {
        this.tipoDocumentoSolicitante = tipoDocumentoSolicitante;
    }

    public String getNumeroDocumentoSolicitante() {
        return numeroDocumentoSolicitante;
    }

    public void setNumeroDocumentoSolicitante(String numeroDocumentoSolicitante) {
        this.numeroDocumentoSolicitante = numeroDocumentoSolicitante;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getDescripcionOtroSolicitante() {
        return descripcionOtroSolicitante;
    }

    public void setDescripcionOtroSolicitante(String descripcionOtroSolicitante) {
        this.descripcionOtroSolicitante = descripcionOtroSolicitante;
    }
}
