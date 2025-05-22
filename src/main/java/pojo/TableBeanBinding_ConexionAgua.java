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
@NamedNativeQuery(name = "TableBeanBinding_ConexionAgua.getConagua",
query = "select * from sp_ca_getconagua (?);",
resultSetMapping = "mappingConagua")
@SqlResultSetMapping(name = "mappingConagua", entities = {
    @EntityResult(entityClass = TableBeanBinding_ConexionAgua.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "numSector", column = "num_sector_agua"),
        @FieldResult(name = "fechaConagua", column = "fecha_conagua"),
        @FieldResult(name = "idSituacionConaguaT", column = "id_situacion_conagua_t"),
        @FieldResult(name = "idCaracteristicaAguaT", column = "id_caracteristica_agua_t"),
        @FieldResult(name = "idMaterialConaguaT", column = "id_material_conagua_t"),
        @FieldResult(name = "idDiametroRedAguaT", column = "id_diametro_red_agua_t"),
        @FieldResult(name = "longitudConagua", column = "longitud_conagua"),
        @FieldResult(name = "idMaterialCajaAguaT", column = "id_material_caja_agua_t"),
        @FieldResult(name = "idUbicacionCajaAguaT", column = "id_ubicacion_caja_agua_t"),
        @FieldResult(name = "idDiametroConaguaT", column = "id_diametro_conagua_t"),
        @FieldResult(name = "idTipoAbastecimientoAguaT", column = "id_tipo_abastecimiento_agua_t"),
        @FieldResult(name = "idMaterialMarcoTapaT", column = "id_material_marco_tapa_t"),
        @FieldResult(name = "idEntidadEjecutoraT", column = "id_entidad_ejecutora_t"),
        @FieldResult(name = "idOrigenConexionFisicaT", column = "id_origen_conexion_fisica_t"),
        @FieldResult(name = "distanciaCajaIzquierdaDerecha", column = "distancia_caja_izquierda_derecha"),
        @FieldResult(name = "distanciaCajaDentroFuera", column = "distancia_caja_dentro_fuera"),
        @FieldResult(name = "distanciaCajaAguaAlPredio", column = "distancia_caja_al_predio"),
        @FieldResult(name = "idMarcoTapaT", column = "id_marco_tapa_t"),
        @FieldResult(name = "numPapeletaInscripcion",column="num_papeleta_inscripcion"),
        @FieldResult(name = "idSituacionCajaAguaT",column="id_situacion_caja_agua_t")
    })})
public class TableBeanBinding_ConexionAgua implements Serializable {

    @Id
    private Long numInscripcion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer numSector;
    private String fechaConagua;
    private String idSituacionConaguaT;
    private String idCaracteristicaAguaT;
    private String idMaterialConaguaT;
    private String idDiametroRedAguaT;
    private String longitudConagua;
    private String idMaterialCajaAguaT;
    private String idUbicacionCajaAguaT;
    private String idDiametroConaguaT;
    private String idTipoAbastecimientoAguaT;
    private String idEntidadEjecutoraT;
    private String idMaterialMarcoTapaT;
    private String idOrigenConexionFisicaT;
    private BigDecimal distanciaCajaIzquierdaDerecha;
    private BigDecimal distanciaCajaDentroFuera;
    private BigDecimal distanciaCajaAguaAlPredio;
    private String idMarcoTapaT;
    private String numPapeletaInscripcion;
    private String idSituacionCajaAguaT;

    public TableBeanBinding_ConexionAgua() {
    }

