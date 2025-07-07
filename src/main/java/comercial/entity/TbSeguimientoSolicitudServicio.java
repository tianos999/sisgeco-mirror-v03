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
@Table(name = "tb_seguimiento_solicitud_servicio")
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findAll", query = "SELECT t FROM TbSeguimientoSolicitudServicio t"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByNumSeguimiento", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.numSeguimiento = :numSeguimiento"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoSolicitudServicio.findByIdUsuario", query = "SELECT t FROM TbSeguimientoSolicitudServicio t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoSolicitudServicio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_seguimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSeguimientoSolicitudServicio")
    @SequenceGenerator(name="myGeneradorTbSeguimientoSolicitudServicio", sequenceName="se_seguimiento_solicitudes",allocationSize=1)
    private Integer numSeguimiento;
    @Basic(optional = false)
    @Column(name = "fecha_tarea_realizada")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaTareaRealizada;
    @Basic(optional = false)
    @Column(name = "id_area_actual_t")
    private String idAreaActualT;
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
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSeguimientoSolicitudServicio() {
    }

    public TbSeguimientoSolicitudServicio(Integer numSeguimiento) {
        this.numSeguimiento = numSeguimiento;
    }

    public TbSeguimientoSolicitudServicio(Integer numSeguimiento, Date fechaTareaRealizada, String idAreaActualT, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.numSeguimiento = numSeguimiento;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Integer getNumSeguimiento() {
        return numSeguimiento;
    }

    public void setNumSeguimiento(Integer numSeguimiento) {
        this.numSeguimiento = numSeguimiento;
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

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSeguimiento != null ? numSeguimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoSolicitudServicio)) {
            return false;
        }
        TbSeguimientoSolicitudServicio other = (TbSeguimientoSolicitudServicio) object;
        if ((this.numSeguimiento == null && other.numSeguimiento != null) || (this.numSeguimiento != null && !this.numSeguimiento.equals(other.numSeguimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSeguimientoSolicitudServicio[ numSeguimiento=" + numSeguimiento + " ]";
    }
    
}
