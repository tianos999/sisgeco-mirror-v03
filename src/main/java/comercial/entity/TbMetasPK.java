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
public class TbMetasPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "cod_tipo_accion")
    private int codTipoAccion;
    @Basic(optional = false)
    @Column(name = "anio")
    private String anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private String mes;

    public TbMetasPK() {
    }

    public TbMetasPK(int codTipoAccion, String anio, String mes) {
        this.codTipoAccion = codTipoAccion;
        this.anio = anio;
        this.mes = mes;
    }

    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) codTipoAccion;
        hash += (anio != null ? anio.hashCode() : 0);
        hash += (mes != null ? mes.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMetasPK)) {
            return false;
        }
        TbMetasPK other = (TbMetasPK) object;
        if (this.codTipoAccion != other.codTipoAccion) {
            return false;
        }
        if ((this.anio == null && other.anio != null) || (this.anio != null && !this.anio.equals(other.anio))) {
            return false;
        }
        if ((this.mes == null && other.mes != null) || (this.mes != null && !this.mes.equals(other.mes))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMetasPK[ codTipoAccion=" + codTipoAccion + ", anio=" + anio + ", mes=" + mes + " ]";
    }
    
}
