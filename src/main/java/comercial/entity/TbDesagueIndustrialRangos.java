/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_desague_industrial_rangos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDesagueIndustrialRangos.findAll", query = "SELECT t FROM TbDesagueIndustrialRangos t"),
    @NamedQuery(name = "TbDesagueIndustrialRangos.findByIdCorrDesagueIndustrialRangos", query = "SELECT t FROM TbDesagueIndustrialRangos t WHERE t.idCorrDesagueIndustrialRangos = :idCorrDesagueIndustrialRangos"),
    @NamedQuery(name = "TbDesagueIndustrialRangos.findByRangoMin", query = "SELECT t FROM TbDesagueIndustrialRangos t WHERE t.rangoMin = :rangoMin"),
    @NamedQuery(name = "TbDesagueIndustrialRangos.findByRangoMax", query = "SELECT t FROM TbDesagueIndustrialRangos t WHERE t.rangoMax = :rangoMax"),
    @NamedQuery(name = "TbDesagueIndustrialRangos.findByLimitePagoAdicional", query = "SELECT t FROM TbDesagueIndustrialRangos t WHERE t.limitePagoAdicional = :limitePagoAdicional"),
    @NamedQuery(name = "TbDesagueIndustrialRangos.findByFactorAjuste", query = "SELECT t FROM TbDesagueIndustrialRangos t WHERE t.factorAjuste = :factorAjuste")})
public class TbDesagueIndustrialRangos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDesagueIndustrialRangos")
    @SequenceGenerator(name = "myGeneradorTbDesagueIndustrialRangos", sequenceName = "tb_desague_industrial_rangos_id_corr_desague_industrial_ran_seq", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_desague_industrial_rangos")
    private Long idCorrDesagueIndustrialRangos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "rango_min")
    private BigDecimal rangoMin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "rango_max")
    private BigDecimal rangoMax;
    @Basic(optional = false)
    @NotNull
    @Column(name = "limite_pago_adicional")
    private BigDecimal limitePagoAdicional;
    @Basic(optional = false)
    @NotNull
    @Column(name = "factor_ajuste")
    private BigDecimal factorAjuste;
    @Basic(optional = false)
    @Column(name = "nombre_rango")
    private String nombreRango;
    @JoinColumn(name = "id_corr_desague_industrial", referencedColumnName = "id_corr_desague_industrial")
    @ManyToOne(optional = false)
    private TbDesagueIndustrial tbDesagueIndustrial;

    public TbDesagueIndustrialRangos() {
    }

    public TbDesagueIndustrialRangos(Long idCorrDesagueIndustrialRangos) {
        this.idCorrDesagueIndustrialRangos = idCorrDesagueIndustrialRangos;
    }

    public TbDesagueIndustrialRangos(Long idCorrDesagueIndustrialRangos, BigDecimal rangoMin, BigDecimal rangoMax, BigDecimal limitePagoAdicional, BigDecimal factorAjuste) {
        this.idCorrDesagueIndustrialRangos = idCorrDesagueIndustrialRangos;
        this.rangoMin = rangoMin;
        this.rangoMax = rangoMax;
        this.limitePagoAdicional = limitePagoAdicional;
        this.factorAjuste = factorAjuste;
    }

    public Long getIdCorrDesagueIndustrialRangos() {
        return idCorrDesagueIndustrialRangos;
    }

    public void setIdCorrDesagueIndustrialRangos(Long idCorrDesagueIndustrialRangos) {
        this.idCorrDesagueIndustrialRangos = idCorrDesagueIndustrialRangos;
    }

    public BigDecimal getRangoMin() {
        return rangoMin;
    }

    public void setRangoMin(BigDecimal rangoMin) {
        this.rangoMin = rangoMin;
    }

    public BigDecimal getRangoMax() {
        return rangoMax;
    }

    public void setRangoMax(BigDecimal rangoMax) {
        this.rangoMax = rangoMax;
    }

    public BigDecimal getLimitePagoAdicional() {
        return limitePagoAdicional;
    }

    public void setLimitePagoAdicional(BigDecimal limitePagoAdicional) {
        this.limitePagoAdicional = limitePagoAdicional;
    }

    public BigDecimal getFactorAjuste() {
        return factorAjuste;
    }

    public void setFactorAjuste(BigDecimal factorAjuste) {
        this.factorAjuste = factorAjuste;
    }
    
    public String getNombreRango() {
        return nombreRango;
    }

    public void setNombreRango(String nombreRango) {
        this.nombreRango = nombreRango;
    }
    
    public TbDesagueIndustrial getTbDesagueIndustrial() {
        return tbDesagueIndustrial;
    }

    public void setTbDesagueIndustrial(TbDesagueIndustrial tbDesagueIndustrial) {
        this.tbDesagueIndustrial = tbDesagueIndustrial;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDesagueIndustrialRangos != null ? idCorrDesagueIndustrialRangos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDesagueIndustrialRangos)) {
            return false;
        }
        TbDesagueIndustrialRangos other = (TbDesagueIndustrialRangos) object;
        if ((this.idCorrDesagueIndustrialRangos == null && other.idCorrDesagueIndustrialRangos != null) || (this.idCorrDesagueIndustrialRangos != null && !this.idCorrDesagueIndustrialRangos.equals(other.idCorrDesagueIndustrialRangos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "AX.TbDesagueIndustrialRangos[ idCorrDesagueIndustrialRangos=" + idCorrDesagueIndustrialRangos + " ]";
    }
    
}
