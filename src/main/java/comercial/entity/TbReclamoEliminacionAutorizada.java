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
 * @author EPS GRAU
 */
@Entity
@Table(name = "tb_reclamo_eliminacion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoEliminacionAutorizada.findAll", query = "SELECT t FROM TbReclamoEliminacionAutorizada t")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByIdCorrReclamoEliminacionAutorizada", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.idCorrReclamoEliminacionAutorizada = :idCorrReclamoEliminacionAutorizada")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByIdCorrReclamo", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.idCorrReclamo = :idCorrReclamo")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByMotivoEliminacion", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.motivoEliminacion = :motivoEliminacion")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByDniUsuarioAutorizacion", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.dniUsuarioAutorizacion = :dniUsuarioAutorizacion")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByFechaRegistro", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.fechaRegistro = :fechaRegistro")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByfechaEliminacion", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.fechaEliminacion = :fechaEliminacion")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada")
    , @NamedQuery(name = "TbReclamoEliminacionAutorizada.findByAutorizacion", query = "SELECT t FROM TbReclamoEliminacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada and t.idCorrReclamo = :idCorrReclamo order by t.idCorrReclamoEliminacionAutorizada desc")})
public class TbReclamoEliminacionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_eliminacion_autorizada")
    private Integer idCorrReclamoEliminacionAutorizada;
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    private Long idCorrReclamo;
    @Basic(optional = false)
    @Column(name = "motivo_eliminacion")
    private String motivoEliminacion;
    @Basic(optional = false)
    @Column(name = "dni_usuario_autorizacion")
    private String dniUsuarioAutorizacion;
    @Basic(optional = false)
    @Column(name = "nombre_usuario_autorizacion")
    private String nombreUsuarioAutorizacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_eliminacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEliminacion;
    @Column(name = "flag_autorizacion_usada")
    private Boolean flagAutorizacionUsada;

    public TbReclamoEliminacionAutorizada() {
    }

    public TbReclamoEliminacionAutorizada(Integer idCorrReclamoEliminacionAutorizada) {
        this.idCorrReclamoEliminacionAutorizada = idCorrReclamoEliminacionAutorizada;
    }

    public TbReclamoEliminacionAutorizada(Integer idCorrReclamoEliminacionAutorizada, Long idCorrReclamo, String motivoEliminacion, String dniUsuarioAutorizacion, String nombreUsuarioAutorizacion, Date fechaRegistro) {
        this.idCorrReclamoEliminacionAutorizada = idCorrReclamoEliminacionAutorizada;
        this.idCorrReclamo = idCorrReclamo;
        this.motivoEliminacion = motivoEliminacion;
        this.dniUsuarioAutorizacion = dniUsuarioAutorizacion;
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdCorrReclamoEliminacionAutorizada() {
        return idCorrReclamoEliminacionAutorizada;
    }

    public void setIdCorrReclamoEliminacionAutorizada(Integer idCorrReclamoEliminacionAutorizada) {
        this.idCorrReclamoEliminacionAutorizada = idCorrReclamoEliminacionAutorizada;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public String getMotivoEliminacion() {
        return motivoEliminacion;
    }

    public void setMotivoEliminacion(String motivoEliminacion) {
        this.motivoEliminacion = motivoEliminacion;
    }

    public Date getFechaEliminacion() {
        return fechaEliminacion;
    }

    public void setFechaEliminacion(Date fechaEliminacion) {
        this.fechaEliminacion = fechaEliminacion;
    }

  
    public String getDniUsuarioAutorizacion() {
        return dniUsuarioAutorizacion;
    }

    public void setDniUsuarioAutorizacion(String dniUsuarioAutorizacion) {
        this.dniUsuarioAutorizacion = dniUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getfechaEliminacion() {
        return fechaEliminacion;
    }

    public void setfechaEliminacion(Date fechaEliminacion) {
        this.fechaEliminacion = fechaEliminacion;
    }

    public Boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(Boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoEliminacionAutorizada != null ? idCorrReclamoEliminacionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoEliminacionAutorizada)) {
            return false;
        }
        TbReclamoEliminacionAutorizada other = (TbReclamoEliminacionAutorizada) object;
        if ((this.idCorrReclamoEliminacionAutorizada == null && other.idCorrReclamoEliminacionAutorizada != null) || (this.idCorrReclamoEliminacionAutorizada != null && !this.idCorrReclamoEliminacionAutorizada.equals(other.idCorrReclamoEliminacionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pruebas.TbReclamoEliminacionAutorizada[ idCorrReclamoEliminacionAutorizada=" + idCorrReclamoEliminacionAutorizada + " ]";
    }
    
}
