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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author jacosta
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_SuministrosSinSecuenciaReparto.getSuminSinSecReparto",
        query = "select * from sp_fa_suministros_sinSecuencia_reparto(?,?,?);",
        resultSetMapping = "mappingMedidcionSumin_SinReparto")
@SqlResultSetMapping(name = "mappingMedidcionSumin_SinReparto", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_SuministrosSinSecuenciaReparto.class, fields = {
	        @FieldResult(name = "num_inscripcion", column = "num_inscrip"),
                @FieldResult(name = "cod_catastral", column = "cod_catastral"),
                @FieldResult(name = "direccion", column = "direccion")
                
            }) })
public class me_TableBeanBinding_SuministrosSinSecuenciaReparto implements Serializable{

    @Id
    private Long num_inscripcion;
    private String cod_catastral;
    private String direccion;
    
    public me_TableBeanBinding_SuministrosSinSecuenciaReparto() {
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }        
}
