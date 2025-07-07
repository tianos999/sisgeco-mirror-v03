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
public class TbHistoricoFacturacionTemporalesPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ciclo")
    private int idCiclo;

    public TbHistoricoFacturacionTemporalesPK() {
    }

    public TbHistoricoFacturacionTemporalesPK(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo) {
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCiclo = idCiclo;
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

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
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
        hash += (int) idPeriodoAnio;
        hash += (int) idPeriodoMes;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        hash += (int) idCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoFacturacionTemporalesPK)) {
            return false;
        }
        TbHistoricoFacturacionTemporalesPK other = (TbHistoricoFacturacionTemporalesPK) object;
        if (this.idPeriodoAnio != other.idPeriodoAnio) {
            return false;
        }
        if (this.idPeriodoMes != other.idPeriodoMes) {
            return false;
        }
        if (this.idProvincia != other.idProvincia) {
            return false;
        }
        if (this.idDistrito != other.idDistrito) {
            return false;
        }
        if (this.idCiclo != other.idCiclo) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "de.TbHistoricoFacturacionTemporalesPK[ idPeriodoAnio=" + idPeriodoAnio + ", idPeriodoMes=" + idPeriodoMes + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idCiclo=" + idCiclo + " ]";
    }
    
}
