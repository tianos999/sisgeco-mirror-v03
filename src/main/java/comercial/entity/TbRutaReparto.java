/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_ruta_reparto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRutaReparto.findAll", query = "SELECT t FROM TbRutaReparto t"),
    @NamedQuery(name = "TbRutaReparto.findByIdCorrRutaReparto", query = "SELECT t FROM TbRutaReparto t WHERE t.idCorrRutaReparto = :idCorrRutaReparto"),
    @NamedQuery(name = "TbRutaReparto.findByNumRutaReparto", query = "SELECT t FROM TbRutaReparto t WHERE t.numRutaReparto = :numRutaReparto"),
    @NamedQuery(name = "TbRutaReparto.findByIdSectorComercial", query = "SELECT t FROM TbRutaReparto t WHERE t.idSectorComercial = :idSectorComercial"),
    @NamedQuery(name = "TbRutaReparto.findByIdGrupo", query = "SELECT t FROM TbRutaReparto t WHERE t.idGrupo = :idGrupo"),
    @NamedQuery(name = "TbRutaReparto.findByDescripcionRuta", query = "SELECT t FROM TbRutaReparto t WHERE t.descripcionRuta = :descripcionRuta"),
    @NamedQuery(name = "TbRutaReparto.findByNumRutaAntes", query = "SELECT t FROM TbRutaReparto t WHERE t.numRutaAntes = :numRutaAntes"),
    @NamedQuery(name = "TbRutaReparto.findByFechaAlta", query = "SELECT t FROM TbRutaReparto t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbRutaReparto.findByFechaBaja", query = "SELECT t FROM TbRutaReparto t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbRutaReparto.findByFlagHabilitado", query = "SELECT t FROM TbRutaReparto t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbRutaReparto.findByProvinciaDistrito", query = "SELECT t FROM TbRutaReparto t WHERE t.tbDistrito.tbDistritoPK.idProvincia = :idProvincia and t.tbDistrito.tbDistritoPK.idDistrito =:idDistrito"),
    @NamedQuery(name = "TbRutaReparto.findByProvinciaDistritoSectorComercial", query = "SELECT t FROM TbRutaReparto t WHERE t.tbDistrito.tbDistritoPK.idProvincia = :idProvincia and t.tbDistrito.tbDistritoPK.idDistrito =:idDistrito and t.idSectorComercial =:idSectorComercial")})
public class TbRutaReparto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ruta_reparto")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRutaReparto")
    @SequenceGenerator(name = "myGeneradorTbRutaReparto", sequenceName = "se_corr_ruta_reparto", allocationSize = 1)
    private Integer idCorrRutaReparto;
    @Basic(optional = false)
    @Column(name = "num_ruta_reparto")
    private int numRutaReparto;
    @Column(name = "id_sector_comercial")
    private Integer idSectorComercial;
    @Column(name = "id_grupo")
    private Integer idGrupo;
    @Basic(optional = false)
    @Column(name = "descripcion_ruta")
    private String descripcionRuta;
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
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "tbRutaReparto")
    private Collection<TbSecuenciaReparto> tbSecuenciaReparto;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbRutaReparto() {
    }

    public TbRutaReparto(Integer idCorrRutaReparto) {
        this.idCorrRutaReparto = idCorrRutaReparto;
    }

    public TbRutaReparto(Integer idCorrRutaReparto, int numRutaReparto, String descripcionRuta, int numRutaAntes, Date fechaAlta, boolean flagHabilitado) {
        this.idCorrRutaReparto = idCorrRutaReparto;
        this.numRutaReparto = numRutaReparto;
        this.descripcionRuta = descripcionRuta;
        this.numRutaAntes = numRutaAntes;
        this.fechaAlta = fechaAlta;
        this.flagHabilitado = flagHabilitado;
    }

    public Integer getIdCorrRutaReparto() {
        return idCorrRutaReparto;
    }

    public void setIdCorrRutaReparto(Integer idCorrRutaReparto) {
        this.idCorrRutaReparto = idCorrRutaReparto;
    }

    public int getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(int numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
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

    public String getDescripcionRuta() {
        return descripcionRuta;
    }

    public void setDescripcionRuta(String descripcionRuta) {
        this.descripcionRuta = descripcionRuta;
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
    public Collection<TbSecuenciaReparto> getTbSecuenciaReparto() {
        return tbSecuenciaReparto;
    }

    public void setTbSecuenciaReparto(Collection<TbSecuenciaReparto> tbSecuenciaReparto) {
        this.tbSecuenciaReparto = tbSecuenciaReparto;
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
        hash += (idCorrRutaReparto != null ? idCorrRutaReparto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRutaReparto)) {
            return false;
        }
        TbRutaReparto other = (TbRutaReparto) object;
        if ((this.idCorrRutaReparto == null && other.idCorrRutaReparto != null) || (this.idCorrRutaReparto != null && !this.idCorrRutaReparto.equals(other.idCorrRutaReparto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRutaReparto[ idCorrRutaReparto=" + idCorrRutaReparto + " ]";
    }
}
