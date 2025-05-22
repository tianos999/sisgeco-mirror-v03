/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_HistoricoLecturasCriticas.sp_me_getseguimientocriticaslecturas",
        query = "select * from sp_me_getseguimientocriticaslecturas(?,?,?);", resultSetMapping = "mappingTableBeanBinding_HistoricoLecturasCriticas")
})
@SqlResultSetMapping(name = "mappingTableBeanBinding_HistoricoLecturasCriticas", entities = {
    @EntityResult(entityClass = TableBeanBinding_HistoricoLecturasCriticas.class, fields = {
        @FieldResult(name = "numFila", column = "v_num_fila"),
        @FieldResult(name = "codMedidor", column = "v_medidor"),
        @FieldResult(name = "lecturaMayor", column = "v_lectura_mayor"),
        @FieldResult(name = "lecturaMenor", column = "v_lectura_menor"),
        @FieldResult(name = "direccionSuministro", column = "v_predio"),
        @FieldResult(name = "titularSuministro", column = "v_titular"),
        @FieldResult(name = "flagCriticada", column = "v_flag_criticada"),
        @FieldResult(name = "fechaLectura", column = "v_fecha"),
        @FieldResult(name = "tipoLectura", column = "v_tipo_lectura"),
        @FieldResult(name = "descObservacion", column = "v_observacion"),
        @FieldResult(name = "periodoLectura", column = "v_periodo"),
        @FieldResult(name = "tipoCritica", column = "v_tipo_critica")
    })})
public class TableBeanBinding_HistoricoLecturasCriticas implements Serializable{
    @Id
    private Long numFila;
    private String codMedidor;
    private Integer lecturaMayor;
    private Integer lecturaMenor;
    private String direccionSuministro;
    private String titularSuministro;
    private Boolean flagCriticada;
    private String fechaLectura;
    private String tipoLectura;
    private String descObservacion;
    private String periodoLectura;
    private String tipoCritica;

    public TableBeanBinding_HistoricoLecturasCriticas() {
    }

    public Long getNumFila() {
        return numFila;
    }

    public void setNumFila(Long numFila) {
        this.numFila = numFila;
    }

    public String getCodMedidor() {
        return codMedidor;
    }

    public void setCodMedidor(String codMedidor) {
        this.codMedidor = codMedidor;
    }

    public Integer getLecturaMayor() {
        return lecturaMayor;
    }

    public void setLecturaMayor(Integer lecturaMayor) {
        this.lecturaMayor = lecturaMayor;
    }

    public Integer getLecturaMenor() {
        return lecturaMenor;
    }

    public void setLecturaMenor(Integer lecturaMenor) {
        this.lecturaMenor = lecturaMenor;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public Boolean getFlagCriticada() {
        return flagCriticada;
    }

    public void setFlagCriticada(Boolean flagCriticada) {
        this.flagCriticada = flagCriticada;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public String getTipoLectura() {
        return tipoLectura;
    }

    public void setTipoLectura(String tipoLectura) {
        this.tipoLectura = tipoLectura;
    }

    public String getDescObservacion() {
        return descObservacion;
    }

    public void setDescObservacion(String descObservacion) {
        this.descObservacion = descObservacion;
    }

    public String getPeriodoLectura() {
        return periodoLectura;
    }

    public void setPeriodoLectura(String periodoLectura) {
        this.periodoLectura = periodoLectura;
    }

    public String getTipoCritica() {
        return tipoCritica;
    }

    public void setTipoCritica(String tipoCritica) {
        this.tipoCritica = tipoCritica;
    }
    
    
}
