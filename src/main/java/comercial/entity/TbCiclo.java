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
@Table(name = "tb_ciclo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCiclo.findAll", query = "SELECT t FROM TbCiclo t"),
    @NamedQuery(name = "TbCiclo.findByIdCiclo", query = "SELECT t FROM TbCiclo t WHERE t.tbCicloPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbCiclo.findByIdProvinciaCiclo", query = "SELECT t FROM TbCiclo t WHERE t.tbCicloPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbCiclo.findByIdDistritoCiclo", query = "SELECT t FROM TbCiclo t WHERE t.tbCicloPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(name = "TbCiclo.findByDescripcion", query = "SELECT t FROM TbCiclo t WHERE t.descripcion = :descripcion")
})
public class TbCiclo implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCicloPK tbCicloPK;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "vigente")
    private boolean vigente;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCiclo")
    private Collection<TbSuministro> tbSuministroCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCiclo")
    private Collection<TbCicloMedicion> tbCicloMedicionCollection;
    @JoinColumns({
        @JoinColumn(name = "id_provincia_ciclo", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito_ciclo", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbCiclo() {
    }

    public TbCiclo(TbCicloPK tbCicloPK) {
        this.tbCicloPK = tbCicloPK;
    }

    public TbCiclo(TbCicloPK tbCicloPK, String descripcion, boolean vigente) {
        this.tbCicloPK = tbCicloPK;
        this.descripcion = descripcion;
        this.vigente = vigente;
    }

    public TbCiclo(int idCiclo, int idProvinciaCiclo, int idDistritoCiclo) {
        this.tbCicloPK = new TbCicloPK(idCiclo, idProvinciaCiclo, idDistritoCiclo);
    }

    public TbCicloPK getTbCicloPK() {
        return tbCicloPK;
    }

    public void setTbCicloPK(TbCicloPK tbCicloPK) {
        this.tbCicloPK = tbCicloPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }
    
    @XmlTransient
    public Collection<TbSuministro> getTbSuministroCollection() {
        return tbSuministroCollection;
    }

    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
        this.tbSuministroCollection = tbSuministroCollection;
    }

    @XmlTransient
    public Collection<TbCicloMedicion> getTbCicloMedicionCollection() {
        return tbCicloMedicionCollection;
    }

    public void setTbCicloMedicionCollection(Collection<TbCicloMedicion> tbCicloMedicionCollection) {
        this.tbCicloMedicionCollection = tbCicloMedicionCollection;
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
        hash += (tbCicloPK != null ? tbCicloPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCiclo)) {
            return false;
        }
        TbCiclo other = (TbCiclo) object;
        if ((this.tbCicloPK == null && other.tbCicloPK != null) || (this.tbCicloPK != null && !this.tbCicloPK.equals(other.tbCicloPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCiclo[ tbCicloPK=" + tbCicloPK + " ]";
    }
    
}
