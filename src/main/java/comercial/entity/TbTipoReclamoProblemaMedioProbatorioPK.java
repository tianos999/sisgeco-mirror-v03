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
 * @author Roberto Carlos
 */
@Embeddable
public class TbTipoReclamoProblemaMedioProbatorioPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private long idCorrTipoReclamoProblema;
    @Basic(optional = false)
    @Column(name = "id_medio_probatorio")
    private int idMedioProbatorio;

    public TbTipoReclamoProblemaMedioProbatorioPK() {
    }

    public TbTipoReclamoProblemaMedioProbatorioPK(long idCorrTipoReclamoProblema, int idMedioProbatorio) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.idMedioProbatorio = idMedioProbatorio;
    }

    public long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public int getIdMedioProbatorio() {
        return idMedioProbatorio;
    }

    public void setIdMedioProbatorio(int idMedioProbatorio) {
        this.idMedioProbatorio = idMedioProbatorio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrTipoReclamoProblema;
        hash += (int) idMedioProbatorio;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoReclamoProblemaMedioProbatorioPK)) {
            return false;
        }
        TbTipoReclamoProblemaMedioProbatorioPK other = (TbTipoReclamoProblemaMedioProbatorioPK) object;
        if (this.idCorrTipoReclamoProblema != other.idCorrTipoReclamoProblema) {
            return false;
        }
        if (this.idMedioProbatorio != other.idMedioProbatorio) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTipoReclamoProblemaMedioProbatorioPK[ idCorrTipoReclamoProblema=" + idCorrTipoReclamoProblema + ", idMedioProbatorio=" + idMedioProbatorio + " ]";
    }
    
}
