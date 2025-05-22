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
@Table(name = "tb_proyecto_otass_padron")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadron.findAll", query = "SELECT t FROM TbProyectoOtassPadron t"),
    @NamedQuery(name = "TbProyectoOtassPadron.findByIdPadron", query = "SELECT t FROM TbProyectoOtassPadron t WHERE t.idPadron = :idPadron"),
    @NamedQuery(name = "TbProyectoOtassPadron.findByNombrePadron", query = "SELECT t FROM TbProyectoOtassPadron t WHERE t.nombrePadron = :nombrePadron"),
    @NamedQuery(name = "TbProyectoOtassPadron.findByTotalSuministros", query = "SELECT t FROM TbProyectoOtassPadron t WHERE t.totalSuministros = :totalSuministros")})
public class TbProyectoOtassPadron implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron")
    private Long idPadron;
    @Column(name = "total_suministros")
    private Integer totalSuministros;
    @Column(name = "nombre_padron")
    private String nombrePadron;  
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPadron")
    private Collection<TbProyectoOtassPadronDetalle> tbProyectoOtassPadronDetalleCollection;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;

    public TbProyectoOtassPadron() {
    }

    public TbProyectoOtassPadron(Long idPadron) {
        this.idPadron = idPadron;
    }

    public Long getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Long idPadron) {
        this.idPadron = idPadron;
    }

    public Integer getTotalSuministros() {
        return totalSuministros;
    }

    public void setTotalSuministros(Integer totalSuministros) {
        this.totalSuministros = totalSuministros;
    }

    public String getNombrePadron() {
        return nombrePadron;
    }

    public void setNombrePadron(String nombrePadron) {
        this.nombrePadron = nombrePadron;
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
    
    @XmlTransient
    public Collection<TbProyectoOtassPadronDetalle> getTbProyectoOtassPadronDetalleCollection() {
        return tbProyectoOtassPadronDetalleCollection;
    }

    public void setTbProyectoOtassPadronDetalleCollection(Collection<TbProyectoOtassPadronDetalle> tbProyectoOtassPadronDetalleCollection) {
        this.tbProyectoOtassPadronDetalleCollection = tbProyectoOtassPadronDetalleCollection;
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
        hash += (idPadron != null ? idPadron.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadron)) {
            return false;
        }
        TbProyectoOtassPadron other = (TbProyectoOtassPadron) object;
        if ((this.idPadron == null && other.idPadron != null) || (this.idPadron != null && !this.idPadron.equals(other.idPadron))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPadron{" + "idPadron=" + idPadron + ", totalSuministros=" + totalSuministros + ", nombrePadron=" + nombrePadron + ", flagHabilitado=" + flagHabilitado + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + ", idPersonaAsignada=" + idPersonaAsignada + '}';
    }
    
}
