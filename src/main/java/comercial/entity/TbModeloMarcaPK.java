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
public class TbModeloMarcaPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_marca")
    private String idMarca;
    @Basic(optional = false)
    @Column(name = "id_modelo")
    private String idModelo;

    public TbModeloMarcaPK() {
    }

    public TbModeloMarcaPK(String idMarca, String idModelo) {
        this.idMarca = idMarca;
        this.idModelo = idModelo;
    }

    public String getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(String idMarca) {
        this.idMarca = idMarca;
    }

    public String getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(String idModelo) {
        this.idModelo = idModelo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMarca != null ? idMarca.hashCode() : 0);
        hash += (idModelo != null ? idModelo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbModeloMarcaPK)) {
            return false;
        }
        TbModeloMarcaPK other = (TbModeloMarcaPK) object;
        if ((this.idMarca == null && other.idMarca != null) || (this.idMarca != null && !this.idMarca.equals(other.idMarca))) {
            return false;
        }
        if ((this.idModelo == null && other.idModelo != null) || (this.idModelo != null && !this.idModelo.equals(other.idModelo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbModeloMarcaPK[ idMarca=" + idMarca + ", idModelo=" + idModelo + " ]";
    }
    
}
