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
 * @author denyl
 */
@Entity
@Table(name = "tb_ficha_ecoeficiencia_edicion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findAll", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoEdicionAutorizada", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.idCorrFichaEcoEdicionAutorizada = :idCorrFichaEcoEdicionAutorizada"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoeficiencia", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.idCorrFichaEcoeficiencia = :idCorrFichaEcoeficiencia"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByObservacion", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByDniUsuarioAutorizacion", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.dniUsuarioAutorizacion = :dniUsuarioAutorizacion"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoEdicionAutorizadaFlagAutorizacionUsada", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.idCorrFichaEcoeficiencia = :idCorrFichaEcoeficiencia AND t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbFichaEcoeficienciaEdicionAutorizada.findByFechaRegistro", query = "SELECT t FROM TbFichaEcoeficienciaEdicionAutorizada t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbFichaEcoeficienciaEdicionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_eco_edicion_autorizada")
    private Integer idCorrFichaEcoEdicionAutorizada;
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_ecoeficiencia")
    private int idCorrFichaEcoeficiencia;
    @Basic(optional = false)
    @Column(name = "observacion")
    private String observacion;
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
    @Column(name = "fecha_edicion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEdicion;
    @Column(name = "flag_autorizacion_usada")
    private Boolean flagAutorizacionUsada;


    public TbFichaEcoeficienciaEdicionAutorizada() {
    }

    public TbFichaEcoeficienciaEdicionAutorizada(Integer idCorrFichaEcoEdicionAutorizada) {
        this.idCorrFichaEcoEdicionAutorizada = idCorrFichaEcoEdicionAutorizada;
    }

    public TbFichaEcoeficienciaEdicionAutorizada(Integer idCorrFichaEcoEdicionAutorizada, int idCorrFichaEcoeficiencia, String observacion, String dniUsuarioAutorizacion, String nombreUsuarioAutorizacion, Date fechaRegistro) {
        this.idCorrFichaEcoEdicionAutorizada = idCorrFichaEcoEdicionAutorizada;
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
        this.observacion = observacion;
        this.dniUsuarioAutorizacion = dniUsuarioAutorizacion;
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdCorrFichaEcoEdicionAutorizada() {
        return idCorrFichaEcoEdicionAutorizada;
    }

    public void setIdCorrFichaEcoEdicionAutorizada(Integer idCorrFichaEcoEdicionAutorizada) {
        this.idCorrFichaEcoEdicionAutorizada = idCorrFichaEcoEdicionAutorizada;
    }

    public int getIdCorrFichaEcoeficiencia() {
        return idCorrFichaEcoeficiencia;
    }

    public void setIdCorrFichaEcoeficiencia(int idCorrFichaEcoeficiencia) {
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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

    public Date getFechaEdicion() {
        return fechaEdicion;
    }

    public void setFechaEdicion(Date fechaEdicion) {
        this.fechaEdicion = fechaEdicion;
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
        hash += (idCorrFichaEcoEdicionAutorizada != null ? idCorrFichaEcoEdicionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaEcoeficienciaEdicionAutorizada)) {
            return false;
        }
        TbFichaEcoeficienciaEdicionAutorizada other = (TbFichaEcoeficienciaEdicionAutorizada) object;
        if ((this.idCorrFichaEcoEdicionAutorizada == null && other.idCorrFichaEcoEdicionAutorizada != null) || (this.idCorrFichaEcoEdicionAutorizada != null && !this.idCorrFichaEcoEdicionAutorizada.equals(other.idCorrFichaEcoEdicionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbFichaEcoeficienciaEdicionAutorizada[ idCorrFichaEcoEdicionAutorizada=" + idCorrFichaEcoEdicionAutorizada + " ]";
    }
    
}
