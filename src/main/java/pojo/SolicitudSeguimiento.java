/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudServicio;

/**
 *
 * @author pjatoche
 */
public class SolicitudSeguimiento {

    private TbSolicitudServicio tbSolicitudServicio;
    private TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio;

    public SolicitudSeguimiento() {
    }

    public TbSeguimientoSolicitudServicio getTbSeguimientoSolicitudServicio() {
        return tbSeguimientoSolicitudServicio;
    }

    public void setTbSeguimientoSolicitudServicio(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) {
        this.tbSeguimientoSolicitudServicio = tbSeguimientoSolicitudServicio;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }
}
