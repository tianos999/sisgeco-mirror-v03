/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author Vanessa
 */
@Entity
@Table(name = "tb_plan_mantenimiento")
@NamedQueries({
    @NamedQuery(name = "TbPlanMantenimiento.findAll", query = "SELECT t FROM TbPlanMantenimiento t"),
    @NamedQuery(name = "TbPlanMantenimiento.findByNumPlanMantenimiento", query = "SELECT t FROM TbPlanMantenimiento t WHERE t.numPlanMantenimiento = :numPlanMantenimiento"),
    @NamedQuery(name = "TbPlanMantenimiento.findByIdTipoPlanT", query = "SELECT t FROM TbPlanMantenimiento t WHERE t.idTipoPlanT = :idTipoPlanT"),
    @NamedQuery(name = "TbPlanMantenimiento.findByFecGeneracion", query = "SELECT t FROM TbPlanMantenimiento t WHERE t.fecGeneracion = :fecGeneracion"),
    @NamedQuery(name = "TbPlanMantenimiento.findByCantidad", query = "SELECT t FROM TbPlanMantenimiento t WHERE t.cantidad = :cantidad")})
public class TbPlanMantenimiento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_plan_mantenimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="my_entity_seq_gen7")
    @SequenceGenerator(name="my_entity_seq_gen7", sequenceName="se_plan_mantenimiento",allocationSize=1)
    private Integer numPlanMantenimiento;
    @Column(name = "id_tipo_plan_t")
    private String idTipoPlanT;
    @Column(name = "fec_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecGeneracion;
    @Column(name = "cantidad")
    private Integer cantidad;
    @Basic(optional = false)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPlanMantenimiento")
    private Collection<TbDetallePlanMantenimiento> tbDetallePlanMantenimientoCollection;

    public TbPlanMantenimiento() {
    }

    public TbPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public String getIdTipoPlanT() {
        return idTipoPlanT;
    }

    public void setIdTipoPlanT(String idTipoPlanT) {
        this.idTipoPlanT = idTipoPlanT;
    }

    public Date getFecGeneracion() {
        return fecGeneracion;
    }

    public void setFecGeneracion(Date fecGeneracion) {
        this.fecGeneracion = fecGeneracion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Collection<TbDetallePlanMantenimiento> getTbDetallePlanMantenimientoCollection() {
        return tbDetallePlanMantenimientoCollection;
    }

    public void setTbDetallePlanMantenimientoCollection(Collection<TbDetallePlanMantenimiento> tbDetallePlanMantenimientoCollection) {
        this.tbDetallePlanMantenimientoCollection = tbDetallePlanMantenimientoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPlanMantenimiento != null ? numPlanMantenimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPlanMantenimiento)) {
            return false;
        }
        TbPlanMantenimiento other = (TbPlanMantenimiento) object;
        if ((this.numPlanMantenimiento == null && other.numPlanMantenimiento != null) || (this.numPlanMantenimiento != null && !this.numPlanMantenimiento.equals(other.numPlanMantenimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "controlmedidores.entity.TbPlanMantenimiento[numPlanMantenimiento=" + numPlanMantenimiento + "]";
    }

}
