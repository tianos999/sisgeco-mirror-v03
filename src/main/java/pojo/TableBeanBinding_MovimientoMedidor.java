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
@NamedNativeQuery(name = "TableBeanBinding_MovimientoMedidor.getMovimiento",
        query = "select * from sp_cmed_getmovimientosmedidor (?);",
        resultSetMapping = "mapping4")
@SqlResultSetMapping(name = "mapping4", entities = {
	    @EntityResult(entityClass = TableBeanBinding_MovimientoMedidor.class, fields = {
	        @FieldResult(name = "numMovimiento", column = "pnumMovi"),
	        @FieldResult(name = "idMedidor", column = "pCodMedi"),
	        @FieldResult(name = "idTipoMovimiento", column = "pidmovi"),
                @FieldResult(name = "fecha", column = "pfecha"),
                @FieldResult(name = "idMotivo", column = "pMoti"),
                @FieldResult(name = "proyecto", column = "pProyect"),
                @FieldResult(name = "descartado", column = "pdescartado"),
                @FieldResult(name = "descTipoMovimiento", column = "pMovi")
            }) })
public class TableBeanBinding_MovimientoMedidor implements Serializable{
    
    @Id
    @GeneratedValue
    private int numMovimiento;
    private String idMedidor;
    private String idTipoMovimiento;
    private String fecha;
    private String idMotivo;
    private String proyecto;    
    private Boolean descartado;
    private String descTipoMovimiento;

    public TableBeanBinding_MovimientoMedidor(){

    }
    public TableBeanBinding_MovimientoMedidor(int numMovimiento, String idMedidor, String idTipoMovimiento, String fecha, String idMotivo, String proyecto,Boolean descartado) {
        this.numMovimiento = numMovimiento;
        this.idMedidor = idMedidor;
        this.idTipoMovimiento = idTipoMovimiento;
        this.fecha = fecha;
        this.idMotivo = idMotivo;
        this.proyecto = proyecto;
        this.descartado = descartado;
    }

    public TableBeanBinding_MovimientoMedidor(int numMovimiento, String idMedidor, String idTipoMovimiento, String fecha, String idMotivo, String proyecto, Boolean descartado, String descTipoMovimiento) {
        this.numMovimiento = numMovimiento;
        this.idMedidor = idMedidor;
        this.idTipoMovimiento = idTipoMovimiento;
        this.fecha = fecha;
        this.idMotivo = idMotivo;
        this.proyecto = proyecto;
        this.descartado = descartado;
        this.descTipoMovimiento = descTipoMovimiento;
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

    public String getIdMotivo() {
        return idMotivo;
    }

    public void setIdMotivo(String idMotivo) {
        this.idMotivo = idMotivo;
    }

    public String getIdTipoMovimiento() {
        return idTipoMovimiento;
    }

    public void setIdTipoMovimiento(String idTipoMovimiento) {
        this.idTipoMovimiento = idTipoMovimiento;
    }

    public int getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(int numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }

    public Boolean getDescartado() {
        return descartado;
    }

    public void setDescartado(Boolean descartado) {
        this.descartado = descartado;
    }

    public String getDescTipoMovimiento() {
        return descTipoMovimiento;
    }

    public void setDescTipoMovimiento(String descTipoMovimiento) {
        this.descTipoMovimiento = descTipoMovimiento;
    }

    public TableBeanBinding_MovimientoMedidor(int numMovimiento, String idMedidor, String idTipoMovimiento, String fecha, String idMotivo, String proyecto) {
        this.numMovimiento = numMovimiento;
        this.idMedidor = idMedidor;
        this.idTipoMovimiento = idTipoMovimiento;
        this.fecha = fecha;
        this.idMotivo = idMotivo;
        this.proyecto = proyecto;
    }      
}
