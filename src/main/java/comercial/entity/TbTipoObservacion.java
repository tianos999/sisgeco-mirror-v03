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
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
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
@Table(name = "tb_tipo_observacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoObservacion.findAll", query = "SELECT t FROM TbTipoObservacion t"),
    @NamedQuery(name = "TbTipoObservacion.findByCodTipoObservacion", query = "SELECT t FROM TbTipoObservacion t WHERE t.codTipoObservacion = :codTipoObservacion"),
    @NamedQuery(name = "TbTipoObservacion.findByDescripcion", query = "SELECT t FROM TbTipoObservacion t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbTipoObservacion.findByFlagImpedimento", query = "SELECT t FROM TbTipoObservacion t WHERE t.flagImpedimento = :flagImpedimento"),
    @NamedQuery(name = "TbTipoObservacion.findByTipoImpedimento", query = "SELECT t FROM TbTipoObservacion t WHERE t.tipoImpedimento = :tipoImpedimento"),
    @NamedQuery(name = "TbTipoObservacion.findByFlagValorizable", query = "SELECT t FROM TbTipoObservacion t WHERE t.flagValorizable = :flagValorizable"),
    @NamedQuery(name = "TbTipoObservacion.findByFlagImpedimentoTipiImpedimento", query = "SELECT t FROM TbTipoObservacion t WHERE t.flagImpedimento = :flagImpedimento  and t.tipoImpedimento = :tipoImpedimento")})
public class TbTipoObservacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "cod_tipo_observacion")
    private String codTipoObservacion;
    @Size(max = 100)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "flag_impedimento")
    private Boolean flagImpedimento;
    @Column(name = "tipo_impedimento")
    private String tipoImpedimento;
    @Column(name = "flag_valorizable")
    private Boolean flagValorizable;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoObservacion")
    private Collection<TbResultados> tbResultadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoObservacion")
    private Collection<TbImpedimentoActividad> tbImpedimentoActividadCollection;
    
    public TbTipoObservacion() {
    }

    public TbTipoObservacion(String codTipoObservacion) {
        this.codTipoObservacion = codTipoObservacion;
    }

    public String getCodTipoObservacion() {
        return codTipoObservacion;
    }

    public void setCodTipoObservacion(String codTipoObservacion) {
        this.codTipoObservacion = codTipoObservacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getFlagImpedimento() {
        return flagImpedimento;
    }

    public void setFlagImpedimento(Boolean flagImpedimento) {
        this.flagImpedimento = flagImpedimento;
    }

    public String getTipoImpedimento() {
        return tipoImpedimento;
    }

    public void setTipoImpedimento(String tipoImpedimento) {
        this.tipoImpedimento = tipoImpedimento;
    }

    public Boolean getFlagValorizable() {
        return flagValorizable;
    }

    public void setFlagValorizable(Boolean flagValorizable) {
        this.flagValorizable = flagValorizable;
    }

    @XmlTransient
    public Collection<TbResultados> getTbResultadosCollection() {
        return tbResultadosCollection;
    }

    public void setTbResultadosCollection(Collection<TbResultados> tbResultadosCollection) {
        this.tbResultadosCollection = tbResultadosCollection;
    }
    @XmlTransient
    public Collection<TbImpedimentoActividad> getTbImpedimentoActividadCollection() {
        return tbImpedimentoActividadCollection;
    }

    public void setTbImpedimentoActividadCollection(Collection<TbImpedimentoActividad> tbImpedimentoActividadCollection) {
        this.tbImpedimentoActividadCollection = tbImpedimentoActividadCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codTipoObservacion != null ? codTipoObservacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoObservacion)) {
            return false;
        }
        TbTipoObservacion other = (TbTipoObservacion) object;
        if ((this.codTipoObservacion == null && other.codTipoObservacion != null) || (this.codTipoObservacion != null && !this.codTipoObservacion.equals(other.codTipoObservacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "d.TbTipoObservacion[ codTipoObservacion=" + codTipoObservacion + " ]";
    }
    
}
