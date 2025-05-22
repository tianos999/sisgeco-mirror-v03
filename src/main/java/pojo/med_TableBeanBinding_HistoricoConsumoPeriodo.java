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
 * @author christian
 */
@Entity
@NamedNativeQuery(name="med_TableBeanBinding_HistoricoConsumoPeriodo.consultarConsumosPorSuministro",
        query="select * from sp_med_consultar_consumos_x_suministro(?)"
        ,resultSetMapping="mappingHistoricoConsumoPeriodo")
@SqlResultSetMapping(name="mappingHistoricoConsumoPeriodo",entities={
    @EntityResult(entityClass=med_TableBeanBinding_HistoricoConsumoPeriodo.class,fields={
        @FieldResult(name="num_inscripcion",column="num_inscripcion"),
        @FieldResult(name="periodo",column="periodo"),
        @FieldResult(name="periodo_mes",column="periodo_mes"),
        @FieldResult(name="periodo_anio",column="periodo_anio"),
        @FieldResult(name="origen_consumo",column="origen_consumo"),
        @FieldResult(name="lectura_actual",column="lectura_actual"),
        @FieldResult(name="lectura_anterior",column="lectura_anterior"),
        @FieldResult(name="descLectura",column="v_desc_lectura"),
        @FieldResult(name="descImpedimento",column="v_desc_impedimento"),
        @FieldResult(name="descObservacion",column="v_desc_observacion"),
        @FieldResult(name="consumo_agua",column="consumo_agua"),
        @FieldResult(name="consumo_desague",column="consumo_desague"),
        @FieldResult(name="idMedidor",column="v_id_medidor"),
        @FieldResult(name="foto_url",column="foto_url")
    })
})
public class med_TableBeanBinding_HistoricoConsumoPeriodo implements Serializable{    
    private Long num_inscripcion;
    @Id
    private String periodo;
    private Integer periodo_mes;
    private Integer periodo_anio;
    private String origen_consumo;
    private Integer lectura_actual;
    private Integer lectura_anterior;
    private String descLectura;
    private String descImpedimento;
    private String descObservacion;
    private Long consumo_agua;
    private Long consumo_desague;
    private String idMedidor;
    private String foto_url;
    
    public Long getConsumo_agua() {
        return consumo_agua;
    }

    public void setConsumo_agua(Long consumo_agua) {
        this.consumo_agua = consumo_agua;
    }

    public Long getConsumo_desague() {
        return consumo_desague;
    }

    public void setConsumo_desague(Long consumo_desague) {
        this.consumo_desague = consumo_desague;
    }

    public Integer getLectura_actual() {
        return lectura_actual;
    }

    public void setLectura_actual(Integer lectura_actual) {
        this.lectura_actual = lectura_actual;
    }

    public Integer getLectura_anterior() {
        return lectura_anterior;
    }

    public void setLectura_anterior(Integer lectura_anterior) {
        this.lectura_anterior = lectura_anterior;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getOrigen_consumo() {
        return origen_consumo;
    }

    public void setOrigen_consumo(String origen_consumo) {
        this.origen_consumo = origen_consumo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Integer getPeriodo_anio() {
        return periodo_anio;
    }

    public void setPeriodo_anio(Integer periodo_anio) {
        this.periodo_anio = periodo_anio;
    }

    public Integer getPeriodo_mes() {
        return periodo_mes;
    }

    public void setPeriodo_mes(Integer periodo_mes) {
        this.periodo_mes = periodo_mes;
    }

    public med_TableBeanBinding_HistoricoConsumoPeriodo() {
    }

    public String getDescLectura() {
        return descLectura;
    }

    public void setDescLectura(String descLectura) {
        this.descLectura = descLectura;
    }

    public String getDescImpedimento() {
        return descImpedimento;
    }

    public void setDescImpedimento(String descImpedimento) {
        this.descImpedimento = descImpedimento;
    }

    public String getDescObservacion() {
        return descObservacion;
    }

    public void setDescObservacion(String descObservacion) {
        this.descObservacion = descObservacion;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getFoto_url() {
        return foto_url;
    }

    public void setFoto_url(String foto_url) {
        this.foto_url = foto_url;
    }
}
