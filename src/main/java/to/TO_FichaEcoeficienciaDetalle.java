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
public class TO_FichaEcoeficienciaDetalle implements Serializable{
    private Long idCorrFichaEcoeficienciaDetalle;
    private String idIndicador;
    private BigDecimal consumoTotal;
    private String idFlujoEcoefiencia;
    private BigDecimal costo;
    private Boolean cumplimientoEcoeficiencia;
    private String urlArchivo;

    public TO_FichaEcoeficienciaDetalle() {
    }

    public Long getIdCorrFichaEcoeficienciaDetalle() {
        return idCorrFichaEcoeficienciaDetalle;
    }

    public void setIdCorrFichaEcoeficienciaDetalle(Long idCorrFichaEcoeficienciaDetalle) {
        this.idCorrFichaEcoeficienciaDetalle = idCorrFichaEcoeficienciaDetalle;
    }

    public String getIdIndicador() {
        return idIndicador;
    }

    public void setIdIndicador(String idIndicador) {
        this.idIndicador = idIndicador;
    }

    public BigDecimal getConsumoTotal() {
        return consumoTotal;
    }

    public void setConsumoTotal(BigDecimal consumoTotal) {
        this.consumoTotal = consumoTotal;
    }

    public String getIdFlujoEcoefiencia() {
        return idFlujoEcoefiencia;
    }

    public void setIdFlujoEcoefiencia(String idFlujoEcoefiencia) {
        this.idFlujoEcoefiencia = idFlujoEcoefiencia;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public Boolean getCumplimientoEcoeficiencia() {
        return cumplimientoEcoeficiencia;
    }

    public void setCumplimientoEcoeficiencia(Boolean cumplimientoEcoeficiencia) {
        this.cumplimientoEcoeficiencia = cumplimientoEcoeficiencia;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }
}
