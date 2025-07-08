/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import java.util.Date;

import org.springframework.security.core.GrantedAuthority;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_detalle_usuario_rol")
@NamedQueries({
    @NamedQuery(name = "TbDetalleUsuarioRol.findAll", query = "SELECT t FROM TbDetalleUsuarioRol t"),
    @NamedQuery(name = "TbDetalleUsuarioRol.findByNumDetalleUsuarioRol", query = "SELECT t FROM TbDetalleUsuarioRol t WHERE t.numDetalleUsuarioRol = :numDetalleUsuarioRol"),
    @NamedQuery(name = "TbDetalleUsuarioRol.findByIdUsuario", query = "SELECT t FROM TbDetalleUsuarioRol t WHERE t.idUsuario.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbDetalleUsuarioRol.findByFechaAsignacion", query = "SELECT t FROM TbDetalleUsuarioRol t WHERE t.fechaAsignacion = :fechaAsignacion")})
public class TbDetalleUsuarioRol implements Serializable, GrantedAuthority {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull    
    @Column(name = "num_detalle_usuario_rol")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDetalleUsuarioRol")
    @SequenceGenerator(name="myGeneradorTbDetalleUsuarioRol", sequenceName="tb_detalle_usuario_rol_num_detalle_usuario_rol_seq",allocationSize=1)
    private Long numDetalleUsuarioRol;
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    @ManyToOne(optional = false)
    private TbUsuario idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_asignacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAsignacion;
    @Column(name = "id_usuario_grant_access")
    private String idUsuarioGrantAccess;
    @JoinColumn(name = "num_rol", referencedColumnName = "num_rol")
    @ManyToOne(optional = false)
    private TbRoles tbRoles;

    public TbDetalleUsuarioRol() {
    }

    public TbDetalleUsuarioRol(Long numDetalleUsuarioRol) {
        this.numDetalleUsuarioRol = numDetalleUsuarioRol;
    }

    public TbDetalleUsuarioRol(Long numDetalleUsuarioRol, Date fechaAsignacion) {
        this.numDetalleUsuarioRol = numDetalleUsuarioRol;
//        this.idUsuario = idUsuario;
        this.fechaAsignacion = fechaAsignacion;
    }

    public Long getNumDetalleUsuarioRol() {
        return numDetalleUsuarioRol;
    }

    public void setNumDetalleUsuarioRol(Long numDetalleUsuarioRol) {
        this.numDetalleUsuarioRol = numDetalleUsuarioRol;
    }

    public TbUsuario getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(TbUsuario idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(Date fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
    
    public String getIdUsuarioGrantAccess() {
        return idUsuarioGrantAccess;
    }

    public void setIdUsuarioGrantAccess(String idUsuarioGrantAccess) {
        this.idUsuarioGrantAccess = idUsuarioGrantAccess;
    }
    
    public TbRoles getTbRoles() {
        return tbRoles;
    }

    public void setTbRoles(TbRoles tbRoles) {
        this.tbRoles = tbRoles;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDetalleUsuarioRol != null ? numDetalleUsuarioRol.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetalleUsuarioRol)) {
            return false;
        }
        TbDetalleUsuarioRol other = (TbDetalleUsuarioRol) object;
        if ((this.numDetalleUsuarioRol == null && other.numDetalleUsuarioRol != null) || (this.numDetalleUsuarioRol != null && !this.numDetalleUsuarioRol.equals(other.numDetalleUsuarioRol))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbDetalleUsuarioRol[ numDetalleUsuarioRol=" + numDetalleUsuarioRol + " ]";
    }

    @Override
    public String getAuthority() {
        return this.tbRoles.getIdSpringSecurity();
    }
}
