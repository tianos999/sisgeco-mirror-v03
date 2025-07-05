/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author Vanessa
 */
@Entity
@Table(name = "tb_detalle_plan_mantenimiento")
@NamedQueries({
    @NamedQuery(name = "TbDetallePlanMantenimiento.findAll", query = "SELECT t FROM TbDetallePlanMantenimiento t"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByNumPlanMantenimiento", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.tbDetallePlanMantenimientoPK.numPlanMantenimiento = :numPlanMantenimiento"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByObservacion", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByCriteri", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.criteri = :criteri"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByIdMedidor", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.tbDetallePlanMantenimientoPK.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByIdDistrito", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByIdProvincia", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByNumInscripcion", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbDetallePlanMantenimiento.findByEjecutado", query = "SELECT t FROM TbDetallePlanMantenimiento t WHERE t.ejecutado = :ejecutado")})
public class TbDetallePlanMantenimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbDetallePlanMantenimientoPK tbDetallePlanMantenimientoPK;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "criteri")
    private String criteri;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Column(name = "num_inscripcion")
    private int numInscripcion;
    @Column(name = "num_movimiento")
    private Integer numMovimiento;
    @Basic(optional = false)
    @Column(name = "ejecutado")
    private boolean ejecutado;
    @JoinColumn(name = "num_plan_mantenimiento", referencedColumnName = "num_plan_mantenimiento", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbPlanMantenimiento tbPlanMantenimiento;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbMedidor tbMedidor;

    public TbDetallePlanMantenimiento() {
    }

    public TbDetallePlanMantenimiento(TbDetallePlanMantenimientoPK tbDetallePlanMantenimientoPK) {
        this.tbDetallePlanMantenimientoPK = tbDetallePlanMantenimientoPK;
    }

    public TbDetallePlanMantenimiento(TbDetallePlanMantenimientoPK tbDetallePlanMantenimientoPK, int idDistrito, int idProvincia, boolean ejecutado) {
        this.tbDetallePlanMantenimientoPK = tbDetallePlanMantenimientoPK;
        this.idDistrito = idDistrito;
        this.idProvincia = idProvincia;
        this.ejecutado = ejecutado;
    }

    public TbDetallePlanMantenimiento(int numPlanMantenimiento, String idMedidor) {
        this.tbDetallePlanMantenimientoPK = new TbDetallePlanMantenimientoPK(numPlanMantenimiento, idMedidor);
    }

    public TbDetallePlanMantenimientoPK getTbDetallePlanMantenimientoPK() {
        return tbDetallePlanMantenimientoPK;
    }

    public void setTbDetallePlanMantenimientoPK(TbDetallePlanMantenimientoPK tbDetallePlanMantenimientoPK) {
        this.tbDetallePlanMantenimientoPK = tbDetallePlanMantenimientoPK;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

   
    public String getCriteri() {
        return criteri;
    }

    public void setCriteri(String criteri) {
        this.criteri = criteri;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(int numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean getEjecutado() {
        return ejecutado;
    }

    public void setEjecutado(boolean ejecutado) {
        this.ejecutado = ejecutado;
    }

    public TbPlanMantenimiento getTbPlanMantenimiento() {
        return tbPlanMantenimiento;
    }

    public void setTbPlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) {
        this.tbPlanMantenimiento = tbPlanMantenimiento;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbDetallePlanMantenimientoPK != null ? tbDetallePlanMantenimientoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetallePlanMantenimiento)) {
            return false;
        }
        TbDetallePlanMantenimiento other = (TbDetallePlanMantenimiento) object;
        if ((this.tbDetallePlanMantenimientoPK == null && other.tbDetallePlanMantenimientoPK != null) || (this.tbDetallePlanMantenimientoPK != null && !this.tbDetallePlanMantenimientoPK.equals(other.tbDetallePlanMantenimientoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "controlmedidores.entity.TbDetallePlanMantenimiento[tbDetallePlanMantenimientoPK=" + tbDetallePlanMantenimientoPK + "]";
    }
}
