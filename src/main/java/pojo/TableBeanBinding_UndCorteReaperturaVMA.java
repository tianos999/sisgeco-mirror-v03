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
 * @author papu
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_UndCorteReaperturaVMA.spObtenerUsuarioCorteReapertura",
        query = "select * from sp_obtener_usuario_corte_reapertura(?);",
        resultSetMapping = "mappingUndCorteReaperturaVMA")
@SqlResultSetMapping(name = "mappingUndCorteReaperturaVMA", entities = {
    @EntityResult(entityClass = TableBeanBinding_UndCorteReaperturaVMA.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_suministro"),
        @FieldResult(name = "titularSuministro", column = "titular"),
        @FieldResult(name = "direccionSuministro", column = "direccion"),
        @FieldResult(name = "idTipoServicio", column = "id_tipo_servicio"),
        @FieldResult(name = "descTipoServicio", column = "desc_tipo_servicio"),
        @FieldResult(name = "idCorrUsuarioPotencial", column = "num_und"),
        @FieldResult(name = "idEstadoUnd", column = "estado_und"),
        @FieldResult(name = "descEstadoUnd", column = "desc_estado_und"),
        @FieldResult(name = "tipoControlUnd", column = "id_tipo_control_und"),
        @FieldResult(name = "descTipoControlUnd", column = "desc_tipo_control"),
        @FieldResult(name = "categoria", column = "desc_categoria"),
        @FieldResult(name = "ciiuUnd", column = "ciiu")
    })})
public class TableBeanBinding_UndCorteReaperturaVMA implements Serializable {


    private Long numInscripcion;
    private String titularSuministro;
    private String direccionSuministro;
    private Integer idTipoServicio;
    private String descTipoServicio;
    @Id
    private Long idCorrUsuarioPotencial;
    private String idEstadoUnd;
    private String descEstadoUnd;
    private String tipoControlUnd;
    private String descTipoControlUnd;
    private String categoria;
    private String ciiuUnd;
    
    public TableBeanBinding_UndCorteReaperturaVMA() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public Integer getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(Integer idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public String getDescTipoServicio() {
        return descTipoServicio;
    }

    public void setDescTipoServicio(String descTipoServicio) {
        this.descTipoServicio = descTipoServicio;
    }

    public Long getIdCorrUsuarioPotencial() {
        return idCorrUsuarioPotencial;
    }

    public void setIdCorrUsuarioPotencial(Long idCorrUsuarioPotencial) {
        this.idCorrUsuarioPotencial = idCorrUsuarioPotencial;
    }

    public String getIdEstadoUnd() {
        return idEstadoUnd;
    }

    public void setIdEstadoUnd(String idEstadoUnd) {
        this.idEstadoUnd = idEstadoUnd;
    }

    public String getTipoControlUnd() {
        return tipoControlUnd;
    }

    public void setTipoControlUnd(String tipoControlUnd) {
        this.tipoControlUnd = tipoControlUnd;
    }

    public String getDescTipoControlUnd() {
        return descTipoControlUnd;
    }

    public void setDescTipoControlUnd(String descTipoControlUnd) {
        this.descTipoControlUnd = descTipoControlUnd;
    }

    public String getDescEstadoUnd() {
        return descEstadoUnd;
    }

    public void setDescEstadoUnd(String descEstadoUnd) {
        this.descEstadoUnd = descEstadoUnd;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCiiuUnd() {
        return ciiuUnd;
    }

    public void setCiiuUnd(String ciiuUnd) {
        this.ciiuUnd = ciiuUnd;
    }
    
    
   
}
