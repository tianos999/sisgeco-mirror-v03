/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Matrix
 */
@Entity
@Table(name = "tb_cars")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCars.findAll", query = "SELECT t FROM TbCars t"),
    @NamedQuery(name = "TbCars.findByIdCorrCars", query = "SELECT t FROM TbCars t WHERE t.idCorrCars = :idCorrCars"),
    @NamedQuery(name = "TbCars.findByNombre", query = "SELECT t FROM TbCars t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TbCars.findByFlagHabilitado", query = "SELECT t FROM TbCars t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbCars implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCars")
    @SequenceGenerator(name="myGeneradorTbCars", sequenceName="se_corr_cars",allocationSize=1)
    @Column(name = "id_corr_cars")
    private Long idCorrCars;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion")
    @ManyToOne(optional = false)
    private TbOficinaRecaudacion tbOficinaRecaudacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCars")
    private Collection<TbRecaudador> tbRecaudadorCollection;

    public TbCars() {
    }

    public TbCars(Long idCorrCars) {
        this.idCorrCars = idCorrCars;
    }

    public TbCars(Long idCorrCars, String nombre, boolean flagHabilitado) {
        this.idCorrCars = idCorrCars;
        this.nombre = nombre;
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrCars() {
        return idCorrCars;
    }

    public void setIdCorrCars(Long idCorrCars) {
        this.idCorrCars = idCorrCars;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCars != null ? idCorrCars.hashCode() : 0);
        return hash;
    }
    
    @XmlTransient
    public Collection<TbRecaudador> getTbRecaudadorCollection() {
        return tbRecaudadorCollection;
    }

    public void setTbRecaudadorCollection(Collection<TbRecaudador> tbRecaudadorCollection) {
        this.tbRecaudadorCollection = tbRecaudadorCollection;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCars)) {
            return false;
        }
        TbCars other = (TbCars) object;
        if ((this.idCorrCars == null && other.idCorrCars != null) || (this.idCorrCars != null && !this.idCorrCars.equals(other.idCorrCars))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbCars[ idCorrCars=" + idCorrCars + " ]";
    }
    
}
