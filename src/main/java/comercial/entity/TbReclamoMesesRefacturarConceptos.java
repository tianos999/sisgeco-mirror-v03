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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_reclamo_meses_refacturar_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoMesesRefacturarConceptos.findAll", query = "SELECT t FROM TbReclamoMesesRefacturarConceptos t"),
    @NamedQuery(name = "TbReclamoMesesRefacturarConceptos.findByIdCorrReclamoMesesRefacturarConceptos", query = "SELECT t FROM TbReclamoMesesRefacturarConceptos t WHERE t.idCorrReclamoMesesRefacturarConceptos = :idCorrReclamoMesesRefacturarConceptos"),
    @NamedQuery(name = "TbReclamoMesesRefacturarConceptos.findByNuevoMontoCargado", query = "SELECT t FROM TbReclamoMesesRefacturarConceptos t WHERE t.nuevoMontoCargado = :nuevoMontoCargado")})
public class TbReclamoMesesRefacturarConceptos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_meses_refacturar_conceptos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoMesesRefacturarConceptos")
    @SequenceGenerator(name="myGeneradorTbReclamoMesesRefacturarConceptos", sequenceName="se_reclamo_meses_refacturar_conceptos",allocationSize=1)
    private Long idCorrReclamoMesesRefacturarConceptos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "nuevo_monto_cargado")
    private BigDecimal nuevoMontoCargado;
    @JoinColumn(name = "id_corr_reclamo_meses_refacturar", referencedColumnName = "id_corr_reclamo_meses_refacturar")
    @ManyToOne(optional = false)
    private TbReclamoMesesRefacturar tbReclamoMesesRefacturar;
    @JoinColumn(name = "id_corr_recibo_facturacion_cargos", referencedColumnName = "id_corr_recibo_facturacion_cargos")
    @ManyToOne(optional = false)
    private TbReciboFacturacionCargos tbReciboFacturacionCargos;

    public TbReclamoMesesRefacturarConceptos() {
    }

    public TbReclamoMesesRefacturarConceptos(Long idCorrReclamoMesesRefacturarConceptos) {
        this.idCorrReclamoMesesRefacturarConceptos = idCorrReclamoMesesRefacturarConceptos;
    }

    public TbReclamoMesesRefacturarConceptos(Long idCorrReclamoMesesRefacturarConceptos, BigDecimal nuevoMontoCargado) {
        this.idCorrReclamoMesesRefacturarConceptos = idCorrReclamoMesesRefacturarConceptos;
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public Long getIdCorrReclamoMesesRefacturarConceptos() {
        return idCorrReclamoMesesRefacturarConceptos;
    }

    public void setIdCorrReclamoMesesRefacturarConceptos(Long idCorrReclamoMesesRefacturarConceptos) {
        this.idCorrReclamoMesesRefacturarConceptos = idCorrReclamoMesesRefacturarConceptos;
    }

    public BigDecimal getNuevoMontoCargado() {
        return nuevoMontoCargado;
    }

    public void setNuevoMontoCargado(BigDecimal nuevoMontoCargado) {
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public TbReclamoMesesRefacturar getTbReclamoMesesRefacturar() {
        return tbReclamoMesesRefacturar;
    }

    public void setTbReclamoMesesRefacturar(TbReclamoMesesRefacturar tbReclamoMesesRefacturar) {
        this.tbReclamoMesesRefacturar = tbReclamoMesesRefacturar;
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
        hash += (idCorrReclamoMesesRefacturarConceptos != null ? idCorrReclamoMesesRefacturarConceptos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoMesesRefacturarConceptos)) {
            return false;
        }
        TbReclamoMesesRefacturarConceptos other = (TbReclamoMesesRefacturarConceptos) object;
        if ((this.idCorrReclamoMesesRefacturarConceptos == null && other.idCorrReclamoMesesRefacturarConceptos != null) || (this.idCorrReclamoMesesRefacturarConceptos != null && !this.idCorrReclamoMesesRefacturarConceptos.equals(other.idCorrReclamoMesesRefacturarConceptos))) {
            return false;
        }
        return true;
    }

    @Override   
    public String toString() {
        return "TbReclamoMesesRefacturarConceptos{" + "idCorrReclamoMesesRefacturarConceptos=" + idCorrReclamoMesesRefacturarConceptos + ", nuevoMontoCargado=" + nuevoMontoCargado + ", tbReclamoMesesRefacturar=" + tbReclamoMesesRefacturar + ", tbReciboFacturacionCargos=" + tbReciboFacturacionCargos + '}';
    }        
}
