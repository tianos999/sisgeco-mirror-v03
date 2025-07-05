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
public class TbCicloPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_ciclo")
    private int idCiclo;
    @Basic(optional = false)
    @Column(name = "id_provincia_ciclo")
    private int idProvinciaCiclo;
    @Basic(optional = false)
    @Column(name = "id_distrito_ciclo")
    private int idDistritoCiclo;

    public TbCicloPK() {
    }

    public TbCicloPK(int idCiclo, int idProvinciaCiclo, int idDistritoCiclo) {
        this.idCiclo = idCiclo;
        this.idProvinciaCiclo = idProvinciaCiclo;
        this.idDistritoCiclo = idDistritoCiclo;
    }

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    public int getIdProvinciaCiclo() {
        return idProvinciaCiclo;
    }

    public void setIdProvinciaCiclo(int idProvinciaCiclo) {
        this.idProvinciaCiclo = idProvinciaCiclo;
    }

    public int getIdDistritoCiclo() {
        return idDistritoCiclo;
    }

    public void setIdDistritoCiclo(int idDistritoCiclo) {
        this.idDistritoCiclo = idDistritoCiclo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCiclo;
        hash += (int) idProvinciaCiclo;
        hash += (int) idDistritoCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCicloPK)) {
            return false;
        }
        TbCicloPK other = (TbCicloPK) object;
        if (this.idCiclo != other.idCiclo) {
            return false;
        }
        if (this.idProvinciaCiclo != other.idProvinciaCiclo) {
            return false;
        }
        if (this.idDistritoCiclo != other.idDistritoCiclo) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCicloPK[ idCiclo=" + idCiclo + ", idProvinciaCiclo=" + idProvinciaCiclo + ", idDistritoCiclo=" + idDistritoCiclo + " ]";
    }
    
}
