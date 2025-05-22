/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import org.hibernate.annotations.ManyToAny;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_actividad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassActividad.findAll", query = "SELECT t FROM TbProyectoOtassActividad t"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByIdActividad", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.idActividad = :idActividad"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByDescripcion", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByPrecio", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.precio = :precio"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByObservacion", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByFlagHabilitado", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbProyectoOtassActividad.findByIdProyectoOtass", query = "SELECT t FROM TbProyectoOtassActividad t WHERE t.tbProyectoOtass.idProyectoOtass = :idProyectoOtass")})
public class TbProyectoOtassActividad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_actividad")
    private Integer idActividad;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;    
    @Basic(optional = false)
    @Column(name = "precio")
    private BigDecimal precio;
//    @Basic(optional = false)
    @Column(name = "id_tipo_actividad_t")
    private String idTipoActividadT;
//    @Basic(optional = false)
    @Column(name = "des_tipo_actividad_t")
    private String desTipoActividadT;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
//    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
//    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false) 
    private TbProyectoOtass tbProyectoOtass;

    public TbProyectoOtassActividad() {
    }

    public TbProyectoOtassActividad(Integer idActividad) {
        this.idActividad = idActividad;
    }
    
    public Integer getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Integer idActividad) {
        this.idActividad = idActividad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getIdTipoActividadT() {
        return idTipoActividadT;
    }

    public void setIdTipoActividadT(String idTipoActividadT) {
        this.idTipoActividadT = idTipoActividadT;
    }

    public String getDesTipoActividadT() {
        return desTipoActividadT;
    }

    public void setDesTipoActividadT(String desTipoActividadT) {
        this.desTipoActividadT = desTipoActividadT;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
//    @XmlTransient
//    public Collection<TbProyectoOtassZonal> getTbProyectoOtassZonalCollection() {
//        return tbProyectoOtassZonalCollection;
//    }
//
//    public void setTbProyectoOtassZonalCollection(Collection<TbProyectoOtassZonal> tbProyectoOtassZonalCollection) {
//        this.tbProyectoOtassZonalCollection = tbProyectoOtassZonalCollection;
//    }
    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idActividad != null ? idActividad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassActividad)) {
            return false;
        }
        TbProyectoOtassActividad other = (TbProyectoOtassActividad) object;
        if ((this.idActividad == null && other.idActividad != null) || (this.idActividad != null && !this.idActividad.equals(other.idActividad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProyectoOtassActividad[ idServicio=" + idActividad + " ]";
    }
    
}
