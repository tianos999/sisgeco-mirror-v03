/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import jakarta.persistence.Basic;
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
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_tasa_municipal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTasaMunicipal.findAll", query = "SELECT t FROM TbTasaMunicipal t"),
    @NamedQuery(name = "TbTasaMunicipal.findByIdCorrTasaMunicipal", query = "SELECT t FROM TbTasaMunicipal t WHERE t.idCorrTasaMunicipal = :idCorrTasaMunicipal"),
    @NamedQuery(name = "TbTasaMunicipal.findByIdProvincia", query = "SELECT t FROM TbTasaMunicipal t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbTasaMunicipal.findByIdDistrito", query = "SELECT t FROM TbTasaMunicipal t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbTasaMunicipal.findByDescripcion", query = "SELECT t FROM TbTasaMunicipal t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbTasaMunicipal.findByPrecio", query = "SELECT t FROM TbTasaMunicipal t WHERE t.precio = :precio"),
    @NamedQuery(name = "TbTasaMunicipal.findByFlagHabilitado", query = "SELECT t FROM TbTasaMunicipal t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbTasaMunicipal.findByIdUsuarioRegistro", query = "SELECT t FROM TbTasaMunicipal t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbTasaMunicipal.findByFechaRegistro", query = "SELECT t FROM TbTasaMunicipal t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbTasaMunicipal.findByIdUsuarioBaja", query = "SELECT t FROM TbTasaMunicipal t WHERE t.idUsuarioBaja = :idUsuarioBaja"),
    @NamedQuery(name = "TbTasaMunicipal.findByFechaBaja", query = "SELECT t FROM TbTasaMunicipal t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbTasaMunicipal.findByMotivoBaja", query = "SELECT t FROM TbTasaMunicipal t WHERE t.motivoBaja = :motivoBaja")})
public class TbTasaMunicipal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tasa_municipal")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbTasaMunicipal")
    @SequenceGenerator(name = "myGeneradorTbTasaMunicipal", sequenceName = "tb_tasa_municipal_id_corr_tasa_municipal_seq", allocationSize = 1)
    private Long idCorrTasaMunicipal;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Size(max = 1024)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "precio")
    private BigDecimal precio;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 8)
    @Column(name = "id_usuario_baja")
    private String idUsuarioBaja;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Size(max = 1024)
    @Column(name = "motivo_baja")
    private String motivoBaja;
    @OneToMany(mappedBy = "idCorrTasaMunicipal")
    private List<TbTasaMunicipalHistorico> tbTasaMunicipalHistoricoList;

    public TbTasaMunicipal() {
    }

    public TbTasaMunicipal(Long idCorrTasaMunicipal) {
        this.idCorrTasaMunicipal = idCorrTasaMunicipal;
    }

    public Long getIdCorrTasaMunicipal() {
        return idCorrTasaMunicipal;
    }

    public void setIdCorrTasaMunicipal(Long idCorrTasaMunicipal) {
        this.idCorrTasaMunicipal = idCorrTasaMunicipal;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioBaja() {
        return idUsuarioBaja;
    }

    public void setIdUsuarioBaja(String idUsuarioBaja) {
        this.idUsuarioBaja = idUsuarioBaja;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getMotivoBaja() {
        return motivoBaja;
    }

    public void setMotivoBaja(String motivoBaja) {
        this.motivoBaja = motivoBaja;
    }

    @XmlTransient
    @JsonIgnore
    public List<TbTasaMunicipalHistorico> getTbTasaMunicipalHistoricoList() {
        return tbTasaMunicipalHistoricoList;
    }

    public void setTbTasaMunicipalHistoricoList(List<TbTasaMunicipalHistorico> tbTasaMunicipalHistoricoList) {
        this.tbTasaMunicipalHistoricoList = tbTasaMunicipalHistoricoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTasaMunicipal != null ? idCorrTasaMunicipal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTasaMunicipal)) {
            return false;
        }
        TbTasaMunicipal other = (TbTasaMunicipal) object;
        if ((this.idCorrTasaMunicipal == null && other.idCorrTasaMunicipal != null) || (this.idCorrTasaMunicipal != null && !this.idCorrTasaMunicipal.equals(other.idCorrTasaMunicipal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "contabilidad.entity.TbTasaMunicipal[ idCorrTasaMunicipal=" + idCorrTasaMunicipal + " ]";
    }
    
}
