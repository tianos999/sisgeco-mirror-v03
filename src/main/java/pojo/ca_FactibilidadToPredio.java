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

/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "ca_FactibilidadToPredio.getdatosFactToPredio",
query = "select * from sp_ca_getinfoprediofromfactibilidad(?) ",
resultSetMapping = "mappingdatosFactToPredio")
@SqlResultSetMapping(name = "mappingdatosFactToPredio", entities = {
    @EntityResult(entityClass = ca_FactibilidadToPredio.class, fields = {
        @FieldResult(name = "numPredios", column = "num_predios"),
        @FieldResult(name = "numSolicitud", column = "num_solicitud"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "manzana", column = "manzana"),
        @FieldResult(name = "numMunicipal", column = "num_municipal"),
        @FieldResult(name = "lote", column = "lote"),
        @FieldResult(name = "referencia", column = "referencia"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "numZona", column = "num_zona"),
        @FieldResult(name = "idZona", column = "id_zona"),
        @FieldResult(name = "idTipoZonaT", column = "id_tipo_zona_t"),
        @FieldResult(name = "descZona", column = "desc_zona"),
        @FieldResult(name = "numVia", column = "num_via"),
        @FieldResult(name = "idVia", column = "id_via"),
        @FieldResult(name = "idTipoViaT", column = "id_tipo_via_t"),
        @FieldResult(name = "descVia", column = "desc_via"),
        @FieldResult(name = "flagAnulada", column = "flag_anulada"),
        @FieldResult(name = "flagHabitado", column = "flag_habitado")
    })})

/*
 * OUT num_solicitud bigint,OUT id_provincia integer, OUT id_distrito integer, OUT manzana character varying, 
OUT num_municipal integer, OUT lote integer, OUT referencia character varying, OUT direccion character varying, 
OUT num_zona integer, OUT id_zona integer, OUT id_tipo_zona_t character varying, OUT desc_zona character varying,
OUT numvia integer, OUT id_via integer, OUT id_tipo_via_t character varying, OUT desc_via character varying
 */
public class ca_FactibilidadToPredio implements Serializable {

    @Id
    private Long numSolicitud;
    private Long numPredios;
    private Integer idProvincia;
    private Integer idDistrito;
    private String  manzana;
    private String numMunicipal;
    private String lote;
    private String  referencia;
    private String  direccion;
    private Integer numZona;
    private Integer idZona;
    private String  idTipoZonaT;
    private String  descZona;
    private Integer numVia;
    private Integer idVia;
    private String  idTipoViaT;
    private String  descVia;
    private Boolean  flagAnulada;
    private Boolean flagHabitado;

    public ca_FactibilidadToPredio() {
    }

    public ca_FactibilidadToPredio(Long numSolicitud, Long numPredios, Integer idProvincia, Integer idDistrito, String manzana, String numMunicipal, String lote, String referencia, String direccion, Integer numZona, Integer idZona, String idTipoZonaT, String descZona, Integer numVia, Integer idVia, String idTipoViaT, String descVia) {
        this.numSolicitud = numSolicitud;
        this.numPredios = numPredios;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.manzana = manzana;
        this.numMunicipal = numMunicipal;
        this.lote = lote;
        this.referencia = referencia;
        this.direccion = direccion;
        this.numZona = numZona;
        this.idZona = idZona;
        this.idTipoZonaT = idTipoZonaT;
        this.descZona = descZona;
        this.numVia = numVia;
        this.idVia = idVia;
        this.idTipoViaT = idTipoViaT;
        this.descVia = descVia;
    }
    
    public String getDescVia() {
        return descVia;
    }

    public void setDescVia(String descVia) {
        this.descVia = descVia;
    }

    public String getDescZona() {
        return descZona;
    }

    public void setDescZona(String descZona) {
        this.descZona = descZona;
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

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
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

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getNumMunicipal() {
        return numMunicipal;
    }

    public void setNumMunicipal(String numMunicipal) {
        this.numMunicipal = numMunicipal;
    }

    public Long getNumPredios() {
        return numPredios;
    }

    public void setNumPredios(Long numPredios) {
        this.numPredios = numPredios;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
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

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public Boolean getFlagAnulada() {
        return flagAnulada;
    }

    public void setFlagAnulada(Boolean flagAnulada) {
        this.flagAnulada = flagAnulada;
    }   

    public Boolean getFlagHabitado() {
        return flagHabitado;
    }

    public void setFlagHabitado(Boolean flagHabitado) {
        this.flagHabitado = flagHabitado;
    }
    
}
