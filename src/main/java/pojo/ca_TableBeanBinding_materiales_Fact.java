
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
@NamedNativeQuery(name = "ca_TableBeanBinding_materiales_Fact.getdatosMateriales_Fact",
query = "select * from sp_mac_materiales_fact(?) ",
resultSetMapping = "mappingdatosMateriales_Fact")
@SqlResultSetMapping(name = "mappingdatosMateriales_Fact", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_materiales_Fact.class, fields = {
        @FieldResult(name = "tipoConexion", column = "tipo_conex"),
        @FieldResult(name = "nombreMaterial", column = "nombre_mater"),
        @FieldResult(name = "cantidad", column = "cantidad"),
        @FieldResult(name = "diametro", column = "diametro"),
        @FieldResult(name = "tipoMaterial", column = "tipo_mat"),
        @FieldResult(name = "id", column = "id")
    })})
public class ca_TableBeanBinding_materiales_Fact implements Serializable {

    @Id
    @GeneratedValue
    String id;
    String tipoConexion;
    String nombreMaterial;
    String diametro;
    String tipoMaterial;
    double cantidad;

    public ca_TableBeanBinding_materiales_Fact() {
    }

    public ca_TableBeanBinding_materiales_Fact(String id,String tipoConexion, String nombreMaterial, String diametro, String tipoMaterial, double cantidad) {
        this.id =id;
        this.tipoConexion = tipoConexion;
        this.nombreMaterial = nombreMaterial;
        this.diametro = diametro;
        this.tipoMaterial = tipoMaterial;
        this.cantidad = cantidad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getNombreMaterial() {
        return nombreMaterial;
    }

    public void setNombreMaterial(String nombreMaterial) {
        this.nombreMaterial = nombreMaterial;
    }

    public String getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(String tipoConexion) {
        this.tipoConexion = tipoConexion;
    }

    public String getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(String tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }
}
