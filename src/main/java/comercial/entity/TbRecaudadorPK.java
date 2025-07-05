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
import jakarta.validation.constraints.Size;

/**
 *
 * @author luico
 */
@Embeddable
public class TbRecaudadorPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_oficina_recaudacion")
    private long idCorrOficinaRecaudacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;

    public TbRecaudadorPK() {
    }

    public TbRecaudadorPK(long idCorrOficinaRecaudacion, String dniRecaudador) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.dniRecaudador = dniRecaudador;
    }
    
    public long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idCorrOficinaRecaudacion;
        hash += (dniRecaudador != null ? dniRecaudador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudadorPK)) {
            return false;
        }
        TbRecaudadorPK other = (TbRecaudadorPK) object;
        if (this.idCorrOficinaRecaudacion != other.idCorrOficinaRecaudacion) {
            return false;
        }
        if ((this.dniRecaudador == null && other.dniRecaudador != null) || (this.dniRecaudador != null && !this.dniRecaudador.equals(other.dniRecaudador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ua.TbRecaudadorPK[ idCorrOficinaRecaudacion=" + idCorrOficinaRecaudacion + ", dniRecaudador=" + dniRecaudador + " ]";
    }
    
}