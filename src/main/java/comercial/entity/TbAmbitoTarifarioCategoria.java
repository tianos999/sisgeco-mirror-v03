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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author kelly
 */
@Entity
@Table(name = "tb_ambito_tarifario_categoria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAmbitoTarifarioCategoria.findAll", query = "SELECT t FROM TbAmbitoTarifarioCategoria t"),
    @NamedQuery(name = "TbAmbitoTarifarioCategoria.findByIdAmbitoTarifarioCategoria", query = "SELECT t FROM TbAmbitoTarifarioCategoria t WHERE t.idAmbitoTarifarioCategoria = :idAmbitoTarifarioCategoria")})
public class TbAmbitoTarifarioCategoria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_ambito_tarifario_categoria")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAmbitoTarifarioCategoria")
    @SequenceGenerator(name = "myGeneradorTbAmbitoTarifarioCategoria", sequenceName = "se_corr_ambito_tarifario_categoria", allocationSize = 1)
    private Long idAmbitoTarifarioCategoria;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean habilitado;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbAmbitoTarifarioCategoria")
    private TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbAmbitoTarifarioCategoria")
    private Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbAmbitoTarifarioCategoria")
    private Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria")
    @ManyToOne(optional = false)
    private TbCategoria tbCategoria;
    @JoinColumn(name = "id_ambito_tarifario", referencedColumnName = "id_ambito_tarifario")
    @ManyToOne(optional = false)
    private TbAmbitoTarifario tbAmbitoTarifario;

    public TbAmbitoTarifarioCategoria() {
    }

    public TbAmbitoTarifarioCategoria(Long idAmbitoTarifarioCategoria) {
        this.idAmbitoTarifarioCategoria = idAmbitoTarifarioCategoria;
    }

    public Long getIdAmbitoTarifarioCategoria() {
        return idAmbitoTarifarioCategoria;
    }

    public void setIdAmbitoTarifarioCategoria(Long idAmbitoTarifarioCategoria) {
        this.idAmbitoTarifarioCategoria = idAmbitoTarifarioCategoria;
    }

    public TbAmbitoTarifarioCategoriaVolumenMinimo getTbAmbitoTarifarioCategoriaVolumenMinimo() {
        return tbAmbitoTarifarioCategoriaVolumenMinimo;
    }

    public void setTbAmbitoTarifarioCategoriaVolumenMinimo(TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo) {
        this.tbAmbitoTarifarioCategoriaVolumenMinimo = tbAmbitoTarifarioCategoriaVolumenMinimo;
    }

    @XmlTransient
    public Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> getTbAmbitoTarifarioCategoriaVolumenesAsignadosCollection() {
        return tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection;
    }

    public void setTbAmbitoTarifarioCategoriaVolumenesAsignadosList(Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection) {
        this.tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection = tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection;
    }

    @XmlTransient
    public Collection<TbAmbitoTarifarioTarifa> getTbAmbitoTarifarioTarifaCollection() {
        return tbAmbitoTarifarioTarifaCollection;
    }

    public void setTbAmbitoTarifarioTarifaCollection(Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection) {
        this.tbAmbitoTarifarioTarifaCollection = tbAmbitoTarifarioTarifaCollection;
    }

    public TbAmbitoTarifario getTbAmbitoTarifario() {
        return tbAmbitoTarifario;
    }

    public void setTbAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) {
        this.tbAmbitoTarifario = tbAmbitoTarifario;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAmbitoTarifarioCategoria != null ? idAmbitoTarifarioCategoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAmbitoTarifarioCategoria)) {
            return false;
        }
        TbAmbitoTarifarioCategoria other = (TbAmbitoTarifarioCategoria) object;
        if ((this.idAmbitoTarifarioCategoria == null && other.idAmbitoTarifarioCategoria != null) || (this.idAmbitoTarifarioCategoria != null && !this.idAmbitoTarifarioCategoria.equals(other.idAmbitoTarifarioCategoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAmbitoTarifarioCategoria[ idAmbitoTarifarioCategoria=" + idAmbitoTarifarioCategoria + ", idAmbitoTarifario=" + tbAmbitoTarifario.getIdAmbitoTarifario() +" ]";
    }
}
