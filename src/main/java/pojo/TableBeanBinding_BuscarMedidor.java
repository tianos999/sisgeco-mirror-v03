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
@NamedNativeQuery(name = "TableBeanBinding_BuscarMedidor.spBuscarMedidor",
        query = "select * from sp_cmed_buscar_medidor_x_id( ?);",
        resultSetMapping = "mapping6")
@SqlResultSetMapping(name = "mapping6", entities = {
	    @EntityResult(entityClass = TableBeanBinding_BuscarMedidor.class, fields = {
	        @FieldResult(name = "medidor", column = "idmedidor"),
	        @FieldResult(name = "region", column = "provincia"),
	        @FieldResult(name = "zona", column = "distrito"),
                @FieldResult(name = "numInscrip", column = "numinscri"),
                @FieldResult(name = "nombre", column = "nombre"),
                @FieldResult(name = "fechaInstalacion", column = "fecha_ins"),
                @FieldResult(name = "fechaRegistro", column = "fecha"),
                @FieldResult(name = "operador", column = "operador")
            }) })
public class TableBeanBinding_BuscarMedidor implements Serializable {
    @Id
    @GeneratedValue
    private String medidor;
    private Integer region;
    private Integer  zona;
    private Integer  numInscrip;
    private String  nombre;
    private String fechaInstalacion;
    private String fechaRegistro;
    private String operador;

    public TableBeanBinding_BuscarMedidor(){
        
    }
    public TableBeanBinding_BuscarMedidor(String medidor, Integer region, Integer zona, Integer numInscrip, String nombre, String fechaInstalacion, String fechaRegistro, String operador) {
        this.medidor = medidor;
        this.region = region;
        this.zona = zona;
        this.numInscrip = numInscrip;
        this.nombre = nombre;
        this.fechaInstalacion = fechaInstalacion;
        this.fechaRegistro = fechaRegistro;
        this.operador = operador;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(Integer numInscrip) {
        this.numInscrip = numInscrip;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public int getRegion() {
        return region;
    }

    public void setRegion(Integer region) {
        this.region = region;
    }

    public int getZona() {
        return zona;
    }

    public void setZona(Integer zona) {
        this.zona = zona;
    }
}
