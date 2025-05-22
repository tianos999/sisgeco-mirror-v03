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
@NamedNativeQuery(name = "TableBeanBinding_Precinto.getPrecintosMedidor",
        query = "select * from sp_cmed_getprecintomedidor (?);",
        resultSetMapping = "mapping2")
@SqlResultSetMapping(name = "mapping2", entities = {
	    @EntityResult(entityClass = TableBeanBinding_Precinto.class, fields = {
	        @FieldResult(name = "idPrecinto", column = "preci"),
	        @FieldResult(name = "idMedidor", column = "pidMedi"),
	        @FieldResult(name = "fecha", column = "pfecha"),
                @FieldResult(name = "motivoCambio", column = "pMotivo")
            }) })
public class TableBeanBinding_Precinto implements Serializable{

    public TableBeanBinding_Precinto(){
        
    }
    public TableBeanBinding_Precinto(String idPrecinto, String idMedidor, String fecha, String motivoCambio) {
        this.idPrecinto = idPrecinto;
        this.idMedidor = idMedidor;
        this.fecha = fecha;
        this.motivoCambio = motivoCambio;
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

    public String getIdPrecinto() {
        return idPrecinto;
    }

    public void setIdPrecinto(String idPrecinto) {
        this.idPrecinto = idPrecinto;
    }

    public String getMotivoCambio() {
        return motivoCambio;
    }

    public void setMotivoCambio(String motivoCambio) {
        this.motivoCambio = motivoCambio;
    }


    @Id
    @GeneratedValue
    private String idPrecinto;
    private String idMedidor;
    private String fecha;
    private String motivoCambio;


}
