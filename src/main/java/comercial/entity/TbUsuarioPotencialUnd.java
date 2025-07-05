/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_usuario_potencial_und")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioPotencialUnd.findAll", query = "SELECT t FROM TbUsuarioPotencialUnd t"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idCorrUsuarioPotencialUnd = :idCorrUsuarioPotencialUnd"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByZonal", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.zonal = :zonal"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByLocalidad", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.localidad = :localidad"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdProvincia", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdDistrito", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByProvincia", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.provincia = :provincia"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByDistrito", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.distrito = :distrito"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByNumInscripcion", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByNumUnidadUso", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.numUnidadUso = :numUnidadUso"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByProrrateo", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.prorrateo = :prorrateo"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdCategoria", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByDescripcionCategoria", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.descripcionCategoria = :descripcionCategoria"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByCodCiiu", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.codCiiu = :codCiiu"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByDescripcionCiiu", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.descripcionCiiu = :descripcionCiiu"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findBySituacionAgua", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.situacionAgua = :situacionAgua"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findBySituacionDesague", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.situacionDesague = :situacionDesague"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByNombreComercial", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.nombreComercial = :nombreComercial"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByTipoNegocio", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.tipoNegocio = :tipoNegocio"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByVolumenPromedio", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.volumenPromedio = :volumenPromedio"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByFechaRegistro", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdEstadoUsuaPotencialT", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idEstadoUsuaPotencialT = :idEstadoUsuaPotencialT"),
    @NamedQuery(name = "TbUsuarioPotencialUnd.findByIdUsuarioRegistro", query = "SELECT t FROM TbUsuarioPotencialUnd t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbUsuarioPotencialUnd implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_usuario_potencial_und")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUsuarioPotencialUnd")
    @SequenceGenerator(name="myGeneradorTbUsuarioPotencialUnd", sequenceName="tb_usuario_potencial_und_id_corr_usuario_potencial_und_seq",allocationSize=1)
    private Long idCorrUsuarioPotencialUnd;
    @Size(max = 200)
    @Column(name = "zonal")
    private String zonal;
    @Size(max = 100)
    @Column(name = "localidad")
    private String localidad;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Size(max = 100)
    @Column(name = "provincia")
    private String provincia;
    @Size(max = 100)
    @Column(name = "distrito")
    private String distrito;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "num_unidad_uso")
    private Long numUnidadUso;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "prorrateo")
    private BigDecimal prorrateo;
    @Column(name = "id_categoria")
    private Integer idCategoria;
    @Size(max = 100)
    @Column(name = "descripcion_categoria")
    private String descripcionCategoria;
    @Size(max = 5)
    @Column(name = "cod_ciiu")
    private String codCiiu;
    @Size(max = 250)
    @Column(name = "descripcion_ciiu")
    private String descripcionCiiu;
    @Size(max = 100)
    @Column(name = "situacion_agua")
    private String situacionAgua;
    @Size(max = 100)
    @Column(name = "situacion_desague")
    private String situacionDesague;
    @Size(max = 200)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Size(max = 150)
    @Column(name = "tipo_negocio")
    private String tipoNegocio;
    @Column(name = "volumen_promedio")
    private Integer volumenPromedio;
    @Column(name = "id_estado_usua_potencial_t")
    private Integer idEstadoUsuaPotencialT;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @OneToMany(mappedBy = "tbUsuarioPotencialUnd")
    private Collection<TbAccion> tbAccionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioPotencialUnd")
    private Collection<TbUsuarioPotencialNotificado> tbUsuarioPotencialNotificadoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioPotencialUnd")
    private Collection<TbUsuarioPotencialInspeccionado> tbUsuarioPotencialInspeccionadoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioPotencialUnd")
    private Collection<TbUsuarioPotencialRegistrado> tbUsuarioPotencialRegistradoCollection;
    @OneToMany(mappedBy = "tbUsuarioPotencialUnd")
    private Collection<TbDesagueIndustrialInspeccion> tbDesagueIndustrialInspeccionCollection;
    
    public TbUsuarioPotencialUnd() {
    }

    public TbUsuarioPotencialUnd(Long idCorrUsuarioPotencialUnd) {
        this.idCorrUsuarioPotencialUnd = idCorrUsuarioPotencialUnd;
    }

    public Long getIdCorrUsuarioPotencialUnd() {
        return idCorrUsuarioPotencialUnd;
    }

    public void setIdCorrUsuarioPotencialUnd(Long idCorrUsuarioPotencialUnd) {
        this.idCorrUsuarioPotencialUnd = idCorrUsuarioPotencialUnd;
    }

    public String getZonal() {
        return zonal;
    }

    public void setZonal(String zonal) {
        this.zonal = zonal;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public BigDecimal getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(BigDecimal prorrateo) {
        this.prorrateo = prorrateo;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }

    public String getSituacionAgua() {
        return situacionAgua;
    }

    public void setSituacionAgua(String situacionAgua) {
        this.situacionAgua = situacionAgua;
    }

    public String getSituacionDesague() {
        return situacionDesague;
    }

    public void setSituacionDesague(String situacionDesague) {
        this.situacionDesague = situacionDesague;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTipoNegocio() {
        return tipoNegocio;
    }

    public void setTipoNegocio(String tipoNegocio) {
        this.tipoNegocio = tipoNegocio;
    }

    public Integer getVolumenPromedio() {
        return volumenPromedio;
    }

    public void setVolumenPromedio(Integer volumenPromedio) {
        this.volumenPromedio = volumenPromedio;
    }

    public Integer getIdEstadoUsuaPotencialT() {
        return idEstadoUsuaPotencialT;
    }

    public void setIdEstadoUsuaPotencialT(Integer idEstadoUsuaPotencialT) {
        this.idEstadoUsuaPotencialT = idEstadoUsuaPotencialT;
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
    
    @XmlTransient
    public Collection<TbAccion> getTbAccionCollection() {
        return tbAccionCollection;
    }

    public void setTbAccionCollection(Collection<TbAccion> tbAccionCollection) {
        this.tbAccionCollection = tbAccionCollection;
    }
    
    @XmlTransient
    public Collection<TbUsuarioPotencialNotificado> getTbUsuarioPotencialNotificadoCollection() {
        return tbUsuarioPotencialNotificadoCollection;
    }

    public void setTbUsuarioPotencialNotificadoCollection(Collection<TbUsuarioPotencialNotificado> tbUsuarioPotencialNotificadoCollection) {
        this.tbUsuarioPotencialNotificadoCollection = tbUsuarioPotencialNotificadoCollection;
    }
    
    @XmlTransient
    public Collection<TbUsuarioPotencialInspeccionado> getTbUsuarioPotencialInspeccionadoCollection() {
        return tbUsuarioPotencialInspeccionadoCollection;
    }

    public void setTbUsuarioPotencialInspeccionadoCollection(Collection<TbUsuarioPotencialInspeccionado> tbUsuarioPotencialInspeccionadoCollection) {
        this.tbUsuarioPotencialInspeccionadoCollection = tbUsuarioPotencialInspeccionadoCollection;
    }
    
    @XmlTransient
    public Collection<TbUsuarioPotencialRegistrado> getTbUsuarioPotencialRegistradoCollection() {
        return tbUsuarioPotencialRegistradoCollection;
    }

    public void setTbUsuarioPotencialRegistradoCollection(Collection<TbUsuarioPotencialRegistrado> tbUsuarioPotencialRegistradoCollection) {
        this.tbUsuarioPotencialRegistradoCollection = tbUsuarioPotencialRegistradoCollection;
    }
    
    @XmlTransient
    public Collection<TbDesagueIndustrialInspeccion> getTbDesagueIndustrialInspeccionCollection() {
        return tbDesagueIndustrialInspeccionCollection;
    }

    public void setTbDesagueIndustrialInspeccionCollection(Collection<TbDesagueIndustrialInspeccion> tbDesagueIndustrialInspeccionCollection) {
        this.tbDesagueIndustrialInspeccionCollection = tbDesagueIndustrialInspeccionCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUsuarioPotencialUnd != null ? idCorrUsuarioPotencialUnd.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioPotencialUnd)) {
            return false;
        }
        TbUsuarioPotencialUnd other = (TbUsuarioPotencialUnd) object;
        if ((this.idCorrUsuarioPotencialUnd == null && other.idCorrUsuarioPotencialUnd != null) || (this.idCorrUsuarioPotencialUnd != null && !this.idCorrUsuarioPotencialUnd.equals(other.idCorrUsuarioPotencialUnd))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUsuarioPotencialUnd[ idCorrUsuarioPotencialUnd=" + idCorrUsuarioPotencialUnd + " ]";
    }
    
}
