/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TablaTemporal.CreaTablaTemp",
        query = "select * from creaTabla( ?,?,?);",
        resultSetMapping = "mappingCreaTabla")
@SqlResultSetMapping(name = "mappingCreaTabla", entities = {
	    @EntityResult(entityClass = TablaTemporal.class, fields = {
	        @FieldResult(name = "confirma", column = "confirma")	        
            }) })
public class TablaTemporal implements Serializable{

    public TablaTemporal() {
    }

    public Integer getConfirma() {
        return confirma;
    }

    public void setConfirma(Integer confirma) {
        this.confirma = confirma;
    }
    @Id
    @GeneratedValue
    private Integer confirma;
}
