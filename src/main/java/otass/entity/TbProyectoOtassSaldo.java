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
@Table(name = "tb_proyecto_otass_saldo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassSaldo.findAll", query = "SELECT t FROM TbProyectoOtassSaldo t"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByIdSaldo", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.idSaldo = :idSaldo"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByNombreProyectoOtass", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.nombreProyectoOtass = :nombreProyectoOtass"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByDescripcion", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByTotalMetaFisica", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.totalMetaFisica = :totalMetaFisica"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByIdUnidadMedidaMetaFisicaT", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.idUnidadMedidaMetaFisicaT = :idUnidadMedidaMetaFisicaT"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByDesUnidadMedidaMetaFisicaT", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.desUnidadMedidaMetaFisicaT = :desUnidadMedidaMetaFisicaT"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByTotalMetaFinanciera", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.totalMetaFinanciera = :totalMetaFinanciera"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByFlagHabilitado", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByFechaCambiaFlagHabilitado", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.fechaCambiaFlagHabilitado = :fechaCambiaFlagHabilitado"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByIdUsuarioCambiaFlagHabilitado", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.idUsuarioCambiaFlagHabilitado = :idUsuarioCambiaFlagHabilitado"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByObservacionCambiaFlagHabilitado", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.observacionCambiaFlagHabilitado = :observacionCambiaFlagHabilitado"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProyectoOtassSaldo.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassSaldo t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbProyectoOtassSaldo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id   
    @Basic(optional = false)
    @Column(name = "id_saldo")
    private Long idSaldo;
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
    
    @Column(name = "id_tipo_saldo_t")
    private Integer idTipoSaldoT;
    @Column(name = "des_tipo_saldo_t")
    private String desTipoSaldoT;
    
    @Column(name = "id_tipo_personal_t")
    private Integer idTipoPersonalT;
    @Column(name = "des_tipo_personal_t")
    private String desTipoPersonalT;
    
    @Column(name = "id_tipo_bien_servicio_t")
    private Integer idTipoBienServicioT;
    @Column(name = "des_tipo_bien_servicio_t")
    private String desTipoBienServicioT;
    
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "total_meta_fisica")
    private Integer totalMetaFisica;
    @Column(name = "id_unidad_medida_meta_fisica_t")
    private Integer idUnidadMedidaMetaFisicaT;
    @Column(name = "des_unidad_medida_meta_fisica_t")
    private String desUnidadMedidaMetaFisicaT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "total_meta_financiera")
    private BigDecimal totalMetaFinanciera;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Column(name = "fecha_cambia_flag_habilitado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambiaFlagHabilitado;
    @Column(name = "id_usuario_cambia_flag_habilitado")
    private String idUsuarioCambiaFlagHabilitado;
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
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;

    public TbProyectoOtassSaldo() {
    }

    public TbProyectoOtassSaldo(Long idSaldo) {
        this.idSaldo = idSaldo;
    }

    public TbProyectoOtassSaldo(Long idSaldo, String nombreProyectoOtass, Date fechaRegistro, String idUsuarioRegistro) {
        this.idSaldo = idSaldo;
        this.nombreProyectoOtass = nombreProyectoOtass;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdSaldo() {
        return idSaldo;
    }

    public void setIdSaldo(Long idSaldo) {
        this.idSaldo = idSaldo;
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
    
    public Integer getIdTipoSaldoT() {
        return idTipoSaldoT;
    }

    public void setIdTipoSaldoT(Integer idTipoSaldoT) {
        this.idTipoSaldoT = idTipoSaldoT;
    }

    public String getDesTipoSaldoT() {
        return desTipoSaldoT;
    }

    public void setDesTipoSaldoT(String desTipoSaldoT) {
        this.desTipoSaldoT = desTipoSaldoT;
    }

    public Integer getIdTipoPersonalT() {
        return idTipoPersonalT;
    }

    public void setIdTipoPersonalT(Integer idTipoPersonalT) {
        this.idTipoPersonalT = idTipoPersonalT;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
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

    public String getIdUsuarioCambiaFlagHabilitado() {
        return idUsuarioCambiaFlagHabilitado;
    }

    public void setIdUsuarioCambiaFlagHabilitado(String idUsuarioCambiaFlagHabilitado) {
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSaldo != null ? idSaldo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassSaldo)) {
            return false;
        }
        TbProyectoOtassSaldo other = (TbProyectoOtassSaldo) object;
        if ((this.idSaldo == null && other.idSaldo != null) || (this.idSaldo != null && !this.idSaldo.equals(other.idSaldo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassSaldo{" + "idSaldo=" + idSaldo + ", nombreProyectoOtass=" + nombreProyectoOtass + ", idTipoSaldoT=" + idTipoSaldoT + ", desTipoSaldoT=" + desTipoSaldoT + ", idTipoPersonalT=" + idTipoPersonalT + ", desTipoPersonalT=" + desTipoPersonalT + ", idTipoBienServicioT=" + idTipoBienServicioT + ", desTipoBienServicioT=" + desTipoBienServicioT + ", descripcion=" + descripcion + ", totalMetaFisica=" + totalMetaFisica + ", idUnidadMedidaMetaFisicaT=" + idUnidadMedidaMetaFisicaT + ", desUnidadMedidaMetaFisicaT=" + desUnidadMedidaMetaFisicaT + ", totalMetaFinanciera=" + totalMetaFinanciera + ", flagHabilitado=" + flagHabilitado + ", idUsuarioCambiaFlagHabilitado=" + idUsuarioCambiaFlagHabilitado + ", observacionCambiaFlagHabilitado=" + observacionCambiaFlagHabilitado + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }
}
