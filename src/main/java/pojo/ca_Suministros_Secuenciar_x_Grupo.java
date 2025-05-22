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
 * @author l
 */
@Entity
@NamedNativeQuery(name = "ca_Suministros_Secuenciar_x_Grupo.getdatosSuministro",
query = "select * from sp_ca_buscarsuministros_Secuenciar_x_grupo(?) ",
resultSetMapping = "mappingdatosSuministro")
@SqlResultSetMapping(name = "mappingdatosSuministro", entities = {
    @EntityResult(entityClass = ca_Suministros_Secuenciar_x_Grupo.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "cod_catastral", column = "cod_catastral"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "num_ruta", column = "num_ruta"),
        @FieldResult(name = "num_secuencia", column = "num_secuencia"),
        @FieldResult(name = "tipoSuministro", column = "tipo_suministro"),
        @FieldResult(name = "estadoSuministro", column = "estado_suministro")
    })})
public class ca_Suministros_Secuenciar_x_Grupo implements Serializable {

    @Id
    String num_inscrip;
    String cod_catastral;
    String nombre;
    String direccion;
    Integer num_ruta;
    Integer num_secuencia;
    String tipoSuministro;
    Boolean estadoSuministro;

    public ca_Suministros_Secuenciar_x_Grupo() {
    }

    public ca_Suministros_Secuenciar_x_Grupo(String num_inscrip, String cod_catastral, String nombre, String direccion, Integer num_ruta, Integer num_secuencia) {
        this.num_inscrip = num_inscrip;
        this.cod_catastral = cod_catastral;
        this.nombre = nombre;
        this.direccion = direccion;
        this.num_ruta = num_ruta;
        this.num_secuencia = num_secuencia;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(String num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public Integer getNum_ruta() {
        return num_ruta;
    }

    public void setNum_ruta(Integer num_ruta) {
        this.num_ruta = num_ruta;
    }

    public Integer getNum_secuencia() {
        return num_secuencia;
    }

    public void setNum_secuencia(Integer num_secuencia) {
        this.num_secuencia = num_secuencia;
    }

    public Boolean getEstadoSuministro() {
        return estadoSuministro;
    }

    public void setEstadoSuministro(Boolean estadoSuministro) {
        this.estadoSuministro = estadoSuministro;
    }

    public String getTipoSuministro() {
        return tipoSuministro;
    }

    public void setTipoSuministro(String tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }
    
}
