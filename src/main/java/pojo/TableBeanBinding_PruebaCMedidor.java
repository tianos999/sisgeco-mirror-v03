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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
@NamedNativeQuery(name = "TableBeanBinding_PruebaCMedidor.getPrueContras",
        query = "select * from spGetPruebasContrastacionMedidor( ?);",resultSetMapping = "mapping3"),
@NamedNativeQuery(name = "TableBeanBinding_PruebaCMedidor.getPrueContras2",
        query = "select * from spGetPruebasContrastacionMovMedidor(?);",
        resultSetMapping = "mapping3")})
@SqlResultSetMapping(name = "mapping3", entities = {
	    @EntityResult(entityClass = TableBeanBinding_PruebaCMedidor.class, fields = {
	        @FieldResult(name = "numPrueba", column = "numPrueba"),
	        @FieldResult(name = "idTipoPruebaT", column = "pidTipoPruebaT"),
                @FieldResult(name = "flagSegundaPrueba", column = "pesegundaprueba"),
	        @FieldResult(name = "idResultadoT", column = "pidResultadoT"),
                @FieldResult(name = "idEstadoT", column = "pidEstadoT"),
                @FieldResult(name = "idOperador", column = "pidOperador"),
                @FieldResult(name = "flagManipulado", column = "pflagManipulado"),
                @FieldResult(name = "fecha", column = "fechita")
            }) })
public class TableBeanBinding_PruebaCMedidor implements Serializable{

    public TableBeanBinding_PruebaCMedidor(){
        
    }

    public TableBeanBinding_PruebaCMedidor(int numPrueba, String idTipoPruebaT, String idResultadoT, String idEstadoT, String idOperador, Boolean flagManipulado, String fecha, Boolean flagSegundaPrueba) {
        this.numPrueba = numPrueba;
        this.idTipoPruebaT = idTipoPruebaT;
        this.idResultadoT = idResultadoT;
        this.idEstadoT = idEstadoT;
        this.idOperador = idOperador;
        this.flagManipulado = flagManipulado;
        this.fecha = fecha;
        this.flagSegundaPrueba = flagSegundaPrueba;
    }
    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Boolean getFlagManipulado() {
        return flagManipulado;
    }

    public void setFlagManipulado(Boolean flagManipulado) {
        this.flagManipulado = flagManipulado;
    }

    public String getIdEstadoT() {
        return idEstadoT;
    }

    public void setIdEstadoT(String idEstadoT) {
        this.idEstadoT = idEstadoT;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public String getIdTipoPruebaT() {
        return idTipoPruebaT;
    }

    public void setIdTipoPruebaT(String idTipoPruebaT) {
        this.idTipoPruebaT = idTipoPruebaT;
    }

    public int getNumPrueba() {
        return numPrueba;
    }

    public void setNumPrueba(int numPrueba) {
        this.numPrueba = numPrueba;
    }

    public Boolean getFlagSegundaPrueba() {
        return flagSegundaPrueba;
    }

    public void setFlagSegundaPrueba(Boolean flagSegundaPrueba) {
        this.flagSegundaPrueba = flagSegundaPrueba;
    }
    
    
    @Id
    @GeneratedValue
    private int numPrueba;
    private String idTipoPruebaT;
    private String idResultadoT;
    private String idEstadoT;
    private String idOperador;
    private Boolean flagManipulado;
    private String fecha;
    private Boolean flagSegundaPrueba;
}
