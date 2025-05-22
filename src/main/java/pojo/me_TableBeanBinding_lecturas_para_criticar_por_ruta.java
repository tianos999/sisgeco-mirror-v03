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
    @NamedNativeQuery(name = "me_TableBeanBinding_lecturas_para_criticar_por_ruta.get_Lecturas_paraCriticar",
    query = "select * from sp_me_lecturas_para_criticar_por_ruta(?,?,?,?,?,?,?);",
    resultSetMapping = "mappingMedidcionLecturasXCriticar"),
    @NamedNativeQuery(name = "me_TableBeanBinding_lecturas_para_criticar_individual.get_Lecturas_paraCriticarIndividual",
    query = "select * from sp_me_lecturas_para_criticar_por_individual(?,?,?);",
    resultSetMapping = "mappingMedidcionLecturasXCriticar")
})
@SqlResultSetMapping(name = "mappingMedidcionLecturasXCriticar", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_lecturas_para_criticar_por_ruta.class, fields = {
        @FieldResult(name = "num_historico", column = "num_historico"),
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "id_medid", column = "id_medid"),
        @FieldResult(name = "id_medid2", column = "id_medid2"),
        @FieldResult(name = "categoria", column = "categoria"),
        @FieldResult(name = "lectur", column = "lectur"),
        @FieldResult(name = "prom_consu", column = "prom_consu"),
        @FieldResult(name = "id_tipo_lectura", column = "id_tipo_lectura"),
        @FieldResult(name = "flag_gradualidad", column = "flag_gradualidad"),
        @FieldResult(name = "lect_anterior", column = "lect_anterior"),
        @FieldResult(name = "volumen_asignado", column = "volumen_asignado"),
        @FieldResult(name = "ya_sido_criticada", column = "ya_sido_criticada"),
        @FieldResult(name = "id_impedimento", column = "id_impedimento"),
        @FieldResult(name = "id_impedimento_anterior", column = "id_impedimento_anterior"),
        @FieldResult(name = "num_dias", column = "num_dias"),
        @FieldResult(name = "id_tipo_suministro_t", column = "id_tipo_suministro_t"),
        @FieldResult(name = "tiene_unidad_uso_clase_residencial", column = "tiene_unidad_uso_clase_residencial")
    })})
public class me_TableBeanBinding_lecturas_para_criticar_por_ruta implements Serializable {

    @Id
    long num_historico;
    long num_inscrip;
    String id_medid;
    String id_medid2;
    Integer categoria;
    Integer lectur;
    Double prom_consu;
    Integer id_tipo_lectura;
    Boolean flag_gradualidad;
    Integer lect_anterior;
    Integer volumen_asignado;
    Boolean ya_sido_criticada;
    Integer id_impedimento;
    Integer id_impedimento_anterior;
    Integer num_dias;
    String id_tipo_suministro_t;
    Boolean tiene_unidad_uso_clase_residencial;

    public me_TableBeanBinding_lecturas_para_criticar_por_ruta() {
    }

    public me_TableBeanBinding_lecturas_para_criticar_por_ruta(long num_historico, long num_inscrip, String id_medid, String id_medid2, Integer categoria, Integer lectur, Double prom_consu, Integer id_tipo_lectura, Boolean flag_gradualidad, Integer lect_anterior, Integer volumen_asignado, Boolean ya_sido_criticada, Integer id_impedimento, Integer num_dias) {
        this.num_historico = num_historico;
        this.num_inscrip = num_inscrip;
        this.id_medid = id_medid;
        this.id_medid2 = id_medid2;
        this.categoria = categoria;
        this.lectur = lectur;
        this.prom_consu = prom_consu;
        this.id_tipo_lectura = id_tipo_lectura;
        this.flag_gradualidad = flag_gradualidad;
        this.lect_anterior = lect_anterior;
        this.volumen_asignado = volumen_asignado;
        this.ya_sido_criticada = ya_sido_criticada;
        this.id_impedimento = id_impedimento;
        this.num_dias = num_dias;
    }

    public String getId_medid2() {
        return id_medid2;
    }

    public void setId_medid2(String id_medid2) {
        this.id_medid2 = id_medid2;
    }

    public Integer getId_tipo_lectura() {
        return id_tipo_lectura;
    }

    public Integer getNum_dias() {
        return num_dias;
    }

    public void setNum_dias(Integer num_dias) {
        this.num_dias = num_dias;
    }

    public void setId_tipo_lectura(Integer id_tipo_lectura) {
        this.id_tipo_lectura = id_tipo_lectura;
    }

    public Integer getId_impedimento() {
        return id_impedimento;
    }

    public void setId_impedimento(Integer id_impedimento) {
        this.id_impedimento = id_impedimento;
    }

    public Boolean getYa_sido_criticada() {
        return ya_sido_criticada;
    }

    public void setYa_sido_criticada(Boolean ya_sido_criticada) {
        this.ya_sido_criticada = ya_sido_criticada;
    }

    public Integer getVolumen_asignado() {
        return volumen_asignado;
    }

    public void setVolumen_asignado(Integer volumen_asignado) {
        this.volumen_asignado = volumen_asignado;
    }

    public Integer getCategoria() {
        return categoria;
    }

    public void setCategoria(Integer categoria) {
        this.categoria = categoria;
    }

    public Boolean getFlag_gradualidad() {
        return flag_gradualidad;
    }

    public void setFlag_gradualidad(Boolean flag_gradualidad) {
        this.flag_gradualidad = flag_gradualidad;
    }

    public String getId_medid() {
        return id_medid;
    }

    public void setId_medid(String id_medid) {
        this.id_medid = id_medid;
    }

    public Integer getLect_anterior() {
        return lect_anterior;
    }

    public void setLect_anterior(Integer lect_anterior) {
        this.lect_anterior = lect_anterior;
    }

    public Integer getLectur() {
        return lectur;
    }

    public void setLectur(Integer lectur) {
        this.lectur = lectur;
    }

    public long getNum_historico() {
        return num_historico;
    }

    public void setNum_historico(long num_historico) {
        this.num_historico = num_historico;
    }

    public long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public Double getProm_consu() {
        return prom_consu;
    }

    public void setProm_consu(Double prom_consu) {
        this.prom_consu = prom_consu;
    }

    public Integer getId_impedimento_anterior() {
        return id_impedimento_anterior;
    }

    public void setId_impedimento_anterior(Integer id_impedimento_anterior) {
        this.id_impedimento_anterior = id_impedimento_anterior;
    }

    public String getId_tipo_suministro_t() {
        return id_tipo_suministro_t;
    }

    public void setId_tipo_suministro_t(String id_tipo_suministro_t) {
        this.id_tipo_suministro_t = id_tipo_suministro_t;
    }

    public Boolean getTiene_unidad_uso_clase_residencial() {
        return tiene_unidad_uso_clase_residencial;
    }

    public void setTiene_unidad_uso_clase_residencial(Boolean tiene_unidad_uso_clase_residencial) {
        this.tiene_unidad_uso_clase_residencial = tiene_unidad_uso_clase_residencial;
    }
    
    @Override
    public String toString() {
        return "me_TableBeanBinding_lecturas_para_criticar_por_ruta{" + "num_historico=" + num_historico + ", num_inscrip=" + num_inscrip + '}';
    }
}
