/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.Id;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_negociador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNegociador.findAll", query = "SELECT t FROM TbNegociador t"),
    @NamedQuery(name = "TbNegociador.findByDniNegociador", query = "SELECT t FROM TbNegociador t WHERE t.dniNegociador = :dniNegociador"),
    @NamedQuery(name = "TbNegociador.findByNombres", query = "SELECT t FROM TbNegociador t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbNegociador.findByFlagHabilitado", query = "SELECT t FROM TbNegociador t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbNegociador.findByDniUsuarioAlta", query = "SELECT t FROM TbNegociador t WHERE t.dniUsuarioAlta = :dniUsuarioAlta"),
    @NamedQuery(name = "TbNegociador.findByFechaAlta", query = "SELECT t FROM TbNegociador t WHERE t.fechaAlta = :fechaAlta")})
public class TbNegociador implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "dni_negociador")
    private String dniNegociador;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @Column(name = "dni_usuario_alta")
    private String dniUsuarioAlta;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbNegociador")
    private Collection<TbNegociacion> tbNegociacionCollection;

    public TbNegociador() {
    }

    public TbNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }

    public TbNegociador(String dniNegociador, String nombres, boolean flagHabilitado, String dniUsuarioAlta, Date fechaAlta) {
        this.dniNegociador = dniNegociador;
        this.nombres = nombres;
        this.flagHabilitado = flagHabilitado;
        this.dniUsuarioAlta = dniUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public String getDniNegociador() {
        return dniNegociador;
    }

    public void setDniNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getDniUsuarioAlta() {
        return dniUsuarioAlta;
    }

    public void setDniUsuarioAlta(String dniUsuarioAlta) {
        this.dniUsuarioAlta = dniUsuarioAlta;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    @XmlTransient
    public Collection<TbNegociacion> getTbNegociacionCollection() {
        return tbNegociacionCollection;
    }

    public void setTbNegociacionCollection(Collection<TbNegociacion> tbNegociacionCollection) {
        this.tbNegociacionCollection = tbNegociacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (dniNegociador != null ? dniNegociador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNegociador)) {
            return false;
        }
        TbNegociador other = (TbNegociador) object;
        if ((this.dniNegociador == null && other.dniNegociador != null) || (this.dniNegociador != null && !this.dniNegociador.equals(other.dniNegociador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbNegociador[ dniNegociador=" + dniNegociador + " ]";
    }
    
}
