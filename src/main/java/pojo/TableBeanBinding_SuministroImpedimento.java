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
    @NamedNativeQuery(name = "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbysuministro",
        query = "select * from sp_cas_getimpedimentosbysuministro(?);", resultSetMapping = "mappingTableBeanBinding_SuministroImpedimento"),
    @NamedNativeQuery(name = "TableBeanBinding_SuministroImpedimento.sp_cas_getimpedimentosbyprovinciadistritociclo",
        query = "select * from sp_cas_getimpedimentosbyprovinciadistritociclo(?,?,?,?);", resultSetMapping = "mappingTableBeanBinding_SuministroImpedimento")
})
@SqlResultSetMapping(name = "mappingTableBeanBinding_SuministroImpedimento", entities = {
    @EntityResult(entityClass = TableBeanBinding_SuministroImpedimento.class, fields = {
        @FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "nombreTitularSuministro", column = "v_nombre_titular_suministro"),
        @FieldResult(name = "direccionPredioSuministro", column = "v_direccion_predio"),
        @FieldResult(name = "codObservacion", column = "v_cod_tipo_observacion"),
        @FieldResult(name = "descObservacion", column = "v_descripcion"),
        @FieldResult(name = "fechaImpedimento", column = "v_fecha_impedimento"),
        @FieldResult(name = "fechaActualizacionImpedimento", column = "v_fecha_actualizacion_impedimento"),
        @FieldResult(name = "fechaSubsanacion", column = "v_fecha_subsanacion"),
        @FieldResult(name = "subsanado", column = "v_subsanado"),
        @FieldResult(name = "observacionSubsanacion", column = "v_observacion_subsanacion")
    })})
public class TableBeanBinding_SuministroImpedimento implements Serializable{
    @Id
    private Long numInscripcion;
    private String nombreTitularSuministro;
    private String direccionPredioSuministro;
    private String codObservacion;
    private String descObservacion;
    private String fechaImpedimento;
    private String fechaActualizacionImpedimento;
    private String fechaSubsanacion;
    private Boolean subsanado;
    private String observacionSubsanacion;
    
    public TableBeanBinding_SuministroImpedimento() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredioSuministro() {
        return direccionPredioSuministro;
    }

    public void setDireccionPredioSuministro(String direccionPredioSuministro) {
        this.direccionPredioSuministro = direccionPredioSuministro;
    }

    public String getCodObservacion() {
        return codObservacion;
    }

    public void setCodObservacion(String codObservacion) {
        this.codObservacion = codObservacion;
    }

    public String getDescObservacion() {
        return descObservacion;
    }

    public void setDescObservacion(String descObservacion) {
        this.descObservacion = descObservacion;
    }

    public String getFechaImpedimento() {
        return fechaImpedimento;
    }

    public void setFechaImpedimento(String fechaImpedimento) {
        this.fechaImpedimento = fechaImpedimento;
    }

    public String getFechaActualizacionImpedimento() {
        return fechaActualizacionImpedimento;
    }

    public void setFechaActualizacionImpedimento(String fechaActualizacionImpedimento) {
        this.fechaActualizacionImpedimento = fechaActualizacionImpedimento;
    }

    public String getFechaSubsanacion() {
        return fechaSubsanacion;
    }

    public void setFechaSubsanacion(String fechaSubsanacion) {
        this.fechaSubsanacion = fechaSubsanacion;
    }

    public Boolean getSubsanado() {
        return subsanado;
    }

    public void setSubsanado(Boolean subsanado) {
        this.subsanado = subsanado;
    }

    public String getObservacionSubsanacion() {
        return observacionSubsanacion;
    }

    public void setObservacionSubsanacion(String observacionSubsanacion) {
        this.observacionSubsanacion = observacionSubsanacion;
    }
    
}
