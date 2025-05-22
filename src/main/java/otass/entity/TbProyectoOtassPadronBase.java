/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_base")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronBase.findAll", query = "SELECT t FROM TbProyectoOtassPadronBase t"),
    @NamedQuery(name = "TbProyectoOtassPadronBase.findByIdPadronBase", query = "SELECT t FROM TbProyectoOtassPadronBase t WHERE t.idPadronBase = :idPadronBase"),
    @NamedQuery(name = "TbProyectoOtassPadronBase.findByNombrePadronBase", query = "SELECT t FROM TbProyectoOtassPadronBase t WHERE t.nombrePadronBase = :nombrePadronBase"),
    @NamedQuery(name = "TbProyectoOtassPadronBase.findByTotalSuministros", query = "SELECT t FROM TbProyectoOtassPadronBase t WHERE t.totalSuministros = :totalSuministros")})
public class TbProyectoOtassPadronBase implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron_base")
    private Long idPadronBase;
    @Column(name = "total_suministros")
    private Short totalSuministros;  
    @Column(name = "nombre_padron_base")
    private Short nombrePadronBase;  
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "id_persona_asignada")
    private String idPersonaAsignada;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPadronBase")
    private Collection<TbProyectoOtassPadronBaseDetalle> tbProyectoOtassPadronBaseDetalleCollection;

    public TbProyectoOtassPadronBase() {
    }

    public TbProyectoOtassPadronBase(Long idPadronBase) {
        this.idPadronBase = idPadronBase;
    }

    public Long getIdPadronBase() {
        return idPadronBase;
    }

    public void setIdPadronBase(Long idPadronBase) {
        this.idPadronBase = idPadronBase;
    }

    public Short getTotalSuministros() {
        return totalSuministros;
    }

    public void setTotalSuministros(Short totalSuministros) {
        this.totalSuministros = totalSuministros;
    }

    public Short getNombrePadronBase() {
        return nombrePadronBase;
    }

    public void setNombrePadronBase(Short nombrePadronBase) {
        this.nombrePadronBase = nombrePadronBase;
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

    public String getIdPersonaAsignada() {
        return idPersonaAsignada;
    }

    public void setIdPersonaAsignada(String idPersonaAsignada) {
        this.idPersonaAsignada = idPersonaAsignada;
    }
    
    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronBase != null ? idPadronBase.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronBase)) {
            return false;
        }
        TbProyectoOtassPadronBase other = (TbProyectoOtassPadronBase) object;
        if ((this.idPadronBase == null && other.idPadronBase != null) || (this.idPadronBase != null && !this.idPadronBase.equals(other.idPadronBase))) {
            return false;
        }
        return true;
    }
    
    @XmlTransient
    public Collection<TbProyectoOtassPadronBaseDetalle> getTbProyectoOtassPadronBaseDetalleCollection() {
        return tbProyectoOtassPadronBaseDetalleCollection;
    }

    public void setTbProyectoOtassPadronBaseDetalleCollection(Collection<TbProyectoOtassPadronBaseDetalle> tbProyectoOtassPadronBaseDetalleCollection) {
        this.tbProyectoOtassPadronBaseDetalleCollection = tbProyectoOtassPadronBaseDetalleCollection;
    }
    
    @Override
    public String toString() {
        return "entidades.TbProyectoOtassPadronBase[ idPadronBase=" + idPadronBase + " ]";
    }
    
}
