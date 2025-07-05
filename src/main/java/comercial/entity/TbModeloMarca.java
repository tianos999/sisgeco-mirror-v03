/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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
@Table(name = "tb_modelo_marca")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbModeloMarca.findAll", query = "SELECT t FROM TbModeloMarca t"),
    @NamedQuery(name = "TbModeloMarca.findByIdMarca", query = "SELECT t FROM TbModeloMarca t WHERE t.tbModeloMarcaPK.idMarca = :idMarca"),
    @NamedQuery(name = "TbModeloMarca.findByIdModelo", query = "SELECT t FROM TbModeloMarca t WHERE t.tbModeloMarcaPK.idModelo = :idModelo"),
    @NamedQuery(name = "TbModeloMarca.findByDescripcion", query = "SELECT t FROM TbModeloMarca t WHERE t.descripcion = :descripcion")})
public class TbModeloMarca implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbModeloMarcaPK tbModeloMarcaPK;
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbModeloMarca")
    private Collection<TbMedidor> tbMedidorCollection;
    @JoinColumn(name = "id_marca", referencedColumnName = "id_marca", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbMarca tbMarca;

    public TbModeloMarca() {
    }

    public TbModeloMarca(TbModeloMarcaPK tbModeloMarcaPK) {
        this.tbModeloMarcaPK = tbModeloMarcaPK;
    }

    public TbModeloMarca(String idMarca, String idModelo) {
        this.tbModeloMarcaPK = new TbModeloMarcaPK(idMarca, idModelo);
    }

    public TbModeloMarcaPK getTbModeloMarcaPK() {
        return tbModeloMarcaPK;
    }

    public void setTbModeloMarcaPK(TbModeloMarcaPK tbModeloMarcaPK) {
        this.tbModeloMarcaPK = tbModeloMarcaPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<TbMedidor> getTbMedidorCollection() {
        return tbMedidorCollection;
    }

    public void setTbMedidorCollection(Collection<TbMedidor> tbMedidorCollection) {
        this.tbMedidorCollection = tbMedidorCollection;
    }

    public TbMarca getTbMarca() {
        return tbMarca;
    }

    public void setTbMarca(TbMarca tbMarca) {
        this.tbMarca = tbMarca;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbModeloMarcaPK != null ? tbModeloMarcaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbModeloMarca)) {
            return false;
        }
        TbModeloMarca other = (TbModeloMarca) object;
        if ((this.tbModeloMarcaPK == null && other.tbModeloMarcaPK != null) || (this.tbModeloMarcaPK != null && !this.tbModeloMarcaPK.equals(other.tbModeloMarcaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbModeloMarca[ tbModeloMarcaPK=" + tbModeloMarcaPK + " ]";
    }
    
}
