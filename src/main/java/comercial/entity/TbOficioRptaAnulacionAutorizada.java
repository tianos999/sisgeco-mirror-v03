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
import jakarta.persistence.JoinColumns;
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
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_oficio_rpta_anulacion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findAll", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByIdCorrOficioRptaAnulacionAutorizada", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.idCorrOficioRptaAnulacionAutorizada = :idCorrOficioRptaAnulacionAutorizada"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByFechaAutorizacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByFechaAnulacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByIdUsuarioAnulacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByNombreUsuarioAnulacion", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.nombreUsuarioAnulacion = :nombreUsuarioAnulacion"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbOficioRptaAnulacionAutorizada.findByNumSolicitud", query = "SELECT t FROM TbOficioRptaAnulacionAutorizada t WHERE t.numSolicitud = :numSolicitud")})
    
public class TbOficioRptaAnulacionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbOficioRptaAnulacionAutorizada")
    @SequenceGenerator(name = "myGeneradorTbOficioRptaAnulacionAutorizada", sequenceName = "se_oficio_rpta_anulacion_autorizada", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_oficio_rpta_anulacion_autorizada")
    private Long idCorrOficioRptaAnulacionAutorizada;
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
    private Long numSolicitud;
    @Column(name = "oficio_num_local")
    private long oficioNumLocal;
    @JoinColumns({
        @JoinColumn(name = "oficio_numero", referencedColumnName = "oficio_numero"),
        @JoinColumn(name = "oficio_anio", referencedColumnName = "oficio_anio")})
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    private TbOficioRpta tbOficioRpta;

    public TbOficioRptaAnulacionAutorizada() {
    }

    public TbOficioRptaAnulacionAutorizada(Long idCorrOficioRptaAnulacionAutorizada) {
        this.idCorrOficioRptaAnulacionAutorizada = idCorrOficioRptaAnulacionAutorizada;
    }

    public TbOficioRptaAnulacionAutorizada(Long idCorrOficioRptaAnulacionAutorizada, long oficioNumLocal) {
        this.idCorrOficioRptaAnulacionAutorizada = idCorrOficioRptaAnulacionAutorizada;
        this.oficioNumLocal = oficioNumLocal;
        
    }

    public Long getIdCorrOficioRptaAnulacionAutorizada() {
        return idCorrOficioRptaAnulacionAutorizada;
    }

    public void setIdCorrOficioRptaAnulacionAutorizada(Long idCorrOficioRptaAnulacionAutorizada) {
        this.idCorrOficioRptaAnulacionAutorizada = idCorrOficioRptaAnulacionAutorizada;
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

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public long getOficioNumLocal() {
        return oficioNumLocal;
    }

    public void setOficioNumLocal(long oficioNumLocal) {
        this.oficioNumLocal = oficioNumLocal;
    }

    public TbOficioRpta getTbOficioRpta() {
        return tbOficioRpta;
    }

    public void setTbOficioRpta(TbOficioRpta tbOficioRpta) {
        this.tbOficioRpta = tbOficioRpta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrOficioRptaAnulacionAutorizada != null ? idCorrOficioRptaAnulacionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficioRptaAnulacionAutorizada)) {
            return false;
        }
        TbOficioRptaAnulacionAutorizada other = (TbOficioRptaAnulacionAutorizada) object;
        if ((this.idCorrOficioRptaAnulacionAutorizada == null && other.idCorrOficioRptaAnulacionAutorizada != null) || (this.idCorrOficioRptaAnulacionAutorizada != null && !this.idCorrOficioRptaAnulacionAutorizada.equals(other.idCorrOficioRptaAnulacionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbOficioRptaAnulacionAutorizada[ idCorrOficioRptaAnulacionAutorizada=" + idCorrOficioRptaAnulacionAutorizada + " ]";
    }

}
