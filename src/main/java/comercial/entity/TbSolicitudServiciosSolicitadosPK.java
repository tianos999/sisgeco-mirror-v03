/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacosta
 */
@Embeddable
public class TbSolicitudServiciosSolicitadosPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private long numSolicitud;
    @Basic(optional = false)
    @Column(name = "num_servicio")
    private int numServicio;

    public TbSolicitudServiciosSolicitadosPK() {
    }

    public TbSolicitudServiciosSolicitadosPK(long numSolicitud, int numServicio) {
        this.numSolicitud = numSolicitud;
        this.numServicio = numServicio;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public int getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(int numServicio) {
        this.numServicio = numServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numSolicitud;
        hash += (int) numServicio;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServiciosSolicitadosPK)) {
            return false;
        }
        TbSolicitudServiciosSolicitadosPK other = (TbSolicitudServiciosSolicitadosPK) object;
        if (this.numSolicitud != other.numSolicitud) {
            return false;
        }
        if (this.numServicio != other.numServicio) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudServiciosSolicitadosPK[ numSolicitud=" + numSolicitud + ", numServicio=" + numServicio + " ]";
    }
    
}
