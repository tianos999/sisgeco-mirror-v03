/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_reclamo_medio_probatorio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoMedioProbatorio.findAll", query = "SELECT t FROM TbReclamoMedioProbatorio t"),
    @NamedQuery(name = "TbReclamoMedioProbatorio.findByIdMedioProbatorio", query = "SELECT t FROM TbReclamoMedioProbatorio t WHERE t.idMedioProbatorio = :idMedioProbatorio"),
    @NamedQuery(name = "TbReclamoMedioProbatorio.findByDescripcionMedioProbatorio", query = "SELECT t FROM TbReclamoMedioProbatorio t WHERE t.descripcionMedioProbatorio = :descripcionMedioProbatorio"),
    @NamedQuery(name = "TbReclamoMedioProbatorio.findByResponsableEmision", query = "SELECT t FROM TbReclamoMedioProbatorio t WHERE t.responsableEmision = :responsableEmision")})
public class TbReclamoMedioProbatorio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Column(name = "id_medio_probatorio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamoMedioProbatorio")
    @SequenceGenerator(name = "myGeneradorTbReclamoMedioProbatorio", sequenceName = "tb_reclamo_medio_probatorio_id_medio_probatorio_seq", allocationSize = 1)
    private Integer idMedioProbatorio;
    @Column(name = "descripcion_medio_probatorio")
    private String descripcionMedioProbatorio;
    @Column(name = "responsable_emision")
    private String responsableEmision;    
    @Basic(optional = true)
    @Column(name = "fecha_registro")
    private Date fechaRegistro;
    @Basic(optional = true)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = true)
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamoMedioProbatorio")
    private Collection<TbTipoReclamoProblemaMedioProbatorio> tbTipoReclamoProblemaMedioProbatorioCollection;
    
    public TbReclamoMedioProbatorio() {
    }

    public TbReclamoMedioProbatorio(Integer idMedioProbatorio) {
        this.idMedioProbatorio = idMedioProbatorio;
    }

    public Integer getIdMedioProbatorio() {
        return idMedioProbatorio;
    }

    public void setIdMedioProbatorio(Integer idMedioProbatorio) {
        this.idMedioProbatorio = idMedioProbatorio;
    }

    public String getDescripcionMedioProbatorio() {
        return descripcionMedioProbatorio;
    }

    public void setDescripcionMedioProbatorio(String descripcionMedioProbatorio) {
        this.descripcionMedioProbatorio = descripcionMedioProbatorio;
    }

    public String getResponsableEmision() {
        return responsableEmision;
    }

    public void setResponsableEmision(String responsableEmision) {
        this.responsableEmision = responsableEmision;
    }

    @XmlTransient
    public Collection<TbTipoReclamoProblemaMedioProbatorio> getTbTipoReclamoProblemaMedioProbatorioCollection() {
        return tbTipoReclamoProblemaMedioProbatorioCollection;
    }

    public void setTbTipoReclamoProblemaMedioProbatorioCollection(Collection<TbTipoReclamoProblemaMedioProbatorio> tbTipoReclamoProblemaMedioProbatorioCollection) {
        this.tbTipoReclamoProblemaMedioProbatorioCollection = tbTipoReclamoProblemaMedioProbatorioCollection;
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

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }
   
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMedioProbatorio != null ? idMedioProbatorio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoMedioProbatorio)) {
            return false;
        }
        TbReclamoMedioProbatorio other = (TbReclamoMedioProbatorio) object;
        if ((this.idMedioProbatorio == null && other.idMedioProbatorio != null) || (this.idMedioProbatorio != null && !this.idMedioProbatorio.equals(other.idMedioProbatorio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbReclamoMedioProbatorio[ idMedioProbatorio=" + idMedioProbatorio + " ]";
    }
    
}
