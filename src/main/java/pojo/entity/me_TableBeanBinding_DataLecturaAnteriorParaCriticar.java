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
 * @author jacostap
 */
@Entity
@NamedNativeQuery(
    name = "me_TableBeanBinding_DataLecturaAnteriorParaCriticar.getDataLecturaAnteriorParaCriticar",
    query = "select * from sp_me_getdatalectura_anterior_para_criticar(:anio,:mes,:numInscripcion)",
    resultSetMapping = "mappingMe_TableBeanBinding_DataLecturaAnteriorParaCriticar")
@SqlResultSetMapping(name = "mappingMe_TableBeanBinding_DataLecturaAnteriorParaCriticar",
    entities = {
        @EntityResult(entityClass = me_TableBeanBinding_DataLecturaAnteriorParaCriticar.class,
            fields = {@FieldResult(name = "numSuministro", column = "v_num_inscripcion"),
                @FieldResult(name = "idMedidor", column = "v_id_medidor_lectura_anterior"),
                @FieldResult(name = "lecturaAnterior", column = "v_lectura_anterior"),
                @FieldResult(name = "limiteInferiorCriticaArribaDebajoPromedio",
                    column = "v_limite_inferior_arriba_debajo_promedio"),
                @FieldResult(name = "limiteSuperiorCriticaArribaDebajoPromedio",
                    column = "v_limite_superior_arriba_debajo_promedio"),
                @FieldResult(name = "limiteSuperiorCriticaAtipica",
                    column = "v_limite_superior_atipica"),
                @FieldResult(name = "categoriaSuministro", column = "v_categoria_suministro")})})
public class me_TableBeanBinding_DataLecturaAnteriorParaCriticar implements Serializable {

  public me_TableBeanBinding_DataLecturaAnteriorParaCriticar() {}

  public Long getNumSuministro() {
    return numSuministro;
  }

  public void setNumSuministro(Long numSuministro) {
    this.numSuministro = numSuministro;
  }

  public String getIdMedidor() {
    return idMedidor;
  }

  public void setIdMedidor(String idMedidor) {
    this.idMedidor = idMedidor;
  }

  public Integer getLecturaAnterior() {
    return lecturaAnterior;
  }

  public void setLecturaAnterior(Integer lecturaAnterior) {
    this.lecturaAnterior = lecturaAnterior;
  }

  public Integer getLimiteInferiorCriticaArribaDebajoPromedio() {
    return limiteInferiorCriticaArribaDebajoPromedio;
  }

  public void setLimiteInferiorCriticaArribaDebajoPromedio(
      Integer limiteInferiorCriticaArribaDebajoPromedio) {
    this.limiteInferiorCriticaArribaDebajoPromedio = limiteInferiorCriticaArribaDebajoPromedio;
  }

  public Integer getLimiteSuperiorCriticaArribaDebajoPromedio() {
    return limiteSuperiorCriticaArribaDebajoPromedio;
  }

  public void setLimiteSuperiorCriticaArribaDebajoPromedio(
      Integer limiteSuperiorCriticaArribaDebajoPromedio) {
    this.limiteSuperiorCriticaArribaDebajoPromedio = limiteSuperiorCriticaArribaDebajoPromedio;
  }

  public Integer getLimiteSuperiorCriticaAtipica() {
    return limiteSuperiorCriticaAtipica;
  }

  public void setLimiteSuperiorCriticaAtipica(Integer limiteSuperiorCriticaAtipica) {
    this.limiteSuperiorCriticaAtipica = limiteSuperiorCriticaAtipica;
  }

  public String getCategoriaSuministro() {
    return categoriaSuministro;
  }

  public void setCategoriaSuministro(String categoriaSuministro) {
    this.categoriaSuministro = categoriaSuministro;
  }

  @Id
  private Long numSuministro;
  private String idMedidor;
  private Integer lecturaAnterior;
  private Integer limiteInferiorCriticaArribaDebajoPromedio;
  private Integer limiteSuperiorCriticaArribaDebajoPromedio;
  private Integer limiteSuperiorCriticaAtipica;
  private String categoriaSuministro;
}
