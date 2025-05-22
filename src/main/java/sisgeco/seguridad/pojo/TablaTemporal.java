/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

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
