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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
//@NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministrosEncontrados",
//query = "select * from sp_mac_buscar_suministros(?,?,?,?)",resultSetMapping = "mappingMac_BuscarSuminis"),
//@NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministros_TipoDocumento",
//query = "select * from sp_cat_buscar_suministros_tipo_documento( ?,?);", resultSetMapping = "mappingCatastro1")
//)
@NamedNativeQueries({
    @NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministrosEncontrados",
    query = "select * from sp_mac_buscar_suministros(?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscarSuminis"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministroTipoDocumento",
    query = "select * from sp_mac_buscar_suministros_tipo_documento(?,?);", resultSetMapping = "mappingMac_BuscarSuminis")
})
@SqlResultSetMapping(name = "mappingMac_BuscarSuminis", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_buscarSuministro_Avanzada.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "tipo_suministro", column = "tipo_suministro"),
        @FieldResult(name = "habilitado", column = "habilitado")
    })})
public class mac_TableBeanBinding_buscarSuministro_Avanzada implements Serializable {

    @Id
    Long num_inscrip;
    String cod_catastral;
    String nombre;
    String direccion;
    private String tipo_suministro;
    Boolean habilitado;
    public mac_TableBeanBinding_buscarSuministro_Avanzada(Long num_inscrip, String cod_catastral, String nombre, String direccion) {
        this.num_inscrip = num_inscrip;
        this.cod_catastral = cod_catastral;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public mac_TableBeanBinding_buscarSuministro_Avanzada() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getTipo_suministro() {
        return tipo_suministro;
    }

    public void setTipo_suministro(String tipo_suministro) {
        this.tipo_suministro = tipo_suministro;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }
    
}
