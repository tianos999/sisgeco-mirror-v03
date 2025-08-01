package to;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author Luis Gabriel
 */
public class TO_SolicitudFactibilidadOficioRpta implements Serializable {

  BigInteger num_solicitud;
  String servicios;
  String fecha_solicitud;
  Integer id_estado_solicitud;
  String desc_estado_solicitud;
  BigInteger num_factibilidad;
  String fecha_factibilidad;
  BigInteger oficio_numero;
  String oficio;
  BigInteger contrato;
  BigInteger contrato_pendiente;
  String fecha_oficio;
  String solicitante;
  BigInteger num_inscripcion;
  Integer id_provincia;
  Integer id_distrito;
  Integer id_area_actual_solicitud;
  String desc_area_actual_solicitud;
  BigInteger num_solicitud_precontrato;
  Boolean flag_factibilidad_anulada;
  Boolean flag_oficio_rpta_anulado;
  String id_estado_solicitud_confirmacion;
  Boolean flag_solicitud_cambio_titular;
  String id_tipo_oficio_respuesta_t;

  public TO_SolicitudFactibilidadOficioRpta() {}

  public TO_SolicitudFactibilidadOficioRpta(BigInteger num_solicitud, String servicios,
      String fecha_solicitud, Integer id_estado_solicitud, String desc_estado_solicitud,
      BigInteger num_factibilidad, String fecha_factibilidad, BigInteger oficio_numero,
      String oficio, BigInteger contrato, BigInteger contrato_pendiente, String fecha_oficio,
      String solicitante, BigInteger num_inscripcion, Integer id_provincia, Integer id_distrito,
      Integer id_area_actual_solicitud, String desc_area_actual_solicitud,
      BigInteger num_solicitud_precontrato, String id_estado_solicitud_confirmacion) {
    this.num_solicitud = num_solicitud;
    this.servicios = servicios;
    this.fecha_solicitud = fecha_solicitud;
    this.id_estado_solicitud = id_estado_solicitud;
    this.desc_estado_solicitud = desc_estado_solicitud;
    this.num_factibilidad = num_factibilidad;
    this.fecha_factibilidad = fecha_factibilidad;
    this.oficio_numero = oficio_numero;
    this.oficio = oficio;
    this.contrato = contrato;
    this.contrato_pendiente = contrato_pendiente;
    this.fecha_oficio = fecha_oficio;
    this.solicitante = solicitante;
    this.num_inscripcion = num_inscripcion;
    this.id_provincia = id_provincia;
    this.id_distrito = id_distrito;
    this.id_area_actual_solicitud = id_area_actual_solicitud;
    this.desc_area_actual_solicitud = desc_area_actual_solicitud;
    this.num_solicitud_precontrato = num_solicitud_precontrato;
    this.id_estado_solicitud_confirmacion = id_estado_solicitud_confirmacion;
  }

  public TO_SolicitudFactibilidadOficioRpta(BigInteger num_solicitud, String servicios,
      String fecha_solicitud, Integer id_estado_solicitud, String desc_estado_solicitud,
      BigInteger num_factibilidad, String fecha_factibilidad, BigInteger oficio_numero,
      String oficio, BigInteger contrato, BigInteger contrato_pendiente, String fecha_oficio,
      String solicitante, BigInteger num_inscripcion, Integer id_provincia, Integer id_distrito,
      Integer id_area_actual_solicitud, String desc_area_actual_solicitud,
      BigInteger num_solicitud_precontrato,
      Boolean flag_factibilidad_anulada, Boolean flag_oficio_rpta_anulado,
      String id_estado_solicitud_confirmacion,
      Boolean flag_solicitud_cambio_titular, String id_tipo_oficio_respuesta_t
  ) {
    this.num_solicitud = num_solicitud;
    this.servicios = servicios;
    this.fecha_solicitud = fecha_solicitud;
    this.id_estado_solicitud = id_estado_solicitud;
    this.desc_estado_solicitud = desc_estado_solicitud;
    this.num_factibilidad = num_factibilidad;
    this.fecha_factibilidad = fecha_factibilidad;
    this.oficio_numero = oficio_numero;
    this.oficio = oficio;
    this.contrato = contrato;
    this.contrato_pendiente = contrato_pendiente;
    this.fecha_oficio = fecha_oficio;
    this.solicitante = solicitante;
    this.num_inscripcion = num_inscripcion;
    this.id_provincia = id_provincia;
    this.id_distrito = id_distrito;
    this.id_area_actual_solicitud = id_area_actual_solicitud;
    this.desc_area_actual_solicitud = desc_area_actual_solicitud;
    this.num_solicitud_precontrato = num_solicitud_precontrato;
    this.flag_factibilidad_anulada = flag_factibilidad_anulada;
    this.flag_oficio_rpta_anulado = flag_oficio_rpta_anulado;
    this.id_estado_solicitud_confirmacion = id_estado_solicitud_confirmacion;
    this.flag_solicitud_cambio_titular = flag_solicitud_cambio_titular;
    this.id_tipo_oficio_respuesta_t = id_tipo_oficio_respuesta_t;
  }

  public BigInteger getNum_solicitud() {
    return num_solicitud;
  }

