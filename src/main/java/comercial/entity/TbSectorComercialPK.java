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
public class TbSectorComercialPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_sector_comercial")
    private int idSectorComercial;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;

    public TbSectorComercialPK() {
    }

    public TbSectorComercialPK(int idSectorComercial, int idProvincia, int idDistrito) {
        this.idSectorComercial = idSectorComercial;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public int getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(int idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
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
        hash += (int) idSectorComercial;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorComercialPK)) {
            return false;
        }
        TbSectorComercialPK other = (TbSectorComercialPK) object;
        if (this.idSectorComercial != other.idSectorComercial) {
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
        return "comercial.entity.TbSectorComercialPK[ idSectorComercial=" + idSectorComercial + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + " ]";
    }
    
}
