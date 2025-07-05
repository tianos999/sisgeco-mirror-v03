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
import jakarta.validation.constraints.Size;

/**
 *
 * @author luico
 */
@Embeddable
public class TbCategoriaTasasConvenioPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_categoria")
    private long idCorrCategoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_convenio_t")
    private String idTipoConvenioT;

    public TbCategoriaTasasConvenioPK() {
    }

    public TbCategoriaTasasConvenioPK(long idCorrCategoria, String idTipoConvenioT) {
        this.idCorrCategoria = idCorrCategoria;
        this.idTipoConvenioT = idTipoConvenioT;
    }

    public long getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(long idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getIdTipoConvenioT() {
        return idTipoConvenioT;
    }

    public void setIdTipoConvenioT(String idTipoConvenioT) {
        this.idTipoConvenioT = idTipoConvenioT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrCategoria;
        hash += (idTipoConvenioT != null ? idTipoConvenioT.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCategoriaTasasConvenioPK)) {
            return false;
        }
        TbCategoriaTasasConvenioPK other = (TbCategoriaTasasConvenioPK) object;
        if (this.idCorrCategoria != other.idCorrCategoria) {
            return false;
        }
        if ((this.idTipoConvenioT == null && other.idTipoConvenioT != null) || (this.idTipoConvenioT != null && !this.idTipoConvenioT.equals(other.idTipoConvenioT))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "e.TbCategoriaTasasConvenioPK[ idCorrCategoria=" + idCorrCategoria + ", idTipoConvenioT=" + idTipoConvenioT + " ]";
    }
    
}