  public void setNum_solicitud(BigInteger num_solicitud) {
    this.num_solicitud = num_solicitud;
  }

  public String getServicios() {
    return servicios;
  }

  public void setServicios(String servicios) {
    this.servicios = servicios;
  }

  public String getFecha_solicitud() {
    return fecha_solicitud;
  }

  public void setFecha_solicitud(String fecha_solicitud) {
    this.fecha_solicitud = fecha_solicitud;
  }

  public Integer getId_estado_solicitud() {
    return id_estado_solicitud;
  }

  public void setId_estado_solicitud(Integer id_estado_solicitud) {
    this.id_estado_solicitud = id_estado_solicitud;
  }

  public String getDesc_estado_solicitud() {
    return desc_estado_solicitud;
  }

  public void setDesc_estado_solicitud(String desc_estado_solicitud) {
    this.desc_estado_solicitud = desc_estado_solicitud;
  }

  public BigInteger getNum_factibilidad() {
    return num_factibilidad;
  }

  public void setNum_factibilidad(BigInteger num_factibilidad) {
    this.num_factibilidad = num_factibilidad;
  }

  public String getFecha_factibilidad() {
    return fecha_factibilidad;
  }

  public void setFecha_factibilidad(String fecha_factibilidad) {
    this.fecha_factibilidad = fecha_factibilidad;
  }

  public BigInteger getOficio_numero() {
    return oficio_numero;
  }

  public void setOficio_numero(BigInteger oficio_numero) {
    this.oficio_numero = oficio_numero;
  }

  public String getOficio() {
    return oficio;
  }

  public void setOficio(String oficio) {
    this.oficio = oficio;
  }

  public BigInteger getContrato() {
    return contrato;
  }

  public void setContrato(BigInteger contrato) {
    this.contrato = contrato;
  }

  public BigInteger getContrato_pendiente() {
    return contrato_pendiente;
  }

  public void setContrato_pendiente(BigInteger contrato_pendiente) {
    this.contrato_pendiente = contrato_pendiente;
  }

  public String getFecha_oficio() {
    return fecha_oficio;
  }

  public void setFecha_oficio(String fecha_oficio) {
    this.fecha_oficio = fecha_oficio;
  }

  public String getSolicitante() {
    return solicitante;
  }

  public void setSolicitante(String solicitante) {
    this.solicitante = solicitante;
  }

  public BigInteger getNum_inscripcion() {
    return num_inscripcion;
  }

  public void setNum_inscripcion(BigInteger num_inscripcion) {
    this.num_inscripcion = num_inscripcion;
  }

  public Integer getId_provincia() {
    return id_provincia;
  }

  public void setId_provincia(Integer id_provincia) {
    this.id_provincia = id_provincia;
  }

  public Integer getId_distrito() {
    return id_distrito;
  }

  public void setId_distrito(Integer id_distrito) {
    this.id_distrito = id_distrito;
  }

  public Integer getId_area_actual_solicitud() {
    return id_area_actual_solicitud;
  }

  public void setId_area_actual_solicitud(Integer id_area_actual_solicitud) {
    this.id_area_actual_solicitud = id_area_actual_solicitud;
  }

  public String getDesc_area_actual_solicitud() {
    return desc_area_actual_solicitud;
  }

  public void setDesc_area_actual_solicitud(String desc_area_actual_solicitud) {
    this.desc_area_actual_solicitud = desc_area_actual_solicitud;
  }

  public BigInteger getNum_solicitud_precontrato() {
    return num_solicitud_precontrato;
  }

  public void setNum_solicitud_precontrato(BigInteger num_solicitud_precontrato) {
    this.num_solicitud_precontrato = num_solicitud_precontrato;
  }

  public Boolean getFlag_factibilidad_anulada() {
    return flag_factibilidad_anulada;
  }

  public void setFlag_factibilidad_anulada(Boolean flag_factibilidad_anulada) {
    this.flag_factibilidad_anulada = flag_factibilidad_anulada;
  }

  public Boolean getFlag_oficio_rpta_anulado() {
    return flag_oficio_rpta_anulado;
  }

  public void setFlag_oficio_rpta_anulado(Boolean flag_oficio_rpta_anulado) {
    this.flag_oficio_rpta_anulado = flag_oficio_rpta_anulado;
  }

  public String getId_estado_solicitud_confirmacion() {
    return id_estado_solicitud_confirmacion;
  }

  public void setId_estado_solicitud_confirmacion(String id_estado_solicitud_confirmacion) {
    this.id_estado_solicitud_confirmacion = id_estado_solicitud_confirmacion;
  }

  public Boolean getFlag_solicitud_cambio_titular() {
    return flag_solicitud_cambio_titular;
  }

  public void setFlag_solicitud_cambio_titular(Boolean flag_solicitud_cambio_titular) {
    this.flag_solicitud_cambio_titular = flag_solicitud_cambio_titular;
  }

  public String getId_tipo_oficio_respuesta_t() {
    return id_tipo_oficio_respuesta_t;
  }

  public void setId_tipo_oficio_respuesta_t(String id_tipo_oficio_respuesta_t) {
    this.id_tipo_oficio_respuesta_t = id_tipo_oficio_respuesta_t;
  }

}
