/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_bienes_servicios_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findAll", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByIdBienServicioDetalle", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.idBienServicioDetalle = :idBienServicioDetalle"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByIdTipoDocumentoT", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByDesTipoDocumentoT", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.desTipoDocumentoT = :desTipoDocumentoT"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByNumDocumento", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.numDocumento = :numDocumento"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByNombreProveedor", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.nombreProveedor = :nombreProveedor"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByNumOrdenCompraServicio", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.numOrdenCompraServicio = :numOrdenCompraServicio"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByEntregable", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.entregable = :entregable"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByIdTipoEntregableT", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.idTipoEntregableT = :idTipoEntregableT"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByDesTipoEntregableT", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.desTipoEntregableT = :desTipoEntregableT"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByMetaFisica", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.metaFisica = :metaFisica"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByMetaFinanciera", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.metaFinanciera = :metaFinanciera"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByDiasPlazo", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.diasPlazo = :diasPlazo"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByFechaPlazo", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.fechaPlazo = :fechaPlazo"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByFechaInicio", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByFechaFin", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProyectoOtassBienesServiciosDetalle.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassBienesServiciosDetalle t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbProyectoOtassBienesServiciosDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_bien_servicio_detalle")
    private Long idBienServicioDetalle;
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "id_tipo_documento_t")
    private Integer idTipoDocumentoT;
    @Column(name = "des_tipo_documento_t")
    private String desTipoDocumentoT;
    @Column(name = "num_documento")
    private String numDocumento;
    @Column(name = "nombre_proveedor")
    private String nombreProveedor;
    @Column(name = "num_orden_compra_servicio")
    private String numOrdenCompraServicio;
    @Column(name = "entregable")
    private Integer entregable;
    @Column(name = "id_tipo_entregable_t")
    private Short idTipoEntregableT;
    @Column(name = "des_tipo_entregable_t")
    private String desTipoEntregableT;
    @Column(name = "meta_fisica")
    private Integer metaFisica;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "meta_financiera")
    private BigDecimal metaFinanciera;
    @Column(name = "meta_financiera_ejecutada")
    private BigDecimal metaFinancieraEjecutada;
    @Column(name = "fecha_meta_financiera_ejecutada")
    @Temporal(TemporalType.DATE)
    private Date fechaMetaFinancieraEjecutada;
    @Column(name = "dias_plazo")
    private Integer diasPlazo;
    @Column(name = "fecha_plazo")
    @Temporal(TemporalType.DATE)
    private Date fechaPlazo;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;
    @JoinColumn(name = "id_documento_sustento", referencedColumnName = "id_documento_sustento")
    @ManyToOne
    private TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento;
    @JoinColumn(name = "id_bien_servicio", referencedColumnName = "id_bien_servicio")
    @ManyToOne(optional = false)
    private TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios;

    public TbProyectoOtassBienesServiciosDetalle() {
    }

    public TbProyectoOtassBienesServiciosDetalle(Long idBienServicioDetalle) {
        this.idBienServicioDetalle = idBienServicioDetalle;
    }

    public TbProyectoOtassBienesServiciosDetalle(Long idBienServicioDetalle, Date fechaRegistro, String idUsuarioRegistro) {
        this.idBienServicioDetalle = idBienServicioDetalle;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdBienServicioDetalle() {
        return idBienServicioDetalle;
    }

    public void setIdBienServicioDetalle(Long idBienServicioDetalle) {
        this.idBienServicioDetalle = idBienServicioDetalle;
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

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }
    
    public Integer getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(Integer idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getDesTipoDocumentoT() {
        return desTipoDocumentoT;
    }

    public void setDesTipoDocumentoT(String desTipoDocumentoT) {
        this.desTipoDocumentoT = desTipoDocumentoT;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public String getNumOrdenCompraServicio() {
        return numOrdenCompraServicio;
    }

    public void setNumOrdenCompraServicio(String numOrdenCompraServicio) {
        this.numOrdenCompraServicio = numOrdenCompraServicio;
    }

    public Integer getEntregable() {
        return entregable;
    }

    public void setEntregable(Integer entregable) {
        this.entregable = entregable;
    }

    public Short getIdTipoEntregableT() {
        return idTipoEntregableT;
    }

    public void setIdTipoEntregableT(Short idTipoEntregableT) {
        this.idTipoEntregableT = idTipoEntregableT;
    }

    public String getDesTipoEntregableT() {
        return desTipoEntregableT;
    }

    public void setDesTipoEntregableT(String desTipoEntregableT) {
        this.desTipoEntregableT = desTipoEntregableT;
    }

    public Integer getMetaFisica() {
        return metaFisica;
    }

    public void setMetaFisica(Integer metaFisica) {
        this.metaFisica = metaFisica;
    }

    public BigDecimal getMetaFinanciera() {
        return metaFinanciera;
    }

    public void setMetaFinanciera(BigDecimal metaFinanciera) {
        this.metaFinanciera = metaFinanciera;
    }

    public BigDecimal getMetaFinancieraEjecutada() {
        return metaFinancieraEjecutada;
    }

    public void setMetaFinancieraEjecutada(BigDecimal metaFinancieraEjecutada) {
        this.metaFinancieraEjecutada = metaFinancieraEjecutada;
    }
    
    public Integer getDiasPlazo() {
        return diasPlazo;
    }

    public void setDiasPlazo(Integer diasPlazo) {
        this.diasPlazo = diasPlazo;
    }

    public Date getFechaMetaFinancieraEjecutada() {
        return fechaMetaFinancieraEjecutada;
    }

    public void setFechaMetaFinancieraEjecutada(Date fechaMetaFinancieraEjecutada) {
        this.fechaMetaFinancieraEjecutada = fechaMetaFinancieraEjecutada;
    }
    
    public Date getFechaPlazo() {
        return fechaPlazo;
    }

    public void setFechaPlazo(Date fechaPlazo) {
        this.fechaPlazo = fechaPlazo;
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

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    public TbProyectoOtassDocumentoSustento getTbProyectoOtassDocumentoSustento() {
        return tbProyectoOtassDocumentoSustento;
    }

    public void setTbProyectoOtassDocumentoSustento(TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento) {
        this.tbProyectoOtassDocumentoSustento = tbProyectoOtassDocumentoSustento;
    }

    public TbProyectoOtassBienesServicios getTbProyectoOtassBienesServicios() {
        return tbProyectoOtassBienesServicios;
    }

    public void setTbProyectoOtassBienesServicios(TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios) {
        this.tbProyectoOtassBienesServicios = tbProyectoOtassBienesServicios;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBienServicioDetalle != null ? idBienServicioDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassBienesServiciosDetalle)) {
            return false;
        }
        TbProyectoOtassBienesServiciosDetalle other = (TbProyectoOtassBienesServiciosDetalle) object;
        if ((this.idBienServicioDetalle == null && other.idBienServicioDetalle != null) || (this.idBienServicioDetalle != null && !this.idBienServicioDetalle.equals(other.idBienServicioDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassBienesServiciosDetalle{" + "idBienServicioDetalle=" + idBienServicioDetalle + ", nombreProyectoOtass=" + nombreProyectoOtass + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idTipoDocumentoT=" + idTipoDocumentoT + ", desTipoDocumentoT=" + desTipoDocumentoT + ", numDocumento=" + numDocumento + ", nombreProveedor=" + nombreProveedor + ", numOrdenCompraServicio=" + numOrdenCompraServicio + ", entregable=" + entregable + ", idTipoEntregableT=" + idTipoEntregableT + ", desTipoEntregableT=" + desTipoEntregableT + ", metaFisica=" + metaFisica + ", metaFinanciera=" + metaFinanciera + ", metaFinancieraEjecutada=" + metaFinancieraEjecutada + ", fechaMetaFinancieraEjecutada=" + fechaMetaFinancieraEjecutada + ", diasPlazo=" + diasPlazo + ", fechaPlazo=" + fechaPlazo + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaRegistro=" + fechaRegistro + '}';
    }
}
