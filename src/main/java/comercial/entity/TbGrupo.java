/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_grupo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbGrupo.findAll", query = "SELECT t FROM TbGrupo t"),
    @NamedQuery(name = "TbGrupo.findByNumGrupo", query = "SELECT t FROM TbGrupo t WHERE t.numGrupo = :numGrupo"),
    @NamedQuery(name = "TbGrupo.findByDescripcionGrupo", query = "SELECT t FROM TbGrupo t WHERE t.descripcionGrupo = :descripcionGrupo"),
    @NamedQuery(name = "TbGrupo.findByNumGrupoAntes", query = "SELECT t FROM TbGrupo t WHERE t.numGrupoAntes = :numGrupoAntes")})
public class TbGrupo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_grupo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbGrupo")
    @SequenceGenerator(name="myGeneradorTbGrupo", sequenceName="se_grupo",allocationSize=1)
    private Integer numGrupo;
    @Basic(optional = false)
    @Column(name = "descripcion_grupo")
    private String descripcionGrupo;
    @Basic(optional = false)
    @Column(name = "num_grupo_antes")
    private int numGrupoAntes;
    @OneToMany(mappedBy = "tbGrupo")
    private Collection<TbSuministro> tbSuministroCollection;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;

    public TbGrupo() {
    }

    public TbGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }

    public TbGrupo(Integer numGrupo, String descripcionGrupo, int numGrupoAntes) {
        this.numGrupo = numGrupo;
        this.descripcionGrupo = descripcionGrupo;
        this.numGrupoAntes = numGrupoAntes;
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }

    public String getDescripcionGrupo() {
        return descripcionGrupo;
    }

    public void setDescripcionGrupo(String descripcionGrupo) {
        this.descripcionGrupo = descripcionGrupo;
    }

    public int getNumGrupoAntes() {
        return numGrupoAntes;
    }

    public void setNumGrupoAntes(int numGrupoAntes) {
        this.numGrupoAntes = numGrupoAntes;
    }

    @XmlTransient
    public Collection<TbSuministro> getTbSuministroCollection() {
        return tbSuministroCollection;
    }

    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
        this.tbSuministroCollection = tbSuministroCollection;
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

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numGrupo != null ? numGrupo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbGrupo)) {
            return false;
        }
        TbGrupo other = (TbGrupo) object;
        if ((this.numGrupo == null && other.numGrupo != null) || (this.numGrupo != null && !this.numGrupo.equals(other.numGrupo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbGrupo[ numGrupo=" + numGrupo + " ]";
    }
    
}
