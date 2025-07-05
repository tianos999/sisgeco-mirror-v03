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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_pozo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPozo.findAll", query = "SELECT t FROM TbPozo t"),
    @NamedQuery(name = "TbPozo.findByIdProvincia", query = "SELECT t FROM TbPozo t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbPozo.findByIdDistrito", query = "SELECT t FROM TbPozo t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbPozo.findByDescripcion", query = "SELECT t FROM TbPozo t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbPozo.findByIdCorrPozo", query = "SELECT t FROM TbPozo t WHERE t.idCorrPozo = :idCorrPozo"),
        @NamedQuery(name = "TbPozo.findByHabilitado", query = "SELECT t FROM TbPozo t WHERE t.habilitado = :habilitado")})
public class TbPozo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 110)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "habilitado")
    private boolean habilitado;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_pozo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbPozo")
    @SequenceGenerator(name = "myGeneradorTbPozo", sequenceName = "se_corr_pozo_seq", allocationSize = 1)
    private Long idCorrPozo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPozo")
    private Collection<TbVale> tbValeCollection;
    public TbPozo() {
    }

    public TbPozo(Long idCorrPozo) {
        this.idCorrPozo = idCorrPozo;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TbPozo(Long idCorrPozo, int idProvincia, int idDistrito, String descripcion) {
        this.idCorrPozo = idCorrPozo;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcion = descripcion;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getIdCorrPozo() {
        return idCorrPozo;
    }

    public void setIdCorrPozo(Long idCorrPozo) {
        this.idCorrPozo = idCorrPozo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPozo != null ? idCorrPozo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPozo)) {
            return false;
        }
        TbPozo other = (TbPozo) object;
        if ((this.idCorrPozo == null && other.idCorrPozo != null) || (this.idCorrPozo != null && !this.idCorrPozo.equals(other.idCorrPozo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sa.TbPozo[ idCorrPozo=" + idCorrPozo + " ]";
    }

   @XmlTransient
    public Collection<TbVale> getTbValeCollection() {
        return tbValeCollection;
    }

    public void setTbValeCollection(Collection<TbVale> tbValeCollection) {
        this.tbValeCollection = tbValeCollection;
    }
}
