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
public class TbSupervisorEncuestaPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_supervisor_encuesta")
    private String idSupervisorEncuesta;

    public TbSupervisorEncuestaPK() {
    }

    public TbSupervisorEncuestaPK(String idTipoDocumentoT, String idSupervisorEncuesta) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idSupervisorEncuesta = idSupervisorEncuesta;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdSupervisorEncuesta() {
        return idSupervisorEncuesta;
    }

    public void setIdSupervisorEncuesta(String idSupervisorEncuesta) {
        this.idSupervisorEncuesta = idSupervisorEncuesta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumentoT != null ? idTipoDocumentoT.hashCode() : 0);
        hash += (idSupervisorEncuesta != null ? idSupervisorEncuesta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSupervisorEncuestaPK)) {
            return false;
        }
        TbSupervisorEncuestaPK other = (TbSupervisorEncuestaPK) object;
        if ((this.idTipoDocumentoT == null && other.idTipoDocumentoT != null) || (this.idTipoDocumentoT != null && !this.idTipoDocumentoT.equals(other.idTipoDocumentoT))) {
            return false;
        }
        if ((this.idSupervisorEncuesta == null && other.idSupervisorEncuesta != null) || (this.idSupervisorEncuesta != null && !this.idSupervisorEncuesta.equals(other.idSupervisorEncuesta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSupervisorEncuestaPK[ idTipoDocumentoT=" + idTipoDocumentoT + ", idSupervisorEncuesta=" + idSupervisorEncuesta + " ]";
    }
    
}
