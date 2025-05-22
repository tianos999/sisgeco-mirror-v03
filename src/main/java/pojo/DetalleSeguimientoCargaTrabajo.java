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
 * @author Matrix
 */
@Entity
@NamedNativeQuery(name = "DetalleSeguimientoCargaTrabajo.getDetallesSegCargaTrabajo",
query = "select * from sp_cas_getdetallesseguimientoacciones(?,?,?,?,?,?,?,?,?,?);",
resultSetMapping = "mappingDetalleSeguimientoCargaTrabajo")
@SqlResultSetMapping(name = "mappingDetalleSeguimientoCargaTrabajo", entities = {
    @EntityResult(entityClass = DetalleSeguimientoCargaTrabajo.class, fields = {
        @FieldResult(name = "idAccion", column = "id_accion"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"), 
        @FieldResult(name = "nombreCliente", column = "nombre_cliente"), 
        @FieldResult(name = "direccion", column = "direccion"),         
        @FieldResult(name = "codTipoAccion", column = "cod_tipo_accion"), 
        @FieldResult(name = "descTipoAccion", column = "desc_tipo_accion"), 
        @FieldResult(name = "fechaEnvio", column = "fecha_envio"), 
        @FieldResult(name = "fechaEjecucion", column = "fecha_ejecucion"), 
        @FieldResult(name = "fechaRegistro", column = "fecha_registro"),
        @FieldResult(name = "codTipoObservacion", column = "cod_tipo_observacion"), 
        @FieldResult(name = "descTipoObservacion", column = "desc_tipo_observacion"), 
        @FieldResult(name = "Observacion", column = "observacion") 
    })})
public class DetalleSeguimientoCargaTrabajo implements Serializable{
    
    @Id
    private Long idAccion;
    private Long numInscripcion;
    private String nombreCliente;
    private String direccion;
    private Integer codTipoAccion;
    private String descTipoAccion;
    private String fechaEnvio;
    private String fechaEjecucion;
    private String fechaRegistro;
    private String codTipoObservacion;
    private String descTipoObservacion;
    private String Observacion;

    public DetalleSeguimientoCargaTrabajo() {
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getDescTipoAccion() {
        return descTipoAccion;
    }

    public void setDescTipoAccion(String descTipoAccion) {
        this.descTipoAccion = descTipoAccion;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(String fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(String fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getCodTipoObservacion() {
        return codTipoObservacion;
    }

    public void setCodTipoObservacion(String codTipoObservacion) {
        this.codTipoObservacion = codTipoObservacion;
    }

    public String getDescTipoObservacion() {
        return descTipoObservacion;
    }

    public void setDescTipoObservacion(String descTipoObservacion) {
        this.descTipoObservacion = descTipoObservacion;
    }

    public String getObservacion() {
        return Observacion;
    }

    public void setObservacion(String Observacion) {
        this.Observacion = Observacion;
    }
    
}
