/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_comprobante_pago_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbComprobantePagoDetalle.findAll", query = "SELECT t FROM TbComprobantePagoDetalle t"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByIdCorrComprobantePagoDetalle", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.idCorrComprobantePagoDetalle = :idCorrComprobantePagoDetalle"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByConceptoCargo", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.conceptoCargo = :conceptoCargo"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByCantidad", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByMontoUnitario", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.montoUnitario = :montoUnitario"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByMontoTotal", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.montoTotal = :montoTotal"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByIgvCalculadoConcepto", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.igvCalculadoConcepto = :igvCalculadoConcepto"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByIgvUtilizadoConcepto", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.igvUtilizadoConcepto = :igvUtilizadoConcepto"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByImponible", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.imponible = :imponible"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByIdConcepto", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByNumServicio", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.numServicio = :numServicio"),
    @NamedQuery(name = "TbComprobantePagoDetalle.findByIdTipoAfectacionIgv", query = "SELECT t FROM TbComprobantePagoDetalle t WHERE t.idTipoAfectacionIgv = :idTipoAfectacionIgv")})
public class TbComprobantePagoDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbComprobantePagoDetalle", sequenceName = "facturacion_electronica.tb_comprobante_pago_detalle_id_corr_comprobante_pago_detall_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbComprobantePagoDetalle", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_comprobante_pago_detalle")
    private Long idCorrComprobantePagoDetalle;
    @Basic(optional = false)
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "cantidad")
    private BigDecimal cantidad;
    @Basic(optional = false)
    @Column(name = "monto_unitario")
    private BigDecimal montoUnitario;
    @Basic(optional = false)
    @Column(name = "monto_total")
    private BigDecimal montoTotal;
    @Basic(optional = false)
    @Column(name = "igv_calculado_concepto")
    private BigDecimal igvCalculadoConcepto;
    @Basic(optional = false)
    @Column(name = "igv_utilizado_concepto")
    private String igvUtilizadoConcepto;
    @Basic(optional = false)
    @Column(name = "imponible")
    private boolean imponible;
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private long idConcepto;
    @Basic(optional = false)
    @Column(name = "num_servicio")
    private long numServicio;
    @Basic(optional = false)
    @Column(name = "id_tipo_afectacion_igv")
    private String idTipoAfectacionIgv;
    @JoinColumn(name = "id_corr_comprobante", referencedColumnName = "id_corr_comprobante")
    @ManyToOne(optional = false)
    private TbComprobantePago tbComprobantePago;

    public TbComprobantePagoDetalle() {
    }

    public TbComprobantePagoDetalle(Long idCorrComprobantePagoDetalle) {
        this.idCorrComprobantePagoDetalle = idCorrComprobantePagoDetalle;
    }

    public TbComprobantePagoDetalle(Long idCorrComprobantePagoDetalle, String conceptoCargo, BigDecimal cantidad, BigDecimal montoUnitario, BigDecimal montoTotal, BigDecimal igvCalculadoConcepto, String igvUtilizadoConcepto, boolean imponible, long idConcepto, long numServicio, String idTipoAfectacionIgv) {
        this.idCorrComprobantePagoDetalle = idCorrComprobantePagoDetalle;
        this.conceptoCargo = conceptoCargo;
        this.cantidad = cantidad;
        this.montoUnitario = montoUnitario;
        this.montoTotal = montoTotal;
        this.igvCalculadoConcepto = igvCalculadoConcepto;
        this.igvUtilizadoConcepto = igvUtilizadoConcepto;
        this.imponible = imponible;
        this.idConcepto = idConcepto;
        this.numServicio = numServicio;
        this.idTipoAfectacionIgv = idTipoAfectacionIgv;
    }

    public Long getIdCorrComprobantePagoDetalle() {
        return idCorrComprobantePagoDetalle;
    }

    public void setIdCorrComprobantePagoDetalle(Long idCorrComprobantePagoDetalle) {
        this.idCorrComprobantePagoDetalle = idCorrComprobantePagoDetalle;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getMontoUnitario() {
        return montoUnitario;
    }

    public void setMontoUnitario(BigDecimal montoUnitario) {
        this.montoUnitario = montoUnitario;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public BigDecimal getIgvCalculadoConcepto() {
        return igvCalculadoConcepto;
    }

    public void setIgvCalculadoConcepto(BigDecimal igvCalculadoConcepto) {
        this.igvCalculadoConcepto = igvCalculadoConcepto;
    }

    public String getIgvUtilizadoConcepto() {
        return igvUtilizadoConcepto;
    }

    public void setIgvUtilizadoConcepto(String igvUtilizadoConcepto) {
        this.igvUtilizadoConcepto = igvUtilizadoConcepto;
    }

    public boolean getImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }
    
    public String getIdTipoAfectacionIgv() {
        return idTipoAfectacionIgv;
    }

    public void setIdTipoAfectacionIgv(String idTipoAfectacionIgv) {
        this.idTipoAfectacionIgv = idTipoAfectacionIgv;
    }
    
    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }

    public long getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(long numServicio) {
        this.numServicio = numServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrComprobantePagoDetalle != null ? idCorrComprobantePagoDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbComprobantePagoDetalle)) {
            return false;
        }
        TbComprobantePagoDetalle other = (TbComprobantePagoDetalle) object;
        if ((this.idCorrComprobantePagoDetalle == null && other.idCorrComprobantePagoDetalle != null) || (this.idCorrComprobantePagoDetalle != null && !this.idCorrComprobantePagoDetalle.equals(other.idCorrComprobantePagoDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbComprobantePagoDetalle[ idCorrComprobantePagoDetalle=" + idCorrComprobantePagoDetalle + " ]";
    }

}
