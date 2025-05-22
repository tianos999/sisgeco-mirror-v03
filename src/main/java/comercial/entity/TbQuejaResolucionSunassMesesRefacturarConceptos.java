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
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_resolucion_sunass_meses_refacturar_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturarConceptos.findAll", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturarConceptos t"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturarConceptos.findByIdCorrQuejaResolucionSunassMesesRefacturarConceptos", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturarConceptos t WHERE t.idCorrQuejaResolucionSunassMesesRefacturarConceptos = :idCorrQuejaResolucionSunassMesesRefacturarConceptos"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturarConceptos.findByNuevoMontoCargado", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturarConceptos t WHERE t.nuevoMontoCargado = :nuevoMontoCargado")})
public class TbQuejaResolucionSunassMesesRefacturarConceptos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja_resolucion_sunass_meses_refacturar_conceptos")
    private Long idCorrQuejaResolucionSunassMesesRefacturarConceptos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "nuevo_monto_cargado")
    private BigDecimal nuevoMontoCargado;
    @JoinColumn(name = "id_corr_queja_resolucion_sunass_meses_refacturar", referencedColumnName = "id_corr_queja_resolucion_sunass_meses_refacturar")
    @ManyToOne(optional = false)
    private TbQuejaResolucionSunassMesesRefacturar tbQuejaResolucionSunassMesesRefacturar;
    @JoinColumn(name = "id_corr_recibo_facturacion_cargos", referencedColumnName = "id_corr_recibo_facturacion_cargos")
    @ManyToOne(optional = false)
    private TbReciboFacturacionCargos tbReciboFacturacionCargos;

    public TbQuejaResolucionSunassMesesRefacturarConceptos() {
    }

    public TbQuejaResolucionSunassMesesRefacturarConceptos(Long idCorrQuejaResolucionSunassMesesRefacturarConceptos) {
        this.idCorrQuejaResolucionSunassMesesRefacturarConceptos = idCorrQuejaResolucionSunassMesesRefacturarConceptos;
    }

    public TbQuejaResolucionSunassMesesRefacturarConceptos(Long idCorrQuejaResolucionSunassMesesRefacturarConceptos, BigDecimal nuevoMontoCargado) {
        this.idCorrQuejaResolucionSunassMesesRefacturarConceptos = idCorrQuejaResolucionSunassMesesRefacturarConceptos;
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public Long getIdCorrQuejaResolucionSunassMesesRefacturarConceptos() {
        return idCorrQuejaResolucionSunassMesesRefacturarConceptos;
    }

    public void setIdCorrQuejaResolucionSunassMesesRefacturarConceptos(Long idCorrQuejaResolucionSunassMesesRefacturarConceptos) {
        this.idCorrQuejaResolucionSunassMesesRefacturarConceptos = idCorrQuejaResolucionSunassMesesRefacturarConceptos;
    }
    
    public BigDecimal getNuevoMontoCargado() {
        return nuevoMontoCargado;
    }

    public void setNuevoMontoCargado(BigDecimal nuevoMontoCargado) {
        this.nuevoMontoCargado = nuevoMontoCargado;
    }    

    public TbQuejaResolucionSunassMesesRefacturar getTbQuejaResolucionSunassMesesRefacturar() {
        return tbQuejaResolucionSunassMesesRefacturar;
    }

    public void setTbQuejaResolucionSunassMesesRefacturar(TbQuejaResolucionSunassMesesRefacturar tbQuejaResolucionSunassMesesRefacturar) {
        this.tbQuejaResolucionSunassMesesRefacturar = tbQuejaResolucionSunassMesesRefacturar;
    }

    public TbReciboFacturacionCargos getTbReciboFacturacionCargos() {
        return tbReciboFacturacionCargos;
    }

    public void setTbReciboFacturacionCargos(TbReciboFacturacionCargos tbReciboFacturacionCargos) {
        this.tbReciboFacturacionCargos = tbReciboFacturacionCargos;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrQuejaResolucionSunassMesesRefacturarConceptos != null ? idCorrQuejaResolucionSunassMesesRefacturarConceptos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaResolucionSunassMesesRefacturarConceptos)) {
            return false;
        }
        TbQuejaResolucionSunassMesesRefacturarConceptos other = (TbQuejaResolucionSunassMesesRefacturarConceptos) object;
        if ((this.idCorrQuejaResolucionSunassMesesRefacturarConceptos == null && other.idCorrQuejaResolucionSunassMesesRefacturarConceptos != null) || (this.idCorrQuejaResolucionSunassMesesRefacturarConceptos != null && !this.idCorrQuejaResolucionSunassMesesRefacturarConceptos.equals(other.idCorrQuejaResolucionSunassMesesRefacturarConceptos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaResolucionSunassMesesRefacturarConceptos[ idCorrQuejaResolucionSunassMesesRefacturarConceptos=" + idCorrQuejaResolucionSunassMesesRefacturarConceptos + " ]";
    }
    
}
