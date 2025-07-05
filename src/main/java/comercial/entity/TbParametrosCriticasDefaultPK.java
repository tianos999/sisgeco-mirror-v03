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
public class TbParametrosCriticasDefaultPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_provincia_ciclo")
    private int idProvinciaCiclo;
    @Basic(optional = false)
    @Column(name = "id_distrito_ciclo")
    private int idDistritoCiclo;
    @Basic(optional = false)
    @Column(name = "id_ciclo")
    private int idCiclo;

    public TbParametrosCriticasDefaultPK() {
    }

    public TbParametrosCriticasDefaultPK(int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.idProvinciaCiclo = idProvinciaCiclo;
        this.idDistritoCiclo = idDistritoCiclo;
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

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idProvinciaCiclo;
        hash += (int) idDistritoCiclo;
        hash += (int) idCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbParametrosCriticasDefaultPK)) {
            return false;
        }
        TbParametrosCriticasDefaultPK other = (TbParametrosCriticasDefaultPK) object;
        if (this.idProvinciaCiclo != other.idProvinciaCiclo) {
            return false;
        }
        if (this.idDistritoCiclo != other.idDistritoCiclo) {
            return false;
        }
        if (this.idCiclo != other.idCiclo) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "we.TbParametrosCriticasDefaultPK[ idProvinciaCiclo=" + idProvinciaCiclo + ", idDistritoCiclo=" + idDistritoCiclo + ", idCiclo=" + idCiclo + " ]";
    }
    
}
