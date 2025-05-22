/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbOficioRptaDetalleServicios;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_OficioRptaDetalleServicios implements Serializable {

    private Long idCorrRptadetser;
    private double montoSinIgv;
    private double cantidadMaterial;
    private Integer numServicio;
    private String descripcionServicio;
    private Long oficioNumero;
    private String idTipoServicioT;
    private List<TO_OficioRptaDetalleServicios> listaActividades;

    public TO_OficioRptaDetalleServicios() {
    }

    public TO_OficioRptaDetalleServicios(TbOficioRptaDetalleServicios tbOficioRptaDetalleServicios) {
        this.idCorrRptadetser = tbOficioRptaDetalleServicios.getIdCorrRptadetser();
        this.montoSinIgv = tbOficioRptaDetalleServicios.getMontoSinIgv().doubleValue();
        this.numServicio = tbOficioRptaDetalleServicios.getTbServicio().getNumServicio();
        this.cantidadMaterial = tbOficioRptaDetalleServicios.getCantidad();
        this.idTipoServicioT = tbOficioRptaDetalleServicios.getIdTipoServicioT();
        this.descripcionServicio = tbOficioRptaDetalleServicios.getTbServicio().getDescripcion();
    }

    public Long getIdCorrRptadetser() {
        return idCorrRptadetser;
    }

    public void setIdCorrRptadetser(Long idCorrRptadetser) {
        this.idCorrRptadetser = idCorrRptadetser;
    }

    public double getMontoSinIgv() {
        return montoSinIgv;
    }

    public void setMontoSinIgv(double montoSinIgv) {
        this.montoSinIgv = montoSinIgv;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public Integer getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public double getCantidadMaterial() {
        return cantidadMaterial;
    }

    public void setCantidadMaterial(double cantidadMaterial) {
        this.cantidadMaterial = cantidadMaterial;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public List<TO_OficioRptaDetalleServicios> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<TO_OficioRptaDetalleServicios> listaActividades) {
        this.listaActividades = listaActividades;
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }
}
