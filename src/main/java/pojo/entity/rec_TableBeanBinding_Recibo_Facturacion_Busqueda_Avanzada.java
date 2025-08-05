/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package pojo.entity;

import java.io.Serializable;
import java.math.BigInteger;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada.getRecibosFacturacion_x_numInscripcion",
    query = "select * from sp_rec_recibos_facturacion_busquedaavanzada(:num_inscripcion,:anulados,:soloRecibosPendientes);",
    resultSetMapping = "mappingReciboFacturacionBusquedaAvanzada")})
@SqlResultSetMapping(name = "mappingReciboFacturacionBusquedaAvanzada",
    entities = {
        @EntityResult(entityClass = rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada.class,
            fields = {@FieldResult(name = "idCorrRecfac", column = "id_corr_recfac"),
                @FieldResult(name = "codigoRecibo", column = "codigo_recibo"), // todo concatenado
                @FieldResult(name = "reccolSerie", column = "reccol_serie"),
                @FieldResult(name = "reccolCodigo", column = "reccol_codigo"),
                @FieldResult(name = "reccolVerificacion", column = "reccol_verificacion"),
                @FieldResult(name = "nombreCompleto", column = "nombre_completo"),
                @FieldResult(name = "direccion", column = "direccion"),
                @FieldResult(name = "totalPendiente", column = "total_pendiente"),
                @FieldResult(name = "fechaVencimiento", column = "fecha_vencimiento")})})

public class rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada implements Serializable {

  @Id
  private BigInteger idCorrRecfac;
  private String codigoRecibo;
  private String reccolSerie;
  private String reccolCodigo;
  private String reccolVerificacion;
  private String nombreCompleto;
  private String direccion;
  private Double totalPendiente;
  // private Short idEstadoReciboT;Por ahora solo se mostraran los de estado 1
  private String fechaVencimiento;

  public rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada() {

  }

  public String getCodigoRecibo() {
    return codigoRecibo;
  }

  public void setCodigoRecibo(String codigoRecibo) {
    this.codigoRecibo = codigoRecibo;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public String getFechaVencimiento() {
    return fechaVencimiento;
  }

  public void setFechaVencimiento(String fechaVencimiento) {
    this.fechaVencimiento = fechaVencimiento;
  }

  public Double getTotalPendiente() {
    return totalPendiente;
  }

  public void setTotalPendiente(Double totalPendiente) {
    this.totalPendiente = totalPendiente;
  }

  public BigInteger getIdCorrRecfac() {
    return idCorrRecfac;
  }

  public void setIdCorrRecfac(BigInteger idCorrRecfac) {
    this.idCorrRecfac = idCorrRecfac;
  }

  public String getNombreCompleto() {
    return nombreCompleto;
  }

  public void setNombreCompleto(String nombreCompleto) {
    this.nombreCompleto = nombreCompleto;
  }

  public String getReccolCodigo() {
    return reccolCodigo;
  }

  public void setReccolCodigo(String reccolCodigo) {
    this.reccolCodigo = reccolCodigo;
  }

  public String getReccolSerie() {
    return reccolSerie;
  }

  public void setReccolSerie(String reccolSerie) {
    this.reccolSerie = reccolSerie;
  }

  public String getReccolVerificacion() {
    return reccolVerificacion;
  }

  public void setReccolVerificacion(String reccolVerificacion) {
    this.reccolVerificacion = reccolVerificacion;
  }

  @Override
  public String toString() {
    return "rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada{" + "idCorrRecfac="
        + idCorrRecfac + ", codigoRecibo=" + codigoRecibo + ", reccolSerie=" + reccolSerie
        + ", reccolCodigo=" + reccolCodigo + ", reccolVerificacion=" + reccolVerificacion
        + ", nombreCompleto=" + nombreCompleto + ", direccion=" + direccion + ", totalPendiente="
        + totalPendiente + ", fechaVencimiento=" + fechaVencimiento + '}';
  }
}
