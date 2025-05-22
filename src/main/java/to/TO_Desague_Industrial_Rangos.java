/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacos
 */
public class TO_Desague_Industrial_Rangos implements Serializable {
    private Long idCorrDesagueIndustrialRangos;
    private Long idCorrDesagueIndustrial;
    private BigDecimal rangoMinimo;
    private BigDecimal rangoMaximo;
    private BigDecimal factorAjuste;
    private String nombreRango;

    public TO_Desague_Industrial_Rangos() {
    }

    public Long getIdCorrDesagueIndustrialRangos() {
        return idCorrDesagueIndustrialRangos;
    }

    public void setIdCorrDesagueIndustrialRangos(Long idCorrDesagueIndustrialRangos) {
        this.idCorrDesagueIndustrialRangos = idCorrDesagueIndustrialRangos;
    }

    public Long getIdCorrDesagueIndustrial() {
        return idCorrDesagueIndustrial;
    }

    public void setIdCorrDesagueIndustrial(Long idCorrDesagueIndustrial) {
        this.idCorrDesagueIndustrial = idCorrDesagueIndustrial;
    }

    public BigDecimal getRangoMinimo() {
        return rangoMinimo;
    }

    public void setRangoMinimo(BigDecimal rangoMinimo) {
        this.rangoMinimo = rangoMinimo;
    }

    public BigDecimal getRangoMaximo() {
        return rangoMaximo;
    }

    public void setRangoMaximo(BigDecimal rangoMaximo) {
        this.rangoMaximo = rangoMaximo;
    }

    public BigDecimal getFactorAjuste() {
        return factorAjuste;
    }

    public void setFactorAjuste(BigDecimal factorAjuste) {
        this.factorAjuste = factorAjuste;
    }

    public String getNombreRango() {
        return nombreRango;
    }

    public void setNombreRango(String nombreRango) {
        this.nombreRango = nombreRango;
    }
}
