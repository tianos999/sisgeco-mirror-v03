/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class TbPeriodoEstadoDistritoSimuladorFacturacionPK implements Serializable {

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

    public TbPeriodoEstadoDistritoSimuladorFacturacionPK() {
    }

    public TbPeriodoEstadoDistritoSimuladorFacturacionPK(int idPeriodoAnio, int idPeriodoMes, int idProvinciaCiclo, int idDistritoCiclo) {
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idProvinciaCiclo = idProvinciaCiclo;
        this.idDistritoCiclo = idDistritoCiclo;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idPeriodoAnio;
        hash += (int) idPeriodoMes;
        hash += (int) idProvinciaCiclo;
        hash += (int) idDistritoCiclo;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPeriodoEstadoDistritoSimuladorFacturacionPK)) {
            return false;
        }
        TbPeriodoEstadoDistritoSimuladorFacturacionPK other = (TbPeriodoEstadoDistritoSimuladorFacturacionPK) object;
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
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbPeriodoEstadoDistritoSimuladorFacturacionPK[ idPeriodoAnio=" + idPeriodoAnio + ", idPeriodoMes=" + idPeriodoMes + ", idProvinciaCiclo=" + idProvinciaCiclo + ", idDistritoCiclo=" + idDistritoCiclo + " ]";
    }
    
}
