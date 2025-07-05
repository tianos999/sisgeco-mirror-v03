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
 * @author LuisGabriel
 */
@Embeddable
public class TbEncuestadorPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_encuestador")
    private String idEncuestador;

    public TbEncuestadorPK() {
    }

    public TbEncuestadorPK(String idTipoDocumentoT, String idEncuestador) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idEncuestador = idEncuestador;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdEncuestador() {
        return idEncuestador;
    }

    public void setIdEncuestador(String idEncuestador) {
        this.idEncuestador = idEncuestador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumentoT != null ? idTipoDocumentoT.hashCode() : 0);
        hash += (idEncuestador != null ? idEncuestador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbEncuestadorPK)) {
            return false;
        }
        TbEncuestadorPK other = (TbEncuestadorPK) object;
        if ((this.idTipoDocumentoT == null && other.idTipoDocumentoT != null) || (this.idTipoDocumentoT != null && !this.idTipoDocumentoT.equals(other.idTipoDocumentoT))) {
            return false;
        }
        if ((this.idEncuestador == null && other.idEncuestador != null) || (this.idEncuestador != null && !this.idEncuestador.equals(other.idEncuestador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbEncuestadorPK[ idTipoDocumentoT=" + idTipoDocumentoT + ", idEncuestador=" + idEncuestador + " ]";
    }
    
}
