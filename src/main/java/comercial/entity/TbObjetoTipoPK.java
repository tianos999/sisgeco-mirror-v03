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
public class TbObjetoTipoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_tabla_tipo")
    private String idTablaTipo;
    @Basic(optional = false)
    @Column(name = "id_objeto_tipo")
    private String idObjetoTipo;

    public TbObjetoTipoPK() {
    }

    public TbObjetoTipoPK(String idTablaTipo, String idObjetoTipo) {
        this.idTablaTipo = idTablaTipo;
        this.idObjetoTipo = idObjetoTipo;
    }

    public String getIdTablaTipo() {
        return idTablaTipo;
    }

    public void setIdTablaTipo(String idTablaTipo) {
        this.idTablaTipo = idTablaTipo;
    }

    public String getIdObjetoTipo() {
        return idObjetoTipo;
    }

    public void setIdObjetoTipo(String idObjetoTipo) {
        this.idObjetoTipo = idObjetoTipo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTablaTipo != null ? idTablaTipo.hashCode() : 0);
        hash += (idObjetoTipo != null ? idObjetoTipo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbObjetoTipoPK)) {
            return false;
        }
        TbObjetoTipoPK other = (TbObjetoTipoPK) object;
        if ((this.idTablaTipo == null && other.idTablaTipo != null) || (this.idTablaTipo != null && !this.idTablaTipo.equals(other.idTablaTipo))) {
            return false;
        }
        if ((this.idObjetoTipo == null && other.idObjetoTipo != null) || (this.idObjetoTipo != null && !this.idObjetoTipo.equals(other.idObjetoTipo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbObjetoTipoPK[ idTablaTipo=" + idTablaTipo + ", idObjetoTipo=" + idObjetoTipo + " ]";
    }
    
}
