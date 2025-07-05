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
import jakarta.persistence.FetchType;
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
@Table(name = "tb_sector_comercial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSectorComercial.findAll", query = "SELECT t FROM TbSectorComercial t"),
    @NamedQuery(name = "TbSectorComercial.findByIdSectorComercial", query = "SELECT t FROM TbSectorComercial t WHERE t.tbSectorComercialPK.idSectorComercial = :idSectorComercial"),
    @NamedQuery(name = "TbSectorComercial.findByIdProvincia", query = "SELECT t FROM TbSectorComercial t WHERE t.tbSectorComercialPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSectorComercial.findByIdDistrito", query = "SELECT t FROM TbSectorComercial t WHERE t.tbSectorComercialPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSectorComercial.findByDescripcionSector", query = "SELECT t FROM TbSectorComercial t WHERE t.descripcionSector = :descripcionSector")})
public class TbSectorComercial implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSectorComercialPK tbSectorComercialPK;
    @Basic(optional = false)
    @Column(name = "descripcion_sector")
    private String descripcionSector;
    @Column(name = "gid_sector_comercial")
    private Long gidSectorComercial;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private Boolean habilitado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSectorComercial",fetch= FetchType.LAZY)
    private Collection<TbManzana> tbManzanaCollection;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbSectorComercial() {
    }

    public TbSectorComercial(TbSectorComercialPK tbSectorComercialPK) {
        this.tbSectorComercialPK = tbSectorComercialPK;
    }

    public TbSectorComercial(TbSectorComercialPK tbSectorComercialPK, String descripcionSector) {
        this.tbSectorComercialPK = tbSectorComercialPK;
        this.descripcionSector = descripcionSector;
    }

    public TbSectorComercial(int idSectorComercial, int idProvincia, int idDistrito) {
        this.tbSectorComercialPK = new TbSectorComercialPK(idSectorComercial, idProvincia, idDistrito);
    }

    public TbSectorComercialPK getTbSectorComercialPK() {
        return tbSectorComercialPK;
    }

    public void setTbSectorComercialPK(TbSectorComercialPK tbSectorComercialPK) {
        this.tbSectorComercialPK = tbSectorComercialPK;
    }

    public String getDescripcionSector() {
        return descripcionSector;
    }

    public void setDescripcionSector(String descripcionSector) {
        this.descripcionSector = descripcionSector;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Long getGidSectorComercial() {
        return gidSectorComercial;
    }

    public void setGidSectorComercial(Long gidSectorComercial) {
        this.gidSectorComercial = gidSectorComercial;
    }

    @XmlTransient
    public Collection<TbManzana> getTbManzanaCollection() {
        return tbManzanaCollection;
    }

    public void setTbManzanaCollection(Collection<TbManzana> tbManzanaCollection) {
        this.tbManzanaCollection = tbManzanaCollection;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSectorComercialPK != null ? tbSectorComercialPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorComercial)) {
            return false;
        }
        TbSectorComercial other = (TbSectorComercial) object;
        if ((this.tbSectorComercialPK == null && other.tbSectorComercialPK != null) || (this.tbSectorComercialPK != null && !this.tbSectorComercialPK.equals(other.tbSectorComercialPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSectorComercial[ tbSectorComercialPK=" + tbSectorComercialPK + " ]";
    }
    
}
