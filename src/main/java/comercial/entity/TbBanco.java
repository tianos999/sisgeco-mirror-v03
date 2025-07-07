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
@Table(name = "tb_banco")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbBanco.findAll", query = "SELECT t FROM TbBanco t"),
    @NamedQuery(name = "TbBanco.findByIdBanco", query = "SELECT t FROM TbBanco t WHERE t.idBanco = :idBanco"),
    @NamedQuery(name = "TbBanco.findByDescripcion", query = "SELECT t FROM TbBanco t WHERE t.descripcion = :descripcion")})
public class TbBanco implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_banco")
    private Integer idBanco;
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbBanco")
    private Collection<TbCuentaBancaria> tbCuentaBancariaCollection;

    public TbBanco() {
    }

    public TbBanco(Integer idBanco) {
        this.idBanco = idBanco;
    }

    public Integer getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Integer idBanco) {
        this.idBanco = idBanco;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<TbCuentaBancaria> getTbCuentaBancariaCollection() {
        return tbCuentaBancariaCollection;
    }

    public void setTbCuentaBancariaCollection(Collection<TbCuentaBancaria> tbCuentaBancariaCollection) {
        this.tbCuentaBancariaCollection = tbCuentaBancariaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBanco != null ? idBanco.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbBanco)) {
            return false;
        }
        TbBanco other = (TbBanco) object;
        if ((this.idBanco == null && other.idBanco != null) || (this.idBanco != null && !this.idBanco.equals(other.idBanco))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbBanco[ idBanco=" + idBanco + " ]";
    }
    
}
