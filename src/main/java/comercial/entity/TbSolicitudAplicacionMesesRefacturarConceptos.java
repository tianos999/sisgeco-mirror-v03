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
@Table(name = "tb_solicitud_aplicacion_meses_refacturar_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturarConceptos.findAll", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturarConceptos t"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturarConceptos.findByIdCorrSolicitudAplicacionMesesRefacturarConceptos", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturarConceptos t WHERE t.idCorrSolicitudAplicacionMesesRefacturarConceptos = :idCorrSolicitudAplicacionMesesRefacturarConceptos"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturarConceptos.findByNuevoMontoCargado", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturarConceptos t WHERE t.nuevoMontoCargado = :nuevoMontoCargado")})
public class TbSolicitudAplicacionMesesRefacturarConceptos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_solicitud_aplicacion_meses_refacturar_conceptos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbSolicitudAplicacionMesesRefacturarConceptos")
    @SequenceGenerator(name = "myGeneratorTbSolicitudAplicacionMesesRefacturarConceptos", sequenceName = "se_solicitud_aplicacion_meses_refacturar_conceptos", allocationSize = 1)
    private Long idCorrSolicitudAplicacionMesesRefacturarConceptos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "nuevo_monto_cargado")
    private BigDecimal nuevoMontoCargado;
    @JoinColumn(name = "id_corr_solicitud_aplicacion_meses_refacturar", referencedColumnName = "id_corr_solicitud_aplicacion_meses_refacturar")
    @ManyToOne(optional = false)
    private TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar;
    @JoinColumn(name = "id_corr_recibo_facturacion_cargos", referencedColumnName = "id_corr_recibo_facturacion_cargos")
    @ManyToOne(optional = false)
    private TbReciboFacturacionCargos tbReciboFacturacionCargos;

    public TbSolicitudAplicacionMesesRefacturarConceptos() {
    }

    public TbSolicitudAplicacionMesesRefacturarConceptos(Long idCorrSolicitudAplicacionMesesRefacturarConceptos) {
        this.idCorrSolicitudAplicacionMesesRefacturarConceptos = idCorrSolicitudAplicacionMesesRefacturarConceptos;
    }

    public TbSolicitudAplicacionMesesRefacturarConceptos(Long idCorrSolicitudAplicacionMesesRefacturarConceptos, BigDecimal nuevoMontoCargado) {
        this.idCorrSolicitudAplicacionMesesRefacturarConceptos = idCorrSolicitudAplicacionMesesRefacturarConceptos;
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public Long getIdCorrSolicitudAplicacionMesesRefacturarConceptos() {
        return idCorrSolicitudAplicacionMesesRefacturarConceptos;
    }

    public void setIdCorrSolicitudAplicacionMesesRefacturarConceptos(Long idCorrSolicitudAplicacionMesesRefacturarConceptos) {
        this.idCorrSolicitudAplicacionMesesRefacturarConceptos = idCorrSolicitudAplicacionMesesRefacturarConceptos;
    }

    public BigDecimal getNuevoMontoCargado() {
        return nuevoMontoCargado;
    }

    public void setNuevoMontoCargado(BigDecimal nuevoMontoCargado) {
        this.nuevoMontoCargado = nuevoMontoCargado;
    }

    public TbSolicitudAplicacionMesesRefacturar getTbSolicitudAplicacionMesesRefacturar() {
        return tbSolicitudAplicacionMesesRefacturar;
    }

    public void setTbSolicitudAplicacionMesesRefacturar(TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar) {
        this.tbSolicitudAplicacionMesesRefacturar = tbSolicitudAplicacionMesesRefacturar;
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
        hash += (idCorrSolicitudAplicacionMesesRefacturarConceptos != null ? idCorrSolicitudAplicacionMesesRefacturarConceptos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudAplicacionMesesRefacturarConceptos)) {
            return false;
        }
        TbSolicitudAplicacionMesesRefacturarConceptos other = (TbSolicitudAplicacionMesesRefacturarConceptos) object;
        if ((this.idCorrSolicitudAplicacionMesesRefacturarConceptos == null && other.idCorrSolicitudAplicacionMesesRefacturarConceptos != null) || (this.idCorrSolicitudAplicacionMesesRefacturarConceptos != null && !this.idCorrSolicitudAplicacionMesesRefacturarConceptos.equals(other.idCorrSolicitudAplicacionMesesRefacturarConceptos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudAplicacionMesesRefacturarConceptos[ idCorrSolicitudAplicacionMesesRefacturarConceptos=" + idCorrSolicitudAplicacionMesesRefacturarConceptos + " ]";
    }
    
}
