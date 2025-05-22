/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_LugarContrastacion.getLugarContra",
        query = "select * from sp_cmed_getLugarContrastacion (?);",
        resultSetMapping = "mapping13")
@SqlResultSetMapping(name = "mapping13", entities = {
	    @EntityResult(entityClass = TableBeanBinding_LugarContrastacion.class, fields = {
	        @FieldResult(name = "cod_Lugar", column = "pcodlugar"),
	        @FieldResult(name = "direccion", column = "pdireccion"),
	        @FieldResult(name = "descripcion", column = "pdescripcion"),
                @FieldResult(name = "certificador", column = "pcertificador"),
                @FieldResult(name = "fecha", column = "pfecha")
            }) })
public class TableBeanBinding_LugarContrastacion implements Serializable{

    public TableBeanBinding_LugarContrastacion(){
        
    }
    public TableBeanBinding_LugarContrastacion(String cod_Lugar, String direccion, String descripcion, String certificador, String fecha) {
        this.cod_Lugar = cod_Lugar;
        this.direccion = direccion;
        this.descripcion = descripcion;
        this.certificador = certificador;
        this.fecha = fecha;
    }

    public String getCertificador() {
        return certificador;
    }

    public void setCertificador(String certificador) {
        this.certificador = certificador;
    }

    public String getCod_Lugar() {
        return cod_Lugar;
    }

    public void setCod_Lugar(String cod_Lugar) {
        this.cod_Lugar = cod_Lugar;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Id
    @GeneratedValue
    private String cod_Lugar;
    private String direccion;
    private String descripcion;
    private String certificador;
    private String fecha;
}
