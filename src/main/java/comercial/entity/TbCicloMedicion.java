/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_ciclo_medicion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCicloMedicion.findAll", query = "SELECT t FROM TbCicloMedicion t"),
    @NamedQuery(name = "TbCicloMedicion.findByIdPeriodoAnio", query = "SELECT t FROM TbCicloMedicion t WHERE t.tbCicloMedicionPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbCicloMedicion.findByIdPeriodoMes", query = "SELECT t FROM TbCicloMedicion t WHERE t.tbCicloMedicionPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbCicloMedicion.findByIdProvinciaCiclo", query = "SELECT t FROM TbCicloMedicion t WHERE t.tbCicloMedicionPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbCicloMedicion.findByIdDistritoCiclo", query = "SELECT t FROM TbCicloMedicion t WHERE t.tbCicloMedicionPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(name = "TbCicloMedicion.findByIdCiclo", query = "SELECT t FROM TbCicloMedicion t WHERE t.tbCicloMedicionPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbCicloMedicion.findByFecApertura", query = "SELECT t FROM TbCicloMedicion t WHERE t.fecApertura = :fecApertura"),
    @NamedQuery(name = "TbCicloMedicion.findByFecCierre", query = "SELECT t FROM TbCicloMedicion t WHERE t.fecCierre = :fecCierre"),
    @NamedQuery(name = "TbCicloMedicion.findByNroCriticas", query = "SELECT t FROM TbCicloMedicion t WHERE t.nroCriticas = :nroCriticas"),
    @NamedQuery(name = "TbCicloMedicion.findByNroAtipicas", query = "SELECT t FROM TbCicloMedicion t WHERE t.nroAtipicas = :nroAtipicas"),
    @NamedQuery(name = "TbCicloMedicion.findByNroCritLevantadas", query = "SELECT t FROM TbCicloMedicion t WHERE t.nroCritLevantadas = :nroCritLevantadas"),
    @NamedQuery(name = "TbCicloMedicion.findByNroAtipLevantadas", query = "SELECT t FROM TbCicloMedicion t WHERE t.nroAtipLevantadas = :nroAtipLevantadas"),
    @NamedQuery(name = "TbCicloMedicion.findByPorcCritDomestica", query = "SELECT t FROM TbCicloMedicion t WHERE t.porcCritDomestica = :porcCritDomestica"),
    @NamedQuery(name = "TbCicloMedicion.findByPorcCritComercial", query = "SELECT t FROM TbCicloMedicion t WHERE t.porcCritComercial = :porcCritComercial"),
    @NamedQuery(name = "TbCicloMedicion.findByPorcCritIndustrial", query = "SELECT t FROM TbCicloMedicion t WHERE t.porcCritIndustrial = :porcCritIndustrial"),
    @NamedQuery(name = "TbCicloMedicion.findByPorcCritSocial", query = "SELECT t FROM TbCicloMedicion t WHERE t.porcCritSocial = :porcCritSocial"),
    @NamedQuery(name = "TbCicloMedicion.findByPorcCritEstatal", query = "SELECT t FROM TbCicloMedicion t WHERE t.porcCritEstatal = :porcCritEstatal"),
    @NamedQuery(name = "TbCicloMedicion.findByFlagCierre", query = "SELECT t FROM TbCicloMedicion t WHERE t.flagCierre = :flagCierre"),
    @NamedQuery(name = "TbCicloMedicion.findByIdUsuarioCierre", query = "SELECT t FROM TbCicloMedicion t WHERE t.idUsuarioCierre = :idUsuarioCierre")})
