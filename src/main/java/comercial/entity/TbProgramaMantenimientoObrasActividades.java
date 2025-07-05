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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_programa_mantenimiento_obras_actividades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findAll", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t"),
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findByIdCorrProgramaMantenimientoObrasActividades", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t WHERE t.idCorrProgramaMantenimientoObrasActividades = :idCorrProgramaMantenimientoObrasActividades"),
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findByDescripcion", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findByFechaInicio", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findByFechaFin", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbProgramaMantenimientoObrasActividades.findByObservacion", query = "SELECT t FROM TbProgramaMantenimientoObrasActividades t WHERE t.observacion = :observacion")})
public class TbProgramaMantenimientoObrasActividades implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProgramaMantenimientoObrasActividades")
    @SequenceGenerator(name = "myGeneradorTbProgramaMantenimientoObrasActividades", sequenceName = "se_programa_mantenimiento_obras_actividades", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_programa_mantenimiento_obras_actividades")
    private Long idCorrProgramaMantenimientoObrasActividades;
    @Size(max = 2147483647)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Size(max = 2147483647)
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "fecha_fin_prevista")
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaPrevistaFin;
    @JoinColumn(name = "id_corr_programa_mantenimiento_obras", referencedColumnName = "id_corr_programa_mantenimiento_obras")
    @ManyToOne(optional = false)
    private TbProgramaMantenimientoObras idCorrProgramaMantenimientoObras;

    public TbProgramaMantenimientoObrasActividades() {
    }

    public TbProgramaMantenimientoObrasActividades(Long idCorrProgramaMantenimientoObrasActividades) {
        this.idCorrProgramaMantenimientoObrasActividades = idCorrProgramaMantenimientoObrasActividades;
    }

    public Long getIdCorrProgramaMantenimientoObrasActividades() {
        return idCorrProgramaMantenimientoObrasActividades;
    }

    public void setIdCorrProgramaMantenimientoObrasActividades(Long idCorrProgramaMantenimientoObrasActividades) {
        this.idCorrProgramaMantenimientoObrasActividades = idCorrProgramaMantenimientoObrasActividades;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFechaPrevistaFin() {
        return fechaPrevistaFin;
    }

    public void setFechaPrevistaFin(Date fechaPrevistaFin) {
        this.fechaPrevistaFin = fechaPrevistaFin;
    }

    public TbProgramaMantenimientoObras getIdCorrProgramaMantenimientoObras() {
        return idCorrProgramaMantenimientoObras;
    }

    public void setIdCorrProgramaMantenimientoObras(TbProgramaMantenimientoObras idCorrProgramaMantenimientoObras) {
        this.idCorrProgramaMantenimientoObras = idCorrProgramaMantenimientoObras;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrProgramaMantenimientoObrasActividades != null ? idCorrProgramaMantenimientoObrasActividades.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProgramaMantenimientoObrasActividades)) {
            return false;
        }
        TbProgramaMantenimientoObrasActividades other = (TbProgramaMantenimientoObrasActividades) object;
        if ((this.idCorrProgramaMantenimientoObrasActividades == null && other.idCorrProgramaMantenimientoObrasActividades != null) || (this.idCorrProgramaMantenimientoObrasActividades != null && !this.idCorrProgramaMantenimientoObrasActividades.equals(other.idCorrProgramaMantenimientoObrasActividades))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProgramaMantenimientoObrasActividades[ idCorrProgramaMantenimientoObrasActividades=" + idCorrProgramaMantenimientoObrasActividades + " ]";
    }
    
}
