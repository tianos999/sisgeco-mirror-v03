/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author luico
 */
@Embeddable
public class TbAnalisisEstadisticoPeriodoPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "id_periodo")
    private String idPeriodo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_inscripcion")
    private long numInscripcion;

    public TbAnalisisEstadisticoPeriodoPK() {
    }

    public TbAnalisisEstadisticoPeriodoPK(String idPeriodo, long numInscripcion) {
        this.idPeriodo = idPeriodo;
        this.numInscripcion = numInscripcion;
    }

    public String getIdPeriodo() {
        return idPeriodo;
    }

    public void setIdPeriodo(String idPeriodo) {
        this.idPeriodo = idPeriodo;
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
        hash += (idPeriodo != null ? idPeriodo.hashCode() : 0);
        hash += (int) numInscripcion;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAnalisisEstadisticoPeriodoPK)) {
            return false;
        }
        TbAnalisisEstadisticoPeriodoPK other = (TbAnalisisEstadisticoPeriodoPK) object;
        if ((this.idPeriodo == null && other.idPeriodo != null) || (this.idPeriodo != null && !this.idPeriodo.equals(other.idPeriodo))) {
            return false;
        }
        if (this.numInscripcion != other.numInscripcion) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAnalisisEstadisticoPeriodoPK[ idPeriodo=" + idPeriodo + ", numInscripcion=" + numInscripcion + " ]";
    }
    
}
