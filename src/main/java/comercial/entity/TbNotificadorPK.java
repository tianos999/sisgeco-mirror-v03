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
 * @author LuisGabriel
 */
@Embeddable
public class TbNotificadorPK implements Serializable{

    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_notificador")
    private String idNotificador;

    public TbNotificadorPK() {
    }

    public TbNotificadorPK(String idTipoDocumentoT, String idNotificador) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idNotificador = idNotificador;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdNotificador() {
        return idNotificador;
    }

    public void setIdNotificador(String idNotificador) {
        this.idNotificador = idNotificador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoDocumentoT != null ? idTipoDocumentoT.hashCode() : 0);
        hash += (idNotificador != null ? idNotificador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotificadorPK)) {
            return false;
        }
        TbNotificadorPK other = (TbNotificadorPK) object;
        if ((this.idTipoDocumentoT == null && other.idTipoDocumentoT != null) || (this.idTipoDocumentoT != null && !this.idTipoDocumentoT.equals(other.idTipoDocumentoT))) {
            return false;
        }
        if ((this.idNotificador == null && other.idNotificador != null) || (this.idNotificador != null && !this.idNotificador.equals(other.idNotificador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbNotificadorPK[ idTipoDocumentoT=" + idTipoDocumentoT + ", idNotificador=" + idNotificador + " ]";
    }
    
}
