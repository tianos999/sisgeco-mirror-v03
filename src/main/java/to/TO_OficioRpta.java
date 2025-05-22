/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbOficioRpta;
import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_OficioRpta implements Serializable {

    private long numOficio;
    private int oficioAnio;
    private long numSolicitud;
    private long numFactibilidad;
    private Integer numContrato;
    private String oficioFechaCreacion;
    private String oficioFechaEntrega;
    private String oficioAsunto;
    private String oficioArea;
    private String observacion;

    public TO_OficioRpta() {
    }

    public TO_OficioRpta(TbOficioRpta tbOficioRpta) {
        this.numOficio = tbOficioRpta.getTbOficioRptaPK().getOficioNumero();
        this.oficioAnio = tbOficioRpta.getTbOficioRptaPK().getOficioAnio();
        this.oficioFechaCreacion = tbOficioRpta.getOficioFechaCreacion() == null ? null : (new helper.Fecha(tbOficioRpta.getOficioFechaCreacion())).getFecha();
        this.oficioFechaEntrega = tbOficioRpta.getOficioFechaEntrega() == null ? null : (new helper.Fecha(tbOficioRpta.getOficioFechaEntrega())).getFecha();
        this.oficioAsunto = tbOficioRpta.getOficioAsunto();
        this.oficioArea = tbOficioRpta.getOficioArea();
        this.observacion = tbOficioRpta.getObservacion();

        // this.numContrato = tbOficioRpta.getTbContratoSuministro()==null? null: tbOficioRpta.getTbContratoSuministro().getIdCorrNumContrato();
        // this.numFactibilidad = tbOficioRpta.getTbFactibilidad()==null? null: tbOficioRpta.getTbFactibilidad().getNumFactibilidad();
        // this.numSolicitud = tbOficioRpta.getTbSolicitudServicio()==null? null: tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public long getNumOficio() {
        return numOficio;
    }

    public void setNumOficio(long numOficio) {
        this.numOficio = numOficio;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(int oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    public String getOficioArea() {
        return oficioArea;
    }

    public void setOficioArea(String oficioArea) {
        this.oficioArea = oficioArea;
    }

    public String getOficioAsunto() {
        return oficioAsunto;
    }

    public void setOficioAsunto(String oficioAsunto) {
        this.oficioAsunto = oficioAsunto;
    }

    public String getOficioFechaCreacion() {
        return oficioFechaCreacion;
    }

    public void setOficioFechaCreacion(String oficioFechaCreacion) {
        this.oficioFechaCreacion = oficioFechaCreacion;
    }

    public String getOficioFechaEntrega() {
        return oficioFechaEntrega;
    }

    public void setOficioFechaEntrega(String oficioFechaEntrega) {
        this.oficioFechaEntrega = oficioFechaEntrega;
    }
}
