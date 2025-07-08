/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author cristina
 */
@Embeddable
public class TbRolesPredeterminadosRolesPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_rol_predeterminado")
    private int numRolPredeterminado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_rol")
    private long numRol;

    public TbRolesPredeterminadosRolesPK() {
    }

    public TbRolesPredeterminadosRolesPK(int numRolPredeterminado, long numRol) {
        this.numRolPredeterminado = numRolPredeterminado;
        this.numRol = numRol;
    }

    public int getNumRolPredeterminado() {
        return numRolPredeterminado;
    }

    public void setNumRolPredeterminado(int numRolPredeterminado) {
        this.numRolPredeterminado = numRolPredeterminado;
    }

    public long getNumRol() {
        return numRol;
    }

    public void setNumRol(long numRol) {
        this.numRol = numRol;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numRolPredeterminado;
        hash += (int) numRol;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRolesPredeterminadosRolesPK)) {
            return false;
        }
        TbRolesPredeterminadosRolesPK other = (TbRolesPredeterminadosRolesPK) object;
        if (this.numRolPredeterminado != other.numRolPredeterminado) {
            return false;
        }
        if (this.numRol != other.numRol) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbRolesPredeterminadosRolesPK[ numRolPredeterminado=" + numRolPredeterminado + ", numRol=" + numRol + " ]";
    }
    
}
