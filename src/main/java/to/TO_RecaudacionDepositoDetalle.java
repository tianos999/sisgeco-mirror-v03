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
public class TO_RecaudacionDepositoDetalle implements Serializable{
    
    private String idTipoPago;
    private String tipoPago;
    private String idTipoMoneda;
    private String tipoMoneda;
    private String detalle;
    private BigDecimal monto;

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public String getTipoMoneda() {
        return tipoMoneda;
    }

    public void setTipoMoneda(String tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getIdTipoPago() {
        return idTipoPago;
    }

    public void setIdTipoPago(String idTipoPago) {
        this.idTipoPago = idTipoPago;
    }

    public String getIdTipoMoneda() {
        return idTipoMoneda;
    }

    public void setIdTipoMoneda(String idTipoMoneda) {
        this.idTipoMoneda = idTipoMoneda;
    }
    
}
