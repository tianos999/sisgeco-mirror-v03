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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_localidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbLocalidad.findAll", query = "SELECT t FROM TbLocalidad t"),
    @NamedQuery(name = "TbLocalidad.findByIdCorrLocalidad", query = "SELECT t FROM TbLocalidad t WHERE t.idCorrLocalidad = :idCorrLocalidad"),
    @NamedQuery(name = "TbLocalidad.findByDescripcionLocalidad", query = "SELECT t FROM TbLocalidad t WHERE t.descripcionLocalidad = :descripcionLocalidad")})
public class TbLocalidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneratorTbLocalidad")
    @SequenceGenerator(name="myGeneratorTbLocalidad", sequenceName="tb_localidad_id_corr_localidad_seq")
    @Basic(optional = false)
    @Column(name = "id_corr_localidad", nullable = false)
    private Long idCorrLocalidad;
    @Basic(optional = false)
    @Column(name = "descripcion_localidad", nullable = false, length = 300)
    private String descripcionLocalidad;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbLocalidad")
    private Collection<TbLocalidadParametros> tbLocalidadParametrosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbLocalidad")
    private Collection<TbDiasNegociacion> tbDiasNegociacionCollection;
    
    public TbLocalidad() {
    }

    public TbLocalidad(Long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public TbLocalidad(Long idCorrLocalidad, String descripcionLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
        this.descripcionLocalidad = descripcionLocalidad;
    }

    public Long getIdCorrLocalidad() {
        return idCorrLocalidad;
    }

    public void setIdCorrLocalidad(Long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public String getDescripcionLocalidad() {
        return descripcionLocalidad;
    }

    public void setDescripcionLocalidad(String descripcionLocalidad) {
        this.descripcionLocalidad = descripcionLocalidad;
    }
    
    @XmlTransient
    public Collection<TbLocalidadParametros> getTbLocalidadParametrosCollection() {
        return tbLocalidadParametrosCollection;
    }

    public void setTbLocalidadParametrosCollection(Collection<TbLocalidadParametros> tbLocalidadParametrosCollection) {
        this.tbLocalidadParametrosCollection = tbLocalidadParametrosCollection;
    }

    @XmlTransient
    public Collection<TbDiasNegociacion> getTbDiasNegociacionCollection() {
        return tbDiasNegociacionCollection;
    }

    public void setTbDiasNegociacionCollection(Collection<TbDiasNegociacion> tbDiasNegociacionCollection) {
        this.tbDiasNegociacionCollection = tbDiasNegociacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrLocalidad != null ? idCorrLocalidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLocalidad)) {
            return false;
        }
        TbLocalidad other = (TbLocalidad) object;
        if ((this.idCorrLocalidad == null && other.idCorrLocalidad != null) || (this.idCorrLocalidad != null && !this.idCorrLocalidad.equals(other.idCorrLocalidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbLocalidad[ idCorrLocalidad=" + idCorrLocalidad + " ]";
    }
    
}
