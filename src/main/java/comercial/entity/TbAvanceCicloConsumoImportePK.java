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
 * @author kelly
 */
@Embeddable
public class TbAvanceCicloConsumoImportePK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_anio")
    private long periodoAnio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_mes")
    private long periodoMes;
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

    public TbAvanceCicloConsumoImportePK() {
    }

    public TbAvanceCicloConsumoImportePK(long periodoAnio, long periodoMes, int idProvincia, int idDistrito, int idCiclo) {
        this.periodoAnio = periodoAnio;
        this.periodoMes = periodoMes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCiclo = idCiclo;
    }

    public long getPeriodoAnio() {
        return periodoAnio;
    }

    public void setPeriodoAnio(long periodoAnio) {
        this.periodoAnio = periodoAnio;
    }

    public long getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(long periodoMes) {
        this.periodoMes = periodoMes;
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
        hash += (int) periodoAnio;
        hash += (int) periodoMes;
        hash += (int) idProvincia;
        hash += (int) idDistrito;
        hash += (int) idCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAvanceCicloConsumoImportePK)) {
            return false;
        }
        TbAvanceCicloConsumoImportePK other = (TbAvanceCicloConsumoImportePK) object;
        if (this.periodoAnio != other.periodoAnio) {
            return false;
        }
        if (this.periodoMes != other.periodoMes) {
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
        return "comercial.entity.TbAvanceCicloConsumoImportePK[ periodoAnio=" + periodoAnio + ", periodoMes=" + periodoMes + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idCiclo=" + idCiclo + " ]";
    }
    
}
