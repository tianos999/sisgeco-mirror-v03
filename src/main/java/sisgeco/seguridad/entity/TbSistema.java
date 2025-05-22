/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_sistema")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSistema.findAll", query = "SELECT t FROM TbSistema t"),
    @NamedQuery(name = "TbSistema.findByNumSistema", query = "SELECT t FROM TbSistema t WHERE t.numSistema = :numSistema"),
    @NamedQuery(name = "TbSistema.findByNombreSistema", query = "SELECT t FROM TbSistema t WHERE t.nombreSistema = :nombreSistema"),
    @NamedQuery(name = "TbSistema.findByNumSistemaPadre", query = "SELECT t FROM TbSistema t WHERE t.numSistemaPadre = :numSistemaPadre")})
public class TbSistema implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_sistema")
    private Integer numSistema;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nombre_sistema")
    private String nombreSistema;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_sistema_padre")
    private int numSistemaPadre;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "numSistema")
    private Collection<TbRoles> tbRolesCollection;

    public TbSistema() {
    }

    public TbSistema(Integer numSistema) {
        this.numSistema = numSistema;
    }

    public TbSistema(Integer numSistema, String nombreSistema, int numSistemaPadre) {
        this.numSistema = numSistema;
        this.nombreSistema = nombreSistema;
        this.numSistemaPadre = numSistemaPadre;
    }

    public Integer getNumSistema() {
        return numSistema;
    }

    public void setNumSistema(Integer numSistema) {
        this.numSistema = numSistema;
    }

    public String getNombreSistema() {
        return nombreSistema;
    }

    public void setNombreSistema(String nombreSistema) {
        this.nombreSistema = nombreSistema;
    }

    public int getNumSistemaPadre() {
        return numSistemaPadre;
    }

    public void setNumSistemaPadre(int numSistemaPadre) {
        this.numSistemaPadre = numSistemaPadre;
    }

    @XmlTransient
    public Collection<TbRoles> getTbRolesCollection() {
        return tbRolesCollection;
    }

    public void setTbRolesCollection(Collection<TbRoles> tbRolesCollection) {
        this.tbRolesCollection = tbRolesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSistema != null ? numSistema.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSistema)) {
            return false;
        }
        TbSistema other = (TbSistema) object;
        if ((this.numSistema == null && other.numSistema != null) || (this.numSistema != null && !this.numSistema.equals(other.numSistema))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbSistema[ numSistema=" + numSistema + " ]";
    }
    
}
