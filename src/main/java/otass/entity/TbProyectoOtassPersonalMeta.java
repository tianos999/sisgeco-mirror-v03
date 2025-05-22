/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
@Table(name = "tb_proyecto_otass_personal_meta")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findAll", query = "SELECT t FROM TbProyectoOtassPersonalMeta t"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByIdMeta", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.idMeta = :idMeta"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByIdPersona", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.idPersona = :idPersona"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByNombreCompleto", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.nombreCompleto = :nombreCompleto"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByTotalMetaFisica", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.totalMetaFisica = :totalMetaFisica"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByTotalMetaFinanciera", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.totalMetaFinanciera = :totalMetaFinanciera"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbProyectoOtassPersonalMeta.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassPersonalMeta t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbProyectoOtassPersonalMeta implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_meta")
    private Long idMeta;
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Basic(optional = false)
    @Column(name = "id_persona")
    private String idPersona;
    @Basic(optional = false)
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "total_entregable")
    private Integer totalEntregable;    
    @Basic(optional = true)
    @Column(name = "total_meta_fisica")
    private int totalMetaFisica;  
    @Basic(optional = true)
    @Column(name = "total_meta_financiera", columnDefinition="Decimal(14,2) default '0.00'")
    private BigDecimal totalMetaFinanciera;
    @Column(name = "total_dias_plazo")
    private BigDecimal totalDiasPlazo;        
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
    @JoinColumn(name = "id_proyecto_otass_personal", referencedColumnName = "id_proyecto_otass_personal")
    @ManyToOne(optional = false)
    private TbProyectoOtassPersonal tbProyectoOtassPersonal;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPersonalMeta")
    private Collection<TbProyectoOtassPersonalMetaDetalle> tbProyectoOtassPersonalMetaDetalleCollection;

    public TbProyectoOtassPersonalMeta() {
    }

    public TbProyectoOtassPersonalMeta(Long idMeta) {
        this.idMeta = idMeta;
    }

    public Long getIdMeta() {
        return idMeta;
    }

    public void setIdMeta(Long idMeta) {
        this.idMeta = idMeta;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }
    
    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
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

    public BigDecimal getTotalMetaFinanciera() {
        return totalMetaFinanciera;
    }

    public void setTotalMetaFinanciera(BigDecimal totalMetaFinanciera) {
        this.totalMetaFinanciera = totalMetaFinanciera;
    }

    public BigDecimal getTotalDiasPlazo() {
        return totalDiasPlazo;
    }

    public void setTotalDiasPlazo(BigDecimal totalDiasPlazo) {
        this.totalDiasPlazo = totalDiasPlazo;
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
    
    public TbProyectoOtassPersonal getTbProyectoOtassPersonal() {
        return tbProyectoOtassPersonal;
    }

    public void setTbProyectoOtassPersonal(TbProyectoOtassPersonal tbProyectoOtassPersonal) {
        this.tbProyectoOtassPersonal = tbProyectoOtassPersonal;
    }
    
    @XmlTransient
    public Collection<TbProyectoOtassPersonalMetaDetalle> getTbProyectoOtassPersonalMetaDetalleCollection() {
        return tbProyectoOtassPersonalMetaDetalleCollection;
    }

    public void setTbProyectoOtassPersonalMetaDetalleCollection(Collection<TbProyectoOtassPersonalMetaDetalle> tbProyectoOtassPersonalMetaDetalleCollection) {
        this.tbProyectoOtassPersonalMetaDetalleCollection = tbProyectoOtassPersonalMetaDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMeta != null ? idMeta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPersonalMeta)) {
            return false;
        }
        TbProyectoOtassPersonalMeta other = (TbProyectoOtassPersonalMeta) object;
        if ((this.idMeta == null && other.idMeta != null) || (this.idMeta != null && !this.idMeta.equals(other.idMeta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPersonalMeta{" + "idMeta=" + idMeta + ", nombreProyectoOtass=" + nombreProyectoOtass + ", idPersona=" + idPersona + ", nombreCompleto=" + nombreCompleto + ", totalEntregable=" + totalEntregable + ", totalMetaFisica=" + totalMetaFisica + ", totalMetaFinanciera=" + totalMetaFinanciera + ", totalDiasPlazo=" + totalDiasPlazo + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }
    
}
