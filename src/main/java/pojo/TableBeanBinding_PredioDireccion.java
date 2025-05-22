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
@NamedNativeQuery(name = "TableBeanBinding_PredioDireccion.getPredioDireccion",
        query = "select * from sp_ca_getprediodireccion (?);",
        resultSetMapping = "mappingPredioDireccion")
@SqlResultSetMapping(name = "mappingPredioDireccion", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PredioDireccion.class, fields = {
	        @FieldResult(name = "numPredio", column = "num_predio"),
                @FieldResult(name = "idProvincia", column = "id_provincia"),
                @FieldResult(name = "idDistrito", column = "id_distrito"),
                @FieldResult(name = "descripcionProvincia", column = "provincia"),
                @FieldResult(name = "descripcionDistrito", column = "distrito"),
                @FieldResult(name = "numZona", column = "num_zona"),
                @FieldResult(name = "idZona", column = "id_zona"),
                @FieldResult(name = "idTipoZonaT", column = "id_tipo_zona_t"),
                @FieldResult(name = "descripcionZona", column = "descripcion_zona"),
	        @FieldResult(name = "numVia", column = "num_via"),
                @FieldResult(name = "idVia", column = "id_via"),
                @FieldResult(name = "idTipoViaT", column = "id_tipo_via_t"),
                @FieldResult(name = "descripcionVia", column = "descripcion_via"),
                @FieldResult(name = "referencia", column = "referencia"),
                @FieldResult(name = "numero", column = "numero"),
                @FieldResult(name = "lote", column = "lote"),
                @FieldResult(name = "piso", column = "piso"),
                @FieldResult(name = "manzana", column = "manzana"),
                @FieldResult(name = "numeroDepartamento", column = "numero_departamento")
            }) })
public class TableBeanBinding_PredioDireccion implements Serializable{

    @Id
    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descripcionProvincia;
    private String descripcionDistrito;    
    private Integer numZona;
    private Integer idZona;
    private String idTipoZonaT;
    private String descripcionZona;    
    private Integer numVia;
    private Integer idVia;
    private String idTipoViaT;
    private String descripcionVia;
    private String referencia;
    private String numero;
    private String lote;
    private Integer piso;
    private String manzana;
    private String numeroDepartamento;   
    
    
    public TableBeanBinding_PredioDireccion(){
        
    }

    public TableBeanBinding_PredioDireccion(Long numPredio, Integer idProvincia, Integer idDistrito, String descripcionProvincia, String descripcionDistrito, Integer numZona, Integer idZona, String idTipoZonaT, String descripcionZona, Integer numVia, Integer idVia, String idTipoViaT, String descripcionVia, String referencia, String numero, String lote, Integer piso, String manzana, String numeroDepartamento) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcionProvincia = descripcionProvincia;
        this.descripcionDistrito = descripcionDistrito;
        this.numZona = numZona;
        this.idZona = idZona;
        this.idTipoZonaT = idTipoZonaT;
        this.descripcionZona = descripcionZona;
        this.numVia = numVia;
        this.idVia = idVia;
        this.idTipoViaT = idTipoViaT;
        this.descripcionVia = descripcionVia;
        this.referencia = referencia;
        this.numero = numero;
        this.lote = lote;
        this.piso = piso;
        this.manzana = manzana;
        this.numeroDepartamento = numeroDepartamento;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNumeroDepartamento() {
        return numeroDepartamento;
    }

    public void setNumeroDepartamento(String numeroDepartamento) {
        this.numeroDepartamento = numeroDepartamento;
    }

    public Integer getPiso() {
        return piso;
    }

    public void setPiso(Integer piso) {
        this.piso = piso;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    
}
