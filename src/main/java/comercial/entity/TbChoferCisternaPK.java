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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author pj04 <developer>
 */
@Embeddable
public class TbChoferCisternaPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "id_chofer")
    private String idChofer;

    public TbChoferCisternaPK() {
    }

    public TbChoferCisternaPK(String idTipoDocumentoT, String idChofer) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idChofer = idChofer;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdChofer() {
        return idChofer;
    }

    public void setIdChofer(String idChofer) {
        this.idChofer = idChofer;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumentoT != null ? idTipoDocumentoT.hashCode() : 0);
        hash += (idChofer != null ? idChofer.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbChoferCisternaPK)) {
            return false;
        }
        TbChoferCisternaPK other = (TbChoferCisternaPK) object;
        if ((this.idTipoDocumentoT == null && other.idTipoDocumentoT != null) || (this.idTipoDocumentoT != null && !this.idTipoDocumentoT.equals(other.idTipoDocumentoT))) {
            return false;
        }
        if ((this.idChofer == null && other.idChofer != null) || (this.idChofer != null && !this.idChofer.equals(other.idChofer))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbChoferCisternaPK[ idTipoDocumentoT=" + idTipoDocumentoT + ", idChofer=" + idChofer + " ]";
    }
    
}
