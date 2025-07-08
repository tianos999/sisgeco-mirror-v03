/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package sisgeco.seguridad.entity;

import java.io.Serializable;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author Nilson Pk
 */
@Embeddable
public class TbUsuarioNotificacionPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "id_tipo_notificacion_t")
    private String idTipoNotificacionT;

    public TbUsuarioNotificacionPK() {
    }

    public TbUsuarioNotificacionPK(String idUsuario, String idTipoNotificacionT) {
        this.idUsuario = idUsuario;
        this.idTipoNotificacionT = idTipoNotificacionT;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdTipoNotificacionT() {
        return idTipoNotificacionT;
    }

    public void setIdTipoNotificacionT(String idTipoNotificacionT) {
        this.idTipoNotificacionT = idTipoNotificacionT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuario != null ? idUsuario.hashCode() : 0);
        hash += (idTipoNotificacionT != null ? idTipoNotificacionT.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioNotificacionPK)) {
            return false;
        }
        TbUsuarioNotificacionPK other = (TbUsuarioNotificacionPK) object;
        if ((this.idUsuario == null && other.idUsuario != null) || (this.idUsuario != null && !this.idUsuario.equals(other.idUsuario))) {
            return false;
        }
        if ((this.idTipoNotificacionT == null && other.idTipoNotificacionT != null) || (this.idTipoNotificacionT != null && !this.idTipoNotificacionT.equals(other.idTipoNotificacionT))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbUsuarioNotificacionPK[ idUsuario=" + idUsuario + ", idTipoNotificacionT=" + idTipoNotificacionT + " ]";
    }
    
}
