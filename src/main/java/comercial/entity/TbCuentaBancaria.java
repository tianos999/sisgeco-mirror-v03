/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_cuenta_bancaria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCuentaBancaria.findAll", query = "SELECT t FROM TbCuentaBancaria t"),
    @NamedQuery(name = "TbCuentaBancaria.findByIdBanco", query = "SELECT t FROM TbCuentaBancaria t WHERE t.tbCuentaBancariaPK.idBanco = :idBanco"),
    @NamedQuery(name = "TbCuentaBancaria.findByIdCta", query = "SELECT t FROM TbCuentaBancaria t WHERE t.tbCuentaBancariaPK.idCta = :idCta"),
    @NamedQuery(name = "TbCuentaBancaria.findByDescripcion", query = "SELECT t FROM TbCuentaBancaria t WHERE t.descripcion = :descripcion")})
public class TbCuentaBancaria implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCuentaBancariaPK tbCuentaBancariaPK;
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(mappedBy = "tbCuentaBancaria")
    private Collection<TbCliente> tbClienteCollection;
    @JoinColumn(name = "id_banco", referencedColumnName = "id_banco", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbBanco tbBanco;

    public TbCuentaBancaria() {
    }

    public TbCuentaBancaria(TbCuentaBancariaPK tbCuentaBancariaPK) {
        this.tbCuentaBancariaPK = tbCuentaBancariaPK;
    }

    public TbCuentaBancaria(int idBanco, int idCta) {
        this.tbCuentaBancariaPK = new TbCuentaBancariaPK(idBanco, idCta);
    }

    public TbCuentaBancariaPK getTbCuentaBancariaPK() {
        return tbCuentaBancariaPK;
    }

    public void setTbCuentaBancariaPK(TbCuentaBancariaPK tbCuentaBancariaPK) {
        this.tbCuentaBancariaPK = tbCuentaBancariaPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<TbCliente> getTbClienteCollection() {
        return tbClienteCollection;
    }

    public void setTbClienteCollection(Collection<TbCliente> tbClienteCollection) {
        this.tbClienteCollection = tbClienteCollection;
    }

    public TbBanco getTbBanco() {
        return tbBanco;
    }

    public void setTbBanco(TbBanco tbBanco) {
        this.tbBanco = tbBanco;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbCuentaBancariaPK != null ? tbCuentaBancariaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCuentaBancaria)) {
            return false;
        }
        TbCuentaBancaria other = (TbCuentaBancaria) object;
        if ((this.tbCuentaBancariaPK == null && other.tbCuentaBancariaPK != null) || (this.tbCuentaBancariaPK != null && !this.tbCuentaBancariaPK.equals(other.tbCuentaBancariaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCuentaBancaria[ tbCuentaBancariaPK=" + tbCuentaBancariaPK + " ]";
    }
    
}
