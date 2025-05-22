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
public class TO_PresupuestoFactibilidadCalculado implements Serializable {

    private Integer idServicio;
    private String descripcionServicio;
    private String pago;
    private Double cantidad;
    private String unidadMedida;
    private String idUnidadMedida;
    private BigDecimal precioUnitario;
    private BigDecimal precioTotal;
    private Boolean permiteEliminar;

    public TO_PresupuestoFactibilidadCalculado() {
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }

    public String getPago() {
        return pago;
    }

    public void setPago(String pago) {
        this.pago = pago;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(BigDecimal precioTotal) {
        this.precioTotal = precioTotal;
    }

    public String getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(String idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public Boolean getPermiteEliminar() {
        return permiteEliminar;
    }

    public void setPermiteEliminar(Boolean permiteEliminar) {
        this.permiteEliminar = permiteEliminar;
    }

    @Override
    public String toString() {
        return "TO_PresupuestoFactibilidadCalculado{" + "idServicio=" + idServicio + ", descripcionServicio=" + descripcionServicio + ", pago=" + pago + ", cantidad=" + cantidad + ", unidadMedida=" + unidadMedida + ", idUnidadMedida=" + idUnidadMedida + ", precioUnitario=" + precioUnitario + ", precioTotal=" + precioTotal + '}';
    }    
}
