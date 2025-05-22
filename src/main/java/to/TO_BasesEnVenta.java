/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbBasesEnVenta;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author root
 */
public class TO_BasesEnVenta implements Serializable {

    private Long idCorrTbBasesEnVenta;
    private String descripcion;
    private BigDecimal precioSinIgv;
    private boolean flagHabilitado;

    public TO_BasesEnVenta() {
    }

    public TO_BasesEnVenta(TbBasesEnVenta tbBasesEnVenta) {
        this.descripcion = tbBasesEnVenta.getDescripcion();
        this.flagHabilitado = tbBasesEnVenta.getFlagHabilitado();
        this.idCorrTbBasesEnVenta = tbBasesEnVenta.getIdCorrTbBasesEnVenta();
        this.precioSinIgv = tbBasesEnVenta.getPrecioSinIgv();
    }

    public TbBasesEnVenta toTbBasesEnVenta() {
        TbBasesEnVenta tbBasesEnVenta = new TbBasesEnVenta(idCorrTbBasesEnVenta, descripcion, precioSinIgv, flagHabilitado);
        return tbBasesEnVenta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrTbBasesEnVenta() {
        return idCorrTbBasesEnVenta;
    }

    public void setIdCorrTbBasesEnVenta(Long idCorrTbBasesEnVenta) {
        this.idCorrTbBasesEnVenta = idCorrTbBasesEnVenta;
    }

    public BigDecimal getPrecioSinIgv() {
        return precioSinIgv;
    }

    public void setPrecioSinIgv(BigDecimal precioSinIgv) {
        this.precioSinIgv = precioSinIgv;
    }
}
