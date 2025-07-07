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
 * @author denyl
 */
@Embeddable
public class TbClienteOficinaVirtualPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;

    public TbClienteOficinaVirtualPK() {
    }

    public TbClienteOficinaVirtualPK(String idTipoDocumentoT, String idCliente) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumentoT != null ? idTipoDocumentoT.hashCode() : 0);
        hash += (idCliente != null ? idCliente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteOficinaVirtualPK)) {
            return false;
        }
        TbClienteOficinaVirtualPK other = (TbClienteOficinaVirtualPK) object;
        if ((this.idTipoDocumentoT == null && other.idTipoDocumentoT != null) || (this.idTipoDocumentoT != null && !this.idTipoDocumentoT.equals(other.idTipoDocumentoT))) {
            return false;
        }
        if ((this.idCliente == null && other.idCliente != null) || (this.idCliente != null && !this.idCliente.equals(other.idCliente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbClienteOficinaVirtualPK[ idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + " ]";
    }
    
}
