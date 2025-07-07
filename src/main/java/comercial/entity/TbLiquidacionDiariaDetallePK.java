/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author luico
 */
@Embeddable
public class TbLiquidacionDiariaDetallePK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_liquidacion")
    private long idLiquidacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_concepto")
    private long idConcepto;

    public TbLiquidacionDiariaDetallePK() {
    }

    public TbLiquidacionDiariaDetallePK(long idLiquidacion, long idConcepto) {
        this.idLiquidacion = idLiquidacion;
        this.idConcepto = idConcepto;
    }

    public long getIdLiquidacion() {
        return idLiquidacion;
    }

    public void setIdLiquidacion(long idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idLiquidacion;
        hash += (int) idConcepto;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLiquidacionDiariaDetallePK)) {
            return false;
        }
        TbLiquidacionDiariaDetallePK other = (TbLiquidacionDiariaDetallePK) object;
        if (this.idLiquidacion != other.idLiquidacion) {
            return false;
        }
        if (this.idConcepto != other.idConcepto) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "a.TbLiquidacionDiariaDetallePK[ idLiquidacion=" + idLiquidacion + ", idConcepto=" + idConcepto + " ]";
    }
    
}
