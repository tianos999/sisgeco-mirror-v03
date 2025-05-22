/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.util.Date;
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
@NamedNativeQuery(name = "ProgramaCorteDetalle.spBuscarDetalleProgramaCorte",
        query = "select * from sp_cob_obtener_prog_corte_detalle_suministro_vigente(?);",
        resultSetMapping = "mappingProgramaCorteDetalle")
@SqlResultSetMapping(name = "mappingProgramaCorteDetalle", entities = {
	    @EntityResult(entityClass = ProgramaCorteDetalle.class, fields = {
	        @FieldResult(name = "num_detalle_prog", column = "num_detalle_prog"),
	        @FieldResult(name = "num_programa", column = "num_programa"),
	        @FieldResult(name = "num_inscripcion", column = "num_inscripcion"),
                @FieldResult(name = "fecha_ejecucion", column = "fecha_ejecucion"),
                @FieldResult(name = "id_tipo_observacion_t", column = "id_tipo_observacion_t"),
                @FieldResult(name = "id_tipo_impedimento_t", column = "id_tipo_impedimento_t"),
                @FieldResult(name = "meses_deuda", column = "meses_deuda"),
                @FieldResult(name = "id_corr_categoria", column = "id_corr_categoria"),
                @FieldResult(name = "flag_regularizar", column = "flag_regularizar")
            }) })
public class ProgramaCorteDetalle implements Serializable{
    @Id
    private Long num_detalle_prog;
    private Long num_programa;
    private Long num_inscripcion;
    private Date fecha_ejecucion;
    private String id_tipo_observacion_t;
    private String id_tipo_impedimento_t;
    private Integer meses_deuda;
    private Long id_corr_categoria;
    private Boolean flag_regularizar;

    public ProgramaCorteDetalle() {
    }

    public Long getNum_detalle_prog() {
        return num_detalle_prog;
    }

    public void setNum_detalle_prog(Long num_detalle_prog) {
        this.num_detalle_prog = num_detalle_prog;
    }

    public Long getNum_programa() {
        return num_programa;
    }

    public void setNum_programa(Long num_programa) {
        this.num_programa = num_programa;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Date getFecha_ejecucion() {
        return fecha_ejecucion;
    }

    public void setFecha_ejecucion(Date fecha_ejecucion) {
        this.fecha_ejecucion = fecha_ejecucion;
    }

    public String getId_tipo_observacion_t() {
        return id_tipo_observacion_t;
    }

    public void setId_tipo_observacion_t(String id_tipo_observacion_t) {
        this.id_tipo_observacion_t = id_tipo_observacion_t;
    }

    public String getId_tipo_impedimento_t() {
        return id_tipo_impedimento_t;
    }

    public void setId_tipo_impedimento_t(String id_tipo_impedimento_t) {
        this.id_tipo_impedimento_t = id_tipo_impedimento_t;
    }

    public Integer getMeses_deuda() {
        return meses_deuda;
    }

    public void setMeses_deuda(Integer meses_deuda) {
        this.meses_deuda = meses_deuda;
    }

    public Long getId_corr_categoria() {
        return id_corr_categoria;
    }

    public void setId_corr_categoria(Long id_corr_categoria) {
        this.id_corr_categoria = id_corr_categoria;
    }

    public Boolean getFlag_regularizar() {
        return flag_regularizar;
    }

    public void setFlag_regularizar(Boolean flag_regularizar) {
        this.flag_regularizar = flag_regularizar;
    }
    
}
