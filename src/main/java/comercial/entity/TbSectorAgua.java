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
@Table(name = "tb_sector_agua")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSectorAgua.findAll", query = "SELECT t FROM TbSectorAgua t"),
    @NamedQuery(name = "TbSectorAgua.findByNumSectorAgua", query = "SELECT t FROM TbSectorAgua t WHERE t.tbSectorAguaPK.numSectorAgua = :numSectorAgua"),
    @NamedQuery(name = "TbSectorAgua.findByIdProvincia", query = "SELECT t FROM TbSectorAgua t WHERE t.tbSectorAguaPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSectorAgua.findByIdDistrito", query = "SELECT t FROM TbSectorAgua t WHERE t.tbSectorAguaPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSectorAgua.findByDescripcion", query = "SELECT t FROM TbSectorAgua t WHERE t.descripcion = :descripcion")})
public class TbSectorAgua implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSectorAguaPK tbSectorAguaPK;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @JoinColumn(name = "id_corr_sector_calidad_agua", referencedColumnName = "id_corr_sector_calidad_agua")
    @ManyToOne
    private TbSectorCalidadAgua tbSectorCalidadAgua;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbDistrito tbDistrito;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSectorAgua", fetch = FetchType.LAZY)
    private Collection<TbConexionAgua> tbConexionAguaCollection;
    
    
    public TbSectorAgua() {
    }

    public TbSectorAgua(TbSectorAguaPK tbSectorAguaPK) {
        this.tbSectorAguaPK = tbSectorAguaPK;
    }

    public TbSectorAgua(TbSectorAguaPK tbSectorAguaPK, String descripcion) {
        this.tbSectorAguaPK = tbSectorAguaPK;
        this.descripcion = descripcion;
    }

    public TbSectorAgua(int numSectorAgua, int idProvincia, int idDistrito) {
        this.tbSectorAguaPK = new TbSectorAguaPK(numSectorAgua, idProvincia, idDistrito);
    }

    public TbSectorAguaPK getTbSectorAguaPK() {
        return tbSectorAguaPK;
    }

    public void setTbSectorAguaPK(TbSectorAguaPK tbSectorAguaPK) {
        this.tbSectorAguaPK = tbSectorAguaPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TbSectorCalidadAgua getTbSectorCalidadAgua() {
        return tbSectorCalidadAgua;
    }

    public void setTbSectorCalidadAgua(TbSectorCalidadAgua tbSectorCalidadAgua) {
        this.tbSectorCalidadAgua = tbSectorCalidadAgua;
    }
    
    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @XmlTransient
    public Collection<TbConexionAgua> getTbConexionAguaCollection() {
        return tbConexionAguaCollection;
    }

    public void setTbConexionAguaCollection(Collection<TbConexionAgua> tbConexionAguaCollection) {
        this.tbConexionAguaCollection = tbConexionAguaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSectorAguaPK != null ? tbSectorAguaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorAgua)) {
            return false;
        }
        TbSectorAgua other = (TbSectorAgua) object;
        if ((this.tbSectorAguaPK == null && other.tbSectorAguaPK != null) || (this.tbSectorAguaPK != null && !this.tbSectorAguaPK.equals(other.tbSectorAguaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSectorAgua[ tbSectorAguaPK=" + tbSectorAguaPK + " ]";
    }
}
