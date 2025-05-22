/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbSolicitudServiciosSolicitados;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author pablojesus
 */
public class TO_SolicitudServiciosSolicitados {

    private double precio;
    private Integer numServicio;
    private Long numSolicitud;
    private double cantidad;
    private Integer idClaseActividad;
    private String descripcion;
    private Boolean imponible;

    public TO_SolicitudServiciosSolicitados() { 
    }

    public TO_SolicitudServiciosSolicitados(TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados) {
        this.precio = BigDecimal.valueOf(tbSolicitudServiciosSolicitados.getPrecio().doubleValue() / tbSolicitudServiciosSolicitados.getCantidad()).setScale(2, RoundingMode.HALF_EVEN).doubleValue();
        this.numServicio = tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio();
        this.numSolicitud = tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumSolicitud();
        this.cantidad = tbSolicitudServiciosSolicitados.getCantidad();
        this.idClaseActividad = tbSolicitudServiciosSolicitados.getTbServicio().getIdClaseActividadT();
        this.descripcion = tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion();
    }

    public Integer getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getIdClaseActividad() {
        return idClaseActividad;
    }

    public void setIdClaseActividad(Integer idClaseActividad) {
        this.idClaseActividad = idClaseActividad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getImponible() {
        return imponible;
    }

    public void setImponible(Boolean imponible) {
        this.imponible = imponible;
    }
    
}
