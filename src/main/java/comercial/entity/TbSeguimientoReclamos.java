/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_seguimiento_reclamos")
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoReclamos.findAll", query = "SELECT t FROM TbSeguimientoReclamos t"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByIdCorrSeguimientoReclamos", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.idCorrSeguimientoReclamos = :idCorrSeguimientoReclamos"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoReclamos.findByIdUsuario", query = "SELECT t FROM TbSeguimientoReclamos t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoReclamos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE, generator= "myGeneratorTbSeguimientoReclamos")
    @SequenceGenerator(name="myGeneratorTbSeguimientoReclamos", sequenceName="tb_seguimiento_reclamos_id_corr_seguimiento_reclamos_seq", allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_seguimiento_reclamos")
    private Long idCorrSeguimientoReclamos;
    @Basic(optional = false)
    @Column(name = "fecha_tarea_realizada")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaTareaRealizada;
    @Basic(optional = false)
    @Column(name = "id_area_actual_t")
    private String idAreaActualT;
    @Basic(optional = false)
    @Column(name = "tarea_area_actual")
    private String tareaAreaActual;
    @Basic(optional = false)
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @Basic(optional = false)
    @Column(name = "tarea_area_siguiente")
    private String tareaAreaSiguiente;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimiento;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbSeguimientoReclamos() {
    }

    public TbSeguimientoReclamos(Long idCorrSeguimientoReclamos) {
        this.idCorrSeguimientoReclamos = idCorrSeguimientoReclamos;
    }

    public TbSeguimientoReclamos(Long idCorrSeguimientoReclamos, Date fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoReclamos = idCorrSeguimientoReclamos;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoReclamos() {
        return idCorrSeguimientoReclamos;
    }

    public void setIdCorrSeguimientoReclamos(Long idCorrSeguimientoReclamos) {
        this.idCorrSeguimientoReclamos = idCorrSeguimientoReclamos;
    }

    public Date getFechaTareaRealizada() {
        return fechaTareaRealizada;
    }

    public void setFechaTareaRealizada(Date fechaTareaRealizada) {
        this.fechaTareaRealizada = fechaTareaRealizada;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }

    public String getTareaAreaActual() {
        return tareaAreaActual;
    }

    public void setTareaAreaActual(String tareaAreaActual) {
        this.tareaAreaActual = tareaAreaActual;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public String getTareaAreaSiguiente() {
        return tareaAreaSiguiente;
    }

    public void setTareaAreaSiguiente(String tareaAreaSiguiente) {
        this.tareaAreaSiguiente = tareaAreaSiguiente;
    }

    public Date getFechaSeguimiento() {
        return fechaSeguimiento;
    }

    public void setFechaSeguimiento(Date fechaSeguimiento) {
        this.fechaSeguimiento = fechaSeguimiento;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoReclamos != null ? idCorrSeguimientoReclamos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoReclamos)) {
            return false;
        }
        TbSeguimientoReclamos other = (TbSeguimientoReclamos) object;
        if ((this.idCorrSeguimientoReclamos == null && other.idCorrSeguimientoReclamos != null) || (this.idCorrSeguimientoReclamos != null && !this.idCorrSeguimientoReclamos.equals(other.idCorrSeguimientoReclamos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSeguimientoReclamos[ idCorrSeguimientoReclamos=" + idCorrSeguimientoReclamos + " ]";
    }
    
}
