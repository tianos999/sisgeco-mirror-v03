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
public class TbCronogramaFacturacionPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private int mes;
    @Basic(optional = false)
    @Column(name = "provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "ciclo")
    private int ciclo;

    public TbCronogramaFacturacionPK() {
    }

    public TbCronogramaFacturacionPK(int anio, int mes, int idProvincia, int idDistrito, int ciclo) {
        this.anio = anio;
        this.mes = mes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.ciclo = ciclo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int provincia) {
        this.idProvincia = provincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int distrito) {
        this.idDistrito = distrito;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) anio;
        hash += (int) mes;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        hash += (int) ciclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCronogramaFacturacionPK)) {
            return false;
        }
        TbCronogramaFacturacionPK other = (TbCronogramaFacturacionPK) object;
        if (this.anio != other.anio) {
            return false;
        }
        if (this.mes != other.mes) {
            return false;
        }
        if (this.idProvincia != other.idProvincia) {
            return false;
        }
        if (this.idDistrito != other.idDistrito) {
            return false;
        }
        if (this.ciclo != other.ciclo) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "javaapplication6.TbCronogramaFacturacionPK[ anio=" + anio + ", mes=" + mes + ", provincia=" + idProvincia + ", distrito=" + idDistrito + ", ciclo=" + ciclo + " ]";
    }
    
}
