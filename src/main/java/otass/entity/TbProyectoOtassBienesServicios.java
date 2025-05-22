/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_bienes_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findAll", query = "SELECT t FROM TbProyectoOtassBienesServicios t"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByIdBienServicio", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.idBienServicio = :idBienServicio"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByTotalMetaFisica", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.totalMetaFisica = :totalMetaFisica"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByTotalMetaFinanciera", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.totalMetaFinanciera = :totalMetaFinanciera"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByTotalDiasPlazo", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.totalDiasPlazo = :totalDiasPlazo"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProyectoOtassBienesServicios.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassBienesServicios t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbProyectoOtassBienesServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_bien_servicio")
    private Long idBienServicio;
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "des_provincia")
    private String desProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "des_distrito")
    private String desDistrito;    
    @Column(name = "id_tipo_bien_servicio_t")
    private Integer idTipoBienServicioT;
    @Column(name = "des_tipo_bien_servicio_t")
    private String desTipoBienServicioT;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "total_entregable")
    private Integer totalEntregable;
    @Column(name = "total_meta_fisica")
    private Integer totalMetaFisica;
    @Column(name = "id_unidad_medida_meta_fisica_t")
    private Integer idUnidadMedidaMetaFisicaT;
    @Column(name = "des_unidad_medida_meta_fisica_t")
    private String desUnidadMedidaMetaFisicaT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "total_meta_financiera")
    private BigDecimal totalMetaFinanciera;
    @Column(name = "total_dias_plazo")
    private Integer totalDiasPlazo;
    @Column(name = "nombre_archivo_legajo")
    private String nombreArchivoLegajo;
    @Column(name = "url_archivo_legajo")
    private String urlArchivoLegajo;
    @Basic(optional = true) 
    @Column(name = "flag_vacante")
    private Boolean flagVacante;        
    @Basic(optional = true)
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;        
    @Column(name = "fecha_cambia_flag_habilitado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambiaFlagHabilitado;    
    @Column(name = "id_usuario_cambia_flag_habilitado")
    private Boolean idUsuarioCambiaFlagHabilitado;
    @Column(name = "observacion_cambia_flag_habilitado")
    private String observacionCambiaFlagHabilitado;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private TbProyectoOtass tbProyectoOtass;  
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassBienesServicios")
    private Collection<TbProyectoOtassBienesServiciosDetalle> tbProyectoOtassBienesServiciosDetalleCollection;

    public TbProyectoOtassBienesServicios() {
    }

    public TbProyectoOtassBienesServicios(Long idBienServicio) {
        this.idBienServicio = idBienServicio;
    }

    public TbProyectoOtassBienesServicios(Long idBienServicio, Date fechaRegistro, String idUsuarioRegistro) {
        this.idBienServicio = idBienServicio;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdBienServicio() {
        return idBienServicio;
    }

    public void setIdBienServicio(Long idBienServicio) {
        this.idBienServicio = idBienServicio;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }   

    public Integer getIdTipoBienServicioT() {
        return idTipoBienServicioT;
    }

    public void setIdTipoBienServicioT(Integer idTipoBienServicioT) {
        this.idTipoBienServicioT = idTipoBienServicioT;
    }

    public String getDesTipoBienServicioT() {
        return desTipoBienServicioT;
    }

    public void setDesTipoBienServicioT(String desTipoBienServicioT) {
        this.desTipoBienServicioT = desTipoBienServicioT;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTotalEntregable() {
        return totalEntregable;
    }

    public void setTotalEntregable(Integer totalEntregable) {
        this.totalEntregable = totalEntregable;
    }
    
    public Integer getTotalMetaFisica() {
        return totalMetaFisica;
    }

    public void setTotalMetaFisica(Integer totalMetaFisica) {
        this.totalMetaFisica = totalMetaFisica;
    }

    public Integer getIdUnidadMedidaMetaFisicaT() {
        return idUnidadMedidaMetaFisicaT;
    }

    public void setIdUnidadMedidaMetaFisicaT(Integer idUnidadMedidaMetaFisicaT) {
        this.idUnidadMedidaMetaFisicaT = idUnidadMedidaMetaFisicaT;
    }

    public String getDesUnidadMedidaMetaFisicaT() {
        return desUnidadMedidaMetaFisicaT;
    }

    public void setDesUnidadMedidaMetaFisicaT(String desUnidadMedidaMetaFisicaT) {
        this.desUnidadMedidaMetaFisicaT = desUnidadMedidaMetaFisicaT;
    }
    
    public BigDecimal getTotalMetaFinanciera() {
        return totalMetaFinanciera;
    }

    public void setTotalMetaFinanciera(BigDecimal totalMetaFinanciera) {
        this.totalMetaFinanciera = totalMetaFinanciera;
    }

    public Integer getTotalDiasPlazo() {
        return totalDiasPlazo;
    }

    public void setTotalDiasPlazo(Integer totalDiasPlazo) {
        this.totalDiasPlazo = totalDiasPlazo;
    }

    public String getNombreArchivoLegajo() {
        return nombreArchivoLegajo;
    }

    public void setNombreArchivoLegajo(String nombreArchivoLegajo) {
        this.nombreArchivoLegajo = nombreArchivoLegajo;
    }

    public String getUrlArchivoLegajo() {
        return urlArchivoLegajo;
    }

    public void setUrlArchivoLegajo(String urlArchivoLegajo) {
        this.urlArchivoLegajo = urlArchivoLegajo;
    }

    public Boolean getFlagVacante() {
        return flagVacante;
    }

    public void setFlagVacante(Boolean flagVacante) {
        this.flagVacante = flagVacante;
    }
    
    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Date getFechaCambiaFlagHabilitado() {
        return fechaCambiaFlagHabilitado;
    }

    public void setFechaCambiaFlagHabilitado(Date fechaCambiaFlagHabilitado) {
        this.fechaCambiaFlagHabilitado = fechaCambiaFlagHabilitado;
    }

    public Boolean getIdUsuarioCambiaFlagHabilitado() {
        return idUsuarioCambiaFlagHabilitado;
    }

    public void setIdUsuarioCambiaFlagHabilitado(Boolean idUsuarioCambiaFlagHabilitado) {
        this.idUsuarioCambiaFlagHabilitado = idUsuarioCambiaFlagHabilitado;
    }

    public String getObservacionCambiaFlagHabilitado() {
        return observacionCambiaFlagHabilitado;
    }

    public void setObservacionCambiaFlagHabilitado(String observacionCambiaFlagHabilitado) {
        this.observacionCambiaFlagHabilitado = observacionCambiaFlagHabilitado;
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

    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    @XmlTransient
    public Collection<TbProyectoOtassBienesServiciosDetalle> getTbProyectoOtassBienesServiciosDetalleCollection() {
        return tbProyectoOtassBienesServiciosDetalleCollection;
    }

    public void setTbProyectoOtassBienesServiciosDetalleCollection(Collection<TbProyectoOtassBienesServiciosDetalle> tbProyectoOtassBienesServiciosDetalleCollection) {
        this.tbProyectoOtassBienesServiciosDetalleCollection = tbProyectoOtassBienesServiciosDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBienServicio != null ? idBienServicio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassBienesServicios)) {
            return false;
        }
        TbProyectoOtassBienesServicios other = (TbProyectoOtassBienesServicios) object;
        if ((this.idBienServicio == null && other.idBienServicio != null) || (this.idBienServicio != null && !this.idBienServicio.equals(other.idBienServicio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProyectoOtassBienesServicios[ idBienServicio=" + idBienServicio + " ]";
    }
    
}
