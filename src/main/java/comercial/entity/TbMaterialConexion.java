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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_material_conexion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMaterialConexion.findAll", query = "SELECT t FROM TbMaterialConexion t"),
    @NamedQuery(name = "TbMaterialConexion.findByIdMaterialConexion", query = "SELECT t FROM TbMaterialConexion t WHERE t.idMaterialConexion = :idMaterialConexion"),
    @NamedQuery(name = "TbMaterialConexion.findByUnimedMaterialConexion", query = "SELECT t FROM TbMaterialConexion t WHERE t.unimedMaterialConexion = :unimedMaterialConexion"),
    @NamedQuery(name = "TbMaterialConexion.findByDescripcionMaterialConexion", query = "SELECT t FROM TbMaterialConexion t WHERE t.descripcionMaterialConexion = :descripcionMaterialConexion")})
public class TbMaterialConexion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_material_conexion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMaterialConexion")
    @SequenceGenerator(name="myGeneradorTbMaterialConexion", sequenceName="se_corr_tb_mat_con",allocationSize=1)
    private Integer idMaterialConexion;
    @Column(name = "unimed_material_conexion")
    private String unimedMaterialConexion;
    @Column(name = "descripcion_material_conexion")
    private String descripcionMaterialConexion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMaterialConexion")
    private Collection<TbFactibilidadMat> tbFactibilidadMatCollection;

    public TbMaterialConexion() {
    }

    public TbMaterialConexion(Integer idMaterialConexion) {
        this.idMaterialConexion = idMaterialConexion;
    }

    public Integer getIdMaterialConexion() {
        return idMaterialConexion;
    }

    public void setIdMaterialConexion(Integer idMaterialConexion) {
        this.idMaterialConexion = idMaterialConexion;
    }

    public String getUnimedMaterialConexion() {
        return unimedMaterialConexion;
    }

    public void setUnimedMaterialConexion(String unimedMaterialConexion) {
        this.unimedMaterialConexion = unimedMaterialConexion;
    }

    public String getDescripcionMaterialConexion() {
        return descripcionMaterialConexion;
    }

    public void setDescripcionMaterialConexion(String descripcionMaterialConexion) {
        this.descripcionMaterialConexion = descripcionMaterialConexion;
    }

    @XmlTransient
    public Collection<TbFactibilidadMat> getTbFactibilidadMatCollection() {
        return tbFactibilidadMatCollection;
    }

    public void setTbFactibilidadMatCollection(Collection<TbFactibilidadMat> tbFactibilidadMatCollection) {
        this.tbFactibilidadMatCollection = tbFactibilidadMatCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMaterialConexion != null ? idMaterialConexion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMaterialConexion)) {
            return false;
        }
        TbMaterialConexion other = (TbMaterialConexion) object;
        if ((this.idMaterialConexion == null && other.idMaterialConexion != null) || (this.idMaterialConexion != null && !this.idMaterialConexion.equals(other.idMaterialConexion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMaterialConexion[ idMaterialConexion=" + idMaterialConexion + " ]";
    }
    
}
