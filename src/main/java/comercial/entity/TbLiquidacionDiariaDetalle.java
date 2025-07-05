/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_liquidacion_diaria_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbLiquidacionDiariaDetalle.findAll", query = "SELECT t FROM TbLiquidacionDiariaDetalle t"),
    @NamedQuery(name = "TbLiquidacionDiariaDetalle.findByIdLiquidacion", query = "SELECT t FROM TbLiquidacionDiariaDetalle t WHERE t.tbLiquidacionDiariaDetallePK.idLiquidacion = :idLiquidacion"),
    @NamedQuery(name = "TbLiquidacionDiariaDetalle.findByNumCuenta", query = "SELECT t FROM TbLiquidacionDiariaDetalle t WHERE t.numCuenta = :numCuenta"),
    @NamedQuery(name = "TbLiquidacionDiariaDetalle.findByIdConcepto", query = "SELECT t FROM TbLiquidacionDiariaDetalle t WHERE t.tbLiquidacionDiariaDetallePK.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbLiquidacionDiariaDetalle.findByMonto", query = "SELECT t FROM TbLiquidacionDiariaDetalle t WHERE t.monto = :monto")})
public class TbLiquidacionDiariaDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbLiquidacionDiariaDetallePK tbLiquidacionDiariaDetallePK;
    @NotNull
    @Column(name="num_cuenta")
    private String numCuenta;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto")
    private BigDecimal monto;
    @JoinColumn(name = "id_liquidacion", referencedColumnName = "id_liquidacion", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbLiquidacionDiaria tbLiquidacionDiaria;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbConceptos tbConceptos;

    public TbLiquidacionDiariaDetalle() {
    }

    public TbLiquidacionDiariaDetalle(TbLiquidacionDiariaDetallePK tbLiquidacionDiariaDetallePK) {
        this.tbLiquidacionDiariaDetallePK = tbLiquidacionDiariaDetallePK;
        int x=1;
       
    }

    public TbLiquidacionDiariaDetalle(TbLiquidacionDiariaDetallePK tbLiquidacionDiariaDetallePK, BigDecimal monto) {
        this.tbLiquidacionDiariaDetallePK = tbLiquidacionDiariaDetallePK;
        this.monto = monto;
    }

    public TbLiquidacionDiariaDetalle(long idLiquidacion, long idConcepto) {
        this.tbLiquidacionDiariaDetallePK = new TbLiquidacionDiariaDetallePK(idLiquidacion, idConcepto);
    }

    public TbLiquidacionDiariaDetallePK getTbLiquidacionDiariaDetallePK() {
        return tbLiquidacionDiariaDetallePK;
    }

    public void setTbLiquidacionDiariaDetallePK(TbLiquidacionDiariaDetallePK tbLiquidacionDiariaDetallePK) {
        this.tbLiquidacionDiariaDetallePK = tbLiquidacionDiariaDetallePK;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public TbLiquidacionDiaria getTbLiquidacionDiaria() {
        return tbLiquidacionDiaria;
    }

    public void setTbLiquidacionDiaria(TbLiquidacionDiaria tbLiquidacionDiaria) {
        this.tbLiquidacionDiaria = tbLiquidacionDiaria;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbLiquidacionDiariaDetallePK != null ? tbLiquidacionDiariaDetallePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLiquidacionDiariaDetalle)) {
            return false;
        }
        TbLiquidacionDiariaDetalle other = (TbLiquidacionDiariaDetalle) object;
        if ((this.tbLiquidacionDiariaDetallePK == null && other.tbLiquidacionDiariaDetallePK != null) || (this.tbLiquidacionDiariaDetallePK != null && !this.tbLiquidacionDiariaDetallePK.equals(other.tbLiquidacionDiariaDetallePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbLiquidacionDiariaDetalle{" + "tbLiquidacionDiariaDetallePK=" + tbLiquidacionDiariaDetallePK + ", numCuenta=" + numCuenta + ", monto=" + monto + ", tbLiquidacionDiaria=" + tbLiquidacionDiaria + ", tbConceptos=" + tbConceptos + '}';
    }

    
}
