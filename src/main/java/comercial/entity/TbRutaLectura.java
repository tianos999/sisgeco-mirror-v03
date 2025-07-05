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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_ruta_lectura")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRutaLectura.findAll", query = "SELECT t FROM TbRutaLectura t"),
    @NamedQuery(name = "TbRutaLectura.findByNumCorrRutaLectura", query = "SELECT t FROM TbRutaLectura t WHERE t.numCorrRutaLectura = :numCorrRutaLectura"),
    @NamedQuery(name = "TbRutaLectura.findByIdRutaLectura", query = "SELECT t FROM TbRutaLectura t WHERE t.idRutaLectura = :idRutaLectura"),
    @NamedQuery(name = "TbRutaLectura.findByIdSectorComercial", query = "SELECT t FROM TbRutaLectura t WHERE t.idSectorComercial = :idSectorComercial"),
    @NamedQuery(name = "TbRutaLectura.findByIdGrupo", query = "SELECT t FROM TbRutaLectura t WHERE t.idGrupo = :idGrupo"),
    @NamedQuery(name = "TbRutaLectura.findByFlagRutaCerrada", query = "SELECT t FROM TbRutaLectura t WHERE t.flagRutaCerrada = :flagRutaCerrada"),
    @NamedQuery(name = "TbRutaLectura.findByDescripcion", query = "SELECT t FROM TbRutaLectura t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbRutaLectura.findByNumRutaAntes", query = "SELECT t FROM TbRutaLectura t WHERE t.numRutaAntes = :numRutaAntes"),
    @NamedQuery(name = "TbRutaLectura.findByFechaAlta", query = "SELECT t FROM TbRutaLectura t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbRutaLectura.findByFechaBaja", query = "SELECT t FROM TbRutaLectura t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbRutaLectura.findByFlagHabilitado", query = "SELECT t FROM TbRutaLectura t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbRutaLectura.findByProvinciaDistrito", query = "SELECT t FROM TbRutaLectura t WHERE t.tbDistrito.tbDistritoPK.idProvincia = :idProvincia and t.tbDistrito.tbDistritoPK.idDistrito =:idDistrito"),
    @NamedQuery(name = "TbRutaLectura.findByProvinciaDistritoSectorComercial", query = "SELECT t FROM TbRutaLectura t WHERE t.tbDistrito.tbDistritoPK.idProvincia = :idProvincia and t.tbDistrito.tbDistritoPK.idDistrito =:idDistrito and t.idSectorComercial =:idSectorComercial")})
public class TbRutaLectura implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_corr_ruta_lectura")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRutaLectura")
    @SequenceGenerator(name="myGeneradorTbRutaLectura", sequenceName="se_corr_ruta_lectura",allocationSize=1)
    private Integer numCorrRutaLectura;
    @Basic(optional = false)
    @Column(name = "id_ruta_lectura")
    private int idRutaLectura;
    
    @Column(name = "id_sector_comercial")
    private Integer idSectorComercial;
    @Column(name = "id_grupo")
    private Integer idGrupo;
    @Basic(optional = false)
    @Column(name = "flag_ruta_cerrada")
    private boolean flagRutaCerrada;
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "num_ruta_antes")
    private int numRutaAntes;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.DATE)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.DATE)
    private Date fechaBaja;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRutaLectura")
    private Collection<TbSecuenciaLectura> tbSecuenciaLecturaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRutaLectura")
    private Collection<TbRutaAvanceMedicion> tbRutaAvanceMedicionCollection;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbRutaLectura() {
    }

    public TbRutaLectura(Integer numCorrRutaLectura) {
        this.numCorrRutaLectura = numCorrRutaLectura;
    }

    public TbRutaLectura(Integer numCorrRutaLectura, int idRutaLectura, Integer idSectorComercial, boolean flagRutaCerrada, int numRutaAntes, Date fechaAlta, boolean flagHabilitado) {
        this.numCorrRutaLectura = numCorrRutaLectura;
        this.idRutaLectura = idRutaLectura;
        this.idSectorComercial = idSectorComercial;
        this.flagRutaCerrada = flagRutaCerrada;
        this.numRutaAntes = numRutaAntes;
        this.fechaAlta = fechaAlta;
        this.flagHabilitado = flagHabilitado;
    }

    public Integer getNumCorrRutaLectura() {
        return numCorrRutaLectura;
    }

    public void setNumCorrRutaLectura(Integer numCorrRutaLectura) {
        this.numCorrRutaLectura = numCorrRutaLectura;
    }

    public int getIdRutaLectura() {
        return idRutaLectura;
    }

    public void setIdRutaLectura(int idRutaLectura) {
        this.idRutaLectura = idRutaLectura;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public Integer getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Integer idGrupo) {
        this.idGrupo = idGrupo;
    }

    public boolean getFlagRutaCerrada() {
        return flagRutaCerrada;
    }

    public void setFlagRutaCerrada(boolean flagRutaCerrada) {
        this.flagRutaCerrada = flagRutaCerrada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNumRutaAntes() {
        return numRutaAntes;
    }

    public void setNumRutaAntes(int numRutaAntes) {
        this.numRutaAntes = numRutaAntes;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    @XmlTransient
    public Collection<TbSecuenciaLectura> getTbSecuenciaLecturaCollection() {
        return tbSecuenciaLecturaCollection;
    }

    public void setTbSecuenciaLecturaCollection(Collection<TbSecuenciaLectura> tbSecuenciaLecturaCollection) {
        this.tbSecuenciaLecturaCollection = tbSecuenciaLecturaCollection;
    }

    @XmlTransient
    public Collection<TbRutaAvanceMedicion> getTbRutaAvanceMedicionCollection() {
        return tbRutaAvanceMedicionCollection;
    }

    public void setTbRutaAvanceMedicionCollection(Collection<TbRutaAvanceMedicion> tbRutaAvanceMedicionCollection) {
        this.tbRutaAvanceMedicionCollection = tbRutaAvanceMedicionCollection;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCorrRutaLectura != null ? numCorrRutaLectura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRutaLectura)) {
            return false;
        }
        TbRutaLectura other = (TbRutaLectura) object;
        if ((this.numCorrRutaLectura == null && other.numCorrRutaLectura != null) || (this.numCorrRutaLectura != null && !this.numCorrRutaLectura.equals(other.numCorrRutaLectura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRutaLectura[ numCorrRutaLectura=" + numCorrRutaLectura + " ]";
    }
    
}
