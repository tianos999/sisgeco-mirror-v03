/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbSolicitudServicio;
import to.TO_ObjetoTipo;

/**
 *
 * @author test
 */
public class SolicitudServicioConfirmacionRespuesta {

    private long numSolicitud;
    private int tipoSolicitud;
    private boolean existeReciboColateral;
    private TO_ObjetoTipo estadoSolicitud;
    private String servSolicitado;
    private TbSolicitudServicio tbSolicitudServicio;

    public SolicitudServicioConfirmacionRespuesta(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public int getTipoSolicitud() {
        return tipoSolicitud;
    }

    public void setTipoSolicitud(int tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }

    public boolean isExisteReciboColateral() {
        return existeReciboColateral;
    }

    public void setExisteReciboColateral(boolean existeReciboColateral) {
        this.existeReciboColateral = existeReciboColateral;
    }

    public TO_ObjetoTipo getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(TO_ObjetoTipo estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getServSolicitado() {
        return servSolicitado;
    }

    public void setServSolicitado(String servSolicitado) {
        this.servSolicitado = servSolicitado;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }
}
