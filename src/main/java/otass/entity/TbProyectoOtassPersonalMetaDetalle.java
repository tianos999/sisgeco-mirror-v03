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
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_personal_meta_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findAll", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByIdMetaDetalle", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.idMetaDetalle = :idMetaDetalle"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByIdTipoEntregableT", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.idTipoEntregableT = :idTipoEntregableT"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByDesTipoEntregableT", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.desTipoEntregableT = :desTipoEntregableT"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByMetaFisica", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.metaFisica = :metaFisica"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByMetaFinanciera", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.metaFinanciera = :metaFinanciera"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByDiasPlazo", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.diasPlazo = :diasPlazo"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByFechaPlazo", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.fechaPlazo = :fechaPlazo"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProyectoOtassPersonalMetaDetalle.findByIdMeta", query = "SELECT t FROM TbProyectoOtassPersonalMetaDetalle t WHERE t.tbProyectoOtassPersonalMeta.idMeta = :idMeta")})
public class TbProyectoOtassPersonalMetaDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_meta_detalle")
    private Long idMetaDetalle; 
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "entregable")    
    private Integer entregable;
    @Column(name = "id_tipo_entregable_t")
    private Short idTipoEntregableT;
    @Column(name = "des_tipo_entregable_t")
    private String desTipoEntregableT;
    @Column(name = "meta_fisica")
    private Integer metaFisica;
    @Column(name = "meta_financiera")
    private BigDecimal metaFinanciera;
    @Column(name = "meta_financiera_ejecutada")
    private BigDecimal metaFinancieraEjecutada;
    @Column(name = "fecha_meta_financiera_ejecutada")
    @Temporal(TemporalType.DATE)
    private Date fechaMetaFinancieraEjecutada;
//    @Basic(optional = false)
    @Column(name = "dias_plazo")
    private Integer diasPlazo;
//    @Basic(optional = false)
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
    @JoinColumn(name = "id_meta", referencedColumnName = "id_meta")
    @ManyToOne(optional = true)
    private TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta;
    @JoinColumn(name = "id_documento_sustento", referencedColumnName = "id_documento_sustento")
    @OneToOne
    private TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento;

    public TbProyectoOtassPersonalMetaDetalle() {
    }

    public TbProyectoOtassPersonalMetaDetalle(Long idMetaDetalle) {
        this.idMetaDetalle = idMetaDetalle;
    }

    public Long getIdMetaDetalle() {
        return idMetaDetalle;
    }

    public void setIdMetaDetalle(Long idMetaDetalle) {
        this.idMetaDetalle = idMetaDetalle;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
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

    public Date getFechaMetaFinancieraEjecutada() {
        return fechaMetaFinancieraEjecutada;
    }

    public void setFechaMetaFinancieraEjecutada(Date fechaMetaFinancieraEjecutada) {
        this.fechaMetaFinancieraEjecutada = fechaMetaFinancieraEjecutada;
    }
    
    public Integer getDiasPlazo() {
        return diasPlazo;
    }

    public void setDiasPlazo(Integer diasPlazo) {
        this.diasPlazo = diasPlazo;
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
    
    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    public TbProyectoOtassPersonalMeta getTbProyectoOtassPersonalMeta() {
        return tbProyectoOtassPersonalMeta;
    }

    public void setTbProyectoOtassPersonalMeta(TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta) {
        this.tbProyectoOtassPersonalMeta = tbProyectoOtassPersonalMeta;
    }

    public TbProyectoOtassDocumentoSustento getTbProyectoOtassDocumentoSustento() {
        return tbProyectoOtassDocumentoSustento;
    }

    public void setTbProyectoOtassDocumentoSustento(TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento) {
        this.tbProyectoOtassDocumentoSustento = tbProyectoOtassDocumentoSustento;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMetaDetalle != null ? idMetaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPersonalMetaDetalle)) {
            return false;
        }
        TbProyectoOtassPersonalMetaDetalle other = (TbProyectoOtassPersonalMetaDetalle) object;
        if ((this.idMetaDetalle == null && other.idMetaDetalle != null) || (this.idMetaDetalle != null && !this.idMetaDetalle.equals(other.idMetaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPersonalMetaDetalle{" + "idMetaDetalle=" + idMetaDetalle + ", nombreProyectoOtass=" + nombreProyectoOtass + ", entregable=" + entregable + ", idTipoEntregableT=" + idTipoEntregableT + ", desTipoEntregableT=" + desTipoEntregableT + ", metaFisica=" + metaFisica + ", metaFinanciera=" + metaFinanciera + ", metaFinancieraEjecutada=" + metaFinancieraEjecutada + ", fechaMetaFinancieraEjecutada=" + fechaMetaFinancieraEjecutada + ", diasPlazo=" + diasPlazo + ", fechaPlazo=" + fechaPlazo + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }
    
}
