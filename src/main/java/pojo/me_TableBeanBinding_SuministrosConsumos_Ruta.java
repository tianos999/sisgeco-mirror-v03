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
@NamedNativeQuery(name = "me_TableBeanBinding_SuministrosConsumos_Ruta.getSuminConsumRuta",
query = "select * from sp_me_suministros_consumo_ruta(?,?,?,?,?,?,?)",
resultSetMapping = "mappingMedidcionSumin_ConsumRut")
@SqlResultSetMapping(name = "mappingMedidcionSumin_ConsumRut", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_SuministrosConsumos_Ruta.class, fields = {
        @FieldResult(name = "num_ruta", column = "num_ruta"),
        @FieldResult(name = "num_secuencia", column = "num_secuencia"),
        @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "num_unidad", column = "num_unidad"),
        @FieldResult(name = "consumo", column = "consumo"),
        @FieldResult(name = "origen", column = "origen")
    })})
public class me_TableBeanBinding_SuministrosConsumos_Ruta implements Serializable {

    // 
    
    Integer num_ruta;
    Integer num_secuencia;
    Long num_inscripcion;
    String nombre;
    String direccion;
    @Id
    Long num_unidad;
    Integer consumo;
    String origen;

    public me_TableBeanBinding_SuministrosConsumos_Ruta() {
    }

    public me_TableBeanBinding_SuministrosConsumos_Ruta(Integer num_ruta, Integer num_secuencia, Long num_inscripcion, String nombre, String direccion, Long num_unidad, Integer consumo, String origen) {
        this.num_ruta = num_ruta;
        this.num_secuencia = num_secuencia;
        this.num_inscripcion = num_inscripcion;
        this.nombre = nombre;
        this.direccion = direccion;
        this.num_unidad = num_unidad;
        this.consumo = consumo;
        this.origen = origen;
    }

    public Integer getConsumo() {
        return consumo;
    }

    public void setConsumo(Integer consumo) {
        this.consumo = consumo;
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

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Integer getNum_ruta() {
        return num_ruta;
    }

    public void setNum_ruta(Integer num_ruta) {
        this.num_ruta = num_ruta;
    }

    public Integer getNum_secuencia() {
        return num_secuencia;
    }

    public void setNum_secuencia(Integer num_secuencia) {
        this.num_secuencia = num_secuencia;
    }

    public Long getNum_unidad() {
        return num_unidad;
    }

    public void setNum_unidad(Long num_unidad) {
        this.num_unidad = num_unidad;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }
}
