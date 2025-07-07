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
 * @author pablojesus
 */
@Embeddable
public class TbFacturacionOcurrenciasPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "periodo_anio")
    private int periodoAnio;
    @Basic(optional = false)
    @Column(name = "periodo_mes")
    private int periodoMes;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;

    public TbFacturacionOcurrenciasPK() {
    }

    public TbFacturacionOcurrenciasPK(int periodoAnio, int periodoMes, long numInscripcion) {
        this.periodoAnio = periodoAnio;
        this.periodoMes = periodoMes;
        this.numInscripcion = numInscripcion;
    }

    public int getPeriodoAnio() {
        return periodoAnio;
    }

    public void setPeriodoAnio(int periodoAnio) {
        this.periodoAnio = periodoAnio;
    }

    public int getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(int periodoMes) {
        this.periodoMes = periodoMes;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) periodoAnio;
        hash += (int) periodoMes;
        hash += (int) numInscripcion;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFacturacionOcurrenciasPK)) {
            return false;
        }
        TbFacturacionOcurrenciasPK other = (TbFacturacionOcurrenciasPK) object;
        if (this.periodoAnio != other.periodoAnio) {
            return false;
        }
        if (this.periodoMes != other.periodoMes) {
            return false;
        }
        if (this.numInscripcion != other.numInscripcion) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFacturacionOcurrenciasPK[ periodoAnio=" + periodoAnio + ", periodoMes=" + periodoMes + ", numInscripcion=" + numInscripcion + " ]";
    }
    
}
