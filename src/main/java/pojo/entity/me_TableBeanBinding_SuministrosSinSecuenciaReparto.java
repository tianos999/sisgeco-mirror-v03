package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacosta
 */
@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_SuministrosSinSecuenciaReparto.getSuminSinSecReparto",
    query = "select * from sp_fa_suministros_sinSecuencia_reparto(:id_provincia,:id_distrito,:id_ciclo);",
    resultSetMapping = "mappingMedidcionSumin_SinReparto")
@SqlResultSetMapping(name = "mappingMedidcionSumin_SinReparto",
    entities = {
        @EntityResult(entityClass = me_TableBeanBinding_SuministrosSinSecuenciaReparto.class,
            fields = {@FieldResult(name = "num_inscripcion", column = "num_inscrip"),
                @FieldResult(name = "cod_catastral", column = "cod_catastral"),
                @FieldResult(name = "direccion", column = "direccion")})})
public class me_TableBeanBinding_SuministrosSinSecuenciaReparto implements Serializable {

  @Id
  private Long num_inscripcion;
  private String cod_catastral;
  private String direccion;

  public me_TableBeanBinding_SuministrosSinSecuenciaReparto() {}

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

  public Long getNum_inscripcion() {
    return num_inscripcion;
  }

  public void setNum_inscripcion(Long num_inscripcion) {
    this.num_inscripcion = num_inscripcion;
  }
}
