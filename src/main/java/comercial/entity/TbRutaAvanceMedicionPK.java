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
public class TbRutaAvanceMedicionPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_corr_ruta_lectura")
    private int numCorrRutaLectura;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "id_provincia_ciclo")
    private int idProvinciaCiclo;
    @Basic(optional = false)
    @Column(name = "id_distrito_ciclo")
    private int idDistritoCiclo;
    @Basic(optional = false)
    @Column(name = "id_ciclo")
    private int idCiclo;

    public TbRutaAvanceMedicionPK() {
    }

    public TbRutaAvanceMedicionPK(int numCorrRutaLectura, int idPeriodoAnio, int idPeriodoMes, int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.numCorrRutaLectura = numCorrRutaLectura;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idProvinciaCiclo = idProvinciaCiclo;
        this.idDistritoCiclo = idDistritoCiclo;
        this.idCiclo = idCiclo;
    }

    public int getNumCorrRutaLectura() {
        return numCorrRutaLectura;
    }

    public void setNumCorrRutaLectura(int numCorrRutaLectura) {
        this.numCorrRutaLectura = numCorrRutaLectura;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getIdProvinciaCiclo() {
        return idProvinciaCiclo;
    }

    public void setIdProvinciaCiclo(int idProvinciaCiclo) {
        this.idProvinciaCiclo = idProvinciaCiclo;
    }

    public int getIdDistritoCiclo() {
        return idDistritoCiclo;
    }

    public void setIdDistritoCiclo(int idDistritoCiclo) {
        this.idDistritoCiclo = idDistritoCiclo;
    }

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numCorrRutaLectura;
        hash += (int) idPeriodoAnio;
        hash += (int) idPeriodoMes;
        hash += (int) idProvinciaCiclo;
        hash += (int) idDistritoCiclo;
        hash += (int) idCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRutaAvanceMedicionPK)) {
            return false;
        }
        TbRutaAvanceMedicionPK other = (TbRutaAvanceMedicionPK) object;
        if (this.numCorrRutaLectura != other.numCorrRutaLectura) {
            return false;
        }
        if (this.idPeriodoAnio != other.idPeriodoAnio) {
            return false;
        }
        if (this.idPeriodoMes != other.idPeriodoMes) {
            return false;
        }
        if (this.idProvinciaCiclo != other.idProvinciaCiclo) {
            return false;
        }
        if (this.idDistritoCiclo != other.idDistritoCiclo) {
            return false;
        }
        if (this.idCiclo != other.idCiclo) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRutaAvanceMedicionPK[ numCorrRutaLectura=" + numCorrRutaLectura + ", idPeriodoAnio=" + idPeriodoAnio + ", idPeriodoMes=" + idPeriodoMes + ", idProvinciaCiclo=" + idProvinciaCiclo + ", idDistritoCiclo=" + idDistritoCiclo + ", idCiclo=" + idCiclo + " ]";
    }
    
}
