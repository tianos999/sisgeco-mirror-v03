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
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral_predio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralPredio.findAll", query = "SELECT t FROM TbFichaCatastralPredio t"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByIdEstadoPredioT", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.idEstadoPredioT = :idEstadoPredioT"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByIdTipoMaterialConstruccionT", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.idTipoMaterialConstruccionT = :idTipoMaterialConstruccionT"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByIdTipoReservorioT", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.idTipoReservorioT = :idTipoReservorioT"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByNumHabitantes", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.numHabitantes = :numHabitantes"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByNumPisos", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.numPisos = :numPisos"),
    @NamedQuery(name = "TbFichaCatastralPredio.findByFlagHabitado", query = "SELECT t FROM TbFichaCatastralPredio t WHERE t.flagHabitado = :flagHabitado")})
public class TbFichaCatastralPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Basic(optional = false)
    @Column(name = "id_estado_predio_t")
    private String idEstadoPredioT;
    @Basic(optional = false)
    @Column(name = "id_tipo_propiedad_t")
    private String idTipoPropiedadT;
    @Basic(optional = false)
    @Column(name = "id_tipo_material_construccion_t")
    private String idTipoMaterialConstruccionT;
    @Basic(optional = false)
    @Column(name = "id_tipo_reservorio_t")
    private String idTipoReservorioT;
    @Column(name = "num_habitantes")
    private Integer numHabitantes;
    @Column(name = "num_pisos")
    private Integer numPisos;
    @Basic(optional = false)
    @Column(name = "flag_habitado")
    private boolean flagHabitado;
    @Column(name = "id_situacion_predio_t")
    private String idSituacionPredioT;
    @Column(name = "id_tipo_alcantarillado_t")
    private String idTipoAlcantarilladoT;
    @Column(name = "id_tipo_huerto_jardin_t")
    private String idTipoHuertoJardinT;
    @Column(name = "flag_tiene_pista")
    private Boolean flagTienePista;
    @Column(name = "id_material_pista_t")
    private String idMaterialPistaT;
    @Column(name = "flag_tiene_vereda")
    private Boolean flagTieneVereda;
    @Column(name = "flag_tiene_piscina")
    private Boolean flagTienePiscina;
    @Column(name = "id_nivel_presion_t")
    private String idNivelPresionT;
    @Column(name = "flag_conexion_agua_externa_interior")
    private Boolean flagConexionAguaExternaInterior;
    @Column(name = "flag_conexion_desague_externa_interior")
    private Boolean flagConexionDesagueExternaInterior;
    @Column(name = "flag_casa_sirve_negocio")
    private Boolean flagCasaSirveNegocio;
    @Column(name = "flag_area_negocio_tiene_punto_agua")
    private Boolean flagAreaNegocioTienePuntoAgua;
    @Column(name = "frontera")
    private BigDecimal frontera;
    @Column(name = "area_lote")
    private BigDecimal areaLote;
    @Column(name = "area_construida")
    private BigDecimal areaConstruida;
    @Column(name = "id_tipo_abastecimiento_t")
    private String idTipoAbastecimientoT;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;

    public TbFichaCatastralPredio() {
    }

    public TbFichaCatastralPredio(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralPredio(Long idCorrFicha, String idEstadoPredioT, String idTipoMaterialConstruccionT, String idTipoReservorioT, boolean flagHabitado) {
        this.idCorrFicha = idCorrFicha;
        this.idEstadoPredioT = idEstadoPredioT;
        this.idTipoMaterialConstruccionT = idTipoMaterialConstruccionT;
        this.idTipoReservorioT = idTipoReservorioT;
        this.flagHabitado = flagHabitado;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public String getIdTipoMaterialConstruccionT() {
        return idTipoMaterialConstruccionT;
    }

    public void setIdTipoMaterialConstruccionT(String idTipoMaterialConstruccionT) {
        this.idTipoMaterialConstruccionT = idTipoMaterialConstruccionT;
    }

    public String getIdTipoReservorioT() {
        return idTipoReservorioT;
    }

    public void setIdTipoReservorioT(String idTipoReservorioT) {
        this.idTipoReservorioT = idTipoReservorioT;
    }

    public Integer getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(Integer numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public Integer getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(Integer numPisos) {
        this.numPisos = numPisos;
    }

    public boolean getFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
    }

    public String getIdTipoPropiedadT() {
        return idTipoPropiedadT;
    }

    public void setIdTipoPropiedadT(String idTipoPropiedadT) {
        this.idTipoPropiedadT = idTipoPropiedadT;
    }

    public String getIdSituacionPredioT() {
        return idSituacionPredioT;
    }

    public void setIdSituacionPredioT(String idSituacionPredioT) {
        this.idSituacionPredioT = idSituacionPredioT;
    }

    public String getIdTipoAlcantarilladoT() {
        return idTipoAlcantarilladoT;
    }

    public void setIdTipoAlcantarilladoT(String idTipoAlcantarilladoT) {
        this.idTipoAlcantarilladoT = idTipoAlcantarilladoT;
    }

    public String getIdTipoHuertoJardinT() {
        return idTipoHuertoJardinT;
    }

    public void setIdTipoHuertoJardinT(String idTipoHuertoJardinT) {
        this.idTipoHuertoJardinT = idTipoHuertoJardinT;
    }

    public Boolean getFlagTienePista() {
        return flagTienePista;
    }

    public void setFlagTienePista(Boolean flagTienePista) {
        this.flagTienePista = flagTienePista;
    }

    public String getIdMaterialPistaT() {
        return idMaterialPistaT;
    }

    public void setIdMaterialPistaT(String idMaterialPistaT) {
        this.idMaterialPistaT = idMaterialPistaT;
    }

    public Boolean getFlagTieneVereda() {
        return flagTieneVereda;
    }

    public void setFlagTieneVereda(Boolean flagTieneVereda) {
        this.flagTieneVereda = flagTieneVereda;
    }

    public Boolean getFlagTienePiscina() {
        return flagTienePiscina;
    }

    public void setFlagTienePiscina(Boolean flagTienePiscina) {
        this.flagTienePiscina = flagTienePiscina;
    }

    public String getIdNivelPresionT() {
        return idNivelPresionT;
    }

    public void setIdNivelPresionT(String idNivelPresionT) {
        this.idNivelPresionT = idNivelPresionT;
    }

    public Boolean getFlagConexionAguaExternaInterior() {
        return flagConexionAguaExternaInterior;
    }

    public void setFlagConexionAguaExternaInterior(Boolean flagConexionAguaExternaInterior) {
        this.flagConexionAguaExternaInterior = flagConexionAguaExternaInterior;
    }

    public Boolean getFlagConexionDesagueExternaInterior() {
        return flagConexionDesagueExternaInterior;
    }

    public void setFlagConexionDesagueExternaInterior(Boolean flagConexionDesagueExternaInterior) {
        this.flagConexionDesagueExternaInterior = flagConexionDesagueExternaInterior;
    }

    public Boolean getFlagCasaSirveNegocio() {
        return flagCasaSirveNegocio;
    }

    public void setFlagCasaSirveNegocio(Boolean flagCasaSirveNegocio) {
        this.flagCasaSirveNegocio = flagCasaSirveNegocio;
    }

    public Boolean getFlagAreaNegocioTienePuntoAgua() {
        return flagAreaNegocioTienePuntoAgua;
    }

    public void setFlagAreaNegocioTienePuntoAgua(Boolean flagAreaNegocioTienePuntoAgua) {
        this.flagAreaNegocioTienePuntoAgua = flagAreaNegocioTienePuntoAgua;
    }

    public BigDecimal getFrontera() {
        return frontera;
    }

    public void setFrontera(BigDecimal frontera) {
        this.frontera = frontera;
    }

    public BigDecimal getAreaLote() {
        return areaLote;
    }

    public void setAreaLote(BigDecimal areaLote) {
        this.areaLote = areaLote;
    }

    public BigDecimal getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(BigDecimal areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public String getIdTipoAbastecimientoT() {
        return idTipoAbastecimientoT;
    }

    public void setIdTipoAbastecimientoT(String idTipoAbastecimientoT) {
        this.idTipoAbastecimientoT = idTipoAbastecimientoT;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFicha != null ? idCorrFicha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralPredio)) {
            return false;
        }
        TbFichaCatastralPredio other = (TbFichaCatastralPredio) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastralPredio{" + "idCorrFicha=" + idCorrFicha + ", idEstadoPredioT=" + idEstadoPredioT + ", idTipoPropiedadT=" + idTipoPropiedadT + ", idTipoMaterialConstruccionT=" + idTipoMaterialConstruccionT + ", idTipoReservorioT=" + idTipoReservorioT + ", numHabitantes=" + numHabitantes + ", numPisos=" + numPisos + ", flagHabitado=" + flagHabitado + ", idSituacionPredioT=" + idSituacionPredioT + ", idTipoAlcantarilladoT=" + idTipoAlcantarilladoT + ", idTipoHuertoJardinT=" + idTipoHuertoJardinT + ", flagTienePista=" + flagTienePista + ", idMaterialPistaT=" + idMaterialPistaT + ", flagTieneVereda=" + flagTieneVereda + ", flagTienePiscina=" + flagTienePiscina + ", idNivelPresionT=" + idNivelPresionT + ", flagConexionAguaExternaInterior=" + flagConexionAguaExternaInterior + ", flagConexionDesagueExternaInterior=" + flagConexionDesagueExternaInterior + ", flagCasaSirveNegocio=" + flagCasaSirveNegocio + ", flagAreaNegocioTienePuntoAgua=" + flagAreaNegocioTienePuntoAgua + ", frontera=" + frontera + ", areaLote=" + areaLote + ", areaConstruida=" + areaConstruida + ", idTipoAbastecimientoT=" + idTipoAbastecimientoT + ", tbFichaCatastral=" + tbFichaCatastral + '}';
    }

    

}
