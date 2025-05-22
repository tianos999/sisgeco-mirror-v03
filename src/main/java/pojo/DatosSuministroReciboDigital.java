/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class DatosSuministroReciboDigital implements Serializable{
    private Long numInscripcion;
    private boolean esPersonaJuridica;
    private String idTipoSolicitante;
    private String descripcionOtroTipoSolicitante;
    private String idTipoDocumentoT;
     private String numeroDocumento;
     private String apellidoPaterno;
     private String apellidoMaterno;
     private String nombres;
     private String telefonoFijo;
     private String telefonoCelular;
     private String correoElectronico;

    public DatosSuministroReciboDigital() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean getEsPersonaJuridica() {
        return esPersonaJuridica;
    }

    public void setEsPersonaJuridica(boolean esPersonaJuridica) {
        this.esPersonaJuridica = esPersonaJuridica;
    }

    public String getIdTipoSolicitante() {
        return idTipoSolicitante;
    }

    public void setIdTipoSolicitante(String idTipoSolicitante) {
        this.idTipoSolicitante = idTipoSolicitante;
    }

    public String getDescripcionOtroTipoSolicitante() {
        return descripcionOtroTipoSolicitante;
    }

    public void setDescripcionOtroTipoSolicitante(String descripcionOtroTipoSolicitante) {
        this.descripcionOtroTipoSolicitante = descripcionOtroTipoSolicitante;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    
}
