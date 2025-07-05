/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacosta
 */
@Embeddable
public class TbDetalleMantenimientoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_mantenimiento")
    private int idMantenimiento;
    @Basic(optional = false)
    @Column(name = "id_material")
    private String idMaterial;

    public TbDetalleMantenimientoPK() {
    }

    public TbDetalleMantenimientoPK(int idMantenimiento, String idMaterial) {
        this.idMantenimiento = idMantenimiento;
        this.idMaterial = idMaterial;
    }

    public int getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(int idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public String getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(String idMaterial) {
        this.idMaterial = idMaterial;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idMantenimiento;
        hash += (idMaterial != null ? idMaterial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetalleMantenimientoPK)) {
            return false;
        }
        TbDetalleMantenimientoPK other = (TbDetalleMantenimientoPK) object;
        if (this.idMantenimiento != other.idMantenimiento) {
            return false;
        }
        if ((this.idMaterial == null && other.idMaterial != null) || (this.idMaterial != null && !this.idMaterial.equals(other.idMaterial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDetalleMantenimientoPK[ idMantenimiento=" + idMantenimiento + ", idMaterial=" + idMaterial + " ]";
    }
    
}
