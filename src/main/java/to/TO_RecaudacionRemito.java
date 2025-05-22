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
 * @author Christian Pulache
 */
public class TO_RecaudacionRemito implements Serializable {

    private Long idCorrTicket;
    private String fechaRecaudacion;
    private BigDecimal totalEfectivo;
    private BigDecimal totalCheque;
    private BigDecimal totalRemito;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public String getFechaRecaudacion() {
        return fechaRecaudacion;
    }

    public void setFechaRecaudacion(String fechaRecaudacion) {
        this.fechaRecaudacion = fechaRecaudacion;
    }

    public BigDecimal getTotalEfectivo() {
        return totalEfectivo;
    }

    public void setTotalEfectivo(BigDecimal totalEfectivo) {
        this.totalEfectivo = totalEfectivo;
    }

    public BigDecimal getTotalCheque() {
        return totalCheque;
    }

    public void setTotalCheque(BigDecimal totalCheque) {
        this.totalCheque = totalCheque;
    }

    public BigDecimal getTotalRemito() {
        return totalRemito;
    }

    public void setTotalRemito(BigDecimal totalRemito) {
        this.totalRemito = totalRemito;
    }

}
