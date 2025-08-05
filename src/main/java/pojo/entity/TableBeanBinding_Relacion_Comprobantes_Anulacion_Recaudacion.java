/*
 * To change this license header, choose License Headers in Project Properties. To change this
 * template file, choose Tools | Templates and open the template in the editor.
 */
package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacion",
    query = "select * from sp_rec_anular_recaudacion_por_ticket(:nroTicket,:idUsuarioAnulacion,:motivoAnulacion);",
    resultSetMapping = "mappingAnulacionRecaudacion"),
    @NamedNativeQuery(
        name = "TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacionNoTRACE",
        query = "select * from sp_rec_anular_recaudacion_simple_desde_ticket(:nroTicket,:idUsuarioAnulacion,:motivoAnulacion);",
        resultSetMapping = "mappingAnulacionRecaudacion")})
@SqlResultSetMapping(name = "mappingAnulacionRecaudacion",
    entities = {@EntityResult(
        entityClass = TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.class,
        fields = {@FieldResult(name = "serieComprobante", column = "s_serie"),
            @FieldResult(name = "numeroComprobante", column = "codigo"),
            @FieldResult(name = "verificacionComprobante", column = "verificacion"),
            @FieldResult(name = "numInscripcion", column = "v_suministro"),
            @FieldResult(name = "comprobanteAnulado", column = "anulado"),
            @FieldResult(name = "tipoDocumento", column = "v_tipo_documento")})})
public class TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion implements Serializable {
  private String serieComprobante;
  @Id
  private String numeroComprobante;
  private String verificacionComprobante;
  private Long numInscripcion;
  private Boolean comprobanteAnulado;
  private String tipoDocumento;

  public TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion() {}

  public String getSerieComprobante() {
    return serieComprobante;
  }

  public void setSerieComprobante(String serieComprobante) {
    this.serieComprobante = serieComprobante;
  }

  public String getNumeroComprobante() {
    return numeroComprobante;
  }

  public void setNumeroComprobante(String numeroComprobante) {
    this.numeroComprobante = numeroComprobante;
  }

  public String getVerificacionComprobante() {
    return verificacionComprobante;
  }

  public void setVerificacionComprobante(String verificacionComprobante) {
    this.verificacionComprobante = verificacionComprobante;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public Boolean getComprobanteAnulado() {
    return comprobanteAnulado;
  }

  public void setComprobanteAnulado(Boolean comprobanteAnulado) {
    this.comprobanteAnulado = comprobanteAnulado;
  }

  public String getTipoDocumento() {
    return tipoDocumento;
  }

  public void setTipoDocumento(String tipoDocumento) {
    this.tipoDocumento = tipoDocumento;
  }
}
