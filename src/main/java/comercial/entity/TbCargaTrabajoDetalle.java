/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_carga_trabajo_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCargaTrabajoDetalle.findAll", query = "SELECT t FROM TbCargaTrabajoDetalle t"),
    @NamedQuery(name = "TbCargaTrabajoDetalle.findByNumDetalleCargaTrabajo", query = "SELECT t FROM TbCargaTrabajoDetalle t WHERE t.numDetalleCargaTrabajo = :numDetalleCargaTrabajo"),
    @NamedQuery(name = "TbCargaTrabajoDetalle.findByIdEstadoPredio", query = "SELECT t FROM TbCargaTrabajoDetalle t WHERE t.idEstadoPredio = :idEstadoPredio"),
    @NamedQuery(name = "TbCargaTrabajoDetalle.findByIdSituacionConexionAguaSuministro", query = "SELECT t FROM TbCargaTrabajoDetalle t WHERE t.idSituacionConexionAguaSuministro = :idSituacionConexionAguaSuministro"),
    @NamedQuery(name = "TbCargaTrabajoDetalle.findByIdSituacionConexionDesagueSuministro", query = "SELECT t FROM TbCargaTrabajoDetalle t WHERE t.idSituacionConexionDesagueSuministro = :idSituacionConexionDesagueSuministro")})
public class TbCargaTrabajoDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCargaTrabajoDetalle")
    @SequenceGenerator(name="myGeneradorTbCargaTrabajoDetalle", sequenceName="tb_carga_trabajo_detalle_num_detalle_carga_trabajo_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "num_detalle_carga_trabajo")
    private Long numDetalleCargaTrabajo;
    @Column(name = "id_estado_predio")
    private String idEstadoPredio;
    @Column(name = "id_situacion_conexion_agua_suministro")
    private String idSituacionConexionAguaSuministro;
    @Column(name = "id_situacion_conexion_desague_suministro")
    private String idSituacionConexionDesagueSuministro;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_carga_trabajo", referencedColumnName = "num_carga_trabajo")
    @ManyToOne(optional = false)
    private TbCargaTrabajo tbCargaTrabajo;

    public TbCargaTrabajoDetalle() {
    }

    public TbCargaTrabajoDetalle(Long numDetalleCargaTrabajo) {
        this.numDetalleCargaTrabajo = numDetalleCargaTrabajo;
    }

    public Long getNumDetalleCargaTrabajo() {
        return numDetalleCargaTrabajo;
    }

    public void setNumDetalleCargaTrabajo(Long numDetalleCargaTrabajo) {
        this.numDetalleCargaTrabajo = numDetalleCargaTrabajo;
    }

    public String getIdEstadoPredio() {
        return idEstadoPredio;
    }

    public void setIdEstadoPredio(String idEstadoPredio) {
        this.idEstadoPredio = idEstadoPredio;
    }

    public String getIdSituacionConexionAguaSuministro() {
        return idSituacionConexionAguaSuministro;
    }

    public void setIdSituacionConexionAguaSuministro(String idSituacionConexionAguaSuministro) {
        this.idSituacionConexionAguaSuministro = idSituacionConexionAguaSuministro;
    }

    public String getIdSituacionConexionDesagueSuministro() {
        return idSituacionConexionDesagueSuministro;
    }

    public void setIdSituacionConexionDesagueSuministro(String idSituacionConexionDesagueSuministro) {
        this.idSituacionConexionDesagueSuministro = idSituacionConexionDesagueSuministro;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbCargaTrabajo getTbCargaTrabajo() {
        return tbCargaTrabajo;
    }

    public void setTbCargaTrabajo(TbCargaTrabajo tbCargaTrabajo) {
        this.tbCargaTrabajo = tbCargaTrabajo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDetalleCargaTrabajo != null ? numDetalleCargaTrabajo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCargaTrabajoDetalle)) {
            return false;
        }
        TbCargaTrabajoDetalle other = (TbCargaTrabajoDetalle) object;
        if ((this.numDetalleCargaTrabajo == null && other.numDetalleCargaTrabajo != null) || (this.numDetalleCargaTrabajo != null && !this.numDetalleCargaTrabajo.equals(other.numDetalleCargaTrabajo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCargaTrabajoDetalle[ numDetalleCargaTrabajo=" + numDetalleCargaTrabajo + " ]";
    }
    
}
