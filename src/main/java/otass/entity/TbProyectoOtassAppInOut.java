/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_app_in_out")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassAppInOut.findAll", query = "SELECT t FROM TbProyectoOtassAppInOut t"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByIdAppInOut", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.idAppInOut = :idAppInOut"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByIdPersona", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.idPersona = :idPersona"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByIdTipoMovimientoT", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.idTipoMovimientoT = :idTipoMovimientoT"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByIdCelular", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.idCelular = :idCelular"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByVersionSo", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.versionSo = :versionSo"),
    @NamedQuery(name = "TbProyectoOtassAppInOut.findByObservacion", query = "SELECT t FROM TbProyectoOtassAppInOut t WHERE t.observacion = :observacion")})
public class TbProyectoOtassAppInOut implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_app_in_out")
    private Long idAppInOut;
    @Basic(optional = false)
    @Column(name = "id_persona")
    private String idPersona;
//    @Basic(optional = false)
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Basic(optional = false)
    @Column(name = "id_tipo_movimiento_t")
    private String idTipoMovimientoT;
    @Basic(optional = false)
    @Column(name = "id_celular")
    private String idCelular;
    @Column(name = "ip_celular")
    private String ipCelular;
    @Basic(optional = false)
    @Column(name = "modelo_celular")
    private String modeloCelular;
    @Column(name = "version_so")
    private String versionSo;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbProyectoOtassAppInOut() {
    }

    public TbProyectoOtassAppInOut(Long idAppInOut) {
        this.idAppInOut = idAppInOut;
    }

    public TbProyectoOtassAppInOut(Long idAppInOut, String idPersona, String idTipoMovimientoT, String idCelular, Date fecha) {
        this.idAppInOut = idAppInOut;
        this.idPersona = idPersona;
        this.idTipoMovimientoT = idTipoMovimientoT;
        this.idCelular = idCelular;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdAppInOut() {
        return idAppInOut;
    }

    public void setIdAppInOut(Long idAppInOut) {
        this.idAppInOut = idAppInOut;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public String getIdTipoMovimientoT() {
        return idTipoMovimientoT;
    }

    public void setIdTipoMovimientoT(String idTipoMovimientoT) {
        this.idTipoMovimientoT = idTipoMovimientoT;
    }

    public String getIdCelular() {
        return idCelular;
    }

    public String getIpCelular() {
        return ipCelular;
    }

    public void setIpCelular(String ipCelular) {
        this.ipCelular = ipCelular;
    }
    
    public String getModeloCelular() {
        return modeloCelular;
    }

    public void setModeloCelular(String modeloCelular) {
        this.modeloCelular = modeloCelular;
    }
    
    public void setIdCelular(String idCelular) {
        this.idCelular = idCelular;
    }

    public String getVersionSo() {
        return versionSo;
    }

    public void setVersionSo(String versionSo) {
        this.versionSo = versionSo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAppInOut != null ? idAppInOut.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassAppInOut)) {
            return false;
        }
        TbProyectoOtassAppInOut other = (TbProyectoOtassAppInOut) object;
        if ((this.idAppInOut == null && other.idAppInOut != null) || (this.idAppInOut != null && !this.idAppInOut.equals(other.idAppInOut))) {
            return false;
        }
        return true;
    } 

    @Override
    public String toString() {
        return "TbProyectoOtassAppInOut{" + "idAppInOut=" + idAppInOut + ", idPersona=" + idPersona + ", nombreCompleto=" + nombreCompleto + ", idTipoMovimientoT=" + idTipoMovimientoT + ", idCelular=" + idCelular + ", ipCelular=" + ipCelular + ", modeloCelular=" + modeloCelular + ", versionSo=" + versionSo + ", observacion=" + observacion + ", fechaRegistro=" + fechaRegistro + '}';
    }
    
}
