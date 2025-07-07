/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_marca")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMarca.findAll", query = "SELECT t FROM TbMarca t"),
    @NamedQuery(name = "TbMarca.findByIdMarca", query = "SELECT t FROM TbMarca t WHERE t.idMarca = :idMarca"),
    @NamedQuery(name = "TbMarca.findByDescripcion", query = "SELECT t FROM TbMarca t WHERE t.descripcion = :descripcion")})
public class TbMarca implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_marca")
    private String idMarca;
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMarca")
    private Collection<TbModeloMarca> tbModeloMarcaCollection;

    public TbMarca() {
    }

    public TbMarca(String idMarca) {
        this.idMarca = idMarca;
    }

    public String getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(String idMarca) {
        this.idMarca = idMarca;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<TbModeloMarca> getTbModeloMarcaCollection() {
        return tbModeloMarcaCollection;
    }

    public void setTbModeloMarcaCollection(Collection<TbModeloMarca> tbModeloMarcaCollection) {
        this.tbModeloMarcaCollection = tbModeloMarcaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMarca != null ? idMarca.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMarca)) {
            return false;
        }
        TbMarca other = (TbMarca) object;
        if ((this.idMarca == null && other.idMarca != null) || (this.idMarca != null && !this.idMarca.equals(other.idMarca))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMarca[ idMarca=" + idMarca + " ]";
    }
    
}
