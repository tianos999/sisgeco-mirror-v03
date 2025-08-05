package pojo.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(
        name = "mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleRecibosSumin",
        query = "select * from sp_mac_rep_recibo_detalle_facturacion(:id_corr_recfac)",
        resultSetMapping = "mappingMac_DetalleRecibosSumin"),
    @NamedNativeQuery(
        name = "mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleNotaSumin",
        query = "select * from sp_mac_rep_recibo_detalle_nota(:id_corrTbNota)",
        resultSetMapping = "mappingMac_DetalleRecibosSumin"),})
@SqlResultSetMapping(name = "mappingMac_DetalleRecibosSumin", entities = {@EntityResult(
    entityClass = mac_TableBeanBinding_Detalle_Recibos_x_Suministro.class,
    fields = {
        @FieldResult(name = "mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK.cod_concepto",
            column = "cod_concepto"),
        @FieldResult(name = "mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK.descripcion",
            column = "descripcion"),
        @FieldResult(name = "no_imponible", column = "no_imponible"),
        @FieldResult(name = "precio", column = "precio")})})
public class mac_TableBeanBinding_Detalle_Recibos_x_Suministro implements Serializable {

  @EmbeddedId
  Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK;
  BigDecimal no_imponible;
  BigDecimal precio;

  public mac_TableBeanBinding_Detalle_Recibos_x_Suministro() {}

  public mac_TableBeanBinding_Detalle_Recibos_x_Suministro(
      Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK,
      String descripcion, BigDecimal no_imponible, BigDecimal precio) {
    this.mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK =
        mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK;
    this.no_imponible = no_imponible;
    this.precio = precio;
  }

  public Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK getMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK() {
    return mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK;
  }

  public void setMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK(
      Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK) {
    this.mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK =
        mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK;
  }

  public BigDecimal getNo_imponible() {
    return no_imponible;
  }

  public void setNo_imponible(BigDecimal no_imponible) {
    this.no_imponible = no_imponible;
  }

  public BigDecimal getPrecio() {
    return precio;
  }

  public void setPrecio(BigDecimal precio) {
    this.precio = precio;
  }

}
