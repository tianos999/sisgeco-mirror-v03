/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author LuisGabriel
 */
public class DataHistoricoConsumoAtipico implements Serializable {

    private BigInteger idCorrIdentificacionConsumoAtipicoHistoricoComsumos;
    private BigInteger idCorrIdentificacionConsumoAtipico;
    private String idTipoPeriodoHistoricoT;
    private Integer idPeriodoMes;
    private String descPeriodoMes;
    private Integer idPeriodoAnio;
    private BigInteger idCorrRecfac;
    private String idOrigenConsumoT;
    private String descOrigenConsumoT;
    private Integer volumenFacturado;
    private Boolean flagReclamado;
    private BigInteger idCorrReclamo;
    private Boolean flagRefacturadoNota;
    private Boolean flagRefacturadoPrefacturacion;

    public DataHistoricoConsumoAtipico() {
    }

    public BigInteger getIdCorrIdentificacionConsumoAtipicoHistoricoComsumos() {
        return idCorrIdentificacionConsumoAtipicoHistoricoComsumos;
    }

    public void setIdCorrIdentificacionConsumoAtipicoHistoricoComsumos(BigInteger idCorrIdentificacionConsumoAtipicoHistoricoComsumos) {
        this.idCorrIdentificacionConsumoAtipicoHistoricoComsumos = idCorrIdentificacionConsumoAtipicoHistoricoComsumos;
    }

    public BigInteger getIdCorrInformeConsumoAtipico() {
        return idCorrIdentificacionConsumoAtipico;
    }

    public void setIdCorrInformeConsumoAtipico(BigInteger idCorrIdentificacionConsumoAtipico) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
    }

    public String getIdTipoPeriodoHistoricoT() {
        return idTipoPeriodoHistoricoT;
    }

    public void setIdTipoPeriodoHistoricoT(String idTipoPeriodoHistoricoT) {
        this.idTipoPeriodoHistoricoT = idTipoPeriodoHistoricoT;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public String getDescPeriodoMes() {
        return descPeriodoMes;
    }

    public void setDescPeriodoMes(String descPeriodoMes) {
        this.descPeriodoMes = descPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public String getDescOrigenConsumoT() {
        return descOrigenConsumoT;
    }

    public void setDescOrigenConsumoT(String descOrigenConsumoT) {
        this.descOrigenConsumoT = descOrigenConsumoT;
    }

    public Integer getVolumenFacturado() {
        return volumenFacturado;
    }

    public void setVolumenFacturado(Integer volumenFacturado) {
        this.volumenFacturado = volumenFacturado;
    }

    public Boolean getFlagReclamado() {
        return flagReclamado;
    }

    public void setFlagReclamado(Boolean flagReclamado) {
        this.flagReclamado = flagReclamado;
    }

    public BigInteger getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(BigInteger idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Boolean getFlagRefacturadoNota() {
        return flagRefacturadoNota;
    }

    public void setFlagRefacturadoNota(Boolean flagRefacturadoNota) {
        this.flagRefacturadoNota = flagRefacturadoNota;
    }

    public Boolean getFlagRefacturadoPrefacturacion() {
        return flagRefacturadoPrefacturacion;
    }

    public void setFlagRefacturadoPrefacturacion(Boolean flagRefacturadoPrefacturacion) {
        this.flagRefacturadoPrefacturacion = flagRefacturadoPrefacturacion;
    }

    

}
