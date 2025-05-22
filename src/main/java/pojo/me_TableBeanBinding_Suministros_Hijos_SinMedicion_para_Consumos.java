/*/*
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
    @NamedNativeQuery(name = "me_TableBeanBinding_Suministros_HIjos_Sin_Medicion_para_Consumos.getDataSuministrosConsumosHijos",
    query = "select * from f_med_gen_consumos_unidad_hijos_sin_medicion(?,?,?)",
    resultSetMapping = "mappingSuministrosHijosSinMedicionParaConsumos"),
    @NamedNativeQuery(name = "me_TableBeanBinding_Suministros_HIjos_Sin_Medicion_para_Consumos.getSuministrosHijosUnidadUsoSinMedicion",
    query = "select * from sp_med_obtener_suministros_unidad_uso_hijos_sin_medicion(?,?,?)",
    resultSetMapping = "mappingSuministrosHijosSinMedicionParaConsumos")
})
@SqlResultSetMapping(name = "mappingSuministrosHijosSinMedicionParaConsumos", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "cant_hijos", column = "cant_hijos"),
        @FieldResult(name = "num_unidad", column = "num_unidad"),
        @FieldResult(name = "prorrateo", column = "prorrateo"),
        @FieldResult(name = "id_categoria", column = "id_categoria")
    })})
public class me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos implements Serializable {

    Long num_inscrip;
    Integer cant_hijos;
    @Id
    Long num_unidad;
    Double prorrateo;
    Integer id_categoria;

    public Integer getCant_hijos() {
        return cant_hijos;
    }

    public void setCant_hijos(Integer cant_hijos) {
        this.cant_hijos = cant_hijos;
    }

    public Integer getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(Integer id_categoria) {
        this.id_categoria = id_categoria;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public Long getNum_unidad() {
        return num_unidad;
    }

    public void setNum_unidad(Long num_unidad) {
        this.num_unidad = num_unidad;
    }

    public Double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(Double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos(Long num_inscrip, Integer cant_hijos, Long num_unidad, Double prorrateo) {
        this.num_inscrip = num_inscrip;
        this.cant_hijos = cant_hijos;
        this.num_unidad = num_unidad;
        this.prorrateo = prorrateo;
    }

    public me_TableBeanBinding_Suministros_Hijos_SinMedicion_para_Consumos() {
    }
}
