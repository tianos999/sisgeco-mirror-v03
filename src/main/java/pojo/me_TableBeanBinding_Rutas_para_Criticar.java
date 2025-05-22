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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "me_TableBeanBinding_Rutas_para_Criticar.getRutas_para_Criticar",
    query = "select * from sp_me_rutas_para_criticar(?,?,?,?,?,?);", resultSetMapping = "mappingMedidcionRutasXCriticar"),
    @NamedNativeQuery(name = "me_TableBeanBinding_Rutas_para_Criticar.ConsultarRutasAvanceMedicion",
    query = "select * from sp_me_consultar_rutas_avance_medicion(?,?,?,?,?,?);", resultSetMapping = "mappingMedidcionRutasXCriticar")
})
@SqlResultSetMapping(name = "mappingMedidcionRutasXCriticar", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_Rutas_para_Criticar.class, fields = {
        @FieldResult(name = "num_ruta_lectura", column = "num_ruta_lectura"),
        @FieldResult(name = "id_ruta", column = "id_ruta"),
        @FieldResult(name = "nro_suministros", column = "nro_suministros"),
        @FieldResult(name = "nro_leidos", column = "nro_leidos"),
        @FieldResult(name = "nro_criticados", column = "nro_criticados"),
        @FieldResult(name = "nro_atipicas", column = "nro_atipicas"),
        @FieldResult(name = "nro_aprobados", column = "nro_aprobados")
    })})
public class me_TableBeanBinding_Rutas_para_Criticar implements Serializable {

    @Id
    Integer num_ruta_lectura;
    Integer id_ruta;
    Integer nro_suministros;
    Integer nro_leidos;
    Integer nro_criticados;
    Integer nro_atipicas;
    Integer nro_aprobados;

    public Integer getNro_atipicas() {
        return nro_atipicas;
    }

    public Integer getId_ruta() {
        return id_ruta;
    }

    public void setId_ruta(Integer id_ruta) {
        this.id_ruta = id_ruta;
    }

    public void setNro_atipicas(Integer nro_atipicas) {
        this.nro_atipicas = nro_atipicas;
    }

    public Integer getNro_criticados() {
        return nro_criticados;
    }

    public void setNro_criticados(Integer nro_criticados) {
        this.nro_criticados = nro_criticados;
    }

    public Integer getNro_leidos() {
        return nro_leidos;
    }

    public void setNro_leidos(Integer nro_leidos) {
        this.nro_leidos = nro_leidos;
    }

    public Integer getNum_ruta_lectura() {
        return num_ruta_lectura;
    }

    public void setNum_ruta_lectura(Integer num_ruta_lectura) {
        this.num_ruta_lectura = num_ruta_lectura;
    }

    public Integer getNro_suministros() {
        return nro_suministros;
    }

    public void setNro_suministros(Integer nro_suministros) {
        this.nro_suministros = nro_suministros;
    }

    public me_TableBeanBinding_Rutas_para_Criticar(Integer num_ruta_lectura, Integer nro_suministros, Integer nro_leidos, Integer nro_criticados, Integer nro_atipicas, Integer nro_aprobados) {
        this.num_ruta_lectura = num_ruta_lectura;
        this.nro_suministros = nro_suministros;
        this.nro_leidos = nro_leidos;
        this.nro_criticados = nro_criticados;
        this.nro_atipicas = nro_atipicas;
        this.nro_aprobados = nro_aprobados;
    }

    public Integer getNro_aprobados() {
        return nro_aprobados;
    }

    public void setNro_aprobados(Integer nro_aprobados) {
        this.nro_aprobados = nro_aprobados;
    }

    public me_TableBeanBinding_Rutas_para_Criticar() {
    }
}
