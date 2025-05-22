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
public class DataInspeccionInternaConsumoAtipico implements Serializable {
    
    private Long idCorrConsumoAtipicoInspeccionInterna;
    private String idTipoInspeccionConsumoAtipicoT;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private Integer numActa;
    private Integer buenoInodoro;
    private Integer buenoLavatorio;
    private Integer buenoDucha;
    private Integer buenoUrinario;
    private Integer buenoBidet;
    private Integer buenoGrifo;
    private Integer buenoCisterna;
    private Integer buenoTanque;
    private Integer buenoPiscina;
    private Integer conFugaInodoro;
    private Integer conFugaLavatorio;
    private Integer conFugaDucha;
    private Integer conFugaUrinario;
    private Integer conFugaBidet;
    private Integer conFugaGrifo;
    private Integer conFugaCisterna;
    private Integer conFugaTanque;
    private Integer conFugaPiscina;
    private Integer reparadoInodoro;
    private Integer reparadoLavatorio;
    private Integer reparadoDucha;
    private Integer reparadoUrinario;
    private Integer reparadoBidet;
    private Integer reparadoGrifo;
    private Integer reparadoCisterna;
    private Integer reparadoTanque;
    private Integer reparadoPiscina;
    private Integer clausuradoInodoro;
    private Integer clausuradoLavatorio;
    private Integer clausuradoDucha;
    private Integer clausuradoUrinario;
    private Integer clausuradoBidet;
    private Integer clausuradoGrifo;
    private Integer clausuradoCisterna;
    private Integer clausuradoTanque;
    private Integer clausuradoPiscina;
    private Boolean flagFugasVisibles;
    private Boolean flagFugasNoVisibles;
    private Boolean flagFugasReparadas;
    private Boolean flagInspeccionRealizada;
    private Boolean flagCausaTitular;
    private Boolean flagCausaEps;
    private String observaciones;
    private String idUsuarioRegistro;
    private Date fechaRegistro;

    public DataInspeccionInternaConsumoAtipico() {
    }

    public Long getIdCorrConsumoAtipicoInspeccionInterna() {
        return idCorrConsumoAtipicoInspeccionInterna;
    }

