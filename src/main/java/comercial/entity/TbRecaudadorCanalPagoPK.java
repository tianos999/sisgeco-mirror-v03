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
 * @author jacos
 */
@Embeddable
public class TbRecaudadorCanalPagoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;
    @Basic(optional = false)
    @Column(name = "id_canal")
    private String idCanal;

    public TbRecaudadorCanalPagoPK() {
    }

    public TbRecaudadorCanalPagoPK(String dniRecaudador, String idCanal) {
        this.dniRecaudador = dniRecaudador;
        this.idCanal = idCanal;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(String idCanal) {
        this.idCanal = idCanal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (dniRecaudador != null ? dniRecaudador.hashCode() : 0);
        hash += (idCanal != null ? idCanal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudadorCanalPagoPK)) {
            return false;
        }
        TbRecaudadorCanalPagoPK other = (TbRecaudadorCanalPagoPK) object;
        if ((this.dniRecaudador == null && other.dniRecaudador != null) || (this.dniRecaudador != null && !this.dniRecaudador.equals(other.dniRecaudador))) {
            return false;
        }
        if ((this.idCanal == null && other.idCanal != null) || (this.idCanal != null && !this.idCanal.equals(other.idCanal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecaudadorCanalPagoPK[ dniRecaudador=" + dniRecaudador + ", idCanal=" + idCanal + " ]";
    }
    
}
