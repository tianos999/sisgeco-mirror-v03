/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class DetalleServConc implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer numServicio;
    private Integer idConcepto;
    private String descripcionServicio;
    private String descripcionConcepto;
    private Double monto;
    private Integer cantidad;
    private boolean imponible;
    private Integer numCuota;
    private Integer totalCuotas;
    private Long idCorrRecFac;

    public DetalleServConc() {
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }

    public String getDescripcionConcepto() {
        return descripcionConcepto;
    }

    public void setDescripcionConcepto(String descripcionConcepto) {
        this.descripcionConcepto = descripcionConcepto;
    }
    
    public Long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(Long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public boolean isImponible() {
        return imponible;
    }

    public void setImponible(Boolean imponible) {
        this.imponible = imponible;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public Integer getIdConcepto() {
        return idConcepto;
    }

    public Integer getNumServicio() {
        return numServicio;
    }

    public void setIdConcepto(Integer idConcepto) {
        this.idConcepto = idConcepto;
    }

    public void setNumServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public Integer getTotalCuotas() {
        return totalCuotas;
    }

    public void setTotalCuotas(Integer totalCuotas) {
        this.totalCuotas = totalCuotas;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "DetalleServConc{" + "numServicio=" + numServicio + ", idConcepto=" + idConcepto + ", descripcionServicio=" + descripcionServicio + ", monto=" + monto + ", cantidad=" + cantidad + ", imponible=" + imponible + ", numCuota=" + numCuota + ", totalCuotas=" + totalCuotas + ", idCorrRecFac=" + idCorrRecFac + '}';
    }    
}
