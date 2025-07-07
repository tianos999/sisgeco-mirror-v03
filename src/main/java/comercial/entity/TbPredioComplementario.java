/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_predio_complementario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredioComplementario.findAll", query = "SELECT t FROM TbPredioComplementario t"),
    @NamedQuery(name = "TbPredioComplementario.findByNumPredio", query = "SELECT t FROM TbPredioComplementario t WHERE t.numPredio = :numPredio"),
    @NamedQuery(name = "TbPredioComplementario.findByIdTipoPropiedadT", query = "SELECT t FROM TbPredioComplementario t WHERE t.idTipoPropiedadT = :idTipoPropiedadT"),
    @NamedQuery(name = "TbPredioComplementario.findByIdTipoPiscinaT", query = "SELECT t FROM TbPredioComplementario t WHERE t.idTipoPiscinaT = :idTipoPiscinaT"),
    @NamedQuery(name = "TbPredioComplementario.findByIdTipoReservorioT", query = "SELECT t FROM TbPredioComplementario t WHERE t.idTipoReservorioT = :idTipoReservorioT"),
    @NamedQuery(name = "TbPredioComplementario.findByFrentera", query = "SELECT t FROM TbPredioComplementario t WHERE t.frentera = :frentera"),
    @NamedQuery(name = "TbPredioComplementario.findByAreaLote", query = "SELECT t FROM TbPredioComplementario t WHERE t.areaLote = :areaLote"),
    @NamedQuery(name = "TbPredioComplementario.findByAreaConstruida", query = "SELECT t FROM TbPredioComplementario t WHERE t.areaConstruida = :areaConstruida"),
    @NamedQuery(name = "TbPredioComplementario.findByIdTipoMaterialConstruccionT", query = "SELECT t FROM TbPredioComplementario t WHERE t.idTipoMaterialConstruccionT = :idTipoMaterialConstruccionT"),
    @NamedQuery(name = "TbPredioComplementario.findByNumPisos", query = "SELECT t FROM TbPredioComplementario t WHERE t.numPisos = :numPisos"),
    @NamedQuery(name = "TbPredioComplementario.findByIdTipoColectorDesT", query = "SELECT t FROM TbPredioComplementario t WHERE t.idTipoColectorDesT = :idTipoColectorDesT")})
