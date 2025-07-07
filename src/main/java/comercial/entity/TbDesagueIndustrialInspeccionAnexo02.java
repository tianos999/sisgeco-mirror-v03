/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "tb_desague_industrial_inspeccion_anexo02")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findAll", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByIdCorrDesagueIndustrialInspeccion", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.idCorrDesagueIndustrialInspeccion = :idCorrDesagueIndustrialInspeccion"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCostoInspeccionInopinada", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.costoInspeccionInopinada = :costoInspeccionInopinada"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByAluminio", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.aluminio = :aluminio"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByArsenico", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.arsenico = :arsenico"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByBoro", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.boro = :boro"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCadmio", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.cadmio = :cadmio"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCianuro", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.cianuro = :cianuro"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCobre", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.cobre = :cobre"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCromoExavalente", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.cromoExavalente = :cromoExavalente"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCromoTotal", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.cromoTotal = :cromoTotal"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByManganeso", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.manganeso = :manganeso"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByMercurio", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.mercurio = :mercurio"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByNiquel", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.niquel = :niquel"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByPlomo", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.plomo = :plomo"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findBySulfatos", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.sulfatos = :sulfatos"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findBySulfuros", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.sulfuros = :sulfuros"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByZinc", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.zinc = :zinc"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByNitrogenoAmoniacal", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.nitrogenoAmoniacal = :nitrogenoAmoniacal"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByPh", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.ph = :ph"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findBySolidosSedimentables", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.solidosSedimentables = :solidosSedimentables"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByTemperatura", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.temperatura = :temperatura"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByCostoInspeccionFacturado", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.costoInspeccionFacturado = :costoInspeccionFacturado"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccionAnexo02.findByFlagCandidatoCorte", query = "SELECT t FROM TbDesagueIndustrialInspeccionAnexo02 t WHERE t.flagCandidatoCorte = :flagCandidatoCorte")})
public class TbDesagueIndustrialInspeccionAnexo02 implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_desague_industrial_inspeccion")
    private Long idCorrDesagueIndustrialInspeccion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "costo_inspeccion_inopinada")
    private BigDecimal costoInspeccionInopinada;
    @Basic(optional = false)
    @Column(name = "aluminio")
    private BigDecimal aluminio;
    @Basic(optional = false)
    @Column(name = "arsenico")
    private BigDecimal arsenico;
    @Basic(optional = false)
    @Column(name = "boro")
    private BigDecimal boro;
    @Basic(optional = false)
    @Column(name = "cadmio")
    private BigDecimal cadmio;
    @Basic(optional = false)
    @Column(name = "cianuro")
    private BigDecimal cianuro;
    @Basic(optional = false)
    @Column(name = "cobre")
    private BigDecimal cobre;
    @Basic(optional = false)
    @Column(name = "cromo_exavalente")
    private BigDecimal cromoExavalente;
    @Basic(optional = false)
    @Column(name = "cromo_total")
    private BigDecimal cromoTotal;
    @Basic(optional = false)
    @Column(name = "manganeso")
    private BigDecimal manganeso;
    @Basic(optional = false)
    @Column(name = "mercurio")
    private BigDecimal mercurio;
    @Basic(optional = false)
    @Column(name = "niquel")
    private BigDecimal niquel;
    @Basic(optional = false)
    @Column(name = "plomo")
    private BigDecimal plomo;
    @Basic(optional = false)
    @Column(name = "sulfatos")
    private BigDecimal sulfatos;
    @Basic(optional = false)
    @Column(name = "sulfuros")
    private BigDecimal sulfuros;
    @Basic(optional = false)
    @Column(name = "zinc")
    private BigDecimal zinc;
    @Basic(optional = false)
    @Column(name = "nitrogeno_amoniacal")
    private BigDecimal nitrogenoAmoniacal;
    @Basic(optional = false)
    @Column(name = "ph")
    private BigDecimal ph;
    @Basic(optional = false)
    @Column(name = "solidos_sedimentables")
    private BigDecimal solidosSedimentables;
    @Basic(optional = false)
    @Column(name = "temperatura")
    private BigDecimal temperatura;
    @Basic(optional = false)
    @Column(name = "costo_inspeccion_facturado")
    private Boolean costoInspeccionFacturado;
    @Column(name = "flag_candidato_corte")
    private Boolean flagCandidatoCorte;
    @Column(name = "excede_anexo2")
    private Boolean excedeAnexo2;
    @JoinColumn(name = "id_corr_desague_industrial_inspeccion", referencedColumnName = "id_corr_desague_industrial_inspeccion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion;

    public TbDesagueIndustrialInspeccionAnexo02() {
    }

    public TbDesagueIndustrialInspeccionAnexo02(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public TbDesagueIndustrialInspeccionAnexo02(Long idCorrDesagueIndustrialInspeccion, BigDecimal costoInspeccionInopinada, BigDecimal aluminio, BigDecimal arsenico, BigDecimal boro, BigDecimal cadmio, BigDecimal cianuro, BigDecimal cobre, BigDecimal cromoExavalente, BigDecimal cromoTotal, BigDecimal manganeso, BigDecimal mercurio, BigDecimal niquel, BigDecimal plomo, BigDecimal sulfatos, BigDecimal sulfuros, BigDecimal zinc, BigDecimal nitrogenoAmoniacal, BigDecimal ph, BigDecimal solidosSedimentables, BigDecimal temperatura, Boolean costoInspeccionFacturado) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
        this.costoInspeccionInopinada = costoInspeccionInopinada;
        this.aluminio = aluminio;
        this.arsenico = arsenico;
        this.boro = boro;
        this.cadmio = cadmio;
        this.cianuro = cianuro;
        this.cobre = cobre;
        this.cromoExavalente = cromoExavalente;
        this.cromoTotal = cromoTotal;
        this.manganeso = manganeso;
        this.mercurio = mercurio;
        this.niquel = niquel;
        this.plomo = plomo;
        this.sulfatos = sulfatos;
        this.sulfuros = sulfuros;
        this.zinc = zinc;
        this.nitrogenoAmoniacal = nitrogenoAmoniacal;
        this.ph = ph;
        this.solidosSedimentables = solidosSedimentables;
        this.temperatura = temperatura;
        this.costoInspeccionFacturado = costoInspeccionFacturado;
    }

    public Long getIdCorrDesagueIndustrialInspeccion() {
        return idCorrDesagueIndustrialInspeccion;
    }

    public void setIdCorrDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public BigDecimal getCostoInspeccionInopinada() {
        return costoInspeccionInopinada;
    }

    public void setCostoInspeccionInopinada(BigDecimal costoInspeccionInopinada) {
        this.costoInspeccionInopinada = costoInspeccionInopinada;
    }

    public BigDecimal getAluminio() {
        return aluminio;
    }

    public void setAluminio(BigDecimal aluminio) {
        this.aluminio = aluminio;
    }

    public BigDecimal getArsenico() {
        return arsenico;
    }

    public void setArsenico(BigDecimal arsenico) {
        this.arsenico = arsenico;
    }

    public BigDecimal getBoro() {
        return boro;
    }

    public void setBoro(BigDecimal boro) {
        this.boro = boro;
    }

    public BigDecimal getCadmio() {
        return cadmio;
    }

    public void setCadmio(BigDecimal cadmio) {
        this.cadmio = cadmio;
    }

    public BigDecimal getCianuro() {
        return cianuro;
    }

    public void setCianuro(BigDecimal cianuro) {
        this.cianuro = cianuro;
    }

    public BigDecimal getCobre() {
        return cobre;
    }

    public void setCobre(BigDecimal cobre) {
        this.cobre = cobre;
    }

    public BigDecimal getCromoExavalente() {
        return cromoExavalente;
    }

    public void setCromoExavalente(BigDecimal cromoExavalente) {
        this.cromoExavalente = cromoExavalente;
    }

    public BigDecimal getCromoTotal() {
        return cromoTotal;
    }

    public void setCromoTotal(BigDecimal cromoTotal) {
        this.cromoTotal = cromoTotal;
    }

    public BigDecimal getManganeso() {
        return manganeso;
    }

    public void setManganeso(BigDecimal manganeso) {
        this.manganeso = manganeso;
    }

    public BigDecimal getMercurio() {
        return mercurio;
    }

    public void setMercurio(BigDecimal mercurio) {
        this.mercurio = mercurio;
    }

    public BigDecimal getNiquel() {
        return niquel;
    }

    public void setNiquel(BigDecimal niquel) {
        this.niquel = niquel;
    }

    public BigDecimal getPlomo() {
        return plomo;
    }

    public void setPlomo(BigDecimal plomo) {
        this.plomo = plomo;
    }

    public BigDecimal getSulfatos() {
        return sulfatos;
    }

    public void setSulfatos(BigDecimal sulfatos) {
        this.sulfatos = sulfatos;
    }

    public BigDecimal getSulfuros() {
        return sulfuros;
    }

    public void setSulfuros(BigDecimal sulfuros) {
        this.sulfuros = sulfuros;
    }

    public BigDecimal getZinc() {
        return zinc;
    }

    public void setZinc(BigDecimal zinc) {
        this.zinc = zinc;
    }

    public BigDecimal getNitrogenoAmoniacal() {
        return nitrogenoAmoniacal;
    }

    public void setNitrogenoAmoniacal(BigDecimal nitrogenoAmoniacal) {
        this.nitrogenoAmoniacal = nitrogenoAmoniacal;
    }

    public BigDecimal getPh() {
        return ph;
    }

    public void setPh(BigDecimal ph) {
        this.ph = ph;
    }

    public BigDecimal getSolidosSedimentables() {
        return solidosSedimentables;
    }

    public void setSolidosSedimentables(BigDecimal solidosSedimentables) {
        this.solidosSedimentables = solidosSedimentables;
    }

    public BigDecimal getTemperatura() {
        return temperatura;
    }

    public Boolean getFlagCandidatoCorte() {
        return flagCandidatoCorte;
    }

    public void setFlagCandidatoCorte(Boolean flagCandidatoCorte) {
        this.flagCandidatoCorte = flagCandidatoCorte;
    }
    
    public void setTemperatura(BigDecimal temperatura) {
        this.temperatura = temperatura;
    }

    public Boolean getCostoInspeccionFacturado() {
        return costoInspeccionFacturado;
    }

    public void setCostoInspeccionFacturado(Boolean costoInspeccionFacturado) {
        this.costoInspeccionFacturado = costoInspeccionFacturado;
    }

    public Boolean getExcedeAnexo2() {
        return excedeAnexo2;
    }

    public void setExcedeAnexo2(Boolean excedeAnexo2) {
        this.excedeAnexo2 = excedeAnexo2;
    }
    
    public TbDesagueIndustrialInspeccion getTbDesagueIndustrialInspeccion() {
        return tbDesagueIndustrialInspeccion;
    }

    public void setTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) {
        this.tbDesagueIndustrialInspeccion = tbDesagueIndustrialInspeccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDesagueIndustrialInspeccion != null ? idCorrDesagueIndustrialInspeccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDesagueIndustrialInspeccionAnexo02)) {
            return false;
        }
        TbDesagueIndustrialInspeccionAnexo02 other = (TbDesagueIndustrialInspeccionAnexo02) object;
        if ((this.idCorrDesagueIndustrialInspeccion == null && other.idCorrDesagueIndustrialInspeccion != null) || (this.idCorrDesagueIndustrialInspeccion != null && !this.idCorrDesagueIndustrialInspeccion.equals(other.idCorrDesagueIndustrialInspeccion))) {
            return false;
        }
        return true;
    }
              
    public String toStringParaJSON() {
        return "{" + "idCorrDesagueIndustrialInspeccion=" + idCorrDesagueIndustrialInspeccion + ", costoInspeccionInopinada=" + costoInspeccionInopinada + ", aluminio=" + aluminio + ", arsenico=" + arsenico + ", boro=" + boro + ", cadmio=" + cadmio + ", cianuro=" + cianuro + ", cobre=" + cobre + ", cromoExavalente=" + cromoExavalente + ", cromoTotal=" + cromoTotal + ", manganeso=" + manganeso + ", mercurio=" + mercurio + ", niquel=" + niquel + ", plomo=" + plomo + ", sulfatos=" + sulfatos + ", sulfuros=" + sulfuros + ", zinc=" + zinc + ", nitrogenoAmoniacal=" + nitrogenoAmoniacal + ", ph=" + ph + ", solidosSedimentables=" + solidosSedimentables + ", temperatura=" + temperatura + ", flagCandidatoCorte=" + flagCandidatoCorte +"}";
    }

    @Override
    public String toString() {
        return "TbDesagueIndustrialInspeccionAnexo02{" + "idCorrDesagueIndustrialInspeccion=" + idCorrDesagueIndustrialInspeccion + ", costoInspeccionInopinada=" + costoInspeccionInopinada + ", aluminio=" + aluminio + ", arsenico=" + arsenico + ", boro=" + boro + ", cadmio=" + cadmio + ", cianuro=" + cianuro + ", cobre=" + cobre + ", cromoExavalente=" + cromoExavalente + ", cromoTotal=" + cromoTotal + ", manganeso=" + manganeso + ", mercurio=" + mercurio + ", niquel=" + niquel + ", plomo=" + plomo + ", sulfatos=" + sulfatos + ", sulfuros=" + sulfuros + ", zinc=" + zinc + ", nitrogenoAmoniacal=" + nitrogenoAmoniacal + ", ph=" + ph + ", solidosSedimentables=" + solidosSedimentables + ", temperatura=" + temperatura + ", flagCandidatoCorte=" + flagCandidatoCorte +", tbDesagueIndustrialInspeccion=" + tbDesagueIndustrialInspeccion + '}';
    }
        
}
