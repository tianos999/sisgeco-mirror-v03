/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlTransient;
import sisgeco.seguridad.enumeracion.TipoUsuario;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_usuario")
@NamedQueries({
    @NamedQuery(name = "TbUsuario.findAll", query = "SELECT t FROM TbUsuario t"),
    @NamedQuery(name = "TbUsuario.findByIdUsuario", query = "SELECT t FROM TbUsuario t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbUsuario.findByFlagHabilitado", query = "SELECT t FROM TbUsuario t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbUsuario.findByIdTipoUsuario", query = "SELECT t FROM TbUsuario t WHERE t.idTipoUsuario = :idTipoUsuario"),
    @NamedQuery(name = "TbUsuario.findByApellidoPaterno", query = "SELECT t FROM TbUsuario t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbUsuario.findByApellidoMaterno", query = "SELECT t FROM TbUsuario t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbUsuario.findByNombres", query = "SELECT t FROM TbUsuario t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbUsuario.findByNombreEntidad", query = "SELECT t FROM TbUsuario t WHERE t.nombreEntidad = :nombreEntidad"),
    @NamedQuery(name = "TbUsuario.findByContrasena", query = "SELECT t FROM TbUsuario t WHERE t.contrasena = :contrasena"),
    @NamedQuery(name = "TbUsuario.findByFechaCreacion", query = "SELECT t FROM TbUsuario t WHERE t.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "TbUsuario.findByFlagSesionIniciada", query = "SELECT t FROM TbUsuario t WHERE t.flagSesionIniciada = :flagSesionIniciada"),
    @NamedQuery(name = "TbUsuario.findByEmail", query = "SELECT t FROM TbUsuario t WHERE t.email = :email"),
    @NamedQuery(name = "TbUsuario.findByTelefonoCelular", query = "SELECT t FROM TbUsuario t WHERE t.telefonoCelular = :telefonoCelular"),
    @NamedQuery(name = "TbUsuario.findByTelefonoFijo", query = "SELECT t FROM TbUsuario t WHERE t.telefonoFijo = :telefonoFijo"),
    @NamedQuery(name = "TbUsuario.findByIdSupervisor", query = "SELECT t FROM TbUsuario t WHERE t.idSupervisor = :idSupervisor")})
public class TbUsuario implements Serializable, UserDetails {

    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_creacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUsuario")
    private Collection<TbUsuarioZonal> tbUsuarioZonalCollection;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_usuario")
    private int idTipoUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 110)
    @Column(name = "nombre_entidad")
    private String nombreEntidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 40)
    @Column(name = "contrasena")
    private String contrasena;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_sesion_iniciada")
    private boolean flagSesionIniciada;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Correo electrónico no válido")//if the field contains email address consider using this annotation to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "email")
    private String email;
    @Size(min = 1, max = 100)
    @Column(name = "jsessionid")
    private String jsessionid;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "telefono_celular")
    private String telefonoCelular;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "telefono_fijo")
    private String telefonoFijo;
    @Size(min = 8, max = 8)
    @Column(name = "id_supervisor")
    private String idSupervisor;
    @Column(name = "id_usuario_creacion")
    private String idUsuarioCreacion;
    @Column(name = "ip_host_permitido")
    private String ipHostPermitido;
    @Column(name = "nombre_host_permitido")
    private String nombreHostPermitido;
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "id_usuario_alta")
    private String idUsuarioAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Column(name = "id_usuario_baja")
    private String idUsuarioBaja;
    @Column(name = "id_tipo_service_t")
    private String idTipoServiceT;
    @Transient
    private List<GrantedAuthority> perfiles;

    public TbUsuario() {
    }

    public TbUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public TbUsuario(String idUsuario, boolean flagHabilitado, int idTipoUsuario, String apellidoPaterno, String apellidoMaterno, String nombres, String nombreEntidad, String contrasena, Date fechaCreacion, boolean flagSesionIniciada, String email, String telefonoCelular, String telefonoFijo) {
        this.idUsuario = idUsuario;
        this.flagHabilitado = flagHabilitado;
        this.idTipoUsuario = idTipoUsuario;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nombres = nombres;
        this.nombreEntidad = nombreEntidad;
        this.contrasena = contrasena;
        this.fechaCreacion = fechaCreacion;
        this.flagSesionIniciada = flagSesionIniciada;
        this.email = email;
        this.telefonoCelular = telefonoCelular;
        this.telefonoFijo = telefonoFijo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public int getIdTipoUsuario() {
        return idTipoUsuario;
    }

    public void setIdTipoUsuario(int idTipoUsuario) {
        this.idTipoUsuario = idTipoUsuario;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getNombreEntidad() {
        return nombreEntidad;
    }

    public void setNombreEntidad(String nombreEntidad) {
        this.nombreEntidad = nombreEntidad;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public boolean getFlagSesionIniciada() {
        return flagSesionIniciada;
    }

    public void setFlagSesionIniciada(boolean flagSesionIniciada) {
        this.flagSesionIniciada = flagSesionIniciada;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }
    
    public String getIdUsuarioCreacion() {
        return idUsuarioCreacion;
    }

    public void setIdUsuarioCreacion(String idUsuarioCreacion) {
        this.idUsuarioCreacion = idUsuarioCreacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuario != null ? idUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuario)) {
            return false;
        }
        TbUsuario other = (TbUsuario) object;
        if ((this.idUsuario == null && other.idUsuario != null) || (this.idUsuario != null && !this.idUsuario.equals(other.idUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbUsuario[ idUsuario=" + idUsuario + ", nombres=" + getNombreCalculado() + " ]";
    }

    @XmlTransient
    public Collection<TbUsuarioZonal> getTbUsuarioZonalCollection() {
        return tbUsuarioZonalCollection;
    }

    public void setTbUsuarioZonalCollection(Collection<TbUsuarioZonal> tbUsuarioZonalCollection) {
        this.tbUsuarioZonalCollection = tbUsuarioZonalCollection;
    }

    public String getNombreCalculado() {
        if (idTipoUsuario == TipoUsuario.ENTIDAD_EXTERNA.getIdEntero()) {
            return getNombreEntidad();
        } else {
            return new StringBuilder(getApellidoPaterno()).append(" ").append(getApellidoMaterno()).append(" ").append(getNombres()).toString();
        }
    }
    
    public String getNombreCompleto() {
        if (idTipoUsuario == TipoUsuario.ENTIDAD_EXTERNA.getIdEntero()) {
            return getNombreEntidad();
        } else {
            return new StringBuilder(getNombres()).append(" ").append(getApellidoPaterno()).append(" ").append(getApellidoMaterno()).toString();
        }
    }

    @Override
    public String getPassword() {
        return contrasena;
    }

    @Override
    public String getUsername() {
        return idUsuario;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return flagHabilitado;
    }

    public void setJsessionid(String jsessionid) {
        this.jsessionid = jsessionid;
    }

    public String getJsessionid() {
        return jsessionid;
    }

    public String getIdSupervisor() {
        return idSupervisor;
    }

    public void setIdSupervisor(String idSupervisor) {
        this.idSupervisor = idSupervisor;
    }

    public String getIpHostPermitido() {
        return ipHostPermitido;
    }

    public void setIpHostPermitido(String ipHostPermitido) {
        this.ipHostPermitido = ipHostPermitido;
    }

    public String getNombreHostPermitido() {
        return nombreHostPermitido;
    }

    public void setNombreHostPermitido(String nombreHostPermitido) {
        this.nombreHostPermitido = nombreHostPermitido;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public String getIdUsuarioAlta() {
        return idUsuarioAlta;
    }

    public void setIdUsuarioAlta(String idUsuarioAlta) {
        this.idUsuarioAlta = idUsuarioAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getIdUsuarioBaja() {
        return idUsuarioBaja;
    }

    public void setIdUsuarioBaja(String idUsuarioBaja) {
        this.idUsuarioBaja = idUsuarioBaja;
    }
    
    public String getIdTipoServiceT() {
        return idTipoServiceT;
    }

    public void setIdTipoServiceT(String idTipoServiceT) {
        this.idTipoServiceT = idTipoServiceT;
    }
    @SuppressWarnings("unchecked")
    public void setPerfiles(List<? extends GrantedAuthority> perfiles) {
        this.perfiles = (List<GrantedAuthority>) perfiles;
    }

    @Override
    public Collection<GrantedAuthority> getAuthorities() {
        return perfiles;
    }
}