    public TableBeanBinding_ConexionAgua(Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer numSector, String fechaConagua, String idSituacionConaguaT, String idCaracteristicaAguaT, String idMaterialConaguaT, String idDiametroRedAguaT, String longitudConagua, String idMaterialCajaAguaT, String idUbicacionCajaAguaT, String idDiametroConaguaT, String idTipoAbastecimientoAguaT, String idEntidadEjecutoraT, String idMaterialMarcoTapaT, String idOrigenConexionFisicaT) {
        this.numInscripcion = numInscripcion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numSector = numSector;
        this.fechaConagua = fechaConagua;
        this.idSituacionConaguaT = idSituacionConaguaT;
        this.idCaracteristicaAguaT = idCaracteristicaAguaT;
        this.idMaterialConaguaT = idMaterialConaguaT;
        this.idDiametroRedAguaT = idDiametroRedAguaT;
        this.longitudConagua = longitudConagua;
        this.idMaterialCajaAguaT = idMaterialCajaAguaT;
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
        this.idDiametroConaguaT = idDiametroConaguaT;
        this.idTipoAbastecimientoAguaT = idTipoAbastecimientoAguaT;
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public String getIdMaterialMarcoTapaT() {
        return idMaterialMarcoTapaT;
    }

    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT) {
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public String getFechaConagua() {
        return fechaConagua;
    }

    public void setFechaConagua(String fechaConagua) {
        this.fechaConagua = fechaConagua;
    }

    public String getIdCaracteristicaAguaT() {
        return idCaracteristicaAguaT;
    }

    public void setIdCaracteristicaAguaT(String idCaracteristicaAguaT) {
        this.idCaracteristicaAguaT = idCaracteristicaAguaT;
    }

    public String getIdDiametroConaguaT() {
        return idDiametroConaguaT;
    }

    public void setIdDiametroConaguaT(String idDiametroConaguaT) {
        this.idDiametroConaguaT = idDiametroConaguaT;
    }

    public String getIdDiametroRedAguaT() {
        return idDiametroRedAguaT;
    }

    public void setIdDiametroRedAguaT(String idDiametroRedAguaT) {
        this.idDiametroRedAguaT = idDiametroRedAguaT;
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

    public String getIdMaterialCajaAguaT() {
        return idMaterialCajaAguaT;
    }

    public void setIdMaterialCajaAguaT(String idMaterialCajaAguaT) {
        this.idMaterialCajaAguaT = idMaterialCajaAguaT;
    }

    public String getIdMaterialConaguaT() {
        return idMaterialConaguaT;
    }

    public void setIdMaterialConaguaT(String idMaterialConaguaT) {
        this.idMaterialConaguaT = idMaterialConaguaT;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getIdTipoAbastecimientoAguaT() {
        return idTipoAbastecimientoAguaT;
    }

    public void setIdTipoAbastecimientoAguaT(String idTipoAbastecimientoAguaT) {
        this.idTipoAbastecimientoAguaT = idTipoAbastecimientoAguaT;
    }

    public String getIdUbicacionCajaAguaT() {
        return idUbicacionCajaAguaT;
    }

    public void setIdUbicacionCajaAguaT(String idUbicacionCajaAguaT) {
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
    }

    public String getLongitudConagua() {
        return longitudConagua;
    }

    public void setLongitudConagua(String longitudConagua) {
        this.longitudConagua = longitudConagua;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getNumSector() {
        return numSector;
    }

    public void setNumSector(Integer numSector) {
        this.numSector = numSector;
    }

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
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

    public BigDecimal getDistanciaCajaAguaAlPredio() {
        return distanciaCajaAguaAlPredio;
    }

    public void setDistanciaCajaAguaAlPredio(BigDecimal distanciaCajaAguaAlPredio) {
        this.distanciaCajaAguaAlPredio = distanciaCajaAguaAlPredio;
    }
    
    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getNumPapeletaInscripcion() {
        return numPapeletaInscripcion;
    }

    public void setNumPapeletaInscripcion(String numPapeletaInscripcion) {
        this.numPapeletaInscripcion = numPapeletaInscripcion;
    }

    public String getIdSituacionCajaAguaT() {
        return idSituacionCajaAguaT;
    }

    public void setIdSituacionCajaAguaT(String idSituacionCajaAguaT) {
        this.idSituacionCajaAguaT = idSituacionCajaAguaT;
    }
}
