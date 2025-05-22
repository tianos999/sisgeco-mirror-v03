/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_ConexionDesague.getCondesague",
query = "select * from sp_ca_getcondesague (?);",
resultSetMapping = "mappingCondesague")
@SqlResultSetMapping(name = "mappingCondesague", entities = {
    @EntityResult(entityClass = TableBeanBinding_ConexionDesague.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "numSectorDesague", column = "num_sector_desague"),
        @FieldResult(name = "idSituacionCodesaT", column = "id_situacion_codesa_t"),
        @FieldResult(name = "fechaCodesa", column = "fecha_codesa"),
        @FieldResult(name = "idCaracteristicaDesagueT", column = "id_caracteristica_desague_t"),
        @FieldResult(name = "idDiametroRedColectoraT", column = "id_diametro_red_colectora_t"),
        @FieldResult(name = "longitudCodesa", column = "longitud_codesa"),
        @FieldResult(name = "idMaterialCajaDesagueT", column = "id_material_caja_desague_t"),
        @FieldResult(name = "idUbicacionCajaDesagueT", column = "id_ubicacion_caja_desague_t"),
        @FieldResult(name = "idMaterialDesagueT", column = "id_material_desague_t"),
        @FieldResult(name = "idTipoDesagueT", column = "id_tipo_desague_t"),
        @FieldResult(name = "idDiametroCodesaT", column = "id_diametro_codesa_t"),
        @FieldResult(name = "idTipoDesechoT", column = "id_tipo_desecho_t"),
        @FieldResult(name = "idEntidadEjecutoraT", column = "id_entidad_ejecutora_t"),
        @FieldResult(name = "idOrigenConexionFisicaT", column = "id_origen_conexion_fisica_t"),
        @FieldResult(name = "idMaterialMarcoTapaT", column = "id_material_marco_tapa_t"),
        @FieldResult(name = "idEstadoCajaDesagueT", column = "id_estado_caja_desague_t"),
        @FieldResult(name = "flagPoseeTrampaGrasa", column = "flag_posee_trampa_grasa"),
        @FieldResult(name = "idTipoCajaDesagueT", column = "id_tipo_caja_desague_t"),
        @FieldResult(name = "distanciaCajaIzquierdaDerecha", column = "distancia_caja_izquierda_derecha"),
        @FieldResult(name = "distanciaCajaDentroFuera", column = "distancia_caja_dentro_fuera"),
        @FieldResult(name = "distanciaCajaDesagueAlPredio", column = "distancia_caja_al_predio"),
        @FieldResult(name = "idMarcoTapaT", column = "id_marco_tapa_t"),
        @FieldResult(name="numPapeletaInscripcionDesc",column="num_papeleta_inscripcion_des")    
    })})
public class TableBeanBinding_ConexionDesague implements Serializable {

    @Id
    private Long numInscripcion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer numSectorDesague;
    private String idSituacionCodesaT;
    private String idCaracteristicaDesagueT;
    private String idDiametroRedColectoraT;
    private String longitudCodesa;
    private String fechaCodesa;
    private String idMaterialCajaDesagueT;
    private String idUbicacionCajaDesagueT;
    private String idMaterialDesagueT;
    private String idTipoDesagueT;
    private String idDiametroCodesaT;
    private String idTipoDesechoT;
    private String idEntidadEjecutoraT;
    private String idOrigenConexionFisicaT;
    private String idMaterialMarcoTapaT;
    private String idEstadoCajaDesagueT;
    private Boolean flagPoseeTrampaGrasa;
    private String idTipoCajaDesagueT;
    private BigDecimal distanciaCajaIzquierdaDerecha;
    private BigDecimal distanciaCajaDentroFuera;
    private BigDecimal distanciaCajaDesagueAlPredio;
    private String idMarcoTapaT;
    private String numPapeletaInscripcionDesc;

    public TableBeanBinding_ConexionDesague() {
    }

    public TableBeanBinding_ConexionDesague(Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer numSectorDesague, String idSituacionCodesaT, String fechaCodesa, String idCaracteristicaDesagueT, String idDiametroRedColectoraT, String longitudCodesa, String idMaterialCajaDesagueT, String idUbicacionCajaDesagueT, String idMaterialDesagueT, String idTipoDesagueT, String idDiametroCodesaT, String idTipoDesechoT, String idEntidadEjecutoraT, String idOrigenConexionFisicaT, String idMaterialMarcoTapaT, String idEstadoCajaDesagueT, Boolean flagPoseeTrampaGrasa, String idTipoCajaDesagueT) {
        this.numInscripcion = numInscripcion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numSectorDesague = numSectorDesague;
        this.idSituacionCodesaT = idSituacionCodesaT;
        this.fechaCodesa = fechaCodesa;
        this.idCaracteristicaDesagueT = idCaracteristicaDesagueT;
        this.idDiametroRedColectoraT = idDiametroRedColectoraT;
        this.longitudCodesa = longitudCodesa;
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
        this.idMaterialDesagueT = idMaterialDesagueT;
        this.idTipoDesagueT = idTipoDesagueT;
        this.idDiametroCodesaT = idDiametroCodesaT;
        this.idTipoDesechoT = idTipoDesechoT;
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
        this.idTipoCajaDesagueT = idTipoCajaDesagueT;
    }

