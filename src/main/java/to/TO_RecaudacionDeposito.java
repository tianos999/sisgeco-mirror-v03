/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Christian Pulache
 */
public class TO_RecaudacionDeposito implements Serializable{
    
    private String fecha;
    private List<TO_RecaudacionDepositoDetalle> listaDetalles;
    private BigDecimal montoTotal;
    private Long idCorrTicket;

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public List<TO_RecaudacionDepositoDetalle> getListaDetalles() {
        return listaDetalles;
    }

    public void setListaDetalles(List<TO_RecaudacionDepositoDetalle> listaDetalles) {
        this.listaDetalles = listaDetalles;
    }    

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }
        
}