    public void setIdCorrConsumoAtipicoInspeccionInterna(Long idCorrConsumoAtipicoInspeccionInterna) {
        this.idCorrConsumoAtipicoInspeccionInterna = idCorrConsumoAtipicoInspeccionInterna;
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

    public Integer getBuenoInodoro() {
        return buenoInodoro;
    }

    public void setBuenoInodoro(Integer buenoInodoro) {
        this.buenoInodoro = buenoInodoro;
    }

    public Integer getBuenoLavatorio() {
        return buenoLavatorio;
    }

    public void setBuenoLavatorio(Integer buenoLavatorio) {
        this.buenoLavatorio = buenoLavatorio;
    }

    public Integer getBuenoDucha() {
        return buenoDucha;
    }

    public void setBuenoDucha(Integer buenoDucha) {
        this.buenoDucha = buenoDucha;
    }

    public Integer getBuenoUrinario() {
        return buenoUrinario;
    }

    public void setBuenoUrinario(Integer buenoUrinario) {
        this.buenoUrinario = buenoUrinario;
    }

    public Integer getBuenoBidet() {
        return buenoBidet;
    }

    public void setBuenoBidet(Integer buenoBidet) {
        this.buenoBidet = buenoBidet;
    }

    public Integer getBuenoGrifo() {
        return buenoGrifo;
    }

    public void setBuenoGrifo(Integer buenoGrifo) {
        this.buenoGrifo = buenoGrifo;
    }

    public Integer getBuenoCisterna() {
        return buenoCisterna;
    }

    public void setBuenoCisterna(Integer buenoCisterna) {
        this.buenoCisterna = buenoCisterna;
    }

    public Integer getBuenoTanque() {
        return buenoTanque;
    }

    public void setBuenoTanque(Integer buenoTanque) {
        this.buenoTanque = buenoTanque;
    }

    public Integer getBuenoPiscina() {
        return buenoPiscina;
    }

    public void setBuenoPiscina(Integer buenoPiscina) {
        this.buenoPiscina = buenoPiscina;
    }

    public Integer getConFugaInodoro() {
        return conFugaInodoro;
    }

    public void setConFugaInodoro(Integer conFugaInodoro) {
        this.conFugaInodoro = conFugaInodoro;
    }

    public Integer getConFugaLavatorio() {
        return conFugaLavatorio;
    }

    public void setConFugaLavatorio(Integer conFugaLavatorio) {
        this.conFugaLavatorio = conFugaLavatorio;
    }

    public Integer getConFugaDucha() {
        return conFugaDucha;
    }

    public void setConFugaDucha(Integer conFugaDucha) {
        this.conFugaDucha = conFugaDucha;
    }

    public Integer getConFugaUrinario() {
        return conFugaUrinario;
    }

    public void setConFugaUrinario(Integer conFugaUrinario) {
        this.conFugaUrinario = conFugaUrinario;
    }

    public Integer getConFugaBidet() {
        return conFugaBidet;
    }

    public void setConFugaBidet(Integer conFugaBidet) {
        this.conFugaBidet = conFugaBidet;
    }

    public Integer getConFugaGrifo() {
        return conFugaGrifo;
    }

    public void setConFugaGrifo(Integer conFugaGrifo) {
        this.conFugaGrifo = conFugaGrifo;
    }

    public Integer getConFugaCisterna() {
        return conFugaCisterna;
    }

    public void setConFugaCisterna(Integer conFugaCisterna) {
        this.conFugaCisterna = conFugaCisterna;
    }

    public Integer getConFugaTanque() {
        return conFugaTanque;
    }

    public void setConFugaTanque(Integer conFugaTanque) {
        this.conFugaTanque = conFugaTanque;
    }

    public Integer getConFugaPiscina() {
        return conFugaPiscina;
    }

    public void setConFugaPiscina(Integer conFugaPiscina) {
        this.conFugaPiscina = conFugaPiscina;
    }

    public Integer getReparadoInodoro() {
        return reparadoInodoro;
    }

    public void setReparadoInodoro(Integer reparadoInodoro) {
        this.reparadoInodoro = reparadoInodoro;
    }

    public Integer getReparadoLavatorio() {
        return reparadoLavatorio;
    }

    public void setReparadoLavatorio(Integer reparadoLavatorio) {
        this.reparadoLavatorio = reparadoLavatorio;
    }

    public Integer getReparadoDucha() {
        return reparadoDucha;
    }

    public void setReparadoDucha(Integer reparadoDucha) {
        this.reparadoDucha = reparadoDucha;
    }

    public Integer getReparadoUrinario() {
        return reparadoUrinario;
    }

    public void setReparadoUrinario(Integer reparadoUrinario) {
        this.reparadoUrinario = reparadoUrinario;
    }

    public Integer getReparadoBidet() {
        return reparadoBidet;
    }

    public void setReparadoBidet(Integer reparadoBidet) {
        this.reparadoBidet = reparadoBidet;
    }

    public Integer getReparadoGrifo() {
        return reparadoGrifo;
    }

    public void setReparadoGrifo(Integer reparadoGrifo) {
        this.reparadoGrifo = reparadoGrifo;
    }

    public Integer getReparadoCisterna() {
        return reparadoCisterna;
    }

    public void setReparadoCisterna(Integer reparadoCisterna) {
        this.reparadoCisterna = reparadoCisterna;
    }

    public Integer getReparadoTanque() {
        return reparadoTanque;
    }

    public void setReparadoTanque(Integer reparadoTanque) {
        this.reparadoTanque = reparadoTanque;
    }

    public Integer getReparadoPiscina() {
        return reparadoPiscina;
    }

    public void setReparadoPiscina(Integer reparadoPiscina) {
        this.reparadoPiscina = reparadoPiscina;
    }

    public Integer getClausuradoInodoro() {
        return clausuradoInodoro;
    }

    public void setClausuradoInodoro(Integer clausuradoInodoro) {
        this.clausuradoInodoro = clausuradoInodoro;
    }

    public Integer getClausuradoLavatorio() {
        return clausuradoLavatorio;
    }

    public void setClausuradoLavatorio(Integer clausuradoLavatorio) {
        this.clausuradoLavatorio = clausuradoLavatorio;
    }

    public Integer getClausuradoDucha() {
        return clausuradoDucha;
    }

    public void setClausuradoDucha(Integer clausuradoDucha) {
        this.clausuradoDucha = clausuradoDucha;
    }

    public Integer getClausuradoUrinario() {
        return clausuradoUrinario;
    }

    public void setClausuradoUrinario(Integer clausuradoUrinario) {
        this.clausuradoUrinario = clausuradoUrinario;
    }

    public Integer getClausuradoBidet() {
        return clausuradoBidet;
    }

    public void setClausuradoBidet(Integer clausuradoBidet) {
        this.clausuradoBidet = clausuradoBidet;
    }

    public Integer getClausuradoGrifo() {
        return clausuradoGrifo;
    }

    public void setClausuradoGrifo(Integer clausuradoGrifo) {
        this.clausuradoGrifo = clausuradoGrifo;
    }

    public Integer getClausuradoCisterna() {
        return clausuradoCisterna;
    }

    public void setClausuradoCisterna(Integer clausuradoCisterna) {
        this.clausuradoCisterna = clausuradoCisterna;
    }

    public Integer getClausuradoTanque() {
        return clausuradoTanque;
    }

    public void setClausuradoTanque(Integer clausuradoTanque) {
        this.clausuradoTanque = clausuradoTanque;
    }

    public Integer getClausuradoPiscina() {
        return clausuradoPiscina;
    }

    public void setClausuradoPiscina(Integer clausuradoPiscina) {
        this.clausuradoPiscina = clausuradoPiscina;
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
    
    
}
