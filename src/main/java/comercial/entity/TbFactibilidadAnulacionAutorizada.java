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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_factibilidad_anulacion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findAll", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByIdCorrFactibilidadAnulacionAutorizada", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.idCorrFactibilidadAnulacionAutorizada = :idCorrFactibilidadAnulacionAutorizada"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByFechaAutorizacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByFechaAnulacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByIdUsuarioAnulacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByNombreUsuarioAnulacion", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.nombreUsuarioAnulacion = :nombreUsuarioAnulacion"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbFactibilidadAnulacionAutorizada.findByNumSolicitud", query = "SELECT t FROM TbFactibilidadAnulacionAutorizada t WHERE t.numSolicitud = :numSolicitud")})
    
public class TbFactibilidadAnulacionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFactibilidadAnulacionAutorizada")
    @SequenceGenerator(name = "myGeneradorTbFactibilidadAnulacionAutorizada", sequenceName = "se_factibilidad_anulacion_autorizada", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_factibilidad_anulacion_autorizada")
    private Long idCorrFactibilidadAnulacionAutorizada;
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
    @Column(name = "observacion_anulacion")
    private String observacionAnulacion;
    @Column(name = "flag_autorizacion_usada")
    private boolean flagAutorizacionUsada;
    @Column(name = "num_solicitud")
    private long numSolicitud;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadAnulacionAutorizada() {
    }

    public TbFactibilidadAnulacionAutorizada(Long idCorrFactibilidadAnulacionAutorizada) {
        this.idCorrFactibilidadAnulacionAutorizada = idCorrFactibilidadAnulacionAutorizada;
    }

    public TbFactibilidadAnulacionAutorizada(Long idCorrFactibilidadAnulacionAutorizada, long numSolicitud) {
        this.idCorrFactibilidadAnulacionAutorizada = idCorrFactibilidadAnulacionAutorizada;
        this.numSolicitud = numSolicitud;
    }

    public Long getIdCorrFactibilidadAnulacionAutorizada() {
        return idCorrFactibilidadAnulacionAutorizada;
    }

    public void setIdCorrFactibilidadAnulacionAutorizada(Long idCorrFactibilidadAnulacionAutorizada) {
        this.idCorrFactibilidadAnulacionAutorizada = idCorrFactibilidadAnulacionAutorizada;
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

    public String getObservacionAnulacion() {
        return observacionAnulacion;
    }

    public void setObservacionAnulacion(String observacionAnulacion) {
        this.observacionAnulacion = observacionAnulacion;
    }

    public boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFactibilidadAnulacionAutorizada != null ? idCorrFactibilidadAnulacionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadAnulacionAutorizada)) {
            return false;
        }
        TbFactibilidadAnulacionAutorizada other = (TbFactibilidadAnulacionAutorizada) object;
        if ((this.idCorrFactibilidadAnulacionAutorizada == null && other.idCorrFactibilidadAnulacionAutorizada != null) || (this.idCorrFactibilidadAnulacionAutorizada != null && !this.idCorrFactibilidadAnulacionAutorizada.equals(other.idCorrFactibilidadAnulacionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFactibilidadAnulacionAutorizada[ idCorrFactibilidadAnulacionAutorizada=" + idCorrFactibilidadAnulacionAutorizada + " ]";
    }

}
