/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import to.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author root
 */
public class TO_FichaCatastralPredio_Otass implements Serializable {

    private int idProvincia;
    private int idDistrito;
    private int idSector;
    private int idManzana;
    private int lote;
    private int sublote;
    private String descProvincia;
    private String descDistrito;
    private String idEstadoPredioT;
    private String idTipoPropiedadT;
    private String idTipoMaterialConstruccionT;
    private String idTipoReservorioT;
    private Integer numHabitantes;
    private Integer numPisos;
    private boolean flagHabitado;
    private String idSituacionPredioT;
    private String idTipoAlcantarilladoT;
    private String idTipoHuertoJardinT;
    private Boolean flagTienePista;
    private String idMaterialPistaT;
    private Boolean flagTieneVereda;
    private Boolean flagTienePiscina;
    private String idNivelPresionT;
    private Boolean flagConexionAguaExternaInterior;
    private Boolean flagConexionDesagueExternaInterior;
    private Boolean flagCasaSirveNegocio;
    private Boolean flagAreaNegocioTienePuntoAgua;
    private BigDecimal frontera;
    private BigDecimal areaLote;
    private BigDecimal areaConstruida;
    private String idTipoAbastecimientoT;
    private TO_PredioDireccion toPredioDireccion;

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

    public int getIdSector() {
        return idSector;
    }

    public void setIdSector(int idSector) {
        this.idSector = idSector;
    }

    public int getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(int idManzana) {
        this.idManzana = idManzana;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public TO_PredioDireccion getToPredioDireccion() {
        return toPredioDireccion;
    }

    public void setToPredioDireccion(TO_PredioDireccion toPredioDireccion) {
        this.toPredioDireccion = toPredioDireccion;
    }

    public String getIdTipoPropiedadT() {
        return idTipoPropiedadT;
    }

    public void setIdTipoPropiedadT(String idTipoPropiedadT) {
        this.idTipoPropiedadT = idTipoPropiedadT;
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

    public boolean isFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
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

}
