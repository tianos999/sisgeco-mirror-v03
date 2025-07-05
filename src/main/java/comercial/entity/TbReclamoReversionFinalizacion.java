/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_reclamo_reversion_finalizacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findAll", query = "SELECT t FROM TbReclamoReversionFinalizacion t"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdCorrReclamoReversionFinalizacion", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idCorrReclamoReversionFinalizacion = :idCorrReclamoReversionFinalizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdCorrReclamo", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.tbReclamo.idCorrReclamo = :idCorrReclamo"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByFechaReclamo", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.fechaReclamo = :fechaReclamo"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdEstadoReclamoT", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idEstadoReclamoT = :idEstadoReclamoT"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByFundamentoReclamo", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.fundamentoReclamo = :fundamentoReclamo"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdAreaActualT", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idAreaActualT = :idAreaActualT"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByNumInscripcion", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdTipoDocumentoT", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByIdCliente", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByNombreSolicitante", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.nombreSolicitante = :nombreSolicitante"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByMotivoReversionFinalizacion", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.motivoReversionFinalizacion = :motivoReversionFinalizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByDniUsuarioReversionFinalizacion", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.dniUsuarioReversionFinalizacion = :dniUsuarioReversionFinalizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacion.findByFechaRegistro", query = "SELECT t FROM TbReclamoReversionFinalizacion t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbReclamoReversionFinalizacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoReversionFinalizacion")
    @SequenceGenerator(name="myGeneradorTbReclamoReversionFinalizacion", sequenceName="tb_reclamo_reversion_finaliza_id_corr_reclamo_reversion_fi_seq1",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_reversion_finalizacion")
    private Long idCorrReclamoReversionFinalizacion;
    @Basic(optional = false)
    @Column(name = "fecha_reclamo")
    @Temporal(TemporalType.DATE)
    private Date fechaReclamo;
    @Basic(optional = false)
    @Column(name = "id_estado_reclamo_t")
    private String idEstadoReclamoT;
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private long idCorrTipoReclamoProblema;
    @Basic(optional = false)
    @Column(name = "fundamento_reclamo")
    private String fundamentoReclamo;
    @Column(name = "id_area_actual_t")
    private String idAreaActualT;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Column(name = "motivo_reversion_finalizacion")
    private String motivoReversionFinalizacion;
    @Column(name = "dni_usuario_reversion_finalizacion")
    private String dniUsuarioReversionFinalizacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false)
    private TbReclamo tbReclamo;

    public TbReclamoReversionFinalizacion() {
    }

    public TbReclamoReversionFinalizacion(Long idCorrReclamoReversionFinalizacion) {
        this.idCorrReclamoReversionFinalizacion = idCorrReclamoReversionFinalizacion;
    }
    
    public Long getIdCorrReclamoReversionFinalizacion() {
        return idCorrReclamoReversionFinalizacion;
    }

    public void setIdCorrReclamoReversionFinalizacion(Long idCorrReclamoReversionFinalizacion) {
        this.idCorrReclamoReversionFinalizacion = idCorrReclamoReversionFinalizacion;
    }
    
    public Date getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(Date fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getIdEstadoReclamoT() {
        return idEstadoReclamoT;
    }

    public void setIdEstadoReclamoT(String idEstadoReclamoT) {
        this.idEstadoReclamoT = idEstadoReclamoT;
    }

    public long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }
    
    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getMotivoReversionFinalizacion() {
        return motivoReversionFinalizacion;
    }

    public void setMotivoReversionFinalizacion(String motivoReversionFinalizacion) {
        this.motivoReversionFinalizacion = motivoReversionFinalizacion;
    }

    public String getDniUsuarioReversionFinalizacion() {
        return dniUsuarioReversionFinalizacion;
    }

    public void setDniUsuarioReversionFinalizacion(String dniUsuarioReversionFinalizacion) {
        this.dniUsuarioReversionFinalizacion = dniUsuarioReversionFinalizacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoReversionFinalizacion != null ? idCorrReclamoReversionFinalizacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoReversionFinalizacion)) {
            return false;
        }
        TbReclamoReversionFinalizacion other = (TbReclamoReversionFinalizacion) object;
        if ((this.idCorrReclamoReversionFinalizacion == null && other.idCorrReclamoReversionFinalizacion != null) || (this.idCorrReclamoReversionFinalizacion != null && !this.idCorrReclamoReversionFinalizacion.equals(other.idCorrReclamoReversionFinalizacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoReversionFinalizacion[ idCorrReclamoReversionFinalizacion=" + idCorrReclamoReversionFinalizacion + " ]";
    }
    
}
