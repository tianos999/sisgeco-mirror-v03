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
 * @author USUARIO
 */

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_Predio_lote.getPredios_lote",
        query = "select * from sp_ca_buscarpredio_lote( ?,?,?,?,?);",
        resultSetMapping = "mappingCatastro_Predio_lote")
@SqlResultSetMapping(name = "mappingCatastro_Predio_lote", entities = {
	    @EntityResult(entityClass = ca_TableBeanBinding_Predio_lote.class, fields = {
	        @FieldResult(name = "num_predio", column = "num_predio"),
                @FieldResult(name = "direccion", column = "direccion_predio"),
                @FieldResult(name = "sublote", column = "sublote"),
                @FieldResult(name = "flag", column = "flag")
            }) })
public class ca_TableBeanBinding_Predio_lote implements Serializable {

    @Id
    private int num_predio;
    private String direccion;
    private int sublote;
    private boolean flag;

    public ca_TableBeanBinding_Predio_lote(int num_predio, String direccion, int sublote, boolean flag) {
        this.num_predio = num_predio;
        this.direccion = direccion;
        this.sublote = sublote;
        this.flag = flag;
    }

    public ca_TableBeanBinding_Predio_lote() {
    }
    
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public int getNum_predio() {
        return num_predio;
    }

    public void setNum_predio(int num_predio) {
        this.num_predio = num_predio;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    

}
