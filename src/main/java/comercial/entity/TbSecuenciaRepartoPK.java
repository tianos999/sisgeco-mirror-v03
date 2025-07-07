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
 * @author cesar
 */
@Embeddable
public class TbSecuenciaRepartoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_corr_ruta_reparto")
    private int idCorrRutaReparto;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;

    public TbSecuenciaRepartoPK() {
    }

    public TbSecuenciaRepartoPK(int idCorrRutaReparto, long numInscripcion) {
        this.idCorrRutaReparto = idCorrRutaReparto;
        this.numInscripcion = numInscripcion;
    }

    public int getIdCorrRutaReparto() {
        return idCorrRutaReparto;
    }

    public void setIdCorrRutaReparto(int idCorrRutaReparto) {
        this.idCorrRutaReparto = idCorrRutaReparto;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrRutaReparto;
        hash += (int) numInscripcion;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSecuenciaRepartoPK)) {
            return false;
        }
        TbSecuenciaRepartoPK other = (TbSecuenciaRepartoPK) object;
        if (this.idCorrRutaReparto != other.idCorrRutaReparto) {
            return false;
        }
        if (this.numInscripcion != other.numInscripcion) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbSecuenciaRepartoPK[ idCorrRutaReparto=" + idCorrRutaReparto + ", numInscripcion=" + numInscripcion + " ]";
    }
    
}
