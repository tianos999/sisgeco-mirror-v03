/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.math.BigDecimal;

import to.TO_Cliente;

/**
 *
 * @author pjatoche
 */
public class InfoSuministroVentaAgua implements Serializable {

    private int idObjetoVenta;
    private long numInscripcion;
    private BigDecimal precioM3;
    private TO_Cliente cliente;
    private String motivoTarifa;
    private Long idCategoria;
    private String descCategoria;
    private Boolean flagVentaAguaCredito;
    private Integer volMinVentaAguaCredito;
    private Integer volMaxVentaAguaCredito;

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }

    public int getIdObjetoVenta() {
        return idObjetoVenta;
    }

    public void setIdObjetoVenta(int idObjetoVenta) {
        this.idObjetoVenta = idObjetoVenta;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getPrecioM3() {
        return precioM3;
    }

    public void setPrecioM3(BigDecimal precioM3) {
        this.precioM3 = precioM3;
    }

    public String getMotivoTarifa() {
        return motivoTarifa;
    }

    public void setMotivoTarifa(String motivoTarifa) {
        this.motivoTarifa = motivoTarifa;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Boolean getFlagVentaAguaCredito() {
        return flagVentaAguaCredito;
    }

    public void setFlagVentaAguaCredito(Boolean flagVentaAguaCredito) {
        this.flagVentaAguaCredito = flagVentaAguaCredito;
    }

    public Integer getVolMaxVentaAguaCredito() {
        return volMaxVentaAguaCredito;
    }

    public void setVolMaxVentaAguaCredito(Integer volMaxVentaAguaCredito) {
        this.volMaxVentaAguaCredito = volMaxVentaAguaCredito;
    }

    public Integer getVolMinVentaAguaCredito() {
        return volMinVentaAguaCredito;
    }

    public void setVolMinVentaAguaCredito(Integer volMinVentaAguaCredito) {
        this.volMinVentaAguaCredito = volMinVentaAguaCredito;
    }
}
