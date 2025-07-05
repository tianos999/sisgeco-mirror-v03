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
public class TbSecuenciaLecturaPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_corr_ruta_lectura")
    private int numCorrRutaLectura;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;

    public TbSecuenciaLecturaPK() {
    }

    public TbSecuenciaLecturaPK(int numCorrRutaLectura, long numInscripcion) {
        this.numCorrRutaLectura = numCorrRutaLectura;
        this.numInscripcion = numInscripcion;
    }

    public int getNumCorrRutaLectura() {
        return numCorrRutaLectura;
    }

    public void setNumCorrRutaLectura(int numCorrRutaLectura) {
        this.numCorrRutaLectura = numCorrRutaLectura;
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
        hash += (int) numCorrRutaLectura;
        hash += (int) numInscripcion;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSecuenciaLecturaPK)) {
            return false;
        }
        TbSecuenciaLecturaPK other = (TbSecuenciaLecturaPK) object;
        if (this.numCorrRutaLectura != other.numCorrRutaLectura) {
            return false;
        }
        if (this.numInscripcion != other.numInscripcion) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSecuenciaLecturaPK[ numCorrRutaLectura=" + numCorrRutaLectura + ", numInscripcion=" + numInscripcion + " ]";
    }
    
}
