/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_roles_predeterminados_roles")
@NamedQueries({
    @NamedQuery(name = "TbRolesPredeterminadosRoles.findAll", query = "SELECT t FROM TbRolesPredeterminadosRoles t"),
    @NamedQuery(name = "TbRolesPredeterminadosRoles.findByNumRolPredeterminado", query = "SELECT t FROM TbRolesPredeterminadosRoles t WHERE t.tbRolesPredeterminadosRolesPK.numRolPredeterminado = :numRolPredeterminado"),
    @NamedQuery(name = "TbRolesPredeterminadosRoles.findByNumRol", query = "SELECT t FROM TbRolesPredeterminadosRoles t WHERE t.tbRolesPredeterminadosRolesPK.numRol = :numRol"),
    @NamedQuery(name = "TbRolesPredeterminadosRoles.findByFlag", query = "SELECT t FROM TbRolesPredeterminadosRoles t WHERE t.flag = :flag")})
public class TbRolesPredeterminadosRoles implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbRolesPredeterminadosRolesPK tbRolesPredeterminadosRolesPK;
    @Column(name = "flag")
    private Boolean flag;
    @JoinColumn(name = "num_rol_predeterminado", referencedColumnName = "num_rol_predeterminado", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbRolesPredeterminados tbRolesPredeterminados;
    @JoinColumn(name = "num_rol", referencedColumnName = "num_rol", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbRoles tbRoles;

    public TbRolesPredeterminadosRoles() {
    }

    public TbRolesPredeterminadosRoles(TbRolesPredeterminadosRolesPK tbRolesPredeterminadosRolesPK) {
        this.tbRolesPredeterminadosRolesPK = tbRolesPredeterminadosRolesPK;
    }

    public TbRolesPredeterminadosRoles(int numRolPredeterminado, long numRol) {
        this.tbRolesPredeterminadosRolesPK = new TbRolesPredeterminadosRolesPK(numRolPredeterminado, numRol);
    }

    public TbRolesPredeterminadosRolesPK getTbRolesPredeterminadosRolesPK() {
        return tbRolesPredeterminadosRolesPK;
    }

    public void setTbRolesPredeterminadosRolesPK(TbRolesPredeterminadosRolesPK tbRolesPredeterminadosRolesPK) {
        this.tbRolesPredeterminadosRolesPK = tbRolesPredeterminadosRolesPK;
    }

    public Boolean getFlag() {
        return flag;
    }

    public void setFlag(Boolean flag) {
        this.flag = flag;
    }

    public TbRolesPredeterminados getTbRolesPredeterminados() {
        return tbRolesPredeterminados;
    }

    public void setTbRolesPredeterminados(TbRolesPredeterminados tbRolesPredeterminados) {
        this.tbRolesPredeterminados = tbRolesPredeterminados;
    }

    public TbRoles getTbRoles() {
        return tbRoles;
    }

    public void setTbRoles(TbRoles tbRoles) {
        this.tbRoles = tbRoles;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbRolesPredeterminadosRolesPK != null ? tbRolesPredeterminadosRolesPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRolesPredeterminadosRoles)) {
            return false;
        }
        TbRolesPredeterminadosRoles other = (TbRolesPredeterminadosRoles) object;
        if ((this.tbRolesPredeterminadosRolesPK == null && other.tbRolesPredeterminadosRolesPK != null) || (this.tbRolesPredeterminadosRolesPK != null && !this.tbRolesPredeterminadosRolesPK.equals(other.tbRolesPredeterminadosRolesPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbRolesPredeterminadosRoles[ tbRolesPredeterminadosRolesPK=" + tbRolesPredeterminadosRolesPK + " ]";
    }
    
}
