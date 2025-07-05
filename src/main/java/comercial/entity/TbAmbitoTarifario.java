/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author kelly
 */
@Entity
@Table(name = "tb_ambito_tarifario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAmbitoTarifario.findAll", query = "SELECT t FROM TbAmbitoTarifario t"),
    @NamedQuery(name = "TbAmbitoTarifario.findByIdAmbitoTarifario", query = "SELECT t FROM TbAmbitoTarifario t WHERE t.idAmbitoTarifario = :idAmbitoTarifario"),
    @NamedQuery(name = "TbAmbitoTarifario.findByCargoFijo", query = "SELECT t FROM TbAmbitoTarifario t WHERE t.cargoFijo = :cargoFijo"),
    @NamedQuery(name = "TbAmbitoTarifario.findByDescripcion", query = "SELECT t FROM TbAmbitoTarifario t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbAmbitoTarifario.findByHabilitado", query = "SELECT t FROM TbAmbitoTarifario t WHERE t.habilitado = :habilitado")})
public class TbAmbitoTarifario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_ambito_tarifario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAmbitoTarifario")
    @SequenceGenerator(name = "myGeneradorTbAmbitoTarifario", sequenceName = "se_corr_ambito_tarifario", allocationSize = 1)
    private Long idAmbitoTarifario;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "cargo_fijo")
    private BigDecimal cargoFijo;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @Column(name = "factor_ajuste_estrato_bajo")
    private BigDecimal factorAjusteEstratoBajo;
    @Column(name = "url_estructura_tarifaria")
    private String urlEstructuraTarifaria;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbAmbitoTarifario", fetch = FetchType.LAZY)
    private Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection;

    public TbAmbitoTarifario() {
    }

    public TbAmbitoTarifario(Long idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }

    public TbAmbitoTarifario(Long idAmbitoTarifario, BigDecimal cargoFijo, String descripcion, boolean habilitado) {
        this.idAmbitoTarifario = idAmbitoTarifario;
        this.cargoFijo = cargoFijo;
        this.descripcion = descripcion;
        this.habilitado = habilitado;
    }

    public Long getIdAmbitoTarifario() {
        return idAmbitoTarifario;
    }

    public void setIdAmbitoTarifario(Long idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }

    public BigDecimal getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(BigDecimal cargoFijo) {
        this.cargoFijo = cargoFijo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }
    
    public BigDecimal getFactorAjusteEstratoBajo() {
        return factorAjusteEstratoBajo;
    }

    public void setFactorAjusteEstratoBajo(BigDecimal factorAjusteEstratoBajo) {
        this.factorAjusteEstratoBajo = factorAjusteEstratoBajo;
    }
    
    public String getUrlEstructuraTarifaria() {
        return urlEstructuraTarifaria;
    }

    public void setUrlEstructuraTarifaria(String urlEstructuraTarifaria) {
        this.urlEstructuraTarifaria = urlEstructuraTarifaria;
    }
    
    @XmlTransient
    public Collection<TbAmbitoTarifarioCategoria> getTbAmbitoTarifarioCategoriaCollection() {
        return tbAmbitoTarifarioCategoriaCollection;
    }

    public void setTbAmbitoTarifarioCategoriaCollection(Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection) {
        this.tbAmbitoTarifarioCategoriaCollection = tbAmbitoTarifarioCategoriaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAmbitoTarifario != null ? idAmbitoTarifario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAmbitoTarifario)) {
            return false;
        }
        TbAmbitoTarifario other = (TbAmbitoTarifario) object;
        if ((this.idAmbitoTarifario == null && other.idAmbitoTarifario != null) || (this.idAmbitoTarifario != null && !this.idAmbitoTarifario.equals(other.idAmbitoTarifario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAmbitoTarifario[ idAmbitoTarifario=" + idAmbitoTarifario + " ]";
    }
}
