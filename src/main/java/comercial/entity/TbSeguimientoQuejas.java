/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_seguimiento_quejas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoQuejas.findAll", query = "SELECT t FROM TbSeguimientoQuejas t"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByIdCorrSeguimientoQuejas", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.idCorrSeguimientoQuejas = :idCorrSeguimientoQuejas"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.fechaTareaRealizada = :fechaTareaRealizada"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.tareaAreaActual = :tareaAreaActual"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbSeguimientoQuejas.findByIdUsuario", query = "SELECT t FROM TbSeguimientoQuejas t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoQuejas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_seguimiento_quejas")
    private Long idCorrSeguimientoQuejas;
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
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja")
    @ManyToOne(optional = false)
    private TbQueja tbQueja;

    public TbSeguimientoQuejas() {
    }

    public TbSeguimientoQuejas(Long idCorrSeguimientoQuejas) {
        this.idCorrSeguimientoQuejas = idCorrSeguimientoQuejas;
    }

    public TbSeguimientoQuejas(Long idCorrSeguimientoQuejas, Date fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoQuejas = idCorrSeguimientoQuejas;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoQuejas() {
        return idCorrSeguimientoQuejas;
    }

    public void setIdCorrSeguimientoQuejas(Long idCorrSeguimientoQuejas) {
        this.idCorrSeguimientoQuejas = idCorrSeguimientoQuejas;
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

    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoQuejas != null ? idCorrSeguimientoQuejas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoQuejas)) {
            return false;
        }
        TbSeguimientoQuejas other = (TbSeguimientoQuejas) object;
        if ((this.idCorrSeguimientoQuejas == null && other.idCorrSeguimientoQuejas != null) || (this.idCorrSeguimientoQuejas != null && !this.idCorrSeguimientoQuejas.equals(other.idCorrSeguimientoQuejas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSeguimientoQuejas[ idCorrSeguimientoQuejas=" + idCorrSeguimientoQuejas + " ]";
    }
    
}
