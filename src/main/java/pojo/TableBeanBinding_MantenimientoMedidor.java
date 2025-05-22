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
@NamedNativeQuery(name = "TableBeanBinding_MantenimientoMedidor.getManteMedidor",
        query = "select * from sp_cmed_getmantenimientomedidor( ?,?);",
        resultSetMapping = "mapping7")
@SqlResultSetMapping(name = "mapping7", entities = {
	    @EntityResult(entityClass = TableBeanBinding_MantenimientoMedidor.class, fields = {
	        @FieldResult(name = "idMantenimiento", column = "idmantenimiento"),
	        @FieldResult(name = "numMovimiento", column = "nummovimiento"),
	        @FieldResult(name = "idMedidor", column = "idmedidor"),
                @FieldResult(name = "idMotivo", column = "idmotivo"),
                @FieldResult(name = "fechaMantenimiento", column = "fecha_mant"),
                @FieldResult(name = "observacion", column = "observacion_mant")
            }) })
public class TableBeanBinding_MantenimientoMedidor implements Serializable{

    public TableBeanBinding_MantenimientoMedidor(){
        
    }
    public TableBeanBinding_MantenimientoMedidor(Integer idMantenimiento, Integer numMovimiento, String idMedidor, String idMotivo, String fechaMantenimiento, String observacion) {
        this.idMantenimiento = idMantenimiento;
        this.numMovimiento = numMovimiento;
        this.idMedidor = idMedidor;
        this.idMotivo = idMotivo;
        this.fechaMantenimiento = fechaMantenimiento;
        this.observacion = observacion;
    }

    public String getFechaMantenimiento() {
        return fechaMantenimiento;
    }

    public void setFechaMantenimiento(String fechaMantenimiento) {
        this.fechaMantenimiento = fechaMantenimiento;
    }

    public Integer getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(Integer idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdMotivo() {
        return idMotivo;
    }

    public void setIdMotivo(String idMotivo) {
        this.idMotivo = idMotivo;
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Id
    @GeneratedValue
    private Integer idMantenimiento;
    private Integer numMovimiento;
    private String idMedidor;
    private String idMotivo;
    private String fechaMantenimiento;
    private String observacion;
}
