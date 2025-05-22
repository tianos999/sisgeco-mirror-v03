/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_via")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbVia.findAll", query = "SELECT t FROM TbVia t"),
    @NamedQuery(name = "TbVia.findByNumVia", query = "SELECT t FROM TbVia t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbVia.findByIdTipoViaT", query = "SELECT t FROM TbVia t WHERE t.idTipoViaT = :idTipoViaT"),
    @NamedQuery(name = "TbVia.findByDescripcionVia", query = "SELECT t FROM TbVia t WHERE t.descripcionVia = :descripcionVia"),
    @NamedQuery(name = "TbVia.findByIdVia", query = "SELECT t FROM TbVia t WHERE t.idVia = :idVia")})
public class TbVia implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_via")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbVia")
    @SequenceGenerator(name="myGeneradorTbVia", sequenceName="se_via",allocationSize=1)
    private Integer numVia;
    @Basic(optional = false)
    @Column(name = "id_tipo_via_t")
    private String idTipoViaT;
    @Basic(optional = false)
    @Column(name = "descripcion_via")
    private String descripcionVia;
    @Basic(optional = false)
    @Column(name = "id_via")
    private int idVia;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbVia", fetch= FetchType.LAZY)
    private Collection<TbPredioDireccion> tbPredioDireccionCollection;
    @Transient
    private String abreviaturaTipoVia;
    
    public TbVia() {
    }

    public TbVia(Integer numVia) {
        this.numVia = numVia;
    }

    public TbVia(Integer numVia, String idTipoViaT, String descripcionVia, int idVia) {
        this.numVia = numVia;
        this.idTipoViaT = idTipoViaT;
        this.descripcionVia = descripcionVia;
        this.idVia = idVia;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getIdTipoViaT() {
        return idTipoViaT;
    }

    public void setIdTipoViaT(String idTipoViaT) {
        this.idTipoViaT = idTipoViaT;
    }

    public String getDescripcionVia() {
        return descripcionVia;
    }

    public void setDescripcionVia(String descripcionVia) {
        this.descripcionVia = descripcionVia;
    }

    public int getIdVia() {
        return idVia;
    }

    public void setIdVia(int idVia) {
        this.idVia = idVia;
    }

    public String getAbreviaturaTipoVia() {
        return abreviaturaTipoVia;
    }

    public void setAbreviaturaTipoVia(String abreviaturaTipoVia) {
        this.abreviaturaTipoVia = abreviaturaTipoVia;
    }
    
    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @XmlTransient
    public Collection<TbPredioDireccion> getTbPredioDireccionCollection() {
        return tbPredioDireccionCollection;
    }

    public void setTbPredioDireccionCollection(Collection<TbPredioDireccion> tbPredioDireccionCollection) {
        this.tbPredioDireccionCollection = tbPredioDireccionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numVia != null ? numVia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbVia)) {
            return false;
        }
        TbVia other = (TbVia) object;
        if ((this.numVia == null && other.numVia != null) || (this.numVia != null && !this.numVia.equals(other.numVia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbVia[ numVia=" + numVia + " ]";
    }
    
}