public class TbCicloMedicion implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCicloMedicionPK tbCicloMedicionPK;
    @Column(name = "fec_apertura")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecApertura;
    @Column(name = "fec_cierre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCierre;
    @Column(name = "nro_criticas")
    private Integer nroCriticas;
    @Column(name = "nro_atipicas")
    private Integer nroAtipicas;
    @Column(name = "nro_crit_levantadas")
    private Integer nroCritLevantadas;
    @Column(name = "nro_atip_levantadas")
    private Integer nroAtipLevantadas;
    @Column(name = "porc_crit_domestica")
    private Integer porcCritDomestica;
    @Column(name = "porc_crit_comercial")
    private Integer porcCritComercial;
    @Column(name = "porc_crit_industrial")
    private Integer porcCritIndustrial;
    @Column(name = "porc_crit_social")
    private Integer porcCritSocial;
    @Column(name = "porc_crit_estatal")
    private Integer porcCritEstatal;
    @Column(name = "flag_cierre")
    private Boolean flagCierre;
    @Column(name = "flag_consumos_generados")
    private Boolean flagConsumosGenerados;
    @Column(name = "porc_crit_domestica2")
    private Integer porcCritDomestica2;
    @Column(name = "id_usuario_cierre")
    private String idUsuarioCierre;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio", insertable = false, updatable = false),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbPeriodo tbPeriodo;
    @JoinColumns({
        @JoinColumn(name = "id_provincia_ciclo", referencedColumnName = "id_provincia_ciclo", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito_ciclo", referencedColumnName = "id_distrito_ciclo", insertable = false, updatable = false),
        @JoinColumn(name = "id_ciclo", referencedColumnName = "id_ciclo", insertable = false, updatable = false)})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbCiclo tbCiclo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCicloMedicion", fetch = FetchType.LAZY)
    private Collection<TbRutaAvanceMedicion> tbRutaAvanceMedicionCollection;

    public TbCicloMedicion() {
    }

    public TbCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) {
        this.tbCicloMedicionPK = tbCicloMedicionPK;
    }

    public TbCicloMedicion(int idPeriodoAnio, int idPeriodoMes, int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.tbCicloMedicionPK = new TbCicloMedicionPK(idPeriodoAnio, idPeriodoMes, idProvinciaCiclo, idDistritoCiclo, idCiclo);
    }

    public TbCicloMedicionPK getTbCicloMedicionPK() {
        return tbCicloMedicionPK;
    }

    public void setTbCicloMedicionPK(TbCicloMedicionPK tbCicloMedicionPK) {
        this.tbCicloMedicionPK = tbCicloMedicionPK;
    }

    public Date getFecApertura() {
        return fecApertura;
    }

    public void setFecApertura(Date fecApertura) {
        this.fecApertura = fecApertura;
    }

    public Boolean getFlagConsumosGenerados() {
        return flagConsumosGenerados;
    }

    public void setFlagConsumosGenerados(Boolean flagConsumosGenerados) {
        this.flagConsumosGenerados = flagConsumosGenerados;
    }
    

    public Date getFecCierre() {
        return fecCierre;
    }

    public void setFecCierre(Date fecCierre) {
        this.fecCierre = fecCierre;
    }

    public Integer getNroCriticas() {
        return nroCriticas;
    }

    public void setNroCriticas(Integer nroCriticas) {
        this.nroCriticas = nroCriticas;
    }

    public Integer getNroAtipicas() {
        return nroAtipicas;
    }

    public void setNroAtipicas(Integer nroAtipicas) {
        this.nroAtipicas = nroAtipicas;
    }

    public Integer getNroCritLevantadas() {
        return nroCritLevantadas;
    }

    public void setNroCritLevantadas(Integer nroCritLevantadas) {
        this.nroCritLevantadas = nroCritLevantadas;
    }

    public Integer getNroAtipLevantadas() {
        return nroAtipLevantadas;
    }

    public void setNroAtipLevantadas(Integer nroAtipLevantadas) {
        this.nroAtipLevantadas = nroAtipLevantadas;
    }

    public Integer getPorcCritDomestica() {
        return porcCritDomestica;
    }

    public void setPorcCritDomestica(Integer porcCritDomestica) {
        this.porcCritDomestica = porcCritDomestica;
    }

    public Integer getPorcCritComercial() {
        return porcCritComercial;
    }

    public void setPorcCritComercial(Integer porcCritComercial) {
        this.porcCritComercial = porcCritComercial;
    }

    public Integer getPorcCritIndustrial() {
        return porcCritIndustrial;
    }

    public void setPorcCritIndustrial(Integer porcCritIndustrial) {
        this.porcCritIndustrial = porcCritIndustrial;
    }

    public Integer getPorcCritSocial() {
        return porcCritSocial;
    }

    public void setPorcCritSocial(Integer porcCritSocial) {
        this.porcCritSocial = porcCritSocial;
    }

    public Integer getPorcCritEstatal() {
        return porcCritEstatal;
    }

    public void setPorcCritEstatal(Integer porcCritEstatal) {
        this.porcCritEstatal = porcCritEstatal;
    }

    public Boolean getFlagCierre() {
        return flagCierre;
    }

    public void setFlagCierre(Boolean flagCierre) {
        this.flagCierre = flagCierre;
    }

    public Integer getPorcCritDomestica2() {
        return porcCritDomestica2;
    }

    public void setPorcCritDomestica2(Integer porcCritDomestica2) {
        this.porcCritDomestica2 = porcCritDomestica2;
    }
    
    public String getIdUsuarioCierre() {
        return idUsuarioCierre;
    }

    public void setIdUsuarioCierre(String idUsuarioCierre) {
        this.idUsuarioCierre = idUsuarioCierre;
    }
    
    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    public TbCiclo getTbCiclo() {
        return tbCiclo;
    }

    public void setTbCiclo(TbCiclo tbCiclo) {
        this.tbCiclo = tbCiclo;
    }

    @XmlTransient
    public Collection<TbRutaAvanceMedicion> getTbRutaAvanceMedicionCollection() {
        return tbRutaAvanceMedicionCollection;
    }

    public void setTbRutaAvanceMedicionCollection(Collection<TbRutaAvanceMedicion> tbRutaAvanceMedicionCollection) {
        this.tbRutaAvanceMedicionCollection = tbRutaAvanceMedicionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbCicloMedicionPK != null ? tbCicloMedicionPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCicloMedicion)) {
            return false;
        }
        TbCicloMedicion other = (TbCicloMedicion) object;
        if ((this.tbCicloMedicionPK == null && other.tbCicloMedicionPK != null) || (this.tbCicloMedicionPK != null && !this.tbCicloMedicionPK.equals(other.tbCicloMedicionPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCicloMedicion[ tbCicloMedicionPK=" + tbCicloMedicionPK + " ]";
    }
}
