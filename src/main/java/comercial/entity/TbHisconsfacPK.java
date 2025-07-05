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
public class TbHisconsfacPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "ano")
    private int ano;
    @Basic(optional = false)
    @Column(name = "mes")
    private int mes;

    public TbHisconsfacPK() {
    }

    public TbHisconsfacPK(long numInscripcion, int ano, int mes) {
        this.numInscripcion = numInscripcion;
        this.ano = ano;
        this.mes = mes;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numInscripcion;
        hash += (int) ano;
        hash += (int) mes;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHisconsfacPK)) {
            return false;
        }
        TbHisconsfacPK other = (TbHisconsfacPK) object;
        if (this.numInscripcion != other.numInscripcion) {
            return false;
        }
        if (this.ano != other.ano) {
            return false;
        }
        if (this.mes != other.mes) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbHisconsfacPK[ numInscripcion=" + numInscripcion + ", ano=" + ano + ", mes=" + mes + " ]";
    }

}