    public String getFechaCodesa() {
        return fechaCodesa;
    }

    public void setFechaCodesa(String fechaCodesa) {
        this.fechaCodesa = fechaCodesa;
    }

    public String getIdCaracteristicaDesagueT() {
        return idCaracteristicaDesagueT;
    }

    public void setIdCaracteristicaDesagueT(String idCaracteristicaDesagueT) {
        this.idCaracteristicaDesagueT = idCaracteristicaDesagueT;
    }

    public String getIdDiametroCodesaT() {
        return idDiametroCodesaT;
    }

    public void setIdDiametroCodesaT(String idDiametroCodesaT) {
        this.idDiametroCodesaT = idDiametroCodesaT;
    }

    public String getIdDiametroRedColectoraT() {
        return idDiametroRedColectoraT;
    }

    public void setIdDiametroRedColectoraT(String idDiametroRedColectoraT) {
        this.idDiametroRedColectoraT = idDiametroRedColectoraT;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdEntidadEjecutoraT() {
        return idEntidadEjecutoraT;
    }

    public void setIdEntidadEjecutoraT(String idEntidadEjecutoraT) {
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
    }

    public String getIdMaterialCajaDesagueT() {
        return idMaterialCajaDesagueT;
    }

    public void setIdMaterialCajaDesagueT(String idMaterialCajaDesagueT) {
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
    }

    public String getIdMaterialDesagueT() {
        return idMaterialDesagueT;
    }

    public void setIdMaterialDesagueT(String idMaterialDesagueT) {
        this.idMaterialDesagueT = idMaterialDesagueT;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdSituacionCodesaT() {
        return idSituacionCodesaT;
    }

    public void setIdSituacionCodesaT(String idSituacionCodesaT) {
        this.idSituacionCodesaT = idSituacionCodesaT;
    }

    public String getIdTipoDesagueT() {
        return idTipoDesagueT;
    }

    public void setIdTipoDesagueT(String idTipoDesagueT) {
        this.idTipoDesagueT = idTipoDesagueT;
    }

    public String getIdTipoDesechoT() {
        return idTipoDesechoT;
    }

    public void setIdTipoDesechoT(String idTipoDesechoT) {
        this.idTipoDesechoT = idTipoDesechoT;
    }

    public String getIdUbicacionCajaDesagueT() {
        return idUbicacionCajaDesagueT;
    }

    public void setIdUbicacionCajaDesagueT(String idUbicacionCajaDesagueT) {
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
    }

    public String getLongitudCodesa() {
        return longitudCodesa;
    }

    public void setLongitudCodesa(String longitudCodesa) {
        this.longitudCodesa = longitudCodesa;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getNumSectorDesague() {
        return numSectorDesague;
    }

    public void setNumSectorDesague(Integer numSectorDesague) {
        this.numSectorDesague = numSectorDesague;
    }

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public String getIdMaterialMarcoTapaT() {
        return idMaterialMarcoTapaT;
    }

    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT) {
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public String getIdEstadoCajaDesagueT() {
        return idEstadoCajaDesagueT;
    }

    public void setIdEstadoCajaDesagueT(String idEstadoCajaDesagueT) {
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
    }

    public Boolean getFlagPoseeTrampaGrasa() {
        return flagPoseeTrampaGrasa;
    }

    public void setFlagPoseeTrampaGrasa(Boolean flagPoseeTrampaGrasa) {
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
    }

    public String getIdTipoCajaDesagueT() {
        return idTipoCajaDesagueT;
    }

    public void setIdTipoCajaDesagueT(String idTipoCajaDesagueT) {
        this.idTipoCajaDesagueT = idTipoCajaDesagueT;
    }

    public BigDecimal getDistanciaCajaIzquierdaDerecha() {
        return distanciaCajaIzquierdaDerecha;
    }

    public void setDistanciaCajaIzquierdaDerecha(BigDecimal distanciaCajaIzquierdaDerecha) {
        this.distanciaCajaIzquierdaDerecha = distanciaCajaIzquierdaDerecha;
    }

    public BigDecimal getDistanciaCajaDentroFuera() {
        return distanciaCajaDentroFuera;
    }

    public void setDistanciaCajaDentroFuera(BigDecimal distanciaCajaDentroFuera) {
        this.distanciaCajaDentroFuera = distanciaCajaDentroFuera;
    }

    public BigDecimal getDistanciaCajaDesagueAlPredio() {
        return distanciaCajaDesagueAlPredio;
    }

    public void setDistanciaCajaDesagueAlPredio(BigDecimal distanciaCajaDesagueAlPredio) {
        this.distanciaCajaDesagueAlPredio = distanciaCajaDesagueAlPredio;
    }
    
    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getNumPapeletaInscripcionDesc() {
        return numPapeletaInscripcionDesc;
    }

    public void setNumPapeletaInscripcionDesc(String numPapeletaInscripcionDesc) {
        this.numPapeletaInscripcionDesc = numPapeletaInscripcionDesc;
    }
}
