/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_oficina_recaudacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOficinaRecaudacion.findAll", query = "SELECT t FROM TbOficinaRecaudacion t"),
    @NamedQuery(name = "TbOficinaRecaudacion.findByIdCorrOficinaRecaudacion", query = "SELECT t FROM TbOficinaRecaudacion t WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbOficinaRecaudacion.findByIdProvincia", query = "SELECT t FROM TbOficinaRecaudacion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbOficinaRecaudacion.findByIdDistrito", query = "SELECT t FROM TbOficinaRecaudacion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbOficinaRecaudacion.findByDescripcion", query = "SELECT t FROM TbOficinaRecaudacion t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbOficinaRecaudacion.findByFlagHabilitado", query = "SELECT t FROM TbOficinaRecaudacion t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbOficinaRecaudacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_oficina_recaudacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbOficinaRecaudacion")
    @SequenceGenerator(name="myGeneradorTbOficinaRecaudacion", sequenceName="se_corr_oficina_recaudacion",allocationSize=1)
    private Long idCorrOficinaRecaudacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @LazyCollection(LazyCollectionOption.FALSE)
    @OneToMany(mappedBy = "tbOficinaRecaudacion")
    private Collection<TbSupervisor> tbSupervisorCollection;
    @LazyCollection(LazyCollectionOption.FALSE)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbOficinaRecaudacion")
    private Collection<TbRecaudador> tbRecaudadorCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbOficinaRecaudacion")
    private Collection<TbDepositosComerciales> tbDepositosComercialesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbOficinaRecaudacion")
    private Collection<TbCars> tbCarsCollection;
    @OneToMany(mappedBy = "tbOficinaRecaudacion")
    private Collection<TbDistrito> tbDistritoCollection;
    
    public TbOficinaRecaudacion() {
    }

    public TbOficinaRecaudacion(Long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public TbOficinaRecaudacion(Long idCorrOficinaRecaudacion, int idProvincia, int idDistrito, String descripcion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcion = descripcion;
    }

    public Collection<TbSupervisor> getTbSupervisorCollection() {
        return tbSupervisorCollection;
    }

    public void setTbSupervisorCollection(Collection<TbSupervisor> tbSupervisorCollection) {
        this.tbSupervisorCollection = tbSupervisorCollection;
    }

    public Long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public void setIdCorrOficinaRecaudacion(Long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    @XmlTransient
    public Collection<TbDepositosComerciales> getTbDepositosComercialesCollection() {
        return tbDepositosComercialesCollection;
    }

    public void setTbDepositosComercialesCollection(Collection<TbDepositosComerciales> tbDepositosComercialesCollection) {
        this.tbDepositosComercialesCollection = tbDepositosComercialesCollection;
    }
    
    @XmlTransient
    public Collection<TbRecaudador> getTbRecaudadorCollection() {
        return tbRecaudadorCollection;
    }

    public void setTbRecaudadorCollection(Collection<TbRecaudador> tbRecaudadorCollection) {
        this.tbRecaudadorCollection = tbRecaudadorCollection;
    }
    
    @XmlTransient
    public Collection<TbCars> getTbCarsCollection() {
        return tbCarsCollection;
    }

    public void setTbCarsCollection(Collection<TbCars> tbCarsCollection) {
        this.tbCarsCollection = tbCarsCollection;
    }
    
    @XmlTransient
    public Collection<TbDistrito> getTbDistritoCollection() {
        return tbDistritoCollection;
    }

    public void setTbDistritoCollection(Collection<TbDistrito> tbDistritoCollection) {
        this.tbDistritoCollection = tbDistritoCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrOficinaRecaudacion != null ? idCorrOficinaRecaudacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficinaRecaudacion)) {
            return false;
        }
        TbOficinaRecaudacion other = (TbOficinaRecaudacion) object;
        if ((this.idCorrOficinaRecaudacion == null && other.idCorrOficinaRecaudacion != null) || (this.idCorrOficinaRecaudacion != null && !this.idCorrOficinaRecaudacion.equals(other.idCorrOficinaRecaudacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ua.TbOficinaRecaudacion[ idCorrOficinaRecaudacion=" + idCorrOficinaRecaudacion + " ]";
    }
}
