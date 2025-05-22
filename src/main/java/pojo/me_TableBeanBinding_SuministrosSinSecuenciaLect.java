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

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_SuministrosSinSecuenciaLect.getSuminSinSecLect",
        query = "select * from sp_me_suministros_sinSecuencia_lectura(?,?,?);",
        resultSetMapping = "mappingMedidcionSumin_SinSec")
@SqlResultSetMapping(name = "mappingMedidcionSumin_SinSec", entities = {
	    @EntityResult(entityClass = me_TableBeanBinding_SuministrosSinSecuenciaLect.class, fields = {
	        @FieldResult(name = "num_inscripcion", column = "num_inscrip"),
                @FieldResult(name = "cod_catastral", column = "cod_catastral"),
                @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "id_medidor", column = "id_medi")
                
            }) })
public class me_TableBeanBinding_SuministrosSinSecuenciaLect implements Serializable {
    @Id
    private Long num_inscripcion;
    private String cod_catastral;
    private String direccion;
    private String id_medidor;

    public me_TableBeanBinding_SuministrosSinSecuenciaLect() {
    }

    public me_TableBeanBinding_SuministrosSinSecuenciaLect(Long num_inscripcion, String cod_catastral, String direccion, String id_medidor) {
        this.num_inscripcion = num_inscripcion;
        this.cod_catastral = cod_catastral;
        this.direccion = direccion;
        this.id_medidor = id_medidor;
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

    public String getId_medidor() {
        return id_medidor;
    }

    public void setId_medidor(String id_medidor) {
        this.id_medidor = id_medidor;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    

}
