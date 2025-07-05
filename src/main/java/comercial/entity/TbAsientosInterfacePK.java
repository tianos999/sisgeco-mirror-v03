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
public class TbAsientosInterfacePK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private long idConcepto;
    @Basic(optional = false)
    @Column(name = "id_momento")
    private int idMomento;

    public TbAsientosInterfacePK() {
    }

    public TbAsientosInterfacePK(long idConcepto, int idMomento) {
        this.idConcepto = idConcepto;
        this.idMomento = idMomento;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public int getIdMomento() {
        return idMomento;
    }

    public void setIdMomento(int idMomento) {
        this.idMomento = idMomento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idConcepto;
        hash += (int) idMomento;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAsientosInterfacePK)) {
            return false;
        }
        TbAsientosInterfacePK other = (TbAsientosInterfacePK) object;
        if (this.idConcepto != other.idConcepto) {
            return false;
        }
        if (this.idMomento != other.idMomento) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAsientosInterfacePK[ idConcepto=" + idConcepto + ", idMomento=" + idMomento + " ]";
    }
    
}
