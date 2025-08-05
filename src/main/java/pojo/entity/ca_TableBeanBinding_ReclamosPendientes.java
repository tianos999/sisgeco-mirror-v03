/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package pojo.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Temporal;
import jakarta.persistence.Transient;

/**
 *
 * @author USUARIO UPD reemplazo fechaTareaRealizada x fechaRegistro
 */
@Entity
@NamedNativeQueries({
    // --se usaba este en listarReclamosPendientes.htm, se reemplazo por el
    // siguiente ...(a)
    /*
     * @NamedNativeQuery(name = "ca_TableBeanBinding_ReclamosPendientes.getReclamosPendientes",
     * query = "select * from sp_mac_buscar_Reclamos_Pendientes(?,?,?,?)", resultSetMapping =
     * "mappingReclamosPendientes"),
     */
    // (a)... este se usa actualmente
    @NamedNativeQuery(
        name = "ca_TableBeanBinding_ReclamosPendientes.getReclamosPendientesByProvinciaDistritoFechaiFechaf",
        query = "select * from sp_mac_buscar_reclamos_pendientes_by_p_d_fi_ff(:idProvincia,:idDistrito,:numDoc,:idArea,:fechaI,:fechaF)",
        resultSetMapping = "mappingReclamosPendientes"),
    // --deja de usarse por ...(b)
    /*
     * @NamedNativeQuery(name = "ca_TableBeanBinding_ReclamosPendientes.getApelacionesPendientes",
     * query = "select * from sp_mac_buscar_Apelaciones_Pendientes(?,?,?,?)", resultSetMapping =
     * "mappingReclamosPendientes"),
     */
    // (b)... esta esta en uso
    @NamedNativeQuery(
        name = "ca_TableBeanBinding_ReclamosPendientes.getApelacionesPendientesByProvinciaDistritoFechaiFechaf",
        query = "select * from sp_mac_buscar_apelaciones_pendientes_by_p_d_fi_ff(:idProvincia,:idDistrito,:numDoc,:idArea,:fechaI,:fechaF",
        resultSetMapping = "mappingReclamosPendientes"),
    // --deja de usarse por ...(c)
    /*
     * @NamedNativeQuery(name =
     * "ca_TableBeanBinding_ReclamosPendientes.getReconsideracionesPendientes", query =
     * "select * from sp_mac_buscar_Reconsideraciones_Pendientes(?,?,?,?)", resultSetMapping =
     * "mappingReclamosPendientes"),
     */
    // (c).. esta en uso
    @NamedNativeQuery(
        name = "ca_TableBeanBinding_ReclamosPendientes.getReconsideracionesPendientesByProvinciaDistritoFechaiFechaf",
        query = "select * from sp_mac_buscar_Reconsideraciones_Pendientes_by_p_d_fi_ff(:idProvincia,:idDistrito,:numDoc,:idArea,:fechaI,:fechaF)",
        resultSetMapping = "mappingReclamosPendientes"),
    // --deja de usarse por ...(d)
    /*
     * @NamedNativeQuery(name = "ca_TableBeanBinding_ReclamosPendientes.getProblemasPendientes",
     * query = "select * from sp_mac_buscar_Problemas_Pendientes(?,?,?,?)", resultSetMapping =
     * "mappingReclamosPendientes"),
     */
    // (d) esta en uso
    @NamedNativeQuery(
        name = "ca_TableBeanBinding_ReclamosPendientes.getProblemasPendientesByProvinciaDistritoFechaiFechaf",
        query = "select * from sp_mac_buscar_Problemas_Pendientes_by_p_d_fi_ff(:idProvincia,:idDistrito,:numDoc,:idArea,:fechaI,:fechaF,:estadoProblema)",
        resultSetMapping = "mappingReclamosPendientes")})
@SqlResultSetMapping(name = "mappingReclamosPendientes",
    entities = {@EntityResult(entityClass = ca_TableBeanBinding_ReclamosPendientes.class,
        fields = {@FieldResult(name = "idCorrDocumento", column = "num_documento"),
            @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
            @FieldResult(name = "idAreaAnterior", column = "id_area_anterior"),
            @FieldResult(name = "fechaRegistro", column = "fecha_registro"),
            @FieldResult(name = "fechaSeguimientoUltimo", column = "fecha_seguimiento_ult"),
            @FieldResult(name = "tareaAreaSiguiente", column = "tarea_area_siguiente"),
            @FieldResult(name = "idProvincia", column = "id_provincia"),
            @FieldResult(name = "desProvincia", column = "des_provincia"),
            @FieldResult(name = "idDistrito", column = "id_distrito"),
            @FieldResult(name = "desDistrito", column = "des_distrito"),
            @FieldResult(name = "tiempoAtencion", column = "tiempoatencion"),
            @FieldResult(name = "descEstadoDocumento", column = "desc_estado_documento"),
            @FieldResult(name = "finalizado", column = "finalizado"),
            @FieldResult(name = "descripcionTipoReclamoProblema",
                column = "desc_tipo_reclamo_problema"),
            @FieldResult(name = "idAreaActual", column = "id_area_actual")})})
