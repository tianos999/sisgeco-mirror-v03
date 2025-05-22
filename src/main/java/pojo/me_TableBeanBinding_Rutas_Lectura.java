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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_Rutas_Lectura.getRutasLecturaAvanceMedicion",
        query = "select * from sp_me_rutas_lecturas_avance_medicion(?,?,?,?,?,?,?);",
        resultSetMapping = "mappingTableBeanBinding_Rutas_Lectura")
@SqlResultSetMapping(name = "mappingTableBeanBinding_Rutas_Lectura", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_Rutas_Lectura.class, fields = {
        @FieldResult(name = "numRutaLectura", column = "num_ruta_lectura"),
        @FieldResult(name = "idRuta", column = "id_ruta"),
        @FieldResult(name = "nombreRuta", column = "nombre_ruta"),
        @FieldResult(name = "nroSuministrosRuta", column = "nro_suministros_ruta"),
        @FieldResult(name = "nroSuministrosLeidosRuta", column = "nro_suministros_leidos_ruta"),
        @FieldResult(name = "nroSuministrosCriticadosRuta", column = "nro_suministros_criticados_ruta"),
        @FieldResult(name = "nroSuministrosAtipicosRuta", column = "nro_suministros_atipicas_ruta"),
        @FieldResult(name = "nroSuministrosAprobadosRuta", column = "nro_suministros_aprobados_ruta")
    })})
public class me_TableBeanBinding_Rutas_Lectura implements Serializable{
    @Id
    Integer numRutaLectura;
    Integer idRuta;
    String nombreRuta;
    Integer nroSuministrosRuta;
    Integer nroSuministrosLeidosRuta;
    Integer nroSuministrosCriticadosRuta;
    Integer nroSuministrosAtipicosRuta;
    Integer nroSuministrosAprobadosRuta;

    public Integer getNumRutaLectura() {
        return numRutaLectura;
    }

    public void setNumRutaLectura(Integer numRutaLectura) {
        this.numRutaLectura = numRutaLectura;
    }

    public Integer getIdRuta() {
        return idRuta;
    }

    public void setIdRuta(Integer idRuta) {
        this.idRuta = idRuta;
    }

    public String getNombreRuta() {
        return nombreRuta;
    }

    public void setNombreRuta(String nombreRuta) {
        this.nombreRuta = nombreRuta;
    }

    public Integer getNroSuministrosRuta() {
        return nroSuministrosRuta;
    }

    public void setNroSuministrosRuta(Integer nroSuministrosRuta) {
        this.nroSuministrosRuta = nroSuministrosRuta;
    }

    public Integer getNroSuministrosLeidosRuta() {
        return nroSuministrosLeidosRuta;
    }

    public void setNroSuministrosLeidosRuta(Integer nroSuministrosLeidosRuta) {
        this.nroSuministrosLeidosRuta = nroSuministrosLeidosRuta;
    }

    public Integer getNroSuministrosCriticadosRuta() {
        return nroSuministrosCriticadosRuta;
    }

    public void setNroSuministrosCriticadosRuta(Integer nroSuministrosCriticadosRuta) {
        this.nroSuministrosCriticadosRuta = nroSuministrosCriticadosRuta;
    }

    public Integer getNroSuministrosAtipicosRuta() {
        return nroSuministrosAtipicosRuta;
    }

    public void setNroSuministrosAtipicosRuta(Integer nroSuministrosAtipicosRuta) {
        this.nroSuministrosAtipicosRuta = nroSuministrosAtipicosRuta;
    }

    public Integer getNroSuministrosAprobadosRuta() {
        return nroSuministrosAprobadosRuta;
    }

    public void setNroSuministrosAprobadosRuta(Integer nroSuministrosAprobadosRuta) {
        this.nroSuministrosAprobadosRuta = nroSuministrosAprobadosRuta;
    }
    
}
