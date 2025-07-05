/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_distrito")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDistrito.findAll", query = "SELECT t FROM TbDistrito t"),
    @NamedQuery(name = "TbDistrito.findByIdProvinciaIdDistrito", query = "SELECT t FROM TbDistrito t WHERE t.tbDistritoPK.idProvincia = :idProvincia and t.tbDistritoPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDistrito.findByIdProvincia", query = "SELECT t FROM TbDistrito t WHERE t.tbDistritoPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbDistrito.findByIdDistrito", query = "SELECT t FROM TbDistrito t WHERE t.tbDistritoPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDistrito.findByDescripcionDistrito", query = "SELECT t FROM TbDistrito t WHERE t.descripcionDistrito = :descripcionDistrito"),
    @NamedQuery(name = "TbDistrito.findByIdCorrLocalidad", query = "SELECT t FROM TbDistrito t WHERE t.idCorrLocalidad = :idCorrLocalidad"),
    @NamedQuery(name = "TbDistrito.findByIdCorrZonal", query = "SELECT t FROM TbDistrito t WHERE t.idCorrZonal = :idCorrZonal")})
public class TbDistrito implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbDistritoPK tbDistritoPK;
    @Column(name = "descripcion_distrito")
    private String descripcionDistrito;
    @Column(name = "cuenta_caja")
    private String cuentaCaja;
    @Column(name = "id_corr_localidad")
    private Long idCorrLocalidad;
    @Column(name = "id_corr_zonal")
    private Long idCorrZonal;
    @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbProvincia tbProvincia;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion")
    @ManyToOne
    private TbOficinaRecaudacion tbOficinaRecaudacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbCiclo> tbCicloCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbSectorAgua> tbSectorAguaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbVia> tbViaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbRutaReparto> tbRutaRepartoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbSectorComercial> tbSectorComercialCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbDiametroEjecutor> tbDiametroEjecutorCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbRutaLectura> tbRutaLecturaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbZona> tbZonaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbSectorDesague> tbSectorDesagueCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDistrito")
    private Collection<TbSectorOperacional> tbSectorOperacionalCollection;

    public TbDistrito() {
    }

    public TbDistrito(TbDistritoPK tbDistritoPK) {
        this.tbDistritoPK = tbDistritoPK;
    }

    public TbDistrito(int idProvincia, int idDistrito) {
        this.tbDistritoPK = new TbDistritoPK(idProvincia, idDistrito);
    }

    public TbDistritoPK getTbDistritoPK() {
        return tbDistritoPK;
    }

    public void setTbDistritoPK(TbDistritoPK tbDistritoPK) {
        this.tbDistritoPK = tbDistritoPK;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }
//
//    public Integer getIdAmbitoT() {
//        return idAmbitoT;
//    }
//
//    public void setIdAmbitoT(Integer idAmbitoT) {
//        this.idAmbitoT = idAmbitoT;
//    }

    public TbProvincia getTbProvincia() {
        return tbProvincia;
    }

    public void setTbProvincia(TbProvincia tbProvincia) {
        this.tbProvincia = tbProvincia;
    }
    
    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }
    
    @XmlTransient
    public Collection<TbCiclo> getTbCicloCollection() {
        return tbCicloCollection;
    }

    public void setTbCicloCollection(Collection<TbCiclo> tbCicloCollection) {
        this.tbCicloCollection = tbCicloCollection;
    }

    @XmlTransient
    public Collection<TbSectorAgua> getTbSectorAguaCollection() {
        return tbSectorAguaCollection;
    }

    public void setTbSectorAguaCollection(Collection<TbSectorAgua> tbSectorAguaCollection) {
        this.tbSectorAguaCollection = tbSectorAguaCollection;
    }

    @XmlTransient
    public Collection<TbVia> getTbViaCollection() {
        return tbViaCollection;
    }

    public void setTbViaCollection(Collection<TbVia> tbViaCollection) {
        this.tbViaCollection = tbViaCollection;
    }

    @XmlTransient
    public Collection<TbRutaReparto> getTbRutaRepartoCollection() {
        return tbRutaRepartoCollection;
    }

    public void setTbRutaRepartoCollection(Collection<TbRutaReparto> tbRutaRepartoCollection) {
        this.tbRutaRepartoCollection = tbRutaRepartoCollection;
    }

    @XmlTransient
    public Collection<TbSectorComercial> getTbSectorComercialCollection() {
        return tbSectorComercialCollection;
    }

    public void setTbSectorComercialCollection(Collection<TbSectorComercial> tbSectorComercialCollection) {
        this.tbSectorComercialCollection = tbSectorComercialCollection;
    }

    @XmlTransient
    public Collection<TbDiametroEjecutor> getTbDiametroEjecutorCollection() {
        return tbDiametroEjecutorCollection;
    }

    public void setTbDiametroEjecutorCollection(Collection<TbDiametroEjecutor> tbDiametroEjecutorCollection) {
        this.tbDiametroEjecutorCollection = tbDiametroEjecutorCollection;
    }

    @XmlTransient
    public Collection<TbRutaLectura> getTbRutaLecturaCollection() {
        return tbRutaLecturaCollection;
    }

    public void setTbRutaLecturaCollection(Collection<TbRutaLectura> tbRutaLecturaCollection) {
        this.tbRutaLecturaCollection = tbRutaLecturaCollection;
    }

    @XmlTransient
    public Collection<TbZona> getTbZonaCollection() {
        return tbZonaCollection;
    }

    public void setTbZonaCollection(Collection<TbZona> tbZonaCollection) {
        this.tbZonaCollection = tbZonaCollection;
    }

    @XmlTransient
    public Collection<TbSectorDesague> getTbSectorDesagueCollection() {
        return tbSectorDesagueCollection;
    }

    public void setTbSectorDesagueCollection(Collection<TbSectorDesague> tbSectorDesagueCollection) {
        this.tbSectorDesagueCollection = tbSectorDesagueCollection;
    }

    public TbDistritoAmbitoTarifario getTbDistritoAmbitoTarifario() {
        return tbDistritoAmbitoTarifario;
    }

    public void setTbDistritoAmbitoTarifario(TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario) {
        this.tbDistritoAmbitoTarifario = tbDistritoAmbitoTarifario;
    }

    public void setIdCorrZonal(Long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public Long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrLocalidad(Long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public Long getIdCorrLocalidad() {
        return idCorrLocalidad;
    }

    public String getCuentaCaja() {
        return cuentaCaja;
    }

    public void setCuentaCaja(String cuentaCaja) {
        this.cuentaCaja = cuentaCaja;
    }

    public Collection<TbSectorOperacional> getTbSectorOperacionalCollection() {
        return tbSectorOperacionalCollection;
    }

    public void setTbSectorOperacionalCollection(Collection<TbSectorOperacional> tbSectorOperacionalCollection) {
        this.tbSectorOperacionalCollection = tbSectorOperacionalCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbDistritoPK != null ? tbDistritoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDistrito)) {
            return false;
        }
        TbDistrito other = (TbDistrito) object;
        if ((this.tbDistritoPK == null && other.tbDistritoPK != null) || (this.tbDistritoPK != null && !this.tbDistritoPK.equals(other.tbDistritoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDistrito[ tbDistritoPK=" + tbDistritoPK + " ]";
    }
}
