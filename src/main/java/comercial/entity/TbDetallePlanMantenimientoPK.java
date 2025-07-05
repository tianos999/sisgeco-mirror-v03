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
 * @author Vanessa
 */
@Embeddable
public class TbDetallePlanMantenimientoPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "num_plan_mantenimiento")
    private int numPlanMantenimiento;
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;

    public TbDetallePlanMantenimientoPK() {
    }

    public TbDetallePlanMantenimientoPK(int numPlanMantenimiento, String idMedidor) {
        this.numPlanMantenimiento = numPlanMantenimiento;
        this.idMedidor = idMedidor;
    }

    public int getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(int numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numPlanMantenimiento;
        hash += (idMedidor != null ? idMedidor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetallePlanMantenimientoPK)) {
            return false;
        }
        TbDetallePlanMantenimientoPK other = (TbDetallePlanMantenimientoPK) object;
        if (this.numPlanMantenimiento != other.numPlanMantenimiento) {
            return false;
        }
        if ((this.idMedidor == null && other.idMedidor != null) || (this.idMedidor != null && !this.idMedidor.equals(other.idMedidor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "controlmedidores.entity.TbDetallePlanMantenimientoPK[numPlanMantenimiento=" + numPlanMantenimiento + ", idMedidor=" + idMedidor + "]";
    }

}
