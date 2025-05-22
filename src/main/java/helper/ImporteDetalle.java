/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.math.BigDecimal;

/**
 *
 * @author pjatoche
 */
public class ImporteDetalle {

    private double cantidad;
    private boolean imponible;
    private BigDecimal precioUnitario;

    public ImporteDetalle() {
        this.cantidad = 0;
        this.precioUnitario = BigDecimal.ZERO;
    }

    public ImporteDetalle(double cantidad, BigDecimal precioUnitario, boolean imponible) {
        this.cantidad = cantidad;
        this.imponible = imponible;
        this.precioUnitario = precioUnitario;
    }

    public double getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public boolean isImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }
}
