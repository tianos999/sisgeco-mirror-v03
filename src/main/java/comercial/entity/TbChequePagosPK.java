/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacosta
 */
@Embeddable
public class TbChequePagosPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_corr_cheque")
    private long idCorrCheque;
    @Basic(optional = false)
    @Column(name = "num_documento")
    private long numDocumento;

    public TbChequePagosPK() {
    }

    public TbChequePagosPK(long idCorrCheque, long numDocumento) {
        this.idCorrCheque = idCorrCheque;
        this.numDocumento = numDocumento;
    }

    public long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public long getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(long numDocumento) {
        this.numDocumento = numDocumento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrCheque;
        hash += (int) numDocumento;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbChequePagosPK)) {
            return false;
        }
        TbChequePagosPK other = (TbChequePagosPK) object;
        if (this.idCorrCheque != other.idCorrCheque) {
            return false;
        }
        if (this.numDocumento != other.numDocumento) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbChequePagosPK[ idCorrCheque=" + idCorrCheque + ", numDocumento=" + numDocumento + " ]";
    }
    
}
