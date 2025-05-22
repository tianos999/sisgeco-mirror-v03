/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author LuisGabriel
 */
public class DataInspeccionExternaConsumoAtipico implements Serializable {
    
    private Long idCorrConsumoAtipicoInspeccionExterna;
    private String idTipoInspeccionConsumoAtipicoT;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private Integer numActa;
    private Boolean flagFugasVisibles;
    private Boolean flagFugasNoVisibles;
    private Boolean flagFugasReparadas;
    private Boolean flagInspeccionRealizada;
    private Boolean flagCausaTitular;
    private Boolean flagCausaEps;
    private String observaciones;
    private String idUsuarioRegistro;
    private Date fechaRegistro;
    private Boolean flagFugaCaja;
    private Boolean flagFugaCajaAntesMedidor;
    private Boolean flagFugaCajaDespuesMedidor;

    public DataInspeccionExternaConsumoAtipico() {
    }

    public Long getIdCorrConsumoAtipicoInspeccionExterna() {
        return idCorrConsumoAtipicoInspeccionExterna;
    }

    public void setIdCorrConsumoAtipicoInspeccionExterna(Long idCorrConsumoAtipicoInspeccionExterna) {
        this.idCorrConsumoAtipicoInspeccionExterna = idCorrConsumoAtipicoInspeccionExterna;
    }

    public String getIdTipoInspeccionConsumoAtipicoT() {
        return idTipoInspeccionConsumoAtipicoT;
    }

    public void setIdTipoInspeccionConsumoAtipicoT(String idTipoInspeccionConsumoAtipicoT) {
        this.idTipoInspeccionConsumoAtipicoT = idTipoInspeccionConsumoAtipicoT;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    public Boolean getFlagFugasVisibles() {
        return flagFugasVisibles;
    }

    public void setFlagFugasVisibles(Boolean flagFugasVisibles) {
        this.flagFugasVisibles = flagFugasVisibles;
    }

    public Boolean getFlagFugasNoVisibles() {
        return flagFugasNoVisibles;
    }

    public void setFlagFugasNoVisibles(Boolean flagFugasNoVisibles) {
        this.flagFugasNoVisibles = flagFugasNoVisibles;
    }

    public Boolean getFlagFugasReparadas() {
        return flagFugasReparadas;
    }

    public void setFlagFugasReparadas(Boolean flagFugasReparadas) {
        this.flagFugasReparadas = flagFugasReparadas;
    }

    public Boolean getFlagInspeccionRealizada() {
        return flagInspeccionRealizada;
    }

    public void setFlagInspeccionRealizada(Boolean flagInspeccionRealizada) {
        this.flagInspeccionRealizada = flagInspeccionRealizada;
    }

    public Boolean getFlagCausaTitular() {
        return flagCausaTitular;
    }

    public void setFlagCausaTitular(Boolean flagCausaTitular) {
        this.flagCausaTitular = flagCausaTitular;
    }

    public Boolean getFlagCausaEps() {
        return flagCausaEps;
    }

    public void setFlagCausaEps(Boolean flagCausaEps) {
        this.flagCausaEps = flagCausaEps;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getFlagFugaCaja() {
        return flagFugaCaja;
    }

    public void setFlagFugaCaja(Boolean flagFugaCaja) {
        this.flagFugaCaja = flagFugaCaja;
    }

    public Boolean getFlagFugaCajaAntesMedidor() {
        return flagFugaCajaAntesMedidor;
    }

    public void setFlagFugaCajaAntesMedidor(Boolean flagFugaCajaAntesMedidor) {
        this.flagFugaCajaAntesMedidor = flagFugaCajaAntesMedidor;
    }

    public Boolean getFlagFugaCajaDespuesMedidor() {
        return flagFugaCajaDespuesMedidor;
    }

    public void setFlagFugaCajaDespuesMedidor(Boolean flagFugaCajaDespuesMedidor) {
        this.flagFugaCajaDespuesMedidor = flagFugaCajaDespuesMedidor;
    }
    
    
}
