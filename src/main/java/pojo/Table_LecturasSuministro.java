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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "Table_LecturasSuministro.getLecturasSuministro",
        query = "select * from sp_ofin_ws_listar_lecturas_suministro(?);",
        resultSetMapping = "mappingTable_LecturasSuministro")
@SqlResultSetMapping(name = "mappingTable_LecturasSuministro", entities = {
	    @EntityResult(entityClass = Table_LecturasSuministro.class, fields = {
                @FieldResult(name = "numHistorico", column = "v_num_historico_lectura"),
	        @FieldResult(name = "idMedidor", column = "v_id_medidor"),
                @FieldResult(name = "periodo", column = "v_periodo"),
                @FieldResult(name = "lecturaDiametroMayor", column = "v_lectura_diametro_mayor"),
                @FieldResult(name = "lecturaDiametroMenor", column = "v_lectura_diametro_menor"),
                @FieldResult(name = "tipoLectura", column = "v_tipo_lectura"),
                @FieldResult(name = "lecturaCriticada", column = "v_lectura_criticada"),
                @FieldResult(name = "fechaLectura", column = "v_fecha_lectura")
            }) })
public class Table_LecturasSuministro implements Serializable{
    @Id
    private Long numHistorico;
    private String periodo;
    private String idMedidor;
    private int lecturaDiametroMayor;
    private int lecturaDiametroMenor;
    private String tipoLectura;
    private String lecturaCriticada;
    private String fechaLectura;

    public Table_LecturasSuministro() {
    }

    public Long getNumHistorico() {
        return numHistorico;
    }

    public void setNumHistorico(Long numHistorico) {
        this.numHistorico = numHistorico;
    }
    
    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getLecturaDiametroMayor() {
        return lecturaDiametroMayor;
    }

    public void setLecturaDiametroMayor(int lecturaDiametroMayor) {
        this.lecturaDiametroMayor = lecturaDiametroMayor;
    }

    public int getLecturaDiametroMenor() {
        return lecturaDiametroMenor;
    }

    public void setLecturaDiametroMenor(int lecturaDiametroMenor) {
        this.lecturaDiametroMenor = lecturaDiametroMenor;
    }

    public String getTipoLectura() {
        return tipoLectura;
    }

    public void setTipoLectura(String tipoLectura) {
        this.tipoLectura = tipoLectura;
    }

    public String getLecturaCriticada() {
        return lecturaCriticada;
    }

    public void setLecturaCriticada(String lecturaCriticada) {
        this.lecturaCriticada = lecturaCriticada;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }
}
