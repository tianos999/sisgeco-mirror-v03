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

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_programacion_anual")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadProgramacionAnual.findAll", query = "SELECT t FROM TbControlCalidadProgramacionAnual t"),
    @NamedQuery(name = "TbControlCalidadProgramacionAnual.findByIdProgramacionAnual", query = "SELECT t FROM TbControlCalidadProgramacionAnual t WHERE t.idProgramacionAnual = :idProgramacionAnual"),
    @NamedQuery(name = "TbControlCalidadProgramacionAnual.findByAnio", query = "SELECT t FROM TbControlCalidadProgramacionAnual t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbControlCalidadProgramacionAnual.findByFechaGeneracion", query = "SELECT t FROM TbControlCalidadProgramacionAnual t WHERE t.fechaGeneracion = :fechaGeneracion")})
public class TbControlCalidadProgramacionAnual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbControlCalidadProgramacionAnual", sequenceName = "control_calidad.tb_control_calidad_programacion_anual_id_programacion_anual_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbControlCalidadProgramacionAnual", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_programacion_anual")
    private Long idProgramacionAnual;
    @Basic(optional = false)
    @Column(name = "anio")
    private Integer anio;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @JoinColumn(name = "id_codigo_punto", referencedColumnName = "id_codigo_punto")
    @ManyToOne(optional = false)
    private TbControlCalidadPuntos idCodigoPunto;

    public TbControlCalidadProgramacionAnual() {
    }

    public TbControlCalidadProgramacionAnual(Long idProgramacionAnual) {
        this.idProgramacionAnual = idProgramacionAnual;
    }

    public TbControlCalidadProgramacionAnual(Long idProgramacionAnual, Integer anio, Date fechaGeneracion) {
        this.idProgramacionAnual = idProgramacionAnual;
        this.anio = anio;
        this.fechaGeneracion = fechaGeneracion;
    }

    public Long getIdProgramacionAnual() {
        return idProgramacionAnual;
    }

    public void setIdProgramacionAnual(Long idProgramacionAnual) {
        this.idProgramacionAnual = idProgramacionAnual;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public TbControlCalidadPuntos getIdCodigoPunto() {
        return idCodigoPunto;
    }

    public void setIdCodigoPunto(TbControlCalidadPuntos idCodigoPunto) {
        this.idCodigoPunto = idCodigoPunto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (anio != null ? anio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadProgramacionAnual)) {
            return false;
        }
        TbControlCalidadProgramacionAnual other = (TbControlCalidadProgramacionAnual) object;
        if ((this.anio == null && other.anio != null) || (this.anio != null && !this.anio.equals(other.anio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadProgramacionAnual[ anio=" + anio + " ]";
    }

}
