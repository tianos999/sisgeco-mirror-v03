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
 * @author pablojesus
 */
@Entity
@Table(name = "tb_nota_detalle_cargos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotaDetalleCargos.findAll", query = "SELECT t FROM TbNotaDetalleCargos t"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByIdCorrNotaDetalleCargos", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.idCorrNotaDetalleCargos = :idCorrNotaDetalleCargos"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByConceptoCargo", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.conceptoCargo = :conceptoCargo"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByMontoCargado", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.montoCargado = :montoCargado"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByImponible", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.imponible = :imponible"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByNumCuota", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.numCuota = :numCuota"),
    @NamedQuery(name = "TbNotaDetalleCargos.findByTotalCuotas", query = "SELECT t FROM TbNotaDetalleCargos t WHERE t.totalCuotas = :totalCuotas")})
public class TbNotaDetalleCargos implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_nota_detalle_cargos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbNotaDetalleCargos")
    @SequenceGenerator(name = "myGeneradorTbNotaDetalleCargos", sequenceName = "se_corr_nota_detalle_cargos", allocationSize = 1)
    private Long idCorrNotaDetalleCargos;
    @Basic(optional = false)
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_cargado")
    private BigDecimal montoCargado;
    @Column(name = "monto_original")
    private BigDecimal montoOriginal;
    @Column(name = "monto_nota")
    private BigDecimal montoNota;
    @Basic(optional = false)
    @Column(name = "imponible")
    private boolean imponible;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @Column(name = "total_cuotas")
    private Integer totalCuotas;
    @JoinColumn(name = "id_corr_tb_nota", referencedColumnName = "id_corr_tb_nota")
    @ManyToOne(optional = false)
    private TbNota tbNota;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto")
    @ManyToOne(optional = false)
    private TbConceptos tbConceptos;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne
    private TbConvenio tbConvenio;

    public TbNotaDetalleCargos() {
    }

    public TbNotaDetalleCargos(Long idCorrNotaDetalleCargos) {
        this.idCorrNotaDetalleCargos = idCorrNotaDetalleCargos;
    }

    public TbNotaDetalleCargos(Long idCorrNotaDetalleCargos, String conceptoCargo, BigDecimal montoCargado, boolean imponible) {
        this.idCorrNotaDetalleCargos = idCorrNotaDetalleCargos;
        this.conceptoCargo = conceptoCargo;
        this.montoCargado = montoCargado;
        this.imponible = imponible;
    }

    public Long getIdCorrNotaDetalleCargos() {
        return idCorrNotaDetalleCargos;
    }

    public void setIdCorrNotaDetalleCargos(Long idCorrNotaDetalleCargos) {
        this.idCorrNotaDetalleCargos = idCorrNotaDetalleCargos;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getMontoCargado() {
        return montoCargado;
    }

    public void setMontoCargado(BigDecimal montoCargado) {
        this.montoCargado = montoCargado;
    }

    public boolean getImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public Integer getTotalCuotas() {
        return totalCuotas;
    }

    public void setTotalCuotas(Integer totalCuotas) {
        this.totalCuotas = totalCuotas;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    public BigDecimal getMontoOriginal() {
        return montoOriginal;
    }

    public void setMontoOriginal(BigDecimal montoOriginal) {
        this.montoOriginal = montoOriginal;
    }

    public void setMontoNota(BigDecimal montoNota) {
        this.montoNota = montoNota;
    }

    public BigDecimal getMontoNota() {
        return montoNota;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNotaDetalleCargos != null ? idCorrNotaDetalleCargos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotaDetalleCargos)) {
            return false;
        }
        TbNotaDetalleCargos other = (TbNotaDetalleCargos) object;
        if ((this.idCorrNotaDetalleCargos == null && other.idCorrNotaDetalleCargos != null) || (this.idCorrNotaDetalleCargos != null && !this.idCorrNotaDetalleCargos.equals(other.idCorrNotaDetalleCargos))) {
            return false;
        }
        return true;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); //To change body of generated methods, choose Tools | Templates.
    }
    
    @Override
    public String toString() {
        return "comercial.entity.TbNotaDetalleCargos[ idCorrNotaDetalleCargos=" + idCorrNotaDetalleCargos + " ]";
    }
}
