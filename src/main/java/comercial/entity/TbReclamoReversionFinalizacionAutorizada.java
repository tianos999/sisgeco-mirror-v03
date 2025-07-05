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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_reclamo_reversion_finalizacion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findAll", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByIdCorrReclamoReversionFinalizacionAutorizada", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.idCorrReclamoReversionFinalizacionAutorizada = :idCorrReclamoReversionFinalizacionAutorizada"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByMotivoReversionFinalizacion", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.motivoReversionFinalizacion = :motivoReversionFinalizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByDniUsuarioAutorizacion", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.dniUsuarioAutorizacion = :dniUsuarioAutorizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByFechaRegistro", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByFechaReversionFinalizacion", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.fechaReversionFinalizacion = :fechaReversionFinalizacion"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbReclamoReversionFinalizacionAutorizada.findByAutorizacion", query = "SELECT t FROM TbReclamoReversionFinalizacionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada AND t.tbReclamo.idCorrReclamo = :idCorrReclamo ORDER BY t.idCorrReclamoReversionFinalizacionAutorizada DESC")})
public class TbReclamoReversionFinalizacionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoReversionFinalizacionAutorizada")
    @SequenceGenerator(name="myGeneradorTbReclamoReversionFinalizacionAutorizada", sequenceName="tb_reclamo_reversion_finaliza_id_corr_reclamo_reversion_fin_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_reversion_finalizacion_autorizada")
    private Long idCorrReclamoReversionFinalizacionAutorizada;
    @Basic(optional = false)
    @Column(name = "motivo_reversion_finalizacion")
    private String motivoReversionFinalizacion;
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
    @Column(name = "fecha_reversion_finalizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReversionFinalizacion;
    @Column(name = "flag_autorizacion_usada")
    private Boolean flagAutorizacionUsada;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false)
    private TbReclamo tbReclamo;

    public TbReclamoReversionFinalizacionAutorizada() {
    }

    public TbReclamoReversionFinalizacionAutorizada(Long idCorrReclamoReversionFinalizacionAutorizada) {
        this.idCorrReclamoReversionFinalizacionAutorizada = idCorrReclamoReversionFinalizacionAutorizada;
    }

    public TbReclamoReversionFinalizacionAutorizada(Long idCorrReclamoReversionFinalizacionAutorizada, String motivoReversionFinalizacion, String dniUsuarioAutorizacion, String nombreUsuarioAutorizacion, Date fechaRegistro) {
        this.idCorrReclamoReversionFinalizacionAutorizada = idCorrReclamoReversionFinalizacionAutorizada;
        this.motivoReversionFinalizacion = motivoReversionFinalizacion;
        this.dniUsuarioAutorizacion = dniUsuarioAutorizacion;
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrReclamoReversionFinalizacionAutorizada() {
        return idCorrReclamoReversionFinalizacionAutorizada;
    }

    public void setIdCorrReclamoReversionFinalizacionAutorizada(Long idCorrReclamoReversionFinalizacionAutorizada) {
        this.idCorrReclamoReversionFinalizacionAutorizada = idCorrReclamoReversionFinalizacionAutorizada;
    }

    public String getMotivoReversionFinalizacion() {
        return motivoReversionFinalizacion;
    }

    public void setMotivoReversionFinalizacion(String motivoReversionFinalizacion) {
        this.motivoReversionFinalizacion = motivoReversionFinalizacion;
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

    public Date getFechaReversionFinalizacion() {
        return fechaReversionFinalizacion;
    }

    public void setFechaReversionFinalizacion(Date fechaReversionFinalizacion) {
        this.fechaReversionFinalizacion = fechaReversionFinalizacion;
    }

    public Boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(Boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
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
        hash += (idCorrReclamoReversionFinalizacionAutorizada != null ? idCorrReclamoReversionFinalizacionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoReversionFinalizacionAutorizada)) {
            return false;
        }
        TbReclamoReversionFinalizacionAutorizada other = (TbReclamoReversionFinalizacionAutorizada) object;
        if ((this.idCorrReclamoReversionFinalizacionAutorizada == null && other.idCorrReclamoReversionFinalizacionAutorizada != null) || (this.idCorrReclamoReversionFinalizacionAutorizada != null && !this.idCorrReclamoReversionFinalizacionAutorizada.equals(other.idCorrReclamoReversionFinalizacionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoReversionFinalizacionAutorizada[ idCorrReclamoReversionFinalizacionAutorizada=" + idCorrReclamoReversionFinalizacionAutorizada + " ]";
    }
    
}
