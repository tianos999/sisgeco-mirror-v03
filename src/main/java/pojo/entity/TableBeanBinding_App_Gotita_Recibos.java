/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_App_Gotita_Recibos.sp_app_gotita_recibos",
    query = "select * from sp_app_gotita_recibos(:num_suministro);",
    resultSetMapping = "mapping_TableBeanBinding_App_Gotita_Recibos")
@SqlResultSetMapping(name = "mapping_TableBeanBinding_App_Gotita_Recibos",
    entities = {@EntityResult(entityClass = TableBeanBinding_App_Gotita_Recibos.class)})
public class TableBeanBinding_App_Gotita_Recibos implements Serializable {

  @Id
  private String nroinscripcion;
  private String serie;
  private String nrodocumento;
  private String mes;
  private String anio;
  private String nrofacturacion;
  private String total;

  public TableBeanBinding_App_Gotita_Recibos() {}

  public String getNroinscripcion() {
    return nroinscripcion;
  }

  public void setNroinscripcion(String nroinscripcion) {
    this.nroinscripcion = nroinscripcion;
  }

  public String getSerie() {
    return serie;
  }

  public void setSerie(String serie) {
    this.serie = serie;
  }

  public String getNrodocumento() {
    return nrodocumento;
  }

  public void setNrodocumento(String nrodocumento) {
    this.nrodocumento = nrodocumento;
  }

  public String getMes() {
    return mes;
  }

  public void setMes(String mes) {
    this.mes = mes;
  }

  public String getAnio() {
    return anio;
  }

  public void setAnio(String anio) {
    this.anio = anio;
  }

  public String getNrofacturacion() {
    return nrofacturacion;
  }

  public void setNrofacturacion(String nrofacturacion) {
    this.nrofacturacion = nrofacturacion;
  }

  public String getTotal() {
    return total;
  }

  public void setTotal(String total) {
    this.total = total;
  }

}
