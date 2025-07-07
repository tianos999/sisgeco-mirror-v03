/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_sector_calidad_agua")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSectorCalidadAgua.findAll", query = "SELECT t FROM TbSectorCalidadAgua t"),
    @NamedQuery(name = "TbSectorCalidadAgua.findByIdCorrSectorCalidadAgua", query = "SELECT t FROM TbSectorCalidadAgua t WHERE t.idCorrSectorCalidadAgua = :idCorrSectorCalidadAgua"),
    @NamedQuery(name = "TbSectorCalidadAgua.findByNumSectorCalidadAguaSunass", query = "SELECT t FROM TbSectorCalidadAgua t WHERE t.numSectorCalidadAguaSunass = :numSectorCalidadAguaSunass"),
    @NamedQuery(name = "TbSectorCalidadAgua.findByDescripcion", query = "SELECT t FROM TbSectorCalidadAgua t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbSectorCalidadAgua.findByHabilitado", query = "SELECT t FROM TbSectorCalidadAgua t WHERE t.habilitado = :habilitado")})
public class TbSectorCalidadAgua implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_sector_calidad_agua")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbSectorCalidadAgua")
    @SequenceGenerator(name="myGeneradorTbSectorCalidadAgua", sequenceName="tb_sector_calidad_agua_id_corr_sector_calidad_agua_seq", allocationSize=1)
    private Integer idCorrSectorCalidadAgua;
    @Basic(optional = false)
    @Column(name = "num_sector_calidad_agua_sunass")
    private int numSectorCalidadAguaSunass;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @Column(name = "habilitado_sunass")
    private boolean habilitadoSunass;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;
    @OneToMany(mappedBy = "tbSectorCalidadAgua")
    private Collection<TbSectorAgua> tbSectorAguaCollection;

    public TbSectorCalidadAgua() {
    }

    public TbSectorCalidadAgua(Integer idCorrSectorCalidadAgua) {
        this.idCorrSectorCalidadAgua = idCorrSectorCalidadAgua;
    }

    public TbSectorCalidadAgua(Integer idCorrSectorCalidadAgua, int numSectorCalidadAguaSunass, String descripcion, boolean habilitado) {
        this.idCorrSectorCalidadAgua = idCorrSectorCalidadAgua;
        this.numSectorCalidadAguaSunass = numSectorCalidadAguaSunass;
        this.descripcion = descripcion;
        this.habilitado = habilitado;
    }

    public Integer getIdCorrSectorCalidadAgua() {
        return idCorrSectorCalidadAgua;
    }

    public void setIdCorrSectorCalidadAgua(Integer idCorrSectorCalidadAgua) {
        this.idCorrSectorCalidadAgua = idCorrSectorCalidadAgua;
    }

    public int getNumSectorCalidadAguaSunass() {
        return numSectorCalidadAguaSunass;
    }

    public void setNumSectorCalidadAguaSunass(int numSectorCalidadAguaSunass) {
        this.numSectorCalidadAguaSunass = numSectorCalidadAguaSunass;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    public boolean getHabilitadoSunass() {
        return habilitadoSunass;
    }

    public void setHabilitadoSunass(boolean habilitadoSunass) {
        this.habilitadoSunass = habilitadoSunass;
    }

    @XmlTransient
    public Collection<TbSectorAgua> getTbSectorAguaCollection() {
        return tbSectorAguaCollection;
    }

    public void setTbSectorAguaCollection(Collection<TbSectorAgua> tbSectorAguaCollection) {
        this.tbSectorAguaCollection = tbSectorAguaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSectorCalidadAgua != null ? idCorrSectorCalidadAgua.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorCalidadAgua)) {
            return false;
        }
        TbSectorCalidadAgua other = (TbSectorCalidadAgua) object;
        if ((this.idCorrSectorCalidadAgua == null && other.idCorrSectorCalidadAgua != null) || (this.idCorrSectorCalidadAgua != null && !this.idCorrSectorCalidadAgua.equals(other.idCorrSectorCalidadAgua))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSectorCalidadAgua[ idCorrSectorCalidadAgua=" + idCorrSectorCalidadAgua + " ]";
    }
    
}
