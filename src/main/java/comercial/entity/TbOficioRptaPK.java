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
 * @author jacosta
 */
@Embeddable
public class TbOficioRptaPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "oficio_numero")
    private long oficioNumero;
    @Basic(optional = false)
    @NotNull
    @Column(name = "oficio_anio")
    private int oficioAnio;

    public TbOficioRptaPK() {
    }

    public TbOficioRptaPK(long oficioNumero, int oficioAnio) {
        this.oficioNumero = oficioNumero;
        this.oficioAnio = oficioAnio;
    }

    public long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public int getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(int oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) oficioNumero;
        hash += (int) oficioAnio;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficioRptaPK)) {
            return false;
        }
        TbOficioRptaPK other = (TbOficioRptaPK) object;
        if (this.oficioNumero != other.oficioNumero) {
            return false;
        }
        if (this.oficioAnio != other.oficioAnio) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbOficioRptaPK[ oficioNumero=" + oficioNumero + ", oficioAnio=" + oficioAnio + " ]";
    }
    
}
