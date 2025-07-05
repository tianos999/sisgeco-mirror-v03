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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_reclamo_operaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoOperaciones.findAll", query = "SELECT t FROM TbReclamoOperaciones t"),
    @NamedQuery(name = "TbReclamoOperaciones.findByIdCorrReclamoOperaciones", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.idCorrReclamoOperaciones = :idCorrReclamoOperaciones"),
    @NamedQuery(name = "TbReclamoOperaciones.findByIdTipoOperacionProcesoReclamoT", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.idTipoOperacionProcesoReclamoT = :idTipoOperacionProcesoReclamoT"),
    @NamedQuery(name = "TbReclamoOperaciones.findByFechaOperacion", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.fechaOperacion = :fechaOperacion"),
    @NamedQuery(name = "TbReclamoOperaciones.findByIdCorrReclamo", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.idCorrReclamo = :idCorrReclamo"),
    @NamedQuery(name = "TbReclamoOperaciones.findByNumInscripcion", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbReclamoOperaciones.findByRecibosReclamo", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.recibosReclamo = :recibosReclamo"),
    @NamedQuery(name = "TbReclamoOperaciones.findByIdUsuario", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbReclamoOperaciones.findByNombreUsuario", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbReclamoOperaciones.findByObservaciones", query = "SELECT t FROM TbReclamoOperaciones t WHERE t.observaciones = :observaciones")})
public class TbReclamoOperaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_operaciones")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbReclamoOperaciones")
    @SequenceGenerator(name="myGeneradorTbReclamoOperaciones", sequenceName="tb_reclamo_operaciones_id_corr_reclamo_operaciones_seq", allocationSize=1)
    private Long idCorrReclamoOperaciones;
    @Basic(optional = false)
    @Column(name = "id_tipo_operacion_proceso_reclamo_t")
    private int idTipoOperacionProcesoReclamoT;
    @Basic(optional = false)
    @Column(name = "fecha_operacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaOperacion;
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    private long idCorrReclamo;
    //@Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "recibos_reclamo")
    private String recibosReclamo;
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "observaciones")
    private String observaciones;

    public TbReclamoOperaciones() {
    }

    public TbReclamoOperaciones(Long idCorrReclamoOperaciones) {
        this.idCorrReclamoOperaciones = idCorrReclamoOperaciones;
    }

    public TbReclamoOperaciones(Long idCorrReclamoOperaciones, int idTipoOperacionProcesoReclamoT, Date fechaOperacion, long idCorrReclamo, Long numInscripcion) {
        this.idCorrReclamoOperaciones = idCorrReclamoOperaciones;
        this.idTipoOperacionProcesoReclamoT = idTipoOperacionProcesoReclamoT;
        this.fechaOperacion = fechaOperacion;
        this.idCorrReclamo = idCorrReclamo;
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrReclamoOperaciones() {
        return idCorrReclamoOperaciones;
    }

    public void setIdCorrReclamoOperaciones(Long idCorrReclamoOperaciones) {
        this.idCorrReclamoOperaciones = idCorrReclamoOperaciones;
    }

    public int getIdTipoOperacionProcesoReclamoT() {
        return idTipoOperacionProcesoReclamoT;
    }

    public void setIdTipoOperacionProcesoReclamoT(int idTipoOperacionProcesoReclamoT) {
        this.idTipoOperacionProcesoReclamoT = idTipoOperacionProcesoReclamoT;
    }

    public Date getFechaOperacion() {
        return fechaOperacion;
    }

    public void setFechaOperacion(Date fechaOperacion) {
        this.fechaOperacion = fechaOperacion;
    }

    public long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getRecibosReclamo() {
        return recibosReclamo;
    }

    public void setRecibosReclamo(String recibosReclamo) {
        this.recibosReclamo = recibosReclamo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoOperaciones != null ? idCorrReclamoOperaciones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoOperaciones)) {
            return false;
        }
        TbReclamoOperaciones other = (TbReclamoOperaciones) object;
        if ((this.idCorrReclamoOperaciones == null && other.idCorrReclamoOperaciones != null) || (this.idCorrReclamoOperaciones != null && !this.idCorrReclamoOperaciones.equals(other.idCorrReclamoOperaciones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbReclamoOperaciones[ idCorrReclamoOperaciones=" + idCorrReclamoOperaciones + " ]";
    }    
}
