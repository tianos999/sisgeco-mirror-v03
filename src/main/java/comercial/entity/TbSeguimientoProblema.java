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
@Table(name = "tb_seguimiento_problema")
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoProblema.findAll", query = "SELECT t FROM TbSeguimientoProblema t"),
    @NamedQuery(name = "TbSeguimientoProblema.findByIdCorrSeguimientoProblemas", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.idCorrSeguimientoProblemas = :idCorrSeguimientoProblemas"),
    @NamedQuery(name = "TbSeguimientoProblema.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoProblema.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoProblema.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoProblema.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoProblema.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoProblema.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoProblema.findByIdUsuario", query = "SELECT t FROM TbSeguimientoProblema t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoProblema implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSeguimientoProblema")
    @SequenceGenerator(name="myGeneradorTbSeguimientoProblema", sequenceName="se_corr_seguimiento_problemas",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_seguimiento_problemas", nullable = false)
    private Long idCorrSeguimientoProblemas;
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
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbProblema tbProblema;

    public TbSeguimientoProblema() {
    }

    public TbSeguimientoProblema(Long idCorrSeguimientoProblemas) {
        this.idCorrSeguimientoProblemas = idCorrSeguimientoProblemas;
    }

    public TbSeguimientoProblema(Long idCorrSeguimientoProblemas, Date fechaTareaRealizada, String idAreaActualT, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoProblemas = idCorrSeguimientoProblemas;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoProblemas() {
        return idCorrSeguimientoProblemas;
    }

    public void setIdCorrSeguimientoProblemas(Long idCorrSeguimientoProblemas) {
        this.idCorrSeguimientoProblemas = idCorrSeguimientoProblemas;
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

    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoProblemas != null ? idCorrSeguimientoProblemas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoProblema)) {
            return false;
        }
        TbSeguimientoProblema other = (TbSeguimientoProblema) object;
        if ((this.idCorrSeguimientoProblemas == null && other.idCorrSeguimientoProblemas != null) || (this.idCorrSeguimientoProblemas != null && !this.idCorrSeguimientoProblemas.equals(other.idCorrSeguimientoProblemas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSeguimientoProblema[ idCorrSeguimientoProblemas=" + idCorrSeguimientoProblemas + " ]";
    }
    
}
