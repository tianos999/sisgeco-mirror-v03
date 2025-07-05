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
public class TbTipoClasificacionAccionAreaPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "cod_tipo_accion")
    private int codTipoAccion;
    @Basic(optional = false)
    @Column(name = "id_clasificacion_accion_t")
    private String idClasificacionAccionT;
    @Basic(optional = false)
    @Column(name = "id_area_t")
    private int idAreaT;


    @Basic(optional = false)
    @Column(name = "cod_sistema")
    private int codSistema;


    public TbTipoClasificacionAccionAreaPK() {
    }

    public TbTipoClasificacionAccionAreaPK(int codTipoAccion, String idClasificacionAccionT, int idAreaT, int codSistema) {
        this.codTipoAccion = codTipoAccion;
        this.idClasificacionAccionT = idClasificacionAccionT;
        this.idAreaT = idAreaT;
        this.codSistema = codSistema;
    }

    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getIdClasificacionAccionT() {
        return idClasificacionAccionT;
    }

    public void setIdClasificacionAccionT(String idClasificacionAccionT) {
        this.idClasificacionAccionT = idClasificacionAccionT;
    }

    public int getIdAreaT() {
        return idAreaT;
    }

    public void setIdAreaT(int idAreaT) {
        this.idAreaT = idAreaT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) codTipoAccion;
        hash += (idClasificacionAccionT != null ? idClasificacionAccionT.hashCode() : 0);
        hash += (int) idAreaT;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoClasificacionAccionAreaPK)) {
            return false;
        }
        TbTipoClasificacionAccionAreaPK other = (TbTipoClasificacionAccionAreaPK) object;
        if (this.codTipoAccion != other.codTipoAccion) {
            return false;
        }
        if ((this.idClasificacionAccionT == null && other.idClasificacionAccionT != null) || (this.idClasificacionAccionT != null && !this.idClasificacionAccionT.equals(other.idClasificacionAccionT))) {
            return false;
        }
        if (this.idAreaT != other.idAreaT) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTipoClasificacionAccionAreaPK[ codTipoAccion=" + codTipoAccion + ", idClasificacionAccionT=" + idClasificacionAccionT + ", idAreaT=" + idAreaT + " ]";
    }
    
}
