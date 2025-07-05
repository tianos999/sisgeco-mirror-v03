/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_gestion_cobranza_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbGestionCobranzaDetalle.findAll", query = "SELECT t FROM TbGestionCobranzaDetalle t"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByIdGestionCobranzaDetalle", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.idGestionCobranzaDetalle = :idGestionCobranzaDetalle"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByNumInscripcion", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByIdProvincia", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByIdDistrito", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByCodCatastral", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.codCatastral = :codCatastral"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByTitularSuministro", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.titularSuministro = :titularSuministro"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByDireccionPredio", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByNumMedidor", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.numMedidor = :numMedidor"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByIdCategoriaT", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.idCategoriaT = :idCategoriaT"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByFlagConvenio", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.flagConvenio = :flagConvenio"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByFlagJudicial", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.flagJudicial = :flagJudicial"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByFlagHabilitado", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByMesesDeuda", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.mesesDeuda = :mesesDeuda"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByMontoDeuda", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.montoDeuda = :montoDeuda"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByMontoIncremento", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.montoIncremento = :montoIncremento"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByMontoRebaja", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.montoRebaja = :montoRebaja"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findBySaldo", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.saldo = :saldo"),
    @NamedQuery(name = "TbGestionCobranzaDetalle.findByUltimoImpedimentoCierre", query = "SELECT t FROM TbGestionCobranzaDetalle t WHERE t.ultimoImpedimentoCierre = :ultimoImpedimentoCierre")})
public class TbGestionCobranzaDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_gestion_cobranza_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneradorTbGestionCobranzaDetalle")
    @SequenceGenerator(name="myGeneradorTbGestionCobranzaDetalle", sequenceName="tb_gestion_cobranza_detalle_seq", allocationSize=1)
    private Long idGestionCobranzaDetalle;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "cod_catastral")
    private String codCatastral;
    @Column(name = "titular_suministro")
    private String titularSuministro;
    @Column(name = "direccion_predio")
    private String direccionPredio;
    @Column(name = "num_medidor")
    private String numMedidor;
    @Column(name = "id_categoria_t")
    private Integer idCategoriaT;
    @Column(name = "flag_convenio")
    private Boolean flagConvenio;
    @Column(name = "flag_judicial")
    private Boolean flagJudicial;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Column(name = "meses_deuda")
    private Integer mesesDeuda;
    @Column(name = "monto_deuda")
    private BigInteger montoDeuda;
    @Column(name = "monto_incremento")
    private BigInteger montoIncremento;
    @Column(name = "monto_rebaja")
    private BigInteger montoRebaja;
    @Column(name = "saldo")
    private BigInteger saldo;
    @Column(name = "ultimo_impedimento_cierre")
    private String ultimoImpedimentoCierre;
    @JoinColumn(name = "id_gestion_cobranza", referencedColumnName = "id_gestion_cobranza")
    @ManyToOne
    private TbGestionCobranza idGestionCobranza;

    public TbGestionCobranzaDetalle() {
    }

    public TbGestionCobranzaDetalle(Long idGestionCobranzaDetalle) {
        this.idGestionCobranzaDetalle = idGestionCobranzaDetalle;
    }

    public Long getIdGestionCobranzaDetalle() {
        return idGestionCobranzaDetalle;
    }

    public void setIdGestionCobranzaDetalle(Long idGestionCobranzaDetalle) {
        this.idGestionCobranzaDetalle = idGestionCobranzaDetalle;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String gettitularSuministro() {
        return titularSuministro;
    }

    public void setNombreTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getNumMedidor() {
        return numMedidor;
    }

    public void setNumMedidor(String numMedidor) {
        this.numMedidor = numMedidor;
    }

    public Integer getIdCategoriaT() {
        return idCategoriaT;
    }

    public void setIdCategoriaT(Integer idCategoriaT) {
        this.idCategoriaT = idCategoriaT;
    }

    public Boolean getFlagConvenio() {
        return flagConvenio;
    }

    public void setFlagConvenio(Boolean flagConvenio) {
        this.flagConvenio = flagConvenio;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Integer getMesesDeuda() {
        return mesesDeuda;
    }

    public void setMesesDeuda(Integer mesesDeuda) {
        this.mesesDeuda = mesesDeuda;
    }

    public BigInteger getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigInteger montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public BigInteger getMontoIncremento() {
        return montoIncremento;
    }

    public void setMontoIncremento(BigInteger montoIncremento) {
        this.montoIncremento = montoIncremento;
    }

    public BigInteger getMontoRebaja() {
        return montoRebaja;
    }

    public void setMontoRebaja(BigInteger montoRebaja) {
        this.montoRebaja = montoRebaja;
    }

    public BigInteger getSaldo() {
        return saldo;
    }

    public void setSaldo(BigInteger saldo) {
        this.saldo = saldo;
    }

    public String getUltimoImpedimentoCierre() {
        return ultimoImpedimentoCierre;
    }

    public void setUltimoImpedimentoCierre(String ultimoImpedimentoCierre) {
        this.ultimoImpedimentoCierre = ultimoImpedimentoCierre;
    }

    public TbGestionCobranza getIdGestionCobranza() {
        return idGestionCobranza;
    }

    public void setIdGestionCobranza(TbGestionCobranza idGestionCobranza) {
        this.idGestionCobranza = idGestionCobranza;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGestionCobranzaDetalle != null ? idGestionCobranzaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbGestionCobranzaDetalle)) {
            return false;
        }
        TbGestionCobranzaDetalle other = (TbGestionCobranzaDetalle) object;
        if ((this.idGestionCobranzaDetalle == null && other.idGestionCobranzaDetalle != null) || (this.idGestionCobranzaDetalle != null && !this.idGestionCobranzaDetalle.equals(other.idGestionCobranzaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbGestionCobranzaDetalle[ idGestionCobranzaDetalle=" + idGestionCobranzaDetalle + " ]";
    }
    
}
