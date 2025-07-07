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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author aandres
 */
@Entity
@Table(name = "tb_seguimiento_incidencia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSeguimientoIncidencia.findAll", query = "SELECT t FROM TbSeguimientoIncidencia t")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByIdCorrSeguimientoIncidencias", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.idCorrSeguimientoIncidencias = :idCorrSeguimientoIncidencias")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByFechaTareaRealizada", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.fechaTareaRealizada = :fechaTareaRealizada")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByIdAreaActualT", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.idAreaActualT = :idAreaActualT")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByTareaAreaActual", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.tareaAreaActual = :tareaAreaActual")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByIdAreaSiguienteT", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.idAreaSiguienteT = :idAreaSiguienteT")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByTareaAreaSiguiente", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.tareaAreaSiguiente = :tareaAreaSiguiente")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByFechaSeguimiento", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.fechaSeguimiento = :fechaSeguimiento")
    , @NamedQuery(name = "TbSeguimientoIncidencia.findByIdUsuario", query = "SELECT t FROM TbSeguimientoIncidencia t WHERE t.idUsuario = :idUsuario")})
public class TbSeguimientoIncidencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_seguimiento_incidencias")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSeguimientoIncidencia")
    @SequenceGenerator(name = "myGeneradorTbSeguimientoIncidencia", sequenceName = "tb_seguimiento_incidencia_id_corr_seguimiento_incidencias_seq", allocationSize = 1)
    private Long idCorrSeguimientoIncidencias;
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
    @JoinColumn(name = "id_corr_incidencia", referencedColumnName = "id_corr_incidencia")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbIncidencia tbIncidencia;

    public TbSeguimientoIncidencia() {
    }

    public TbSeguimientoIncidencia(Long idCorrSeguimientoIncidencias) {
        this.idCorrSeguimientoIncidencias = idCorrSeguimientoIncidencias;
    }

    public TbSeguimientoIncidencia(Long idCorrSeguimientoIncidencias, Date fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, Date fechaSeguimiento, String idUsuario) {
        this.idCorrSeguimientoIncidencias = idCorrSeguimientoIncidencias;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrSeguimientoIncidencias() {
        return idCorrSeguimientoIncidencias;
    }

    public void setIdCorrSeguimientoIncidencias(Long idCorrSeguimientoIncidencias) {
        this.idCorrSeguimientoIncidencias = idCorrSeguimientoIncidencias;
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

    public TbIncidencia getTbIncidencia() {
        return tbIncidencia;
    }

    public void setTbIncidencia(TbIncidencia tbIncidencia) {
        this.tbIncidencia = tbIncidencia;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSeguimientoIncidencias != null ? idCorrSeguimientoIncidencias.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSeguimientoIncidencia)) {
            return false;
        }
        TbSeguimientoIncidencia other = (TbSeguimientoIncidencia) object;
        if ((this.idCorrSeguimientoIncidencias == null && other.idCorrSeguimientoIncidencias != null) || (this.idCorrSeguimientoIncidencias != null && !this.idCorrSeguimientoIncidencias.equals(other.idCorrSeguimientoIncidencias))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbSeguimientoIncidencia[ idCorrSeguimientoIncidencias=" + idCorrSeguimientoIncidencias + " ]";
    }
    
}