public class ca_TableBeanBinding_ReclamosPendientes implements Serializable {

  @Id
  private long idCorrDocumento;
  private Long numInscripcion;
  private String idAreaAnterior;
  @Temporal(jakarta.persistence.TemporalType.DATE)
  private Date fechaRegistro;
  @Temporal(jakarta.persistence.TemporalType.TIMESTAMP)
  private Date fechaSeguimientoUltimo;
  private String tareaAreaSiguiente;
  private int idProvincia;
  private String desProvincia;
  private int idDistrito;
  private String desDistrito;
  @Transient
  private String descAreaAnterior;
  @Transient
  private int tiempoAtencionCola;
  private int tiempoAtencion;
  private String descEstadoDocumento;
  @Transient
  private int idEstadoTiempoAtencion;
  @Transient
  private String mensajeDias;
  private boolean finalizado;
  private String descripcionTipoReclamoProblema;
  private String idAreaActual;
  @Transient
  private String descAreaActual;

  public ca_TableBeanBinding_ReclamosPendientes() {}

  public Date getFechaRegistro() {
    return fechaRegistro;
  }

  public void setFechaRegistro(Date fechaRegistro) {
    this.fechaRegistro = fechaRegistro;
  }

  public Date getFechaSeguimientoUltimo() {
    return fechaSeguimientoUltimo;
  }

  public void setFechaSeguimientoUltimo(Date fechaSeguimientoUltimo) {
    this.fechaSeguimientoUltimo = fechaSeguimientoUltimo;
  }

  public String getIdAreaAnterior() {
    return idAreaAnterior;
  }

  public void setIdAreaAnterior(String idAreaAnterior) {
    this.idAreaAnterior = idAreaAnterior;
  }

  public long getIdCorrDocumento() {
    return idCorrDocumento;
  }

  public void setIdCorrDocumento(long idCorrDocumento) {
    this.idCorrDocumento = idCorrDocumento;
  }

  public int getIdDistrito() {
    return idDistrito;
  }

  public void setIdDistrito(int idDistrito) {
    this.idDistrito = idDistrito;
  }

  public int getIdProvincia() {
    return idProvincia;
  }

  public void setIdProvincia(int idProvincia) {
    this.idProvincia = idProvincia;
  }

  public String getDesProvincia() {
    return desProvincia;
  }

  public void setDesProvincia(String desProvincia) {
    this.desProvincia = desProvincia;
  }

  public String getDesDistrito() {
    return desDistrito;
  }

  public void setDesDistrito(String desDistrito) {
    this.desDistrito = desDistrito;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getTareaAreaSiguiente() {
    return tareaAreaSiguiente;
  }

  public void setTareaAreaSiguiente(String tareaAreaSiguiente) {
    this.tareaAreaSiguiente = tareaAreaSiguiente;
  }

  public String getDescAreaAnterior() {
    return descAreaAnterior;
  }

  public void setDescAreaAnterior(String descAreaAnterior) {
    this.descAreaAnterior = descAreaAnterior;
  }

  public int getTiempoAtencionCola() {
    return tiempoAtencionCola;
  }

  public void setTiempoAtencionCola(int tiempoAtencionCola) {
    this.tiempoAtencionCola = tiempoAtencionCola;
  }

  public int getTiempoAtencion() {
    return tiempoAtencion;
  }

  public void setTiempoAtencion(int tiempoAtencion) {
    this.tiempoAtencion = tiempoAtencion;
  }

  public int getIdEstadoTiempoAtencion() {
    return idEstadoTiempoAtencion;
  }

  public void setIdEstadoTiempoAtencion(int idEstadoTiempoAtencion) {
    this.idEstadoTiempoAtencion = idEstadoTiempoAtencion;
  }

  public String getDescEstadoDocumento() {
    return descEstadoDocumento;
  }

  public void setDescEstadoDocumento(String descEstadoDocumento) {
    this.descEstadoDocumento = descEstadoDocumento;
  }

  public String getMensajeDias() {
    return mensajeDias;
  }

  public void setMensajeDias(String mensajeDias) {
    this.mensajeDias = mensajeDias;
  }

  public boolean isFinalizado() {
    return finalizado;
  }

  public void setFinalizado(boolean finalizado) {
    this.finalizado = finalizado;
  }

  public String getDescripcionTipoReclamoProblema() {
    return descripcionTipoReclamoProblema;
  }

  public void setDescripcionTipoReclamoProblema(String descripcionTipoReclamoProblema) {
    this.descripcionTipoReclamoProblema = descripcionTipoReclamoProblema;
  }

  public String getDescAreaActual() {
    return descAreaActual;
  }

  public void setDescAreaActual(String descAreaActual) {
    this.descAreaActual = descAreaActual;
  }

  public String getIdAreaActual() {
    return idAreaActual;
  }

  public void setIdAreaActual(String idAreaActual) {
    this.idAreaActual = idAreaActual;
  }

}
