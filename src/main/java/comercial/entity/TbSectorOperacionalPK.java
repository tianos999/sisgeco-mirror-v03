/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author cpulachev8
 */
@Embeddable
public class TbSectorOperacionalPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_corr_sector_operacional")
    private int idCorrSectorOperacional;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;

    public TbSectorOperacionalPK() {
    }

    public TbSectorOperacionalPK(int idCorrSectorOperacional, int idProvincia, int idDistrito) {
        this.idCorrSectorOperacional = idCorrSectorOperacional;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public int getIdCorrSectorOperacional() {
        return idCorrSectorOperacional;
    }

    public void setIdCorrSectorOperacional(int idCorrSectorOperacional) {
        this.idCorrSectorOperacional = idCorrSectorOperacional;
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
        hash += (int) idCorrSectorOperacional;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorOperacionalPK)) {
            return false;
        }
        TbSectorOperacionalPK other = (TbSectorOperacionalPK) object;
        if (this.idCorrSectorOperacional != other.idCorrSectorOperacional) {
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
        return "sisgecopruebas.TbSectorOperacionalPK[ idCorrSectorOperacional=" + idCorrSectorOperacional + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + " ]";
    }
    
}
