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
@Table(name = "tb_recurso_reconsideracion_meses_refacturar_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturarConceptos.findAll", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturarConceptos t"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturarConceptos.findByIdCorrRecuroReconsideracionMesesRefacturarConceptos", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturarConceptos t WHERE t.idCorrRecuroReconsideracionMesesRefacturarConceptos = :idCorrRecuroReconsideracionMesesRefacturarConceptos"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturarConceptos.findByNuevoMontoCargado", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturarConceptos t WHERE t.nuevoMontoCargado = :nuevoMontoCargado")})
public class TbRecursoReconsideracionMesesRefacturarConceptos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recuro_reconsideracion_meses_refacturar_conceptos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbRecursoReconsideracionMesesRefacturarConceptos")
    @SequenceGenerator(name = "myGeneratorTbRecursoReconsideracionMesesRefacturarConceptos", sequenceName = "se_recurso_reconsideracion_meses_refacturar_conceptos", allocationSize = 1)
    private Long idCorrRecuroReconsideracionMesesRefacturarConceptos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "nuevo_monto_cargado")
    private BigDecimal nuevoMontoCargado;
    @JoinColumn(name = "id_corr_recurso_reconsideracion_meses_refacturar", referencedColumnName = "id_corr_recurso_reconsideracion_meses_refacturar")
    @ManyToOne(optional = false)
    private TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar;
    @JoinColumn(name = "id_corr_recibo_facturacion_cargos", referencedColumnName = "id_corr_recibo_facturacion_cargos")
    @ManyToOne(optional = false)
    private TbReciboFacturacionCargos tbReciboFacturacionCargos;

    public TbRecursoReconsideracionMesesRefacturarConceptos() {
    }

    public TbRecursoReconsideracionMesesRefacturarConceptos(Long idCorrRecuroReconsideracionMesesRefacturarConceptos) {
        this.idCorrRecuroReconsideracionMesesRefacturarConceptos = idCorrRecuroReconsideracionMesesRefacturarConceptos;
    }

    public TbRecursoReconsideracionMesesRefacturarConceptos(Long idCorrRecuroReconsideracionMesesRefacturarConceptos, BigDecimal nuevoMontoCargado) {
        this.idCorrRecuroReconsideracionMesesRefacturarConceptos = idCorrRecuroReconsideracionMesesRefacturarConceptos;
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public Long getIdCorrRecuroReconsideracionMesesRefacturarConceptos() {
        return idCorrRecuroReconsideracionMesesRefacturarConceptos;
    }

    public void setIdCorrRecuroReconsideracionMesesRefacturarConceptos(Long idCorrRecuroReconsideracionMesesRefacturarConceptos) {
        this.idCorrRecuroReconsideracionMesesRefacturarConceptos = idCorrRecuroReconsideracionMesesRefacturarConceptos;
    }

    public BigDecimal getNuevoMontoCargado() {
        return nuevoMontoCargado;
    }

    public void setNuevoMontoCargado(BigDecimal nuevoMontoCargado) {
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public TbRecursoReconsideracionMesesRefacturar getTbRecursoReconsideracionMesesRefacturar() {
        return tbRecursoReconsideracionMesesRefacturar;
    }

    public void setTbRecursoReconsideracionMesesRefacturar(TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar) {
        this.tbRecursoReconsideracionMesesRefacturar = tbRecursoReconsideracionMesesRefacturar;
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
        hash += (idCorrRecuroReconsideracionMesesRefacturarConceptos != null ? idCorrRecuroReconsideracionMesesRefacturarConceptos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracionMesesRefacturarConceptos)) {
            return false;
        }
        TbRecursoReconsideracionMesesRefacturarConceptos other = (TbRecursoReconsideracionMesesRefacturarConceptos) object;
        if ((this.idCorrRecuroReconsideracionMesesRefacturarConceptos == null && other.idCorrRecuroReconsideracionMesesRefacturarConceptos != null) || (this.idCorrRecuroReconsideracionMesesRefacturarConceptos != null && !this.idCorrRecuroReconsideracionMesesRefacturarConceptos.equals(other.idCorrRecuroReconsideracionMesesRefacturarConceptos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecursoReconsideracionMesesRefacturarConceptos[ idCorrRecuroReconsideracionMesesRefacturarConceptos=" + idCorrRecuroReconsideracionMesesRefacturarConceptos + " ]";
    }
    
}
