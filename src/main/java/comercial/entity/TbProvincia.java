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
@Table(name = "tb_provincia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProvincia.findAll", query = "SELECT t FROM TbProvincia t"),
    @NamedQuery(name = "TbProvincia.findByIdProvincia", query = "SELECT t FROM TbProvincia t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProvincia.findByDescripcionProvincia", query = "SELECT t FROM TbProvincia t WHERE t.descripcionProvincia = :descripcionProvincia")})
public class TbProvincia implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Basic(optional = false)
    @Column(name = "descripcion_provincia")
    private String descripcionProvincia;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProvincia")
    private Collection<TbDistrito> tbDistritoCollection;

    public TbProvincia() {
    }

    public TbProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public TbProvincia(Integer idProvincia, String descripcionProvincia) {
        this.idProvincia = idProvincia;
        this.descripcionProvincia = descripcionProvincia;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    @XmlTransient
    public Collection<TbDistrito> getTbDistritoCollection() {
        return tbDistritoCollection;
    }

    public void setTbDistritoCollection(Collection<TbDistrito> tbDistritoCollection) {
        this.tbDistritoCollection = tbDistritoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProvincia != null ? idProvincia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProvincia)) {
            return false;
        }
        TbProvincia other = (TbProvincia) object;
        if ((this.idProvincia == null && other.idProvincia != null) || (this.idProvincia != null && !this.idProvincia.equals(other.idProvincia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProvincia[ idProvincia=" + idProvincia + " ]";
    }
    
}
