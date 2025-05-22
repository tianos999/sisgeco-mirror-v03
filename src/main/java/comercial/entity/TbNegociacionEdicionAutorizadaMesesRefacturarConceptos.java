/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_negociacion_edicion_autorizada_meses_refacturar_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturarConceptos.findAll", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturarConceptos t"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturarConceptos.findByIdCorrNegociacionEdicionAutorizadaMesesRefacturarConcept", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturarConceptos t WHERE t.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos = :idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturarConceptos.findByNuevoMontoCargado", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturarConceptos t WHERE t.nuevoMontoCargado = :nuevoMontoCargado")})
public class TbNegociacionEdicionAutorizadaMesesRefacturarConceptos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_negociacion_edicion_autorizada_meses_refacturar_conceptos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbNegociacionEdicionAutorizadaMesesRefacturarConceptos")
    @SequenceGenerator(name="myGeneradorTbNegociacionEdicionAutorizadaMesesRefacturarConceptos", sequenceName="se_negociacion_edicion_autorizada_meses_refacturar_conceptos",allocationSize=1)
    private Long idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "nuevo_monto_cargado")
    private BigDecimal nuevoMontoCargado;
    @JoinColumn(name = "id_corr_recibo_facturacion_cargos", referencedColumnName = "id_corr_recibo_facturacion_cargos")
    @ManyToOne(optional = false)
    private TbReciboFacturacionCargos tbReciboFacturacionCargos;
    @JoinColumn(name = "id_corr_negociacion_edicion_autorizada_meses_refacturar", referencedColumnName = "id_corr_negociacion_edicion_autorizada_meses_refacturar")
    @ManyToOne(optional = false)
    private TbNegociacionEdicionAutorizadaMesesRefacturar tbNegociacionEdicionAutorizadaMesesRefacturar;

    public TbNegociacionEdicionAutorizadaMesesRefacturarConceptos() {
    }

    public TbNegociacionEdicionAutorizadaMesesRefacturarConceptos(Long idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos = idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos;
    }

    public TbNegociacionEdicionAutorizadaMesesRefacturarConceptos(Long idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos, BigDecimal nuevoMontoCargado) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos = idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos;
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public Long getIdCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos() {
        return idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos;
    }

    public void setIdCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos(Long idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos = idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos;
    }

    public BigDecimal getNuevoMontoCargado() {
        return nuevoMontoCargado;
    }

    public void setNuevoMontoCargado(BigDecimal nuevoMontoCargado) {
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public TbReciboFacturacionCargos getTbReciboFacturacionCargos() {
        return tbReciboFacturacionCargos;
    }

    public void setTbReciboFacturacionCargos(TbReciboFacturacionCargos tbReciboFacturacionCargos) {
        this.tbReciboFacturacionCargos = tbReciboFacturacionCargos;
    }

    public TbNegociacionEdicionAutorizadaMesesRefacturar getTbNegociacionEdicionAutorizadaMesesRefacturar() {
        return tbNegociacionEdicionAutorizadaMesesRefacturar;
    }

    public void setTbNegociacionEdicionAutorizadaMesesRefacturar(TbNegociacionEdicionAutorizadaMesesRefacturar tbNegociacionEdicionAutorizadaMesesRefacturar) {
        this.tbNegociacionEdicionAutorizadaMesesRefacturar = tbNegociacionEdicionAutorizadaMesesRefacturar;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos != null ? idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNegociacionEdicionAutorizadaMesesRefacturarConceptos)) {
            return false;
        }
        TbNegociacionEdicionAutorizadaMesesRefacturarConceptos other = (TbNegociacionEdicionAutorizadaMesesRefacturarConceptos) object;
        if ((this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos == null && other.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos != null) || (this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos != null && !this.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos.equals(other.idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades3.TbNegociacionEdicionAutorizadaMesesRefacturarConceptos[ idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos=" + idCorrNegociacionEdicionAutorizadaMesesRefacturarConceptos + " ]";
    }
    
}

