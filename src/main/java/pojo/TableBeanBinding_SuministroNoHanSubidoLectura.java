/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLectura",
            query = "select * from sp_me_consultar_suministros_no_le_han_subido_lectura(?,?,?,?,?);",
            resultSetMapping = "mappingSuministroNoHanSubidoLectura"),
    @NamedNativeQuery(name = "TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLecturaBySector",
            query = "select * from sp_me_consultar_suministros_no_le_han_subido_lectura(?,?,?,?,?,?);",
            resultSetMapping = "mappingSuministroNoHanSubidoLectura")
})
@SqlResultSetMapping(name = "mappingSuministroNoHanSubidoLectura", entities = {
	    @EntityResult(entityClass = TableBeanBinding_SuministroNoHanSubidoLectura.class, fields = {
	        @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
	        @FieldResult(name = "descripcionProvincia", column = "v_provincia"),
	        @FieldResult(name = "descripcionDistrito", column = "v_distrito"),
                @FieldResult(name = "sector", column = "v_sector_comercial"),
                @FieldResult(name = "id_ruta", column = "v_ruta_lectura"),
                @FieldResult(name = "descripcionRuta", column = "v_descripcion_ruta"),
                @FieldResult(name = "id_ciclo", column = "v_ciclo")
            }) })
public class TableBeanBinding_SuministroNoHanSubidoLectura implements Serializable{
    
    @Id
    private long numInscripcion;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private Integer sector;
    private Integer id_ruta;
    private String descripcionRuta;
    private Integer id_ciclo;

    public TableBeanBinding_SuministroNoHanSubidoLectura() {
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }

    public Integer getId_ruta() {
        return id_ruta;
    }

    public void setId_ruta(Integer id_ruta) {
        this.id_ruta = id_ruta;
    }

    public String getDescripcionRuta() {
        return descripcionRuta;
    }

    public void setDescripcionRuta(String descripcionRuta) {
        this.descripcionRuta = descripcionRuta;
    }

    public Integer getId_ciclo() {
        return id_ciclo;
    }

    public void setId_ciclo(Integer id_ciclo) {
        this.id_ciclo = id_ciclo;
    }
    
    
}
