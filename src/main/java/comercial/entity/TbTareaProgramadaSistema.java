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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_tarea_programada_sistema")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTareaProgramadaSistema.findAll", query = "SELECT t FROM TbTareaProgramadaSistema t"),
    @NamedQuery(name = "TbTareaProgramadaSistema.findByIdCorrTareaProgramadaSistema", query = "SELECT t FROM TbTareaProgramadaSistema t WHERE t.idCorrTareaProgramadaSistema = :idCorrTareaProgramadaSistema"),
    @NamedQuery(name = "TbTareaProgramadaSistema.findByIdTipoTareaProgramadaSistemaT", query = "SELECT t FROM TbTareaProgramadaSistema t WHERE t.idTipoTareaProgramadaSistemaT = :idTipoTareaProgramadaSistemaT"),
    @NamedQuery(name = "TbTareaProgramadaSistema.findByFecha", query = "SELECT t FROM TbTareaProgramadaSistema t WHERE t.fecha = :fecha"),    
    @NamedQuery(name = "TbTareaProgramadaSistema.findByObservacion", query = "SELECT t FROM TbTareaProgramadaSistema t WHERE t.observacion = :observacion")
    ,@NamedQuery(name = "TbTareaProgramadaSistema.findByIdTipoTareaProgramadaSistemaTYFecha", query = "SELECT t FROM TbTareaProgramadaSistema t WHERE t.idTipoTareaProgramadaSistemaT = :idTipoTareaProgramadaSistemaT and to_char(t.fecha, 'dd/MM/yyyy') = :fecha")
})

public class TbTareaProgramadaSistema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_tarea_programada_sistema")
    private Long idCorrTareaProgramadaSistema;
    @Column(name = "id_tipo_tarea_programada_sistema_t")
    private Integer idTipoTareaProgramadaSistemaT;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "observacion")
    private String observacion;

    public TbTareaProgramadaSistema() {
    }

    public TbTareaProgramadaSistema(Long idCorrTareaProgramadaSistema) {
        this.idCorrTareaProgramadaSistema = idCorrTareaProgramadaSistema;
    }
    
    public Long getIdCorrTareaProgramadaSistema() {
        return idCorrTareaProgramadaSistema;
    }

    public void setIdCorrTareaProgramadaSistema(Long idCorrTareaProgramadaSistema) {
        this.idCorrTareaProgramadaSistema = idCorrTareaProgramadaSistema;
    }

    public Integer getIdTipoTareaProgramadaSistemaT() {
        return idTipoTareaProgramadaSistemaT;
    }

    public void setIdTipoTareaProgramadaSistemaT(Integer idTipoTareaProgramadaSistemaT) {
        this.idTipoTareaProgramadaSistemaT = idTipoTareaProgramadaSistemaT;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public String toString() {
        return "TbTareaProgramaSistema{" + "idCorrTareaProgramadaSistema=" + idCorrTareaProgramadaSistema + ", idTipoTareaProgramadaSistemaT=" + idTipoTareaProgramadaSistemaT + ", fecha=" + fecha + ", observacion=" + observacion + '}';
    }    
}
