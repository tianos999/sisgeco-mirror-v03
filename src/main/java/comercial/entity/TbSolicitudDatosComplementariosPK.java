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
public class TbSolicitudDatosComplementariosPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private long numSolicitud;
    @Basic(optional = false)
    @Column(name = "id_tipo_complemento_solicitud_t")
    private String idTipoComplementoSolicitudT;

    public TbSolicitudDatosComplementariosPK() {
    }

    public TbSolicitudDatosComplementariosPK(long numSolicitud, String idTipoComplementoSolicitudT) {
        this.numSolicitud = numSolicitud;
        this.idTipoComplementoSolicitudT = idTipoComplementoSolicitudT;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdTipoComplementoSolicitudT() {
        return idTipoComplementoSolicitudT;
    }

    public void setIdTipoComplementoSolicitudT(String idTipoComplementoSolicitudT) {
        this.idTipoComplementoSolicitudT = idTipoComplementoSolicitudT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numSolicitud;
        hash += (idTipoComplementoSolicitudT != null ? idTipoComplementoSolicitudT.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudDatosComplementariosPK)) {
            return false;
        }
        TbSolicitudDatosComplementariosPK other = (TbSolicitudDatosComplementariosPK) object;
        if (this.numSolicitud != other.numSolicitud) {
            return false;
        }
        if ((this.idTipoComplementoSolicitudT == null && other.idTipoComplementoSolicitudT != null) || (this.idTipoComplementoSolicitudT != null && !this.idTipoComplementoSolicitudT.equals(other.idTipoComplementoSolicitudT))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudDatosComplementariosPK[ numSolicitud=" + numSolicitud + ", idTipoComplementoSolicitudT=" + idTipoComplementoSolicitudT + " ]";
    }
    
}
