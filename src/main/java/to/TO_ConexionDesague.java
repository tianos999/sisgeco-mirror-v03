/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacosta
 */
public class TO_ConexionDesague implements Serializable {

    private Long numInscripcion;
    private String idSituCodesa;
    private String fechaCodesa;
    private String idCaracteDesague;
    private String idDiametroRedColectora;
    private String longiCodesa;
    private String idMaterialCajaDesague;
    private String idUbiCajaDesague;
    private String idMaterialDesague;
    private String idTipoDesague;
    private String idDiametroCodesa;
    private String idTipoDesecho;
    private String idTipoEntidadEjecutora;
    private Integer idSectorConDesa;
    private String idMaterialTapaT;
    private String idEstadoTapaT;
    private BigDecimal distanciaExtremoIzqCaja;
    private BigDecimal distanciaFronteraCaja;
    private String idMarcoTapaT;
    private String idEstadoCajaDesagueT;
    private Boolean flagAtorosFugas;
    private Boolean flagPoseeTrampaGrasa;
    private String idLocalizacionTrampaGrasa;
    private Boolean flagPuntoMuestreo;
    private String idLocalizacionPuntoMuestreo;
    private String idCiuu;
    private String descripcionCiuu;
    private String razonSocial;
    private String actividades;
    private Boolean flagCajaVisible;

    public TO_ConexionDesague() {
    }

    public TO_ConexionDesague(Long numInscripcion, String idSituCodesa, String fechaCodesa, String idCaracteDesague, String idDiametroRedColectora, String longiCodesa, String idMaterialCajaDesague, String idUbiCajaDesague, String idMaterialDesague, String idTipoDesague, String idDiametroCodesa, String idTipoDesecho, String idTipoEntidadEjecutora, Integer idSectorConDesa) {
        this.numInscripcion = numInscripcion;
        this.idSituCodesa = idSituCodesa;
        this.fechaCodesa = fechaCodesa;
        this.idCaracteDesague = idCaracteDesague;
        this.idDiametroRedColectora = idDiametroRedColectora;
        this.longiCodesa = longiCodesa;
        this.idMaterialCajaDesague = idMaterialCajaDesague;
        this.idUbiCajaDesague = idUbiCajaDesague;
        this.idMaterialDesague = idMaterialDesague;
        this.idTipoDesague = idTipoDesague;
        this.idDiametroCodesa = idDiametroCodesa;
        this.idTipoDesecho = idTipoDesecho;
        this.idTipoEntidadEjecutora = idTipoEntidadEjecutora;
        this.idSectorConDesa = idSectorConDesa;
    }

    public Integer getIdSectorConDesa() {
        return idSectorConDesa;
    }

    public void setIdSectorConDesa(Integer idSectorConDesa) {
        this.idSectorConDesa = idSectorConDesa;
    }

    public String getFechaCodesa() {
        return fechaCodesa;
    }

    public void setFechaCodesa(String fechaCodesa) {
        this.fechaCodesa = fechaCodesa;
    }

    public String getIdCaracteDesague() {
        return idCaracteDesague;
    }

    public void setIdCaracteDesague(String idCaracteDesague) {
        this.idCaracteDesague = idCaracteDesague;
    }

    public String getIdDiametroCodesa() {
        return idDiametroCodesa;
    }

    public void setIdDiametroCodesa(String idDiametroCodesa) {
        this.idDiametroCodesa = idDiametroCodesa;
    }

    public String getIdDiametroRedColectora() {
        return idDiametroRedColectora;
    }

    public void setIdDiametroRedColectora(String idDiametroRedColectora) {
        this.idDiametroRedColectora = idDiametroRedColectora;
    }

    public String getIdMaterialCajaDesague() {
        return idMaterialCajaDesague;
    }

    public void setIdMaterialCajaDesague(String idMaterialCajaDesague) {
        this.idMaterialCajaDesague = idMaterialCajaDesague;
    }

    public String getIdMaterialDesague() {
        return idMaterialDesague;
    }

    public void setIdMaterialDesague(String idMaterialDesague) {
        this.idMaterialDesague = idMaterialDesague;
    }

    public String getIdSituCodesa() {
        return idSituCodesa;
    }

    public void setIdSituCodesa(String idSituCodesa) {
        this.idSituCodesa = idSituCodesa;
    }

    public String getIdTipoDesague() {
        return idTipoDesague;
    }

