package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_SuministrosSinSecuenciaLect.getSuminSinSecLect",
    query = "select * from sp_me_suministros_sinSecuencia_lectura(:id_provincia,:id_distrito,:id_ciclo);",
    resultSetMapping = "mappingMedidcionSumin_SinSec")
@SqlResultSetMapping(name = "mappingMedidcionSumin_SinSec",
    entities = {@EntityResult(entityClass = me_TableBeanBinding_SuministrosSinSecuenciaLect.class,
        fields = {@FieldResult(name = "num_inscripcion", column = "num_inscrip"),
            @FieldResult(name = "cod_catastral", column = "cod_catastral"),
            @FieldResult(name = "direccion", column = "direccion"),
            @FieldResult(name = "id_medidor", column = "id_medi")})})
public class me_TableBeanBinding_SuministrosSinSecuenciaLect implements Serializable {
  @Id
  private Long num_inscripcion;
  private String cod_catastral;
  private String direccion;
  private String id_medidor;

  public me_TableBeanBinding_SuministrosSinSecuenciaLect() {}

  public me_TableBeanBinding_SuministrosSinSecuenciaLect(Long num_inscripcion, String cod_catastral,
      String direccion, String id_medidor) {
    this.num_inscripcion = num_inscripcion;
    this.cod_catastral = cod_catastral;
    this.direccion = direccion;
    this.id_medidor = id_medidor;
  }

  public String getCod_catastral() {
    return cod_catastral;
  }

  public void setCod_catastral(String cod_catastral) {
    this.cod_catastral = cod_catastral;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public String getId_medidor() {
    return id_medidor;
  }

  public void setId_medidor(String id_medidor) {
    this.id_medidor = id_medidor;
  }

  public Long getNum_inscripcion() {
    return num_inscripcion;
  }

  public void setNum_inscripcion(Long num_inscripcion) {
    this.num_inscripcion = num_inscripcion;
  }

}
