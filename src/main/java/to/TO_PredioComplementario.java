/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Propietario
 */
public class TO_PredioComplementario implements Serializable {

    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private String tipoPropiedad;
    private String tipoConstruccion;
    private String tipoPiscina;
    private String tipoReservorio;
    private Double frentera;
    private Double areaLote;
    private Double areaConstruida;
    private String tipoMaterialConstruccion;
    private String tipoColector;
    private Integer numPisos;
    private Boolean poseeJardin;
    private boolean flagHabitado;
    private Integer numHabitantes;
    private String idTipoHuertoJardinT;
    private String idSituacionPredioT;
    private Boolean flagTienePista;
    private String idTipoMaterialPistaT;
    private Boolean flagTieneVereda;
    private String idNivelPresionT;
    private Boolean flagConexionAguaInterior;
    private Boolean flagConexionDesagueInterior;
    private Boolean flagCasaSirveNegocio;
    private Boolean flagAreaNegocioPuntoAgua;

    public TO_PredioComplementario() {
    }

    public TO_PredioComplementario(Long numPredio, Integer idProvincia, Integer idDistrito, String tipoPropiedad, String tipoConstruccion, String tipoPiscina, String tipoReservorio, Double frentera, Double areaLote, Double areaConstruida, String tipoMaterialConstruccion, String tipoColector, Integer numPisos, Boolean poseeJardin, boolean flagHabitado) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.tipoPropiedad = tipoPropiedad;
        this.tipoConstruccion = tipoConstruccion;
        this.tipoPiscina = tipoPiscina;
        this.tipoReservorio = tipoReservorio;
        this.frentera = frentera;
        this.areaLote = areaLote;
        this.areaConstruida = areaConstruida;
        this.tipoMaterialConstruccion = tipoMaterialConstruccion;
        this.tipoColector = tipoColector;
        this.numPisos = numPisos;
        this.poseeJardin = poseeJardin;
        this.flagHabitado = flagHabitado;
    }

    public Double getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(Double areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public Double getAreaLote() {
        return areaLote;
    }

    public void setAreaLote(Double areaLote) {
        this.areaLote = areaLote;
    }

    public Double getFrentera() {
        return frentera;
    }

    public void setFrentera(Double frentera) {
        this.frentera = frentera;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(Integer numPisos) {
        this.numPisos = numPisos;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getTipoColector() {
        return tipoColector;
    }

    public void setTipoColector(String tipoColector) {
        this.tipoColector = tipoColector;
    }

    public String getTipoConstruccion() {
        return tipoConstruccion;
    }

    public void setTipoConstruccion(String tipoConstruccion) {
        this.tipoConstruccion = tipoConstruccion;
    }

    public String getTipoMaterialConstruccion() {
        return tipoMaterialConstruccion;
    }

    public void setTipoMaterialConstruccion(String tipoMaterialConstruccion) {
        this.tipoMaterialConstruccion = tipoMaterialConstruccion;
    }

    public String getTipoPiscina() {
        return tipoPiscina;
    }

    public void setTipoPiscina(String tipoPiscina) {
        this.tipoPiscina = tipoPiscina;
    }

    public String getTipoPropiedad() {
        return tipoPropiedad;
    }

    public void setTipoPropiedad(String tipoPropiedad) {
        this.tipoPropiedad = tipoPropiedad;
    }

    public String getTipoReservorio() {
        return tipoReservorio;
    }

    public void setTipoReservorio(String tipoReservorio) {
        this.tipoReservorio = tipoReservorio;
    }

    public Boolean getPoseeJardin() {
        return poseeJardin;
    }

    public void setPoseeJardin(Boolean poseeJardin) {
        this.poseeJardin = poseeJardin;
    }

    public boolean getFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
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

}
