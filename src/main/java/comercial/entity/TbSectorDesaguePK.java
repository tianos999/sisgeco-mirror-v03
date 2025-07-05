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
public class TbSectorDesaguePK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_sector_desague")
    private int numSectorDesague;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;

    public TbSectorDesaguePK() {
    }

    public TbSectorDesaguePK(int numSectorDesague, int idProvincia, int idDistrito) {
        this.numSectorDesague = numSectorDesague;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public int getNumSectorDesague() {
        return numSectorDesague;
    }

    public void setNumSectorDesague(int numSectorDesague) {
        this.numSectorDesague = numSectorDesague;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numSectorDesague;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorDesaguePK)) {
            return false;
        }
        TbSectorDesaguePK other = (TbSectorDesaguePK) object;
        if (this.numSectorDesague != other.numSectorDesague) {
            return false;
        }
        if (this.idProvincia != other.idProvincia) {
            return false;
        }
        if (this.idDistrito != other.idDistrito) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSectorDesaguePK[ numSectorDesague=" + numSectorDesague + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + " ]";
    }
    
}