public class TbPredioComplementario implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_predio")
    private Long numPredio;
    @Column(name = "id_tipo_propiedad_t")
    private String idTipoPropiedadT;
    @Column(name = "id_tipo_piscina_t")
    private String idTipoPiscinaT;
    @Column(name = "id_tipo_reservorio_t")
    private String idTipoReservorioT;
    @Column(name = "frentera")
    private Double frentera;
    @Column(name = "area_lote")
    private Double areaLote;
    @Column(name = "area_construida")
    private Double areaConstruida;
    @Column(name = "id_tipo_material_construccion_t")
    private String idTipoMaterialConstruccionT;
    @Column(name = "num_pisos")
    private Integer numPisos;
    @Column(name = "posee_jardin")
    private Boolean poseeJardin;
    @Column(name = "id_tipo_colector_des_t")
    private String idTipoColectorDesT;
    @Basic(optional = false)
    @Column(name = "flag_habitado")
    private boolean flagHabitado;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio", insertable = false, updatable = false)
    @OneToOne(fetch= FetchType.LAZY,optional = false)
    private TbPredio tbPredio;
    @Column(name = "num_habitantes")
    private Integer numHabitantes;
    @Column(name = "id_tipo_huerto_jardin_t")
    private String idTipoHuertoJardinT;
    @Column(name = "id_situacion_predio_t")
    private String idSituacionPredioT;
    @Column(name = "flag_tiene_pista")
    private Boolean flagTienePista;
    @Column(name = "id_tipo_material_pista_t")
    private String idTipoMaterialPistaT;
    @Column(name = "flag_tiene_vereda")
    private Boolean flagTieneVereda;
    @Column(name = "id_nivel_presion_t")
    private String idNivelPresionT;
    @Column(name = "flag_conexion_agua_interior")
    private Boolean flagConexionAguaInterior;
    @Column(name = "flag_conexion_desague_interior")
    private Boolean flagConexionDesagueInterior;
    @Column(name = "flag_casa_sirve_negocio")
    private Boolean flagCasaSirveNegocio;
    @Column(name = "flag_area_negocio_punto_agua")
    private Boolean flagAreaNegocioPuntoAgua;
    
    public TbPredioComplementario() {
    }

    public TbPredioComplementario(Long numPredio) {
        this.numPredio = numPredio;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getIdTipoPropiedadT() {
        return idTipoPropiedadT;
    }

    public void setIdTipoPropiedadT(String idTipoPropiedadT) {
        this.idTipoPropiedadT = idTipoPropiedadT;
    }

    public String getIdTipoPiscinaT() {
        return idTipoPiscinaT;
    }

    public void setIdTipoPiscinaT(String idTipoPiscinaT) {
        this.idTipoPiscinaT = idTipoPiscinaT;
    }

    public String getIdTipoReservorioT() {
        return idTipoReservorioT;
    }

    public void setIdTipoReservorioT(String idTipoReservorioT) {
        this.idTipoReservorioT = idTipoReservorioT;
    }

    public Double getFrentera() {
        return frentera;
    }

    public void setFrentera(Double frentera) {
        this.frentera = frentera;
    }

    public Double getAreaLote() {
        return areaLote;
    }

    public void setAreaLote(Double areaLote) {
        this.areaLote = areaLote;
    }

    public Double getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(Double areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public String getIdTipoMaterialConstruccionT() {
        return idTipoMaterialConstruccionT;
    }

    public void setIdTipoMaterialConstruccionT(String idTipoMaterialConstruccionT) {
        this.idTipoMaterialConstruccionT = idTipoMaterialConstruccionT;
    }

    public Integer getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(Integer numPisos) {
        this.numPisos = numPisos;
    }

    public String getIdTipoColectorDesT() {
        return idTipoColectorDesT;
    }

    public void setIdTipoColectorDesT(String idTipoColectorDesT) {
        this.idTipoColectorDesT = idTipoColectorDesT;
    }

    public void setPoseeJardin(Boolean poseeJardin){
        this.poseeJardin = poseeJardin;
    }
    
    public Boolean getPoseeJardin(){
        return poseeJardin;
    }

    public boolean getFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
    }
    
    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    public Integer getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(Integer numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public String getIdTipoHuertoJardinT() {
        return idTipoHuertoJardinT;
    }

    public void setIdTipoHuertoJardinT(String idTipoHuertoJardinT) {
        this.idTipoHuertoJardinT = idTipoHuertoJardinT;
    }

    public String getIdSituacionPredioT() {
        return idSituacionPredioT;
    }

    public void setIdSituacionPredioT(String idSituacionPredioT) {
        this.idSituacionPredioT = idSituacionPredioT;
    }

    public Boolean getFlagTienePista() {
        return flagTienePista;
    }

    public void setFlagTienePista(Boolean flagTienePista) {
        this.flagTienePista = flagTienePista;
    }

    public String getIdTipoMaterialPistaT() {
        return idTipoMaterialPistaT;
    }

    public void setIdTipoMaterialPistaT(String idTipoMaterialPistaT) {
        this.idTipoMaterialPistaT = idTipoMaterialPistaT;
    }

    public Boolean getFlagTieneVereda() {
        return flagTieneVereda;
    }

    public void setFlagTieneVereda(Boolean flagTieneVereda) {
        this.flagTieneVereda = flagTieneVereda;
    }

    public String getIdNivelPresionT() {
        return idNivelPresionT;
    }

    public void setIdNivelPresionT(String idNivelPresionT) {
        this.idNivelPresionT = idNivelPresionT;
    }

    public Boolean getFlagConexionAguaInterior() {
        return flagConexionAguaInterior;
    }

    public void setFlagConexionAguaInterior(Boolean flagConexionAguaInterior) {
        this.flagConexionAguaInterior = flagConexionAguaInterior;
    }

    public Boolean getFlagConexionDesagueInterior() {
        return flagConexionDesagueInterior;
    }

    public void setFlagConexionDesagueInterior(Boolean flagConexionDesagueInterior) {
        this.flagConexionDesagueInterior = flagConexionDesagueInterior;
    }

    public Boolean getFlagCasaSirveNegocio() {
        return flagCasaSirveNegocio;
    }

    public void setFlagCasaSirveNegocio(Boolean flagCasaSirveNegocio) {
        this.flagCasaSirveNegocio = flagCasaSirveNegocio;
    }

    public Boolean getFlagAreaNegocioPuntoAgua() {
        return flagAreaNegocioPuntoAgua;
    }

    public void setFlagAreaNegocioPuntoAgua(Boolean flagAreaNegocioPuntoAgua) {
        this.flagAreaNegocioPuntoAgua = flagAreaNegocioPuntoAgua;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPredio != null ? numPredio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredioComplementario)) {
            return false;
        }
        TbPredioComplementario other = (TbPredioComplementario) object;
        if ((this.numPredio == null && other.numPredio != null) || (this.numPredio != null && !this.numPredio.equals(other.numPredio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPredioComplementario[ numPredio=" + numPredio + " ]";
    }
    
}
