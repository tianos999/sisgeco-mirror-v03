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
public class TbPeriodoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;

    public TbPeriodoPK() {
    }

    public TbPeriodoPK(int idPeriodoAnio, int idPeriodoMes) {
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idPeriodoAnio;
        hash += (int) idPeriodoMes;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPeriodoPK)) {
            return false;
        }
        TbPeriodoPK other = (TbPeriodoPK) object;
        if (this.idPeriodoAnio != other.idPeriodoAnio) {
            return false;
        }
        if (this.idPeriodoMes != other.idPeriodoMes) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPeriodoPK[ idPeriodoAnio=" + idPeriodoAnio + ", idPeriodoMes=" + idPeriodoMes + " ]";
    }
    
}
