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

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQueries({
@NamedNativeQuery(name = "TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi1",
        query = "select * from sp_cmed_obtenerplanmantenimiento( ?,?,?);",resultSetMapping = "mapping10"),
@NamedNativeQuery(name = "TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi2",
        query = "select * from sp_cmed_obtenerplanmantenimiento_region_zona( ?,?,?,?,?);",
        resultSetMapping = "mapping10"),
@NamedNativeQuery(name = "TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi3",
        query = "select * from sp_cmed_getplanmantenimientopreventivo();",
        resultSetMapping = "mapping10"),
@NamedNativeQuery(name = "TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi4",
        query = "select * from sp_cmed_getplanmantenimientocorrectivo();",
        resultSetMapping = "mapping10"),
@NamedNativeQuery(name = "TableBeanBinding_CabPlanMantenimiento.getPlanMantenimSinEjecutarXMedidor",
        query = "select * from sp_cmed_obtenerplanmantenimientosinejecutarpormedidor(?);",
        resultSetMapping = "mapping10")
})
@SqlResultSetMapping(name = "mapping10", entities = {
	    @EntityResult(entityClass = TableBeanBinding_CabPlanMantenimiento.class, fields = {
	        @FieldResult(name = "numPlanMantenimiento", column = "num_plan_mantenimiento"),
	        @FieldResult(name = "idTipoPlanT", column = "id_tipo_plan_t"),
	        @FieldResult(name = "fecha", column = "fec_generacion"),
                @FieldResult(name = "cantidad", column = "cantidad")
            }) })
public class TableBeanBinding_CabPlanMantenimiento implements Serializable {

    public TableBeanBinding_CabPlanMantenimiento(){
        
    }
    public TableBeanBinding_CabPlanMantenimiento(Integer numPlanMantenimiento, String idTipoPlanT, String fecha, Integer cantidad) {
        this.numPlanMantenimiento = numPlanMantenimiento;
        this.idTipoPlanT = idTipoPlanT;
        this.fecha = fecha;
        this.cantidad = cantidad;
    }

    
    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdTipoPlanT() {
        return idTipoPlanT;
    }

    public void setIdTipoPlanT(String idTipoPlanT) {
        this.idTipoPlanT = idTipoPlanT;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }
    
     @Id
     private Integer numPlanMantenimiento;
     private String idTipoPlanT;
     private String fecha;          
     private Integer cantidad;
}
