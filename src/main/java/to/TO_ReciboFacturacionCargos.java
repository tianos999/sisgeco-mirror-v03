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
 * @author jacostap
 */
public class TO_ReciboFacturacionCargos implements Serializable{
    private Long idCorrReciboFacturacionCargos;
    private Long idCorrRecfac;
    private String conceptoCargo;
    private BigDecimal montoCargado;
    private Boolean imponible;
    private Integer numCuota;
    private Integer totalCuotas;
    private Long idConcepto;
    private Long idCorrConvenios;

    public TO_ReciboFacturacionCargos() {
    }

    public Long getIdCorrReciboFacturacionCargos() {
        return idCorrReciboFacturacionCargos;
    }

    public void setIdCorrReciboFacturacionCargos(Long idCorrReciboFacturacionCargos) {
        this.idCorrReciboFacturacionCargos = idCorrReciboFacturacionCargos;
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getMontoCargado() {
        return montoCargado;
    }

    public void setMontoCargado(BigDecimal montoCargado) {
        this.montoCargado = montoCargado;
    }

    public Boolean getImponible() {
        return imponible;
    }

    public void setImponible(Boolean imponible) {
        this.imponible = imponible;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public Integer getTotalCuotas() {
        return totalCuotas;
    }

    public void setTotalCuotas(Integer totalCuotas) {
        this.totalCuotas = totalCuotas;
    }

    public Long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public Long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }
}
