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
@NamedNativeQuery(name = "TableBeanBinding_App_Gotita_Pagos.sp_app_gotita_pagos",
    query = "select * from sp_app_gotita_pagos(:num_suministro);",
    resultSetMapping = "mapping_TableBeanBinding_App_Gotita_Pagos")
@SqlResultSetMapping(name = "mapping_TableBeanBinding_App_Gotita_Pagos",
    entities = {@EntityResult(entityClass = TableBeanBinding_App_Gotita_Pagos.class)})
public class TableBeanBinding_App_Gotita_Pagos implements Serializable {

  @Id
  private Long idcorrrecaudaciondiaria;
  private String fechapago;
  private String horapago;
  private String lugarpago;
  private String serie;
  private String documento;
  private String montopago;

  public TableBeanBinding_App_Gotita_Pagos() {}

  public Long getIdcorrrecaudaciondiaria() {
    return idcorrrecaudaciondiaria;
  }

  public void setIdcorrrecaudaciondiaria(Long idcorrrecaudaciondiaria) {
    this.idcorrrecaudaciondiaria = idcorrrecaudaciondiaria;
  }

  public String getFechapago() {
    return fechapago;
  }

  public void setFechapago(String fechapago) {
    this.fechapago = fechapago;
  }

  public String getHorapago() {
    return horapago;
  }

  public void setHorapago(String horapago) {
    this.horapago = horapago;
  }

  public String getLugarpago() {
    return lugarpago;
  }

  public void setLugarpago(String lugarpago) {
    this.lugarpago = lugarpago;
  }

  public String getSerie() {
    return serie;
  }

  public void setSerie(String serie) {
    this.serie = serie;
  }

  public String getDocumento() {
    return documento;
  }

  public void setDocumento(String documento) {
    this.documento = documento;
  }

  public String getMontopago() {
    return montopago;
  }

  public void setMontopago(String montopago) {
    this.montopago = montopago;
  }
}
