/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_recibo_facturacion_cargos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboFacturacionCargos.findAll", query = "SELECT t FROM TbReciboFacturacionCargos t"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByIdCorrReciboFacturacionCargos", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.idCorrReciboFacturacionCargos = :idCorrReciboFacturacionCargos"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByConceptoCargo", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.conceptoCargo = :conceptoCargo"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByMontoCargado", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.montoCargado = :montoCargado"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByImponible", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.imponible = :imponible"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByNumCuota", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.numCuota = :numCuota"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByTotalCuotas", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.totalCuotas = :totalCuotas"),
    @NamedQuery(name = "TbReciboFacturacionCargos.findByIdCorrConvenios", query = "SELECT t FROM TbReciboFacturacionCargos t WHERE t.idCorrConvenios = :idCorrConvenios")})
public class TbReciboFacturacionCargos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_recibo_facturacion_cargos")
    private Long idCorrReciboFacturacionCargos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_cargado")
    private BigDecimal montoCargado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "imponible")
    private boolean imponible;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @Column(name = "total_cuotas")
    private Integer totalCuotas;
    @Column(name = "id_corr_convenios")
    private Long idCorrConvenios;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto")
    @ManyToOne(optional = false)    
    private TbConceptos tbConceptos;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacionCargos")
    private Collection<TbReclamoMesesRefacturarConceptos> tbReclamoMesesRefacturarConceptosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacionCargos")
    private Collection<TbSolicitudAplicacionMesesRefacturarConceptos> tbSolicitudAplicacionMesesRefacturarConceptosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacionCargos")
    private Collection<TbRecursoReconsideracionMesesRefacturarConceptos> tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    
    public TbReciboFacturacionCargos() {
    }

    public TbReciboFacturacionCargos(Long idCorrReciboFacturacionCargos) {
        this.idCorrReciboFacturacionCargos = idCorrReciboFacturacionCargos;
    }

    public TbReciboFacturacionCargos(Long idCorrReciboFacturacionCargos, String conceptoCargo, BigDecimal montoCargado, boolean imponible) {
        this.idCorrReciboFacturacionCargos = idCorrReciboFacturacionCargos;
        this.conceptoCargo = conceptoCargo;
        this.montoCargado = montoCargado;
        this.imponible = imponible;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

   

    public Long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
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

    public Long getIdCorrReciboFacturacionCargos() {
        return idCorrReciboFacturacionCargos;
    }

    public void setIdCorrReciboFacturacionCargos(Long idCorrReciboFacturacionCargos) {
        this.idCorrReciboFacturacionCargos = idCorrReciboFacturacionCargos;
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

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }
    
    @XmlTransient
    public Collection<TbRecursoReconsideracionMesesRefacturarConceptos> getTbRecursoReconsideracionMesesRefacturarConceptosCollection() {
        return tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    }

    public void setTbRecursoReconsideracionMesesRefacturarConceptosCollection(Collection<TbRecursoReconsideracionMesesRefacturarConceptos> tbRecursoReconsideracionMesesRefacturarConceptosCollection) {
        this.tbRecursoReconsideracionMesesRefacturarConceptosCollection = tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    }
    
    @XmlTransient
    public Collection<TbSolicitudAplicacionMesesRefacturarConceptos> getTbSolicitudAplicacionMesesRefacturarConceptosCollection() {
        return tbSolicitudAplicacionMesesRefacturarConceptosCollection;
    }

    public void setTbSolicitudAplicacionMesesRefacturarConceptosCollection(Collection<TbSolicitudAplicacionMesesRefacturarConceptos> tbSolicitudAplicacionMesesRefacturarConceptosCollection) {
        this.tbSolicitudAplicacionMesesRefacturarConceptosCollection = tbSolicitudAplicacionMesesRefacturarConceptosCollection;
    }
    
    @XmlTransient
    public Collection<TbReclamoMesesRefacturarConceptos> getTbReclamoMesesRefacturarConceptosCollection() {
        return tbReclamoMesesRefacturarConceptosCollection;
    }

    public void setTbReclamoMesesRefacturarConceptosCollection(Collection<TbReclamoMesesRefacturarConceptos> tbReclamoMesesRefacturarConceptosCollection) {
        this.tbReclamoMesesRefacturarConceptosCollection = tbReclamoMesesRefacturarConceptosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReciboFacturacionCargos != null ? idCorrReciboFacturacionCargos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboFacturacionCargos)) {
            return false;
        }
        TbReciboFacturacionCargos other = (TbReciboFacturacionCargos) object;
        if ((this.idCorrReciboFacturacionCargos == null && other.idCorrReciboFacturacionCargos != null) || (this.idCorrReciboFacturacionCargos != null && !this.idCorrReciboFacturacionCargos.equals(other.idCorrReciboFacturacionCargos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReciboFacturacionCargos{" + "idCorrReciboFacturacionCargos=" + idCorrReciboFacturacionCargos + ", conceptoCargo=" + conceptoCargo + ", montoCargado=" + montoCargado + ", imponible=" + imponible + ", numCuota=" + numCuota + ", totalCuotas=" + totalCuotas + ", idCorrConvenios=" + idCorrConvenios + '}';
    }
    
}
