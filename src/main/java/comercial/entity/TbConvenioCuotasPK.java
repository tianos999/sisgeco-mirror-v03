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
public class TbConvenioCuotasPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_corr_convenios")
    private long idCorrConvenios;
    @Basic(optional = false)
    @Column(name = "num_cuota")
    private int numCuota;

    public TbConvenioCuotasPK() {
    }

    public TbConvenioCuotasPK(long idCorrConvenios, int numCuota) {
        this.idCorrConvenios = idCorrConvenios;
        this.numCuota = numCuota;
    }

    public long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrConvenios;
        hash += (int) numCuota;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioCuotasPK)) {
            return false;
        }
        TbConvenioCuotasPK other = (TbConvenioCuotasPK) object;
        if (this.idCorrConvenios != other.idCorrConvenios) {
            return false;
        }
        if (this.numCuota != other.numCuota) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbConvenioCuotasPK[ idCorrConvenios=" + idCorrConvenios + ", numCuota=" + numCuota + " ]";
    }
    
}