    public void setIdTipoDesague(String idTipoDesague) {
        this.idTipoDesague = idTipoDesague;
    }

    public String getIdTipoDesecho() {
        return idTipoDesecho;
    }

    public void setIdTipoDesecho(String idTipoDesecho) {
        this.idTipoDesecho = idTipoDesecho;
    }

    public String getIdTipoEntidadEjecutora() {
        return idTipoEntidadEjecutora;
    }

    public void setIdTipoEntidadEjecutora(String idTipoEntidadEjecutora) {
        this.idTipoEntidadEjecutora = idTipoEntidadEjecutora;
    }

    public String getIdUbiCajaDesague() {
        return idUbiCajaDesague;
    }

    public void setIdUbiCajaDesague(String idUbiCajaDesague) {
        this.idUbiCajaDesague = idUbiCajaDesague;
    }

    public String getLongiCodesa() {
        return longiCodesa;
    }

    public void setLongiCodesa(String longiCodesa) {
        this.longiCodesa = longiCodesa;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdMaterialTapaT() {
        return idMaterialTapaT;
    }

    public void setIdMaterialTapaT(String idMaterialTapaT) {
        this.idMaterialTapaT = idMaterialTapaT;
    }

    public String getIdEstadoTapaT() {
        return idEstadoTapaT;
    }

    public void setIdEstadoTapaT(String idEstadoTapaT) {
        this.idEstadoTapaT = idEstadoTapaT;
    }

    public BigDecimal getDistanciaExtremoIzqCaja() {
        return distanciaExtremoIzqCaja;
    }

    public void setDistanciaExtremoIzqCaja(BigDecimal distanciaExtremoIzqCaja) {
        this.distanciaExtremoIzqCaja = distanciaExtremoIzqCaja;
    }

    public BigDecimal getDistanciaFronteraCaja() {
        return distanciaFronteraCaja;
    }

    public void setDistanciaFronteraCaja(BigDecimal distanciaFronteraCaja) {
        this.distanciaFronteraCaja = distanciaFronteraCaja;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getIdEstadoCajaDesagueT() {
        return idEstadoCajaDesagueT;
    }

    public void setIdEstadoCajaDesagueT(String idEstadoCajaDesagueT) {
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
    }

    public Boolean getFlagAtorosFugas() {
        return flagAtorosFugas;
    }

    public void setFlagAtorosFugas(Boolean flagAtorosFugas) {
        this.flagAtorosFugas = flagAtorosFugas;
    }

    public Boolean getFlagPoseeTrampaGrasa() {
        return flagPoseeTrampaGrasa;
    }

    public void setFlagPoseeTrampaGrasa(Boolean flagPoseeTrampaGrasa) {
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
    }

    public String getIdLocalizacionTrampaGrasa() {
        return idLocalizacionTrampaGrasa;
    }

    public void setIdLocalizacionTrampaGrasa(String idLocalizacionTrampaGrasa) {
        this.idLocalizacionTrampaGrasa = idLocalizacionTrampaGrasa;
    }

    public Boolean getFlagPuntoMuestreo() {
        return flagPuntoMuestreo;
    }

    public void setFlagPuntoMuestreo(Boolean flagPuntoMuestreo) {
        this.flagPuntoMuestreo = flagPuntoMuestreo;
    }

    public String getIdLocalizacionPuntoMuestreo() {
        return idLocalizacionPuntoMuestreo;
    }

    public void setIdLocalizacionPuntoMuestreo(String idLocalizacionPuntoMuestreo) {
        this.idLocalizacionPuntoMuestreo = idLocalizacionPuntoMuestreo;
    }

    public String getIdCiuu() {
        return idCiuu;
    }

    public void setIdCiuu(String idCiuu) {
        this.idCiuu = idCiuu;
    }

    public String getDescripcionCiuu() {
        return descripcionCiuu;
    }

    public void setDescripcionCiuu(String descripcionCiuu) {
        this.descripcionCiuu = descripcionCiuu;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getActividades() {
        return actividades;
    }

    public void setActividades(String actividades) {
        this.actividades = actividades;
    }

    public Boolean getFlagCajaVisible() {
        return flagCajaVisible;
    }

    public void setFlagCajaVisible(Boolean flagCajaVisible) {
        this.flagCajaVisible = flagCajaVisible;
    }

}
