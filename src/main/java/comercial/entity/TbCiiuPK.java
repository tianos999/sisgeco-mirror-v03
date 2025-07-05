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
public class TbCiiuPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_seccion")
    private char idSeccion;
    @Basic(optional = false)
    @Column(name = "id_division")
    private String idDivision;
    @Basic(optional = false)
    @Column(name = "id_grupo")
    private String idGrupo;
    @Basic(optional = false)
    @Column(name = "id_clase")
    private String idClase;

    public TbCiiuPK() {
    }

    public TbCiiuPK(char idSeccion, String idDivision, String idGrupo, String idClase) {
        this.idSeccion = idSeccion;
        this.idDivision = idDivision;
        this.idGrupo = idGrupo;
        this.idClase = idClase;
    }

    public char getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(char idSeccion) {
        this.idSeccion = idSeccion;
    }

    public String getIdDivision() {
        return idDivision;
    }

    public void setIdDivision(String idDivision) {
        this.idDivision = idDivision;
    }

    public String getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(String idGrupo) {
        this.idGrupo = idGrupo;
    }

    public String getIdClase() {
        return idClase;
    }

    public void setIdClase(String idClase) {
        this.idClase = idClase;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idSeccion;
        hash += (idDivision != null ? idDivision.hashCode() : 0);
        hash += (idGrupo != null ? idGrupo.hashCode() : 0);
        hash += (idClase != null ? idClase.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCiiuPK)) {
            return false;
        }
        TbCiiuPK other = (TbCiiuPK) object;
        if (this.idSeccion != other.idSeccion) {
            return false;
        }
        if ((this.idDivision == null && other.idDivision != null) || (this.idDivision != null && !this.idDivision.equals(other.idDivision))) {
            return false;
        }
        if ((this.idGrupo == null && other.idGrupo != null) || (this.idGrupo != null && !this.idGrupo.equals(other.idGrupo))) {
            return false;
        }
        if ((this.idClase == null && other.idClase != null) || (this.idClase != null && !this.idClase.equals(other.idClase))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadescomercial.TbCiiuPK[ idSeccion=" + idSeccion + ", idDivision=" + idDivision + ", idGrupo=" + idGrupo + ", idClase=" + idClase + " ]";
    }
    
}
