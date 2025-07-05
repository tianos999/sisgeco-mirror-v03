/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import otass.entity.*;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_suministros_toma_lectura_padron")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministrosTomaLecturaPadron.findAll", query = "SELECT t FROM TbSuministrosTomaLecturaPadron t"),
    @NamedQuery(name = "TbSuministrosTomaLecturaPadron.findByIdPadron", query = "SELECT t FROM TbSuministrosTomaLecturaPadron t WHERE t.idPadron = :idPadron"),
    @NamedQuery(name = "TbSuministrosTomaLecturaPadron.findByNombrePadron", query = "SELECT t FROM TbSuministrosTomaLecturaPadron t WHERE t.nombrePadron = :nombrePadron"),
    @NamedQuery(name = "TbSuministrosTomaLecturaPadron.findByTotalSuministros", query = "SELECT t FROM TbSuministrosTomaLecturaPadron t WHERE t.totalSuministros = :totalSuministros")})
public class TbSuministrosTomaLecturaPadron implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron")
    private Long idPadron;
    @Column(name = "id_provincia")
    private Integer idProvincia;  
    @Column(name = "id_distrito")
    private Integer idDistrito;  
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministrosTomaLecturaPadron")
    private Collection<TbSuministrosTomaLecturaPadronDetalle> tbSuministrosTomaLecturaPadronDetalleCollection;

    public TbSuministrosTomaLecturaPadron() {
    }

    public TbSuministrosTomaLecturaPadron(Long idPadron) {
        this.idPadron = idPadron;
    }

    public Long getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Long idPadron) {
        this.idPadron = idPadron;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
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
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadron != null ? idPadron.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministrosTomaLecturaPadron)) {
            return false;
        }
        TbSuministrosTomaLecturaPadron other = (TbSuministrosTomaLecturaPadron) object;
        if ((this.idPadron == null && other.idPadron != null) || (this.idPadron != null && !this.idPadron.equals(other.idPadron))) {
            return false;
        }
        return true;
    }
    
    @XmlTransient
    public Collection<TbSuministrosTomaLecturaPadronDetalle> getTbSuministrosTomaLecturaPadronDetalleCollection() {
        return tbSuministrosTomaLecturaPadronDetalleCollection;
    }

    public void setTbSuministrosTomaLecturaPadronDetalleCollection(Collection<TbSuministrosTomaLecturaPadronDetalle> tbSuministrosTomaLecturaPadronDetalleCollection) {
        this.tbSuministrosTomaLecturaPadronDetalleCollection = tbSuministrosTomaLecturaPadronDetalleCollection;
    }
    
    @Override
    public String toString() {
        return "entidades.TbProyectoOtassPadron[ idPadron=" + idPadron + " ]";
    }
}
