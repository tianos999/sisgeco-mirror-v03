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
//@NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministrosEncontrados",
//query = "select * from sp_mac_buscar_suministros(?,?,?,?)",resultSetMapping = "mappingMac_BuscarSuminis"),
//@NamedNativeQuery(name = "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministros_TipoDocumento",
//query = "select * from sp_cat_buscar_suministros_tipo_documento( ?,?);", resultSetMapping = "mappingCatastro1")
//)
@NamedNativeQueries({
    @NamedNativeQuery(name = "cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroNumSuministro",
    query = "select * from sp_cas_buscar_accion_impedimentos_num_inscripcion(?);", resultSetMapping = "mappingcas_TableBeanBinding_BuscarAccionesConImpedimento"),
    @NamedNativeQuery(name = "cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroTipoDocumento",
    query = "select * from sp_cas_buscar_accion_impedimentos_tipo_documento(?,?);", resultSetMapping = "mappingcas_TableBeanBinding_BuscarAccionesConImpedimento"),
    @NamedNativeQuery(name = "cas_TableBeanBinding_BuscarAccionesConImpedimento.getAccionesConImpedimentoSuministroNombreTitular",
    query = "select * from sp_cas_buscar_accion_impedimentos_nombre_titular(?);", resultSetMapping = "mappingcas_TableBeanBinding_BuscarAccionesConImpedimento")
})
@SqlResultSetMapping(name = "mappingcas_TableBeanBinding_BuscarAccionesConImpedimento", entities = {
    @EntityResult(entityClass = cas_TableBeanBinding_BuscarAccionesConImpedimento.class, fields = {
        @FieldResult(name = "idAccion", column = "v_id_accion"),
        @FieldResult(name = "num_inscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "nombre", column = "v_nombre"),
        @FieldResult(name = "direccion", column = "v_direccion_predio"),
        @FieldResult(name = "descripcionTipoAccion", column = "v_desc_tipo_accion"),
        @FieldResult(name = "descripcionTipoImpedimento", column = "v_desc_tipo_impedimento"),
        @FieldResult(name = "fechaRegistro", column = "v_fecha_registro"),
        @FieldResult(name = "fechaEjecucion", column = "v_fecha_ejecucion"),
        @FieldResult(name = "habilitado", column = "v_habilitado")
    })})
public class cas_TableBeanBinding_BuscarAccionesConImpedimento implements Serializable{
    @Id
    private Long idAccion;
    private Long num_inscripcion;
    private String nombre;
    private String direccion;
    private String descripcionTipoAccion;
    private String descripcionTipoImpedimento;
    private String fechaRegistro;
    private String fechaEjecucion;
    private Boolean habilitado;

    public cas_TableBeanBinding_BuscarAccionesConImpedimento() {
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDescripcionTipoAccion() {
        return descripcionTipoAccion;
    }

    public void setDescripcionTipoAccion(String descripcionTipoAccion) {
        this.descripcionTipoAccion = descripcionTipoAccion;
    }

    public String getDescripcionTipoImpedimento() {
        return descripcionTipoImpedimento;
    }

    public void setDescripcionTipoImpedimento(String descripcionTipoImpedimento) {
        this.descripcionTipoImpedimento = descripcionTipoImpedimento;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(String fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

}
