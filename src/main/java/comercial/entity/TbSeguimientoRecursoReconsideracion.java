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
@Table(name = "tb_seguimiento_recurso_reconsideracion")
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findAll", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByIdCorrSeguimientoRecursoReconsideracion", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.idCorrSeguimientoRecursoReconsideracion = :idCorrSeguimientoRecursoReconsideracion"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoRecursoReconsideracion.findByIdUsuario", query = "SELECT t FROM TbSeguimientoRecursoReconsideracion t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoRecursoReconsideracion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbSeguimientoRecursoReconsideracion")
    @SequenceGenerator(name = "myGeneratorTbSeguimientoRecursoReconsideracion", sequenceName = "tb_seguimiento_recurso_recosi_id_corr_seguimiento_recurso_r_seq", allocationSize = 1)
    @Basic(optional = false)    
    @Column(name = "id_corr_seguimiento_recurso_reconsideracion")
    private Long idCorrSeguimientoRecursoReconsideracion;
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
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;

    public TbSeguimientoRecursoReconsideracion() {
    }

    public TbSeguimientoRecursoReconsideracion(Long idCorrSeguimientoRecursoReconsideracion) {
        this.idCorrSeguimientoRecursoReconsideracion = idCorrSeguimientoRecursoReconsideracion;
    }

    public TbSeguimientoRecursoReconsideracion(Long idCorrSeguimientoRecursoReconsideracion, Date fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoRecursoReconsideracion = idCorrSeguimientoRecursoReconsideracion;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoRecursoReconsideracion() {
        return idCorrSeguimientoRecursoReconsideracion;
    }

    public void setIdCorrSeguimientoRecursoReconsideracion(Long idCorrSeguimientoRecursoReconsideracion) {
        this.idCorrSeguimientoRecursoReconsideracion = idCorrSeguimientoRecursoReconsideracion;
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

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoRecursoReconsideracion != null ? idCorrSeguimientoRecursoReconsideracion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoRecursoReconsideracion)) {
            return false;
        }
        TbSeguimientoRecursoReconsideracion other = (TbSeguimientoRecursoReconsideracion) object;
        if ((this.idCorrSeguimientoRecursoReconsideracion == null && other.idCorrSeguimientoRecursoReconsideracion != null) || (this.idCorrSeguimientoRecursoReconsideracion != null && !this.idCorrSeguimientoRecursoReconsideracion.equals(other.idCorrSeguimientoRecursoReconsideracion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSeguimientoRecursoReconsideracion[ idCorrSeguimientoRecursoReconsideracion=" + idCorrSeguimientoRecursoReconsideracion + " ]";
    }
    
}
