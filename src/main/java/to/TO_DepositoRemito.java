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
public class TO_DepositoRemito implements Serializable{
    
    private Long idCorrTicket;
    private String fechaRecaudacion;
    private Long idCorrCheque;
    private String codigoCheque;
    private String descTipoPago;
    private BigDecimal monto;
    private String descOficinaCars;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public void setCodigoCheque(String codigoCheque) {
        this.codigoCheque = codigoCheque;
    }

    public String getCodigoCheque() {
        return codigoCheque;
    }

    public String getDescTipoPago() {
        return descTipoPago;
    }

    public void setDescTipoPago(String descTipoPago) {
        this.descTipoPago = descTipoPago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getFechaRecaudacion() {
        return fechaRecaudacion;
    }

    public void setFechaRecaudacion(String fechaRecaudacion) {
        this.fechaRecaudacion = fechaRecaudacion;
    }    

    public String getDescOficinaCars() {
        return descOficinaCars;
    }

    public void setDescOficinaCars(String descOficinaCars) {
        this.descOficinaCars = descOficinaCars;
    }
    
}
