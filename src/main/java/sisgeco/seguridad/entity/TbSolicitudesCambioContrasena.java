/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_solicitudes_cambio_contrasena")
@NamedQueries({
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findAll", query = "SELECT t FROM TbSolicitudesCambioContrasena t"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByNumSolicitudCambio", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.numSolicitudCambio = :numSolicitudCambio"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByIdUsuario", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByToken", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.token = :token"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByFechaSolictudCambio", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.fechaSolictudCambio = :fechaSolictudCambio"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByFechaExpiracionSolicitudCambio", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.fechaExpiracionSolicitudCambio = :fechaExpiracionSolicitudCambio"),
    @NamedQuery(name = "TbSolicitudesCambioContrasena.findByFlagPendiente", query = "SELECT t FROM TbSolicitudesCambioContrasena t WHERE t.flagPendiente = :flagPendiente")})
public class TbSolicitudesCambioContrasena implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_solicitud_cambio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSolicitudesCambioContrasena")
    @SequenceGenerator(name="myGeneradorTbSolicitudesCambioContrasena", sequenceName="tb_solicitudes_cambio_contrasena_num_solicitud_cambio_seq",allocationSize=1)
    private Long numSolicitudCambio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "token")
    private String token;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_solictud_cambio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSolictudCambio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_expiracion_solicitud_cambio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaExpiracionSolicitudCambio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;

    public TbSolicitudesCambioContrasena() {
    }

    public TbSolicitudesCambioContrasena(Long numSolicitudCambio) {
        this.numSolicitudCambio = numSolicitudCambio;
    }

    public TbSolicitudesCambioContrasena(Long numSolicitudCambio, String idUsuario, String token, Date fechaSolictudCambio, Date fechaExpiracionSolicitudCambio, boolean flagPendiente) {
        this.numSolicitudCambio = numSolicitudCambio;
        this.idUsuario = idUsuario;
        this.token = token;
        this.fechaSolictudCambio = fechaSolictudCambio;
        this.fechaExpiracionSolicitudCambio = fechaExpiracionSolicitudCambio;
        this.flagPendiente = flagPendiente;
    }

    public Long getNumSolicitudCambio() {
        return numSolicitudCambio;
    }

    public void setNumSolicitudCambio(Long numSolicitudCambio) {
        this.numSolicitudCambio = numSolicitudCambio;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getFechaSolictudCambio() {
        return fechaSolictudCambio;
    }

    public void setFechaSolictudCambio(Date fechaSolictudCambio) {
        this.fechaSolictudCambio = fechaSolictudCambio;
    }

    public Date getFechaExpiracionSolicitudCambio() {
        return fechaExpiracionSolicitudCambio;
    }

    public void setFechaExpiracionSolicitudCambio(Date fechaExpiracionSolicitudCambio) {
        this.fechaExpiracionSolicitudCambio = fechaExpiracionSolicitudCambio;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitudCambio != null ? numSolicitudCambio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudesCambioContrasena)) {
            return false;
        }
        TbSolicitudesCambioContrasena other = (TbSolicitudesCambioContrasena) object;
        if ((this.numSolicitudCambio == null && other.numSolicitudCambio != null) || (this.numSolicitudCambio != null && !this.numSolicitudCambio.equals(other.numSolicitudCambio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbSolicitudesCambioContrasena[ numSolicitudCambio=" + numSolicitudCambio + " ]";
    }
    
}
