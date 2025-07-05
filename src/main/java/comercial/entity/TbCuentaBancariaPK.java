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
public class TbCuentaBancariaPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_banco")
    private int idBanco;
    @Basic(optional = false)
    @Column(name = "id_cta")
    private int idCta;

    public TbCuentaBancariaPK() {
    }

    public TbCuentaBancariaPK(int idBanco, int idCta) {
        this.idBanco = idBanco;
        this.idCta = idCta;
    }

    public int getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(int idBanco) {
        this.idBanco = idBanco;
    }

    public int getIdCta() {
        return idCta;
    }

    public void setIdCta(int idCta) {
        this.idCta = idCta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idBanco;
        hash += (int) idCta;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCuentaBancariaPK)) {
            return false;
        }
        TbCuentaBancariaPK other = (TbCuentaBancariaPK) object;
        if (this.idBanco != other.idBanco) {
            return false;
        }
        if (this.idCta != other.idCta) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCuentaBancariaPK[ idBanco=" + idBanco + ", idCta=" + idCta + " ]";
    }
    
}
