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
@NamedNativeQuery(name = "me_TableBeanBinding_ConsultarConsumos.getConsumos",
query = "select * from sp_med_consultar_consumos(?,?,?,?,?,?);",
resultSetMapping = "mappingMedidcionConsultarConsumos")
@SqlResultSetMapping(name = "mappingMedidcionConsultarConsumos", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_ConsultarConsumos.class, fields = {
        @FieldResult(name = "num_inscrip", column = "num_inscrip"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "volumen", column = "volumen"),
        @FieldResult(name = "consumo", column = "consumo"),
        @FieldResult(name = "consumo_desague", column = "consumo_desague"),
        @FieldResult(name = "consumo_diferencial", column = "consumo_diferencial"),
        @FieldResult(name = "servicio_contratado", column = "servicio_contratado"),
        @FieldResult(name = "servicio_generado", column = "servicio_generado"),
        @FieldResult(name = "lectura", column = "lectura"),
        @FieldResult(name = "lectura_anterior", column = "lectura_anterior"),
        @FieldResult(name = "tipo_lectura", column = "tipo_lectura"),
        @FieldResult(name = "origen_consumo", column = "origen_consumo"),
        @FieldResult(name = "tipo_sumin", column = "tipo_sumin")
    })})
public class me_TableBeanBinding_ConsultarConsumos implements Serializable {

    @Id
    Long num_inscrip;
    String nombre;
    Double volumen;
    Long consumo;
    Long consumo_desague;
    Long consumo_diferencial;
    String servicio_contratado;
    String servicio_generado;
    Integer lectura;
    Integer lectura_anterior;
    String tipo_lectura;
    String origen_consumo;
    String tipo_sumin;

    public String getTipo_lectura() {
        return tipo_lectura;
    }

    public void setTipo_lectura(String tipo_lectura) {
        this.tipo_lectura = tipo_lectura;
    }

    public me_TableBeanBinding_ConsultarConsumos(Long num_inscrip, String nombre, Double volumen, Long consumo, Long consumo_desague, String servicio_contratado, String servicio_generado, Integer lectura, Integer lectura_anterior, String tipo_lectura, String origen_consumo) {
        this.num_inscrip = num_inscrip;
        this.nombre = nombre;
        this.volumen = volumen;
        this.consumo = consumo;
        this.consumo_desague = consumo_desague;
        this.servicio_contratado = servicio_contratado;
        this.servicio_generado = servicio_generado;
        this.lectura = lectura;
        this.lectura_anterior = lectura_anterior;
        this.tipo_lectura = tipo_lectura;
        this.origen_consumo = origen_consumo;
    }

    public String getTipo_sumin() {
        return tipo_sumin;
    }

    public void setTipo_sumin(String tipo_sumin) {
        this.tipo_sumin = tipo_sumin;
    }

    public Long getConsumo_diferencial() {
        return consumo_diferencial;
    }

    public void setConsumo_diferencial(Long consumo_diferencial) {
        this.consumo_diferencial = consumo_diferencial;
    }

    public Long getConsumo_desague() {
        return consumo_desague;
    }

    public void setConsumo_desague(Long consumo_desague) {
        this.consumo_desague = consumo_desague;
    }

    public String getServicio_contratado() {
        return servicio_contratado;
    }

    public void setServicio_contratado(String servicio_contratado) {
        this.servicio_contratado = servicio_contratado;
    }

    public String getServicio_generado() {
        return servicio_generado;
    }

    public void setServicio_generado(String servicio_generado) {
        this.servicio_generado = servicio_generado;
    }

    public me_TableBeanBinding_ConsultarConsumos() {
    }

    public Long getConsumo() {
        return consumo;
    }

    public void setConsumo(Long consumo) {
        this.consumo = consumo;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public Integer getLectura_anterior() {
        return lectura_anterior;
    }

    public void setLectura_anterior(Integer lectura_anterior) {
        this.lectura_anterior = lectura_anterior;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNum_inscrip() {
        return num_inscrip;
    }

    public void setNum_inscrip(Long num_inscrip) {
        this.num_inscrip = num_inscrip;
    }

    public String getOrigen_consumo() {
        return origen_consumo;
    }

    public void setOrigen_consumo(String origen_consumo) {
        this.origen_consumo = origen_consumo;
    }

    public Double getVolumen() {
        return volumen;
    }

    public void setVolumen(Double volumen) {
        this.volumen = volumen;
    }
}
