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
@NamedNativeQuery(name = "TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd.spUsuariosPotencialesVMAInspeccionadosParaRegistroUnd",
        query = "select * from sp_obtener_usuarios_potenciales_inspeccionados_para_registro_und(?,?,?,?,?);",
        resultSetMapping = "mappingUsuariosPotencialesVMAInspeccionadosParaRegistroUnd")
@SqlResultSetMapping(name = "mappingUsuariosPotencialesVMAInspeccionadosParaRegistroUnd", entities = {
    @EntityResult(entityClass = TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd.class, fields = {
        @FieldResult(name = "idCorrUsuarioPotencial", column = "id_corr_usuario_potencial"),
        @FieldResult(name = "idCorrUsuarioPotencialInspeccionado", column = "id_corr_usuario_potencial_inspeccionado"),
        @FieldResult(name = "descProvincia", column = "desc_provincia"),
        @FieldResult(name = "descDistrito", column = "desc_distrito"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "titularSuministro", column = "titular"),
        @FieldResult(name = "direccionTitular", column = "direccion_titular"),
        @FieldResult(name = "codCiiu", column = "cod_ciiu"),
        @FieldResult(name = "descripcionCiiu", column = "descripcion_ciiu"),
        @FieldResult(name = "fechaInspeccion", column = "fecha_inspeccion"),
        @FieldResult(name = "nombreComercial", column = "nombre_comercial")
    })})
public class TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd implements Serializable {
    @Id
    private Long idCorrUsuarioPotencial;
    private Long idCorrUsuarioPotencialInspeccionado;
    private String descProvincia;
    private String descDistrito;
    private Long numInscripcion;
    private String titularSuministro;
    private String direccionTitular;
    private String codCiiu;
    private String descripcionCiiu;
    private String fechaInspeccion;
    private String nombreComercial;

    public TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd() {
    }

    public Long getIdCorrUsuarioPotencial() {
        return idCorrUsuarioPotencial;
    }

    public void setIdCorrUsuarioPotencial(Long idCorrUsuarioPotencial) {
        this.idCorrUsuarioPotencial = idCorrUsuarioPotencial;
    }

    public Long getIdCorrUsuarioPotencialInspeccionado() {
        return idCorrUsuarioPotencialInspeccionado;
    }

    public void setIdCorrUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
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

    public String getDireccionTitular() {
        return direccionTitular;
    }

    public void setDireccionTitular(String direccionTitular) {
        this.direccionTitular = direccionTitular;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }
    
    public String getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(String fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }
    
}
