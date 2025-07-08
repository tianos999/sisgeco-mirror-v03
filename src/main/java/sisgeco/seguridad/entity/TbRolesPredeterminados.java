/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_roles_predeterminados")
@NamedQueries({
    @NamedQuery(name = "TbRolesPredeterminados.findAll", query = "SELECT t FROM TbRolesPredeterminados t ORDER BY t.numRolPredeterminado"),
    @NamedQuery(name = "TbRolesPredeterminados.findByNumRolPredeterminado", query = "SELECT t FROM TbRolesPredeterminados t WHERE t.numRolPredeterminado = :numRolPredeterminado"),
    @NamedQuery(name = "TbRolesPredeterminados.findByDescripcion", query = "SELECT t FROM TbRolesPredeterminados t WHERE t.descripcion = :descripcion")})
public class TbRolesPredeterminados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull    
    @Column(name = "num_rol_predeterminado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRolesPredeterminados")
    @SequenceGenerator(name="myGeneradorTbRolesPredeterminados", sequenceName="tb_motivo_bloqueo_num_motivo_bloqueo_seq",allocationSize=1)
    private Integer numRolPredeterminado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRolesPredeterminados",fetch= FetchType.LAZY)
    private Collection<TbRolesPredeterminadosRoles> tbRolesPredeterminadosRolesCollection;

    public TbRolesPredeterminados() {
    }

    public TbRolesPredeterminados(Integer numRolPredeterminado) {
        this.numRolPredeterminado = numRolPredeterminado;
    }

    public TbRolesPredeterminados(Integer numRolPredeterminado, String descripcion) {
        this.numRolPredeterminado = numRolPredeterminado;
        this.descripcion = descripcion;
    }

    public Integer getNumRolPredeterminado() {
        return numRolPredeterminado;
    }

    public void setNumRolPredeterminado(Integer numRolPredeterminado) {
        this.numRolPredeterminado = numRolPredeterminado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Collection<TbRolesPredeterminadosRoles> getTbRolesPredeterminadosRolesCollection() {
        return tbRolesPredeterminadosRolesCollection;
    }

    public void setTbRolesPredeterminadosRolesCollection(Collection<TbRolesPredeterminadosRoles> tbRolesPredeterminadosRolesCollection) {
        this.tbRolesPredeterminadosRolesCollection = tbRolesPredeterminadosRolesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numRolPredeterminado != null ? numRolPredeterminado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRolesPredeterminados)) {
            return false;
        }
        TbRolesPredeterminados other = (TbRolesPredeterminados) object;
        if ((this.numRolPredeterminado == null && other.numRolPredeterminado != null) || (this.numRolPredeterminado != null && !this.numRolPredeterminado.equals(other.numRolPredeterminado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbRolesPredeterminados[ numRolPredeterminado=" + numRolPredeterminado + " ]";
    }
    
}
