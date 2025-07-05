/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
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
 * @author jacostap
 */
@Entity
@Table(name = "tb_recaudacion_diaria_anulacion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findAll", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByIdCorrRecaudacionDiariaAnulacionAutorizada", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.idCorrRecaudacionDiariaAnulacionAutorizada = :idCorrRecaudacionDiariaAnulacionAutorizada"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByIdCorrTicket", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.idCorrTicket = :idCorrTicket"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByFechaAutorizacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByObservacionAutorizacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.observacionAutorizacion = :observacionAutorizacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByFechaAnulacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByIdUsuarioAnulacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByNombreUsuarioAnulacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.nombreUsuarioAnulacion = :nombreUsuarioAnulacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByMotivoAnulacion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.motivoAnulacion = :motivoAnulacion"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbRecaudacionDiariaAnulacionAutorizada.findByNumInscripcion", query = "SELECT t FROM TbRecaudacionDiariaAnulacionAutorizada t WHERE t.numInscripcion = :numInscripcion")})
public class TbRecaudacionDiariaAnulacionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recaudacion_diaria_anulacion_autorizada")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRecaudacionDiariaAnulacionAutorizada")
    @SequenceGenerator(name="myGeneradorTbRecaudacionDiariaAnulacionAutorizada", sequenceName="tb_recaudacion_diaria_anulaci_id_corr_recaudacion_diaria_an_seq",allocationSize=1)
    private Long idCorrRecaudacionDiariaAnulacionAutorizada;
    @Basic(optional = false)
    @Column(name = "id_corr_ticket")
    private long idCorrTicket;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Column(name = "id_usuario_autorizacion")
    private String idUsuarioAutorizacion;
    @Column(name = "nombre_usuario_autorizacion")
    private String nombreUsuarioAutorizacion;
    @Column(name = "observacion_autorizacion")
    private String observacionAutorizacion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "nombre_usuario_anulacion")
    private String nombreUsuarioAnulacion;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Column(name = "flag_autorizacion_usada")
    private boolean flagAutorizacionUsada;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;

    public TbRecaudacionDiariaAnulacionAutorizada() {
    }

    public TbRecaudacionDiariaAnulacionAutorizada(Long idCorrRecaudacionDiariaAnulacionAutorizada) {
        this.idCorrRecaudacionDiariaAnulacionAutorizada = idCorrRecaudacionDiariaAnulacionAutorizada;
    }

    public TbRecaudacionDiariaAnulacionAutorizada(Long idCorrRecaudacionDiariaAnulacionAutorizada, long idCorrTicket) {
        this.idCorrRecaudacionDiariaAnulacionAutorizada = idCorrRecaudacionDiariaAnulacionAutorizada;
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrRecaudacionDiariaAnulacionAutorizada() {
        return idCorrRecaudacionDiariaAnulacionAutorizada;
    }

    public void setIdCorrRecaudacionDiariaAnulacionAutorizada(Long idCorrRecaudacionDiariaAnulacionAutorizada) {
        this.idCorrRecaudacionDiariaAnulacionAutorizada = idCorrRecaudacionDiariaAnulacionAutorizada;
    }

    public long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }

    public String getObservacionAutorizacion() {
        return observacionAutorizacion;
    }

    public void setObservacionAutorizacion(String observacionAutorizacion) {
        this.observacionAutorizacion = observacionAutorizacion;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public String getNombreUsuarioAnulacion() {
        return nombreUsuarioAnulacion;
    }

    public void setNombreUsuarioAnulacion(String nombreUsuarioAnulacion) {
        this.nombreUsuarioAnulacion = nombreUsuarioAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecaudacionDiariaAnulacionAutorizada != null ? idCorrRecaudacionDiariaAnulacionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudacionDiariaAnulacionAutorizada)) {
            return false;
        }
        TbRecaudacionDiariaAnulacionAutorizada other = (TbRecaudacionDiariaAnulacionAutorizada) object;
        if ((this.idCorrRecaudacionDiariaAnulacionAutorizada == null && other.idCorrRecaudacionDiariaAnulacionAutorizada != null) || (this.idCorrRecaudacionDiariaAnulacionAutorizada != null && !this.idCorrRecaudacionDiariaAnulacionAutorizada.equals(other.idCorrRecaudacionDiariaAnulacionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecaudacionDiariaAnulacionAutorizada[ idCorrRecaudacionDiariaAnulacionAutorizada=" + idCorrRecaudacionDiariaAnulacionAutorizada + " ]";
    }
    
}
