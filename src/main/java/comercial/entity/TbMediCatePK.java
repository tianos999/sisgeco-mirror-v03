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
public class TbMediCatePK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "ambcod")
    private int ambcod;
    @Basic(optional = false)
    @Column(name = "cod_categoria")
    private int codCategoria;

    public TbMediCatePK() {
    }

    public TbMediCatePK(String idMedidor, int ambcod, int codCategoria) {
        this.idMedidor = idMedidor;
        this.ambcod = ambcod;
        this.codCategoria = codCategoria;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getAmbcod() {
        return ambcod;
    }

    public void setAmbcod(int ambcod) {
        this.ambcod = ambcod;
    }

    public int getCodCategoria() {
        return codCategoria;
    }

    public void setCodCategoria(int codCategoria) {
        this.codCategoria = codCategoria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMedidor != null ? idMedidor.hashCode() : 0);
        hash += (int) ambcod;
        hash += (int) codCategoria;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMediCatePK)) {
            return false;
        }
        TbMediCatePK other = (TbMediCatePK) object;
        if ((this.idMedidor == null && other.idMedidor != null) || (this.idMedidor != null && !this.idMedidor.equals(other.idMedidor))) {
            return false;
        }
        if (this.ambcod != other.ambcod) {
            return false;
        }
        if (this.codCategoria != other.codCategoria) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMediCatePK[ idMedidor=" + idMedidor + ", ambcod=" + ambcod + ", codCategoria=" + codCategoria + " ]";
    }
    
}
