/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_programa_mantenimiento_obras")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaMantenimientoObras.findAll", query = "SELECT t FROM TbProgramaMantenimientoObras t"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdCorrProgramaMantenimientoObras", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idCorrProgramaMantenimientoObras = :idCorrProgramaMantenimientoObras"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdProvincia", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdDistrito", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByNombrePrograma", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.nombrePrograma = :nombrePrograma"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByDireccion", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdEstadoProgramaMantenimientoObrasT", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idEstadoProgramaMantenimientoObrasT = :idEstadoProgramaMantenimientoObrasT"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdTipoProgramaT", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idTipoProgramaT = :idTipoProgramaT"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByFechaInicio", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByFechaFin", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByFechaRegistro", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByIdUsuarioRegistro", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbProgramaMantenimientoObras.findByNombreUsuarioRegistro", query = "SELECT t FROM TbProgramaMantenimientoObras t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro")})
public class TbProgramaMantenimientoObras implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProgramaMantenimientoObras")
    @SequenceGenerator(name = "myGeneradorTbProgramaMantenimientoObras", sequenceName = "se_programa_mantenimiento_obras", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_programa_mantenimiento_obras")
    private Long idCorrProgramaMantenimientoObras;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "id_provincia")
    private String idProvincia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "id_distrito")
    private String idDistrito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "nombre_programa")
    private String nombrePrograma;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "direccion")
    private String direccion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "id_estado_programa_mantenimiento_obras_t")
    private String idEstadoProgramaMantenimientoObrasT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "id_tipo_programa_t")
    private String idTipoProgramaT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Basic(optional = true)
    @Column(name = "consecuencias")
    private String consecuencias;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCorrProgramaMantenimientoObras")
    private Collection<TbProgramaMantenimientoObrasActividades> tbProgramaMantenimientoObrasActividadesCollection;

    public TbProgramaMantenimientoObras() {
    }

    public TbProgramaMantenimientoObras(Long idCorrProgramaMantenimientoObras) {
        this.idCorrProgramaMantenimientoObras = idCorrProgramaMantenimientoObras;
    }

    public TbProgramaMantenimientoObras(Long idCorrProgramaMantenimientoObras, String idProvincia, String idDistrito, String nombrePrograma, String direccion, String idEstadoProgramaMantenimientoObrasT, String idTipoProgramaT, Date fechaInicio, Date fechaFin, Date fechaRegistro, String idUsuarioRegistro, String nombreUsuarioRegistro,String consecuencias) {
        this.idCorrProgramaMantenimientoObras = idCorrProgramaMantenimientoObras;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.nombrePrograma = nombrePrograma;
        this.direccion = direccion;
        this.idEstadoProgramaMantenimientoObrasT = idEstadoProgramaMantenimientoObrasT;
        this.idTipoProgramaT = idTipoProgramaT;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
        this.consecuencias = consecuencias;
    }

    public Long getIdCorrProgramaMantenimientoObras() {
        return idCorrProgramaMantenimientoObras;
    }

    public void setIdCorrProgramaMantenimientoObras(Long idCorrProgramaMantenimientoObras) {
        this.idCorrProgramaMantenimientoObras = idCorrProgramaMantenimientoObras;
    }

    public String getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(String idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(String idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getNombrePrograma() {
        return nombrePrograma;
    }

    public void setNombrePrograma(String nombrePrograma) {
        this.nombrePrograma = nombrePrograma;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getIdEstadoProgramaMantenimientoObrasT() {
        return idEstadoProgramaMantenimientoObrasT;
    }

    public void setIdEstadoProgramaMantenimientoObrasT(String idEstadoProgramaMantenimientoObrasT) {
        this.idEstadoProgramaMantenimientoObrasT = idEstadoProgramaMantenimientoObrasT;
    }

    public String getIdTipoProgramaT() {
        return idTipoProgramaT;
    }

    public void setIdTipoProgramaT(String idTipoProgramaT) {
        this.idTipoProgramaT = idTipoProgramaT;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public String getConsecuencias() {
        return consecuencias;
    }

    public void setConsecuencias(String consecuencias) {
        this.consecuencias = consecuencias;
    }

    @XmlTransient
    @JsonIgnore
    public Collection<TbProgramaMantenimientoObrasActividades> getTbProgramaMantenimientoObrasActividadesCollection() {
        return tbProgramaMantenimientoObrasActividadesCollection;
    }

    public void setTbProgramaMantenimientoObrasActividadesCollection(Collection<TbProgramaMantenimientoObrasActividades> tbProgramaMantenimientoObrasActividadesCollection) {
        this.tbProgramaMantenimientoObrasActividadesCollection = tbProgramaMantenimientoObrasActividadesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrProgramaMantenimientoObras != null ? idCorrProgramaMantenimientoObras.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProgramaMantenimientoObras)) {
            return false;
        }
        TbProgramaMantenimientoObras other = (TbProgramaMantenimientoObras) object;
        if ((this.idCorrProgramaMantenimientoObras == null && other.idCorrProgramaMantenimientoObras != null) || (this.idCorrProgramaMantenimientoObras != null && !this.idCorrProgramaMantenimientoObras.equals(other.idCorrProgramaMantenimientoObras))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProgramaMantenimientoObras[ idCorrProgramaMantenimientoObras=" + idCorrProgramaMantenimientoObras + " ]";
    }
    
}
