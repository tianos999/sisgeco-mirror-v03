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
@NamedNativeQuery(name = "TableBeanBinding_ConveniosAnular.getConveniosAnularAutomatico",
query = "select * from sp_mac_getconvenios_anular_automatico (?, ?, ?, ?, ?, ?) ;",
resultSetMapping = "mappingTableBeanBinding_ConveniosAnular")
@SqlResultSetMapping(name = "mappingTableBeanBinding_ConveniosAnular", entities = {
    @EntityResult(entityClass = TableBeanBinding_ConveniosAnular.class, fields = {
        @FieldResult(name = "num_inscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "cod_catastral", column = "v_cod_catastral"),
        @FieldResult(name = "nom_completo", column = "v_nombreUsuario"),
        @FieldResult(name = "direccion", column = "v_direccion_suministro"),
        @FieldResult(name = "id_cor_convenio", column = "v_id_convenio"),
        @FieldResult(name = "tipo_convenio", column = "v_tipo_convenio")
    })})
public class TableBeanBinding_ConveniosAnular implements Serializable{

    public TableBeanBinding_ConveniosAnular() {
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

    public Long getId_cor_convenio() {
        return id_cor_convenio;
    }

    public void setId_cor_convenio(Long id_cor_convenio) {
        this.id_cor_convenio = id_cor_convenio;
    }

    public String getNom_completo() {
        return nom_completo;
    }

    public void setNom_completo(String nom_completo) {
        this.nom_completo = nom_completo;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getTipo_convenio() {
        return tipo_convenio;
    }

    public void setTipo_convenio(String tipo_convenio) {
        this.tipo_convenio = tipo_convenio;
    }
    
    @Id
    private Long num_inscripcion;
    private String cod_catastral;
    private String nom_completo;
    private String direccion;
    private Long id_cor_convenio;
    private String tipo_convenio;
}
