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
@Table(name = "tb_seguimiento_recurso_apelacion")
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findAll", query = "SELECT t FROM TbSeguimientoRecursoApelacion t"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByIdCorrSeguimientoRecursoApelacion", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.idCorrSeguimientoRecursoApelacion = :idCorrSeguimientoRecursoApelacion"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoRecursoApelacion.findByIdUsuario", query = "SELECT t FROM TbSeguimientoRecursoApelacion t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoRecursoApelacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id  
    @Basic(optional = false)
    @Column(name = "id_corr_seguimiento_recurso_apelacion")  
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSeguimientoRecursoApelacion")
    @SequenceGenerator(name = "myGeneradorTbSeguimientoRecursoApelacion", sequenceName = "tb_seguimiento_recurso_apelac_id_corr_seguimiento_recurso_a_seq", allocationSize = 1)
    private Long idCorrSeguimientoRecursoApelacion;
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
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoApelacion tbRecursoApelacion;

    public TbSeguimientoRecursoApelacion() {
    }

    public TbSeguimientoRecursoApelacion(Long idCorrSeguimientoRecursoApelacion) {
        this.idCorrSeguimientoRecursoApelacion = idCorrSeguimientoRecursoApelacion;
    }

    public TbSeguimientoRecursoApelacion(Long idCorrSeguimientoRecursoApelacion, Date fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoRecursoApelacion = idCorrSeguimientoRecursoApelacion;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoRecursoApelacion() {
        return idCorrSeguimientoRecursoApelacion;
    }

    public void setIdCorrSeguimientoRecursoApelacion(Long idCorrSeguimientoRecursoApelacion) {
        this.idCorrSeguimientoRecursoApelacion = idCorrSeguimientoRecursoApelacion;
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

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoRecursoApelacion != null ? idCorrSeguimientoRecursoApelacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoRecursoApelacion)) {
            return false;
        }
        TbSeguimientoRecursoApelacion other = (TbSeguimientoRecursoApelacion) object;
        if ((this.idCorrSeguimientoRecursoApelacion == null && other.idCorrSeguimientoRecursoApelacion != null) || (this.idCorrSeguimientoRecursoApelacion != null && !this.idCorrSeguimientoRecursoApelacion.equals(other.idCorrSeguimientoRecursoApelacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSeguimientoRecursoApelacion[ idCorrSeguimientoRecursoApelacion=" + idCorrSeguimientoRecursoApelacion + " ]";
    }
    
}
