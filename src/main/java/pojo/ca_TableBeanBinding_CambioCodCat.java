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
@NamedNativeQuery(name = "ca_TableBeanBinding_CambioCodCat.getCambCodCat",
        query = "select * from sp_ca_rep_cambio_cod_cat(?)",
        resultSetMapping = "mappingCambioCodigCat")
@SqlResultSetMapping(name = "mappingCambioCodigCat", entities = {
	    @EntityResult(entityClass = ca_TableBeanBinding_CambioCodCat.class, fields = {
	        @FieldResult(name = "ant_valor", column = "ant_valor"),
                @FieldResult(name = "nue_valor", column = "nue_valor"),
                @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
                @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "id_medidor", column = "id_medidor")
                
            }) })
public class ca_TableBeanBinding_CambioCodCat implements Serializable {

     @Id
    private int num_inscripcion;
    private String cod_catastral;
    private String ant_valor;
    private String nue_valor;
    private String direccion;
    private String id_medidor;

    public ca_TableBeanBinding_CambioCodCat(int num_inscripcion, String cod_catastral, String ant_valor, String nue_valor, String direccion, String id_medidor) {
        this.num_inscripcion = num_inscripcion;
        this.cod_catastral = cod_catastral;
        this.ant_valor = ant_valor;
        this.nue_valor = nue_valor;
        this.direccion = direccion;
        this.id_medidor = id_medidor;
    }

    public ca_TableBeanBinding_CambioCodCat() {
    }

    public String getAnt_valor() {
        return ant_valor;
    }

    public void setAnt_valor(String ant_valor) {
        this.ant_valor = ant_valor;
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

    public String getNue_valor() {
        return nue_valor;
    }

    public void setNue_valor(String nue_valor) {
        this.nue_valor = nue_valor;
    }

    public int getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(int num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

        

}
