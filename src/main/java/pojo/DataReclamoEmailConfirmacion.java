/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.Date;

/**
 *
 * @author EYLER CRUZ
 */
public class DataReclamoEmailConfirmacion {

    private Long numInscripcion;
    private Long numSolicitud;
    private Long numReclamo;
    private String fechaReclamoGenerado;
    private String emailSolicitante;
    private String nombreCliente;
    private Boolean flagEmailConfirmado;
    private String fechaEmailConfirmado;
    private Boolean fueConfirmadoAnterioridad;
    private String emailEPS;
    private Long diferenciaDias;

    public DataReclamoEmailConfirmacion() {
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

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public String getFechaReclamoGenerado() {
        return fechaReclamoGenerado;
    }

    public void setFechaReclamoGenerado(String fechaReclamoGenerado) {
        this.fechaReclamoGenerado = fechaReclamoGenerado;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Boolean getFlagEmailConfirmado() {
        return flagEmailConfirmado;
    }

    public void setFlagEmailConfirmado(Boolean flagEmailConfirmado) {
        this.flagEmailConfirmado = flagEmailConfirmado;
    }

    public String getFechaEmailConfirmado() {
        return fechaEmailConfirmado;
    }

    public void setFechaEmailConfirmado(String fechaEmailConfirmado) {
        this.fechaEmailConfirmado = fechaEmailConfirmado;
    }

    public String getEmailEPS() {
        return emailEPS;
    }

    public void setEmailEPS(String emailEPS) {
        this.emailEPS = emailEPS;
    }

    public Long getDiferenciaDias() {
        return diferenciaDias;
    }

    public void setDiferenciaDias(Long diferenciaDias) {
        this.diferenciaDias = diferenciaDias;
    }  

    public Boolean getFueConfirmadoAnterioridad() {
        return fueConfirmadoAnterioridad;
    }

    public void setFueConfirmadoAnterioridad(Boolean fueConfirmadoAnterioridad) {
        this.fueConfirmadoAnterioridad = fueConfirmadoAnterioridad;
    }
  
}
