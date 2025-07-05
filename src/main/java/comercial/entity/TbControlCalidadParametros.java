/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_parametros")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadParametros.findAll", query = "SELECT t FROM TbControlCalidadParametros t"),
    @NamedQuery(name = "TbControlCalidadParametros.findByCodigoParametro", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.codigoParametro = :codigoParametro"),
    @NamedQuery(name = "TbControlCalidadParametros.findByDescripcion", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbControlCalidadParametros.findByUnidad", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.unidad = :unidad"),
    @NamedQuery(name = "TbControlCalidadParametros.findByIdAnalisis", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.idAnalisis = :idAnalisis"),
    @NamedQuery(name = "TbControlCalidadParametros.findByLmp", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.lmp = :lmp"),
    @NamedQuery(name = "TbControlCalidadParametros.findByCodigoSunass", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.codigoSunass = :codigoSunass"),
    @NamedQuery(name = "TbControlCalidadParametros.findByFrecuenciaDefecto", query = "SELECT t FROM TbControlCalidadParametros t WHERE t.frecuenciaDefecto = :frecuenciaDefecto")})
public class TbControlCalidadParametros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbControlCalidadParametros", sequenceName = "control_calidad.tb_control_calidad_parametros_codigo_parametro_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbControlCalidadParametros", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "codigo_parametro")
    private Long codigoParametro;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "unidad")
    private String unidad;
    @Basic(optional = false)
    @Column(name = "id_analisis")
    private int idAnalisis;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "lmp")
    private BigDecimal lmp;
    @Column(name = "codigo_sunass")
    private String codigoSunass;
    @Column(name = "codigo_minsa")
    private String codigoMinsa;
    @Basic(optional = false)
    @Column(name = "frecuencia_defecto")
    private int frecuenciaDefecto;
    @Column(name = "eca_a1")
    private BigDecimal ecaA1;
    @Column(name = "eca_a2")
    private BigDecimal ecaA2;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codigoParametro")
    private Collection<TbControlCalidadProgramaPuntosPrueba> tbControlCalidadProgramaPuntosPruebaCollection;

    public TbControlCalidadParametros() {
    }

    public TbControlCalidadParametros(Long codigoParametro) {
        this.codigoParametro = codigoParametro;
    }

    public TbControlCalidadParametros(Long codigoParametro, String descripcion, int idAnalisis, int frecuenciaDefecto) {
        this.codigoParametro = codigoParametro;
        this.descripcion = descripcion;
        this.idAnalisis = idAnalisis;
        this.frecuenciaDefecto = frecuenciaDefecto;
    }

    public int getFrecuenciaDefecto() {
        return frecuenciaDefecto;
    }

    public void setFrecuenciaDefecto(int frecuenciaDefecto) {
        this.frecuenciaDefecto = frecuenciaDefecto;
    }

    public Long getCodigoParametro() {
        return codigoParametro;
    }

    public void setCodigoParametro(Long codigoParametro) {
        this.codigoParametro = codigoParametro;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public int getIdAnalisis() {
        return idAnalisis;
    }

    public void setIdAnalisis(int idAnalisis) {
        this.idAnalisis = idAnalisis;
    }

    public BigDecimal getLmp() {
        return lmp;
    }

    public void setLmp(BigDecimal lmp) {
        this.lmp = lmp;
    }

    public String getCodigoSunass() {
        return codigoSunass;
    }

    public void setCodigoSunass(String codigoSunass) {
        this.codigoSunass = codigoSunass;
    }
    
    public String getCodigoMinsa() {
        return codigoMinsa;
    }

    public void setCodigoMinsa(String codigoMinsa) {
        this.codigoMinsa = codigoMinsa;
    }

    public BigDecimal getEcaA1() {
        return ecaA1;
    }

    public void setEcaA1(BigDecimal ecaA1) {
        this.ecaA1 = ecaA1;
    }

    public BigDecimal getEcaA2() {
        return ecaA2;
    }

    public void setEcaA2(BigDecimal ecaA2) {
        this.ecaA2 = ecaA2;
    }

    public Collection<TbControlCalidadProgramaPuntosPrueba> getTbControlCalidadProgramaPuntosPruebaCollection() {
        return tbControlCalidadProgramaPuntosPruebaCollection;
    }

    public void setTbControlCalidadProgramaPuntosPruebaCollection(Collection<TbControlCalidadProgramaPuntosPrueba> tbControlCalidadProgramaPuntosPruebaCollection) {
        this.tbControlCalidadProgramaPuntosPruebaCollection = tbControlCalidadProgramaPuntosPruebaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoParametro != null ? codigoParametro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadParametros)) {
            return false;
        }
        TbControlCalidadParametros other = (TbControlCalidadParametros) object;
        if ((this.codigoParametro == null && other.codigoParametro != null) || (this.codigoParametro != null && !this.codigoParametro.equals(other.codigoParametro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadParametros[ codigoParametro=" + codigoParametro + " ]";
    }

}
