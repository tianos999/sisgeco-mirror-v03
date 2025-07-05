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

/**
 *
 * @author cesar
 */
@Embeddable
public class TbDistritoAmbitoTarifarioPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;

    public TbDistritoAmbitoTarifarioPK() {
    }

    public TbDistritoAmbitoTarifarioPK(int idProvincia, int idDistrito) {
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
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
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDistritoAmbitoTarifarioPK)) {
            return false;
        }
        TbDistritoAmbitoTarifarioPK other = (TbDistritoAmbitoTarifarioPK) object;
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
        return "mapitas.TbDistritoAmbitoTarifarioPK[ idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + " ]";
    }
    
}
