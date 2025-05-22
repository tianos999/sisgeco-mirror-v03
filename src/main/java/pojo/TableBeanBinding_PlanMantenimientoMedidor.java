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

@Entity
@NamedNativeQuery(name = "TableBeanBinding_PlanMantenimientoMedidor.getPlanMante",
        query = "select * from sp_cmed_getplanesmantenimientomedidor (?);",
        resultSetMapping = "mapping5")
@SqlResultSetMapping(name = "mapping5", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PlanMantenimientoMedidor.class, fields = {
	        @FieldResult(name = "numPlanMantenimiento", column = "pnumPlan"),
	        @FieldResult(name = "idTipoPlanT", column = "pidtipoPlan"),
	        @FieldResult(name = "tipoPlanT", column = "ptipoPlan"),
	        @FieldResult(name = "fecha", column = "pfecha"),
                @FieldResult(name = "cantidad", column = "pcantidad"),
                @FieldResult(name = "idMedidor", column = "pMedi"),
                @FieldResult(name = "numInscrip", column = "pNumInsc"),
                @FieldResult(name = "nombre", column = "pNombre"),
                @FieldResult(name = "ejecutado", column = "pEjecutado")
            }) })
public class TableBeanBinding_PlanMantenimientoMedidor implements Serializable {

    public TableBeanBinding_PlanMantenimientoMedidor(){
        
    }
    public TableBeanBinding_PlanMantenimientoMedidor(Integer numPlanMantenimiento, String idTipoPlanT,String tipoPlanT, String fecha, int cantidad, String idMedidor, String numInscrip, String nombre, boolean ejecutado) {
        this.numPlanMantenimiento = numPlanMantenimiento;
        this.idTipoPlanT = idTipoPlanT;
        this.tipoPlanT = tipoPlanT;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.idMedidor = idMedidor;
        this.numInscrip = numInscrip;
        this.nombre = nombre;
        this.ejecutado = ejecutado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean isEjecutado() {
        return ejecutado;
    }

    public void setEjecutado(boolean ejecutado) {
        this.ejecutado = ejecutado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdTipoPlanT() {
        return idTipoPlanT;
    }

    public void setIdTipoPlanT(String idTipoPlanT) {
        this.idTipoPlanT = idTipoPlanT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(String numInscrip) {
        this.numInscrip = numInscrip;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public String getTipoPlanT() {
        return tipoPlanT;
    }

    public void setTipoPlanT(String tipoPlanT) {
        this.tipoPlanT = tipoPlanT;
    }
    

    @Id
    @GeneratedValue
     private Integer numPlanMantenimiento;
     private String idTipoPlanT;
     private String tipoPlanT;
     private String fecha;
     private int cantidad;
     private String idMedidor;
     private String numInscrip;
     private String nombre;
     private boolean ejecutado;
}
