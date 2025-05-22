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
 * @author Matrix
 */
public class TO_RecaudacionRemitoDetalle implements Serializable{
    
    private String dniRecaudador;
    private String tipoPago;
    private String denominacionMoneda;
    private Integer cantidad;
    private BigDecimal monto;

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public String getDenominacionMoneda() {
        return denominacionMoneda;
    }

    public void setDenominacionMoneda(String denominacionMoneda) {
        this.denominacionMoneda = denominacionMoneda;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
    
}
