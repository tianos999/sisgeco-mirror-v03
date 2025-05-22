/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "TableBeanBinding_BuscarPredioPorNumInscripcion.getdatosfromsuministro",
query = "select * from sp_ca_getinfoprediofromsuministro(?) ",
resultSetMapping = "mappingDatosPredioFromSuministro")
@SqlResultSetMapping(name = "mappingDatosPredioFromSuministro", entities = {
    @EntityResult(entityClass = TableBeanBinding_BuscarPredioPorNumInscripcion.class, fields = {
        @FieldResult(name = "numPredio", column = "num_predio"),
        @FieldResult(name = "numFactibilidad", column = "num_factibilidad"),        
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "idSectorComercial", column = "id_sector_comercial"),
        @FieldResult(name = "idManzana", column = "id_manzana"),
        @FieldResult(name = "lote", column = "lote"),
        @FieldResult(name = "subLote", column = "subLote"),
        @FieldResult(name = "numZona", column = "num_zona"),
        @FieldResult(name = "idZona", column = "id_zona"),
        @FieldResult(name = "idTipoZonaT", column = "id_tipo_zona_t"),
        @FieldResult(name = "descripcionZona", column = "descripcion_zona"),
        @FieldResult(name = "numVia", column = "num_via"),
        @FieldResult(name = "idVia", column = "id_via"),
        @FieldResult(name = "idTipoViaT", column = "id_tipo_via_t"),
        @FieldResult(name = "descripcionVia", column = "descripcion_via"),
        @FieldResult(name = "numeroMunicipal", column = "numero"),
        @FieldResult(name = "manzana", column = "manzana"),
        @FieldResult(name = "loteD", column = "loted"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "descripcionProvincia", column = "desc_provincia"),
        @FieldResult(name = "descripcionDistrito", column = "desc_distrito")
    })})
public class TableBeanBinding_BuscarPredioPorNumInscripcion implements Serializable {

    @Id
    private Long numPredio;
    private Long numFactibilidad;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idSectorComercial;
    private Integer idManzana;
    private Integer lote;
    private Integer numZona;
    private Integer idZona;
    private String idTipoZonaT;
    private String descripcionZona;
    private Integer numVia;
    private Integer idVia;
    private String idTipoViaT;
    private String descripcionVia;
    private String numeroMunicipal;
    private String manzana;
    private String loteD;
    private String direccion;
    private String descripcionProvincia;
    private String descripcionDistrito;
    public TableBeanBinding_BuscarPredioPorNumInscripcion() {
    }

    public TableBeanBinding_BuscarPredioPorNumInscripcion(Long numPredio, Long numFactibilidad, Integer idProvincia, Integer idDistrito, Integer idSectorComercial, Integer idManzana, Integer lote, Integer numZona, Integer idZona, String idTipoZonaT, String descripcionZona, Integer numVia, Integer idVia, String idTipoViaT, String descripcionVia, String numeroMunicipal, String manzana, String loteD, String direccion) {
        this.numPredio = numPredio;
        this.numFactibilidad = numFactibilidad;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idSectorComercial = idSectorComercial;
        this.idManzana = idManzana;
        this.lote = lote;
        this.numZona = numZona;
        this.idZona = idZona;
        this.idTipoZonaT = idTipoZonaT;
        this.descripcionZona = descripcionZona;
        this.numVia = numVia;
        this.idVia = idVia;
        this.idTipoViaT = idTipoViaT;
        this.descripcionVia = descripcionVia;
        this.numeroMunicipal = numeroMunicipal;
        this.manzana = manzana;
        this.loteD = loteD;
        this.direccion = direccion;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    

    public String getDescripcionVia() {
        return descripcionVia;
    }

    public void setDescripcionVia(String descripcionVia) {
        this.descripcionVia = descripcionVia;
    }

    public String getDescripcionZona() {
        return descripcionZona;
    }

    public void setDescripcionZona(String descripcionZona) {
        this.descripcionZona = descripcionZona;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public String getIdTipoViaT() {
        return idTipoViaT;
    }

    public void setIdTipoViaT(String idTipoViaT) {
        this.idTipoViaT = idTipoViaT;
    }

    public String getIdTipoZonaT() {
        return idTipoZonaT;
    }

    public void setIdTipoZonaT(String idTipoZonaT) {
        this.idTipoZonaT = idTipoZonaT;
    }

    public Integer getIdVia() {
        return idVia;
    }

    public void setIdVia(Integer idVia) {
        this.idVia = idVia;
    }

    public Integer getIdZona() {
        return idZona;
    }

    public void setIdZona(Integer idZona) {
        this.idZona = idZona;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public String getLoteD() {
        return loteD;
    }

    public void setLoteD(String loteD) {
        this.loteD = loteD;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getNumeroMunicipal() {
        return numeroMunicipal;
    }

    public void setNumeroMunicipal(String numeroMunicipal) {
        this.numeroMunicipal = numeroMunicipal;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }
    
}
