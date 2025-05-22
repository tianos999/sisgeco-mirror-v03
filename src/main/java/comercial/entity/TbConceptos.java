/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_conceptos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConceptos.findAll", query = "SELECT t FROM TbConceptos t"),
    @NamedQuery(name = "TbConceptos.findByIdConcepto", query = "SELECT t FROM TbConceptos t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbConceptos.findByDescripcion", query = "SELECT t FROM TbConceptos t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbConceptos.findByMonto", query = "SELECT t FROM TbConceptos t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbConceptos.findByImponible", query = "SELECT t FROM TbConceptos t WHERE t.imponible = :imponible"),
    @NamedQuery(name = "TbConceptos.findByMontoDependeFacturacion", query = "SELECT t FROM TbConceptos t WHERE t.montoDependeFacturacion = :montoDependeFacturacion"),
    @NamedQuery(name = "TbConceptos.findByLiquidable", query = "SELECT t FROM TbConceptos t WHERE t.liquidable = :liquidable")})
public class TbConceptos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbConceptos")
    @SequenceGenerator(name="myGeneradorTbConceptos", sequenceName="se_corr_conceptos",allocationSize=1)
    private Long idConcepto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "imponible")
    private boolean imponible;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_depende_facturacion")
    private boolean montoDependeFacturacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "liquidable")
    private boolean liquidable;
    @OneToMany(mappedBy = "tbConceptos", fetch = FetchType.LAZY)
    private Collection<TbCargosSuministro> tbCargosSuministroCollection;
    @OneToMany(mappedBy = "tbConceptos", fetch = FetchType.LAZY)
    private Collection<TbLiquidacionDiariaDetalle> tbLiquidacionDiariaDetalleCollection;
    @OneToMany(mappedBy = "tbConceptos", fetch = FetchType.LAZY)
    private Collection<TbServicio> tbServicioCollection;
    @OneToMany(mappedBy = "tbConceptos", fetch = FetchType.LAZY)
    private Collection<TbAsientosInterface> tbAsientosInterfaceCollection;

    public TbConceptos() {
    }

    public TbConceptos(Long idConcepto) {
        this.idConcepto = idConcepto;
    }
    
    public TbConceptos(Long idConcepto, String descripcion) {
        this.idConcepto = idConcepto;
        this.descripcion = descripcion;
    }

    public TbConceptos(Long idConcepto, String descripcion, BigDecimal monto, boolean imponible, boolean montoDependeFacturacion, boolean liquidable) {
        this.idConcepto = idConcepto;
        this.descripcion = descripcion;
        this.monto = monto;
        this.imponible = imponible;
        this.montoDependeFacturacion = montoDependeFacturacion;
        this.liquidable = liquidable;
    }

    public Long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public boolean getImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }

    public boolean getMontoDependeFacturacion() {
        return montoDependeFacturacion;
    }

    public void setMontoDependeFacturacion(boolean montoDependeFacturacion) {
        this.montoDependeFacturacion = montoDependeFacturacion;
    }

    public boolean getLiquidable() {
        return liquidable;
    }

    public void setLiquidable(boolean liquidable) {
        this.liquidable = liquidable;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    @XmlTransient
    public Collection<TbCargosSuministro> getTbCargosSuministroCollection() {
        return tbCargosSuministroCollection;
    }

    public void setTbCargosSuministroCollection(Collection<TbCargosSuministro> tbCargosSuministroCollection) {
        this.tbCargosSuministroCollection = tbCargosSuministroCollection;
    }

    @XmlTransient
    public Collection<TbLiquidacionDiariaDetalle> getTbLiquidacionDiariaDetalleCollection() {
        return tbLiquidacionDiariaDetalleCollection;
    }

    public void setTbLiquidacionDiariaDetalleCollection(Collection<TbLiquidacionDiariaDetalle> tbLiquidacionDiariaDetalleCollection) {
        this.tbLiquidacionDiariaDetalleCollection = tbLiquidacionDiariaDetalleCollection;
    }

    @XmlTransient
    public Collection<TbServicio> getTbServicioCollection() {
        return tbServicioCollection;
    }

    public void setTbServicioCollection(Collection<TbServicio> tbServicioCollection) {
        this.tbServicioCollection = tbServicioCollection;
    }
    
    @XmlTransient
    public Collection<TbAsientosInterface> getTbAsientosInterfaceCollection() {
        return tbAsientosInterfaceCollection;
    }

    public void setTbAsientosInterfaceCollection(Collection<TbAsientosInterface> tbAsientosInterfaceCollection) {
        this.tbAsientosInterfaceCollection = tbAsientosInterfaceCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConcepto != null ? idConcepto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConceptos)) {
            return false;
        }
        TbConceptos other = (TbConceptos) object;
        if ((this.idConcepto == null && other.idConcepto != null) || (this.idConcepto != null && !this.idConcepto.equals(other.idConcepto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbConceptos{" + "idConcepto=" + idConcepto + ", descripcion=" + descripcion + ", monto=" + monto + ", imponible=" + imponible + ", flagHabilitado=" + flagHabilitado + ", montoDependeFacturacion=" + montoDependeFacturacion + ", liquidable=" + liquidable + '}';
    }    
}
