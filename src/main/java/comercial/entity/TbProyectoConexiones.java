/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Administrador
 */
@Entity
@Table(name = "tb_proyecto_conexiones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoConexiones.findAll", query = "SELECT t FROM TbProyectoConexiones t"),
    @NamedQuery(name = "TbProyectoConexiones.findByIdCorrProyectoConexiones", query = "SELECT t FROM TbProyectoConexiones t WHERE t.idCorrProyectoConexiones = :idCorrProyectoConexiones"),
    @NamedQuery(name = "TbProyectoConexiones.findByIdOrigenConexionFisicaT", query = "SELECT t FROM TbProyectoConexiones t WHERE t.idOrigenConexionFisicaT = :idOrigenConexionFisicaT"),
    @NamedQuery(name = "TbProyectoConexiones.findByNombreProyecto", query = "SELECT t FROM TbProyectoConexiones t WHERE t.nombreProyecto = :nombreProyecto"),
    @NamedQuery(name = "TbProyectoConexiones.findByIdTipoServicioT", query = "SELECT t FROM TbProyectoConexiones t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbProyectoConexiones.findByFechaInicio", query = "SELECT t FROM TbProyectoConexiones t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbProyectoConexiones.findByFechaFin", query = "SELECT t FROM TbProyectoConexiones t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbProyectoConexiones.findByCostoConexionAgua", query = "SELECT t FROM TbProyectoConexiones t WHERE t.costoConexionAgua = :costoConexionAgua"),
    @NamedQuery(name = "TbProyectoConexiones.findByCostoConexionDesague", query = "SELECT t FROM TbProyectoConexiones t WHERE t.costoConexionDesague = :costoConexionDesague")})
public class TbProyectoConexiones implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_proyecto_conexiones")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbProyectoConexiones")
    @SequenceGenerator(name="myGeneradorTbProyectoConexiones", sequenceName="se_corr_tb_proyecto_conexiones",allocationSize=1)
    private Long idCorrProyectoConexiones;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_origen_conexion_fisica_t")
    private String idOrigenConexionFisicaT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "nombre_proyecto")
    private String nombreProyecto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "costo_conexion_agua")
    private BigDecimal costoConexionAgua;
    @Basic(optional = false)
    @NotNull
    @Column(name = "costo_conexion_desague")
    private BigDecimal costoConexionDesague;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @OneToMany(mappedBy = "tbProyectoConexionesAgua")
    private Collection<TbPredio> tbPredioCollectionAgua;
    @OneToMany(mappedBy = "tbProyectoConexionesDesague")
    private Collection<TbPredio> tbPredioCollectionDesague;

    public TbProyectoConexiones() {
    }

    public TbProyectoConexiones(Long idCorrProyectoConexiones) {
        this.idCorrProyectoConexiones = idCorrProyectoConexiones;
    }

    public TbProyectoConexiones(Long idCorrProyectoConexiones, String idOrigenConexionFisicaT, String nombreProyecto, String idTipoServicioT, Date fechaInicio, Date fechaFin, BigDecimal costoConexionAgua, BigDecimal costoConexionDesague, Integer idProvincia, Integer idDistrito, Collection<TbPredio> tbPredioCollectionAgua, Collection<TbPredio> tbPredioCollectionDesague) {
        this.idCorrProyectoConexiones = idCorrProyectoConexiones;
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
        this.nombreProyecto = nombreProyecto;
        this.idTipoServicioT = idTipoServicioT;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costoConexionAgua = costoConexionAgua;
        this.costoConexionDesague = costoConexionDesague;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.tbPredioCollectionAgua = tbPredioCollectionAgua;
        this.tbPredioCollectionDesague = tbPredioCollectionDesague;
    }

    public Long getIdCorrProyectoConexiones() {
        return idCorrProyectoConexiones;
    }

    public void setIdCorrProyectoConexiones(Long idCorrProyectoConexiones) {
        this.idCorrProyectoConexiones = idCorrProyectoConexiones;
    }

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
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

    public BigDecimal getCostoConexionAgua() {
        return costoConexionAgua;
    }

    public void setCostoConexionAgua(BigDecimal costoConexionAgua) {
        this.costoConexionAgua = costoConexionAgua;
    }

    public BigDecimal getCostoConexionDesague() {
        return costoConexionDesague;
    }

    public void setCostoConexionDesague(BigDecimal costoConexionDesague) {
        this.costoConexionDesague = costoConexionDesague;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    @XmlTransient
    public Collection<TbPredio> getTbPredioCollectionAgua() {
        return tbPredioCollectionAgua;
    }

    public void setTbPredioCollectionAgua(Collection<TbPredio> tbPredioCollectionAgua) {
        this.tbPredioCollectionAgua = tbPredioCollectionAgua;
    }
    
    @XmlTransient
    public Collection<TbPredio> getTbPredioCollectionDesague() {
        return tbPredioCollectionDesague;
    }

    public void setTbPredioCollectionDesague(Collection<TbPredio> tbPredioCollectionDesague) {
        this.tbPredioCollectionDesague = tbPredioCollectionDesague;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrProyectoConexiones != null ? idCorrProyectoConexiones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoConexiones)) {
            return false;
        }
        TbProyectoConexiones other = (TbProyectoConexiones) object;
        if ((this.idCorrProyectoConexiones == null && other.idCorrProyectoConexiones != null) || (this.idCorrProyectoConexiones != null && !this.idCorrProyectoConexiones.equals(other.idCorrProyectoConexiones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgeco.entity.TbProyectoConexiones[ idCorrProyectoConexiones=" + idCorrProyectoConexiones + " ]";
    }
    
}
