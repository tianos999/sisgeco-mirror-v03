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
@Table(name = "tb_sector_desague")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSectorDesague.findAll", query = "SELECT t FROM TbSectorDesague t"),
    @NamedQuery(name = "TbSectorDesague.findByNumSectorDesague", query = "SELECT t FROM TbSectorDesague t WHERE t.tbSectorDesaguePK.numSectorDesague = :numSectorDesague"),
    @NamedQuery(name = "TbSectorDesague.findByIdProvincia", query = "SELECT t FROM TbSectorDesague t WHERE t.tbSectorDesaguePK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSectorDesague.findByIdDistrito", query = "SELECT t FROM TbSectorDesague t WHERE t.tbSectorDesaguePK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSectorDesague.findByDescripcion", query = "SELECT t FROM TbSectorDesague t WHERE t.descripcion = :descripcion")})
public class TbSectorDesague implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSectorDesaguePK tbSectorDesaguePK;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSectorDesague", fetch = FetchType.LAZY)
    private Collection<TbConexionDesague> tbConexionDesagueCollection;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbDistrito tbDistrito;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;

    public TbSectorDesague() {
    }

    public TbSectorDesague(TbSectorDesaguePK tbSectorDesaguePK) {
        this.tbSectorDesaguePK = tbSectorDesaguePK;
    }

    public TbSectorDesague(TbSectorDesaguePK tbSectorDesaguePK, String descripcion) {
        this.tbSectorDesaguePK = tbSectorDesaguePK;
        this.descripcion = descripcion;
    }

    public TbSectorDesague(int numSectorDesague, int idProvincia, int idDistrito) {
        this.tbSectorDesaguePK = new TbSectorDesaguePK(numSectorDesague, idProvincia, idDistrito);
    }

    public TbSectorDesaguePK getTbSectorDesaguePK() {
        return tbSectorDesaguePK;
    }

    public void setTbSectorDesaguePK(TbSectorDesaguePK tbSectorDesaguePK) {
        this.tbSectorDesaguePK = tbSectorDesaguePK;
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

    @XmlTransient
    public Collection<TbConexionDesague> getTbConexionDesagueCollection() {
        return tbConexionDesagueCollection;
    }

    public void setTbConexionDesagueCollection(Collection<TbConexionDesague> tbConexionDesagueCollection) {
        this.tbConexionDesagueCollection = tbConexionDesagueCollection;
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
        hash += (tbSectorDesaguePK != null ? tbSectorDesaguePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorDesague)) {
            return false;
        }
        TbSectorDesague other = (TbSectorDesague) object;
        if ((this.tbSectorDesaguePK == null && other.tbSectorDesaguePK != null) || (this.tbSectorDesaguePK != null && !this.tbSectorDesaguePK.equals(other.tbSectorDesaguePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSectorDesague[ tbSectorDesaguePK=" + tbSectorDesaguePK + " ]";
    }
}
