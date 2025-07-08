/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Nilson Pk
 */
@Entity
@Table(name = "tb_usuario_notificacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioNotificacion.findAll", query = "SELECT t FROM TbUsuarioNotificacion t"),
    @NamedQuery(name = "TbUsuarioNotificacion.findByIdUsuario", query = "SELECT t FROM TbUsuarioNotificacion t WHERE t.tbUsuarioNotificacionPK.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbUsuarioNotificacion.findByIdTipoNotificacionT", query = "SELECT t FROM TbUsuarioNotificacion t WHERE t.tbUsuarioNotificacionPK.idTipoNotificacionT = :idTipoNotificacionT"),
    @NamedQuery(name = "TbUsuarioNotificacion.findByObservacion", query = "SELECT t FROM TbUsuarioNotificacion t WHERE t.observacion = :observacion")})
public class TbUsuarioNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbUsuarioNotificacionPK tbUsuarioNotificacionPK;
    @Column(name = "observacion")
    private String observacion;
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbUsuario tbUsuario;

    public TbUsuarioNotificacion() {
    }

    public TbUsuarioNotificacion(TbUsuarioNotificacionPK tbUsuarioNotificacionPK) {
        this.tbUsuarioNotificacionPK = tbUsuarioNotificacionPK;
    }

    public TbUsuarioNotificacion(String idUsuario, String idTipoNotificacionT) {
        this.tbUsuarioNotificacionPK = new TbUsuarioNotificacionPK(idUsuario, idTipoNotificacionT);
    }

    public TbUsuarioNotificacionPK getTbUsuarioNotificacionPK() {
        return tbUsuarioNotificacionPK;
    }

    public void setTbUsuarioNotificacionPK(TbUsuarioNotificacionPK tbUsuarioNotificacionPK) {
        this.tbUsuarioNotificacionPK = tbUsuarioNotificacionPK;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public TbUsuario getTbUsuario() {
        return tbUsuario;
    }

    public void setTbUsuario(TbUsuario tbUsuario) {
        this.tbUsuario = tbUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbUsuarioNotificacionPK != null ? tbUsuarioNotificacionPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioNotificacion)) {
            return false;
        }
        TbUsuarioNotificacion other = (TbUsuarioNotificacion) object;
        if ((this.tbUsuarioNotificacionPK == null && other.tbUsuarioNotificacionPK != null) || (this.tbUsuarioNotificacionPK != null && !this.tbUsuarioNotificacionPK.equals(other.tbUsuarioNotificacionPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbUsuarioNotificacion[ tbUsuarioNotificacionPK=" + tbUsuarioNotificacionPK + " ]";
    }

}
