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
 * @author jacos
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_UsuariosPotencialesVMA.spUsuariosPotencialesVMAParaNotificar",
        query = "select * from sp_obtener_usuarios_potenciales_para_notificar(?,?,?,?,?,?,?);",
        resultSetMapping = "mappingUsuariosPotencialesVMA")
@SqlResultSetMapping(name = "mappingUsuariosPotencialesVMA", entities = {
    @EntityResult(entityClass = TableBeanBinding_UsuariosPotencialesVMA.class, fields = {
        @FieldResult(name = "idCorrUsuarioPotencial", column = "id_corr_usuario_potencial"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "titularSuministro", column = "titular"),
        @FieldResult(name = "direccionTitularSuministro", column = "direccion_titular"),
        @FieldResult(name = "ciuu", column = "actividad"),
        @FieldResult(name = "idEstadoUsuarioPotencial", column = "id_estado_user_potencial"),
        @FieldResult(name = "descEstadoUsuarioPotencial", column = "desc_estado"),
        @FieldResult(name = "fechaNotificacion", column = "fecha_notificacion")
    })})
public class TableBeanBinding_UsuariosPotencialesVMA implements Serializable {

    @Id
    private Long idCorrUsuarioPotencial;
    private Long numInscripcion;
    private String titularSuministro;
    private String direccionTitularSuministro;
    private String ciuu;
    private Integer idEstadoUsuarioPotencial;
    private String descEstadoUsuarioPotencial;
    private String fechaNotificacion;

    public TableBeanBinding_UsuariosPotencialesVMA() {
    }

    public Long getIdCorrUsuarioPotencial() {
        return idCorrUsuarioPotencial;
    }

    public void setIdCorrUsuarioPotencial(Long idCorrUsuarioPotencial) {
        this.idCorrUsuarioPotencial = idCorrUsuarioPotencial;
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

    public String getDireccionTitularSuministro() {
        return direccionTitularSuministro;
    }

    public void setDireccionTitularSuministro(String direccionTitularSuministro) {
        this.direccionTitularSuministro = direccionTitularSuministro;
    }

    public String getCiuu() {
        return ciuu;
    }

    public void setCiuu(String ciuu) {
        this.ciuu = ciuu;
    }

    public Integer getIdEstadoUsuarioPotencial() {
        return idEstadoUsuarioPotencial;
    }

    public void setIdEstadoUsuarioPotencial(Integer idEstadoUsuarioPotencial) {
        this.idEstadoUsuarioPotencial = idEstadoUsuarioPotencial;
    }

    public String getDescEstadoUsuarioPotencial() {
        return descEstadoUsuarioPotencial;
    }

    public void setDescEstadoUsuarioPotencial(String descEstadoUsuarioPotencial) {
        this.descEstadoUsuarioPotencial = descEstadoUsuarioPotencial;
    }

    public String getFechaNotificacion(){
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

}
