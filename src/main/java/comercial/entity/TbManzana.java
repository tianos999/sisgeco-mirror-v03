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
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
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
@Table(name = "tb_manzana")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbManzana.findAll", query = "SELECT t FROM TbManzana t"),
    @NamedQuery(name = "TbManzana.findByIdManzana", query = "SELECT t FROM TbManzana t WHERE t.tbManzanaPK.idManzana = :idManzana"),
    @NamedQuery(name = "TbManzana.findByIdSectorComercial", query = "SELECT t FROM TbManzana t WHERE t.tbManzanaPK.idSectorComercial = :idSectorComercial"),
    @NamedQuery(name = "TbManzana.findByIdProvincia", query = "SELECT t FROM TbManzana t WHERE t.tbManzanaPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbManzana.findByIdDistrito", query = "SELECT t FROM TbManzana t WHERE t.tbManzanaPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbManzana.findByDescripcionManzana", query = "SELECT t FROM TbManzana t WHERE t.descripcionManzana = :descripcionManzana")})
public class TbManzana implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbManzanaPK tbManzanaPK;
    @Basic(optional = false)
    @Column(name = "descripcion_manzana")
    private String descripcionManzana;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbManzana")
    private Collection<TbPredio> tbPredioCollection;
    @JoinColumns({
        @JoinColumn(name = "id_sector_comercial", referencedColumnName = "id_sector_comercial", insertable = false, updatable = false),
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private TbSectorComercial tbSectorComercial;

    public TbManzana() {
    }

    public TbManzana(TbManzanaPK tbManzanaPK) {
        this.tbManzanaPK = tbManzanaPK;
    }

    public TbManzana(TbManzanaPK tbManzanaPK, String descripcionManzana) {
        this.tbManzanaPK = tbManzanaPK;
        this.descripcionManzana = descripcionManzana;
    }

    public TbManzana(int idManzana, int idSectorComercial, int idProvincia, int idDistrito) {
        this.tbManzanaPK = new TbManzanaPK(idManzana, idSectorComercial, idProvincia, idDistrito);
    }

    public TbManzanaPK getTbManzanaPK() {
        return tbManzanaPK;
    }

    public void setTbManzanaPK(TbManzanaPK tbManzanaPK) {
        this.tbManzanaPK = tbManzanaPK;
    }

    public String getDescripcionManzana() {
        return descripcionManzana;
    }

    public void setDescripcionManzana(String descripcionManzana) {
        this.descripcionManzana = descripcionManzana;
    }

    @XmlTransient
    public Collection<TbPredio> getTbPredioCollection() {
        return tbPredioCollection;
    }

    public void setTbPredioCollection(Collection<TbPredio> tbPredioCollection) {
        this.tbPredioCollection = tbPredioCollection;
    }

    public TbSectorComercial getTbSectorComercial() {
        return tbSectorComercial;
    }

    public void setTbSectorComercial(TbSectorComercial tbSectorComercial) {
        this.tbSectorComercial = tbSectorComercial;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbManzanaPK != null ? tbManzanaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbManzana)) {
            return false;
        }
        TbManzana other = (TbManzana) object;
        if ((this.tbManzanaPK == null && other.tbManzanaPK != null) || (this.tbManzanaPK != null && !this.tbManzanaPK.equals(other.tbManzanaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbManzana[ tbManzanaPK=" + tbManzanaPK + " ]";
    }
    
}
