/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author root
 */
public class ServicioSolicitado implements Comparable<ServicioSolicitado> {

    private int numServicio;
    private double cantidad;
    private BigDecimal costo;
    private boolean imponible;
    private List<ServicioSolicitado> listaActividades;
    private String observacion;

    public ServicioSolicitado() {
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public int getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(int numServicio) {
        this.numServicio = numServicio;
    }

    public List<ServicioSolicitado> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<ServicioSolicitado> listaActividades) {
        this.listaActividades = listaActividades;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public boolean isImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }
    
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + this.numServicio;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ServicioSolicitado other = (ServicioSolicitado) obj;
        if (this.numServicio != other.numServicio) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ServiciosSolicitados{" + "numServicio=" + numServicio + ", cantidad=" + cantidad + ", costo=" + costo + ", listaActividades=" + listaActividades + '}';
    }

    @Override
    public int compareTo(ServicioSolicitado o) {
        return this.numServicio - o.numServicio;
    }
}
