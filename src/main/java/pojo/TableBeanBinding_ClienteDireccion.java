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
@NamedNativeQuery(name = "TableBeanBinding_ClienteDireccion.getClienteDireccion",
query = "select * from sp_ca_getclientedireccion (?) ;",
resultSetMapping = "mappingClienteDireccion")
@SqlResultSetMapping(name = "mappingClienteDireccion", entities = {
    @EntityResult(entityClass = TableBeanBinding_ClienteDireccion.class, fields = {
        @FieldResult(name = "idDireccionCliente", column = "id_direccion_cliente"),
        @FieldResult(name = "numZona", column = "num_zona"),
        @FieldResult(name = "idTipoZonaT", column = "id_tipo_zona_t"),
        @FieldResult(name = "descripcionZona", column = "descripcion_zona"),
        @FieldResult(name = "numVia", column = "num_via"),
        @FieldResult(name = "idTipoViaT", column = "id_tipo_via_t"),
        @FieldResult(name = "descripcionVia", column = "descripcion_via"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "descripcionProvincia", column = "descripcion_provincia"),
        @FieldResult(name = "descripcionDistrito", column = "descripcion_distrito"),
        @FieldResult(name = "nroMunicipal", column = "nro_municipal"),
        @FieldResult(name = "manzana", column = "manzana"),
        @FieldResult(name = "lote", column = "lote"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "referencia", column = "referencia"),
        @FieldResult(name = "nroDepartamento", column = "nro_departamento")
    })})
public class TableBeanBinding_ClienteDireccion implements Serializable {

    @Id
    private Long idDireccionCliente;
    private Integer numZona;
    private String idTipoZonaT;
    private String descripcionZona;
    private Integer numVia;
    private String idTipoViaT;
    private String descripcionVia;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private String nroMunicipal;
    private String manzana;
    private String lote;
    private String direccion;
    private String referencia;
    private String nroDepartamento;

    public TableBeanBinding_ClienteDireccion() {
    }

    public TableBeanBinding_ClienteDireccion(Long idDireccionCliente, Integer numZona, String idTipoZonaT, String descripcionZona, Integer numVia, String idTipoViaT, String descripcionVia, Integer idProvincia, Integer idDistrito, String descripcionProvincia, String descripcionDistrito, String nroMunicipal, String manzana, String lote, String direccion, String referencia, String departamento) {
        this.idDireccionCliente = idDireccionCliente;
        this.numZona = numZona;
        this.idTipoZonaT = idTipoZonaT;
        this.descripcionZona = descripcionZona;
        this.numVia = numVia;
        this.idTipoViaT = idTipoViaT;
        this.descripcionVia = descripcionVia;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcionProvincia = descripcionProvincia;
        this.descripcionDistrito = descripcionDistrito;
        this.nroMunicipal = nroMunicipal;
        this.manzana = manzana;
        this.lote = lote;
        this.direccion = direccion;
        this.referencia = referencia;
        this.nroDepartamento = departamento;
    }

    public String getNroDepartamento() {
        return nroDepartamento;
    }

    public void setNroDepartamento(String nroDepartamento) {
        this.nroDepartamento = nroDepartamento;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getIdDireccionCliente() {
        return idDireccionCliente;
    }

    public void setIdDireccionCliente(Long idDireccionCliente) {
        this.idDireccionCliente = idDireccionCliente;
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

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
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
}
