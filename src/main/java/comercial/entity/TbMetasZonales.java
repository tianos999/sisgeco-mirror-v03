/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Matrix
 */
@Entity
@Table(name = "tb_metas_zonales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMetasZonales.findAll", query = "SELECT t FROM TbMetasZonales t"),
    @NamedQuery(name = "TbMetasZonales.findByIdCorrMetaZonal", query = "SELECT t FROM TbMetasZonales t WHERE t.idCorrMetaZonal = :idCorrMetaZonal"),
    @NamedQuery(name = "TbMetasZonales.findByPeriodoAnio", query = "SELECT t FROM TbMetasZonales t WHERE t.periodoAnio = :periodoAnio"),
    @NamedQuery(name = "TbMetasZonales.findByPeriodoMes", query = "SELECT t FROM TbMetasZonales t WHERE t.periodoMes = :periodoMes"),
    @NamedQuery(name = "TbMetasZonales.findByMetaCobranzaPmo", query = "SELECT t FROM TbMetasZonales t WHERE t.metaCobranzaPmo = :metaCobranzaPmo"),
    @NamedQuery(name = "TbMetasZonales.findByMetaCobranzaPlanOperativo", query = "SELECT t FROM TbMetasZonales t WHERE t.metaCobranzaPlanOperativo = :metaCobranzaPlanOperativo")})
public class TbMetasZonales implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMetasZonales")
    @SequenceGenerator(name="myGeneradorTbMetasZonales", sequenceName="tb_metas_zonales_id_corr_meta_zonal_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_meta_zonal")
    private Long idCorrMetaZonal;
    @Basic(optional = false)
    @Column(name = "periodo_anio")
    private int periodoAnio;
    @Basic(optional = false)
    @Column(name = "periodo_mes")
    private int periodoMes;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "meta_cobranza_pmo")
    private BigDecimal metaCobranzaPmo;
    @Basic(optional = false)
    @Column(name = "meta_cobranza_plan_operativo")
    private BigDecimal metaCobranzaPlanOperativo;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "id_corr_zonal", referencedColumnName = "id_corr_zonal")
    @ManyToOne(optional = false)
    private TbZonal tbZonal;

    public TbMetasZonales() {
    }

    public TbMetasZonales(Long idCorrMetaZonal) {
        this.idCorrMetaZonal = idCorrMetaZonal;
    }

    public TbMetasZonales(Long idCorrMetaZonal, int periodoAnio, int periodoMes, BigDecimal metaCobranzaPmo, BigDecimal metaCobranzaPlanOperativo) {
        this.idCorrMetaZonal = idCorrMetaZonal;
        this.periodoAnio = periodoAnio;
        this.periodoMes = periodoMes;
        this.metaCobranzaPmo = metaCobranzaPmo;
        this.metaCobranzaPlanOperativo = metaCobranzaPlanOperativo;
    }

    public Long getIdCorrMetaZonal() {
        return idCorrMetaZonal;
    }

    public void setIdCorrMetaZonal(Long idCorrMetaZonal) {
        this.idCorrMetaZonal = idCorrMetaZonal;
    }

    public int getPeriodoAnio() {
        return periodoAnio;
    }

    public void setPeriodoAnio(int periodoAnio) {
        this.periodoAnio = periodoAnio;
    }

    public int getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(int periodoMes) {
        this.periodoMes = periodoMes;
    }

    public BigDecimal getMetaCobranzaPmo() {
        return metaCobranzaPmo;
    }

    public void setMetaCobranzaPmo(BigDecimal metaCobranzaPmo) {
        this.metaCobranzaPmo = metaCobranzaPmo;
    }

    public BigDecimal getMetaCobranzaPlanOperativo() {
        return metaCobranzaPlanOperativo;
    }

    public void setMetaCobranzaPlanOperativo(BigDecimal metaCobranzaPlanOperativo) {
        this.metaCobranzaPlanOperativo = metaCobranzaPlanOperativo;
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

    public TbZonal getTbZonal() {
        return tbZonal;
    }

    public void setTbZonal(TbZonal tbZonal) {
        this.tbZonal = tbZonal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrMetaZonal != null ? idCorrMetaZonal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMetasZonales)) {
            return false;
        }
        TbMetasZonales other = (TbMetasZonales) object;
        if ((this.idCorrMetaZonal == null && other.idCorrMetaZonal != null) || (this.idCorrMetaZonal != null && !this.idCorrMetaZonal.equals(other.idCorrMetaZonal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbMetasZonales[ idCorrMetaZonal=" + idCorrMetaZonal + " ]";
    }
    
}
