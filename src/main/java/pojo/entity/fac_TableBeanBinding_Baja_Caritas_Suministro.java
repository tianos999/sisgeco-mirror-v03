package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.fac_TableBeanBinding_Baja_Caritas_SuministroPK;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroSector",
    query = "select * from a_cmop_baja_caritas_suministro_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector) offset :offset limit :limit;",
    resultSetMapping = "mappingCaritasSuministro"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroDirecto",
        query = "select * from a_cmop_baja_caritas_suministro_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector);",
        resultSetMapping = "mappingCaritasSuministro"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroIndividual",
        query = "select * from a_cmop_baja_caritas_suministro_individual(:anio,:mes,:suministros);",
        resultSetMapping = "mappingCaritasSuministro")})
@SqlResultSetMapping(name = "mappingCaritasSuministro",
    entities = {@EntityResult(entityClass = fac_TableBeanBinding_Baja_Caritas_Suministro.class,
        fields = {
            @FieldResult(name = "caritasSuministroPK.numInscripcion", column = "v_num_inscripcion"),
            @FieldResult(name = "caritasSuministroPK.idPeriodoAnio", column = "v_id_periodo_anio"),
            @FieldResult(name = "caritasSuministroPK.idPeriodoMes", column = "v_id_periodo_mes"),
            @FieldResult(name = "idCarita", column = "v_id_carita_t")})})
public class fac_TableBeanBinding_Baja_Caritas_Suministro implements Serializable {
	
  @EmbeddedId
  fac_TableBeanBinding_Baja_Caritas_SuministroPK caritasSuministroPK;
  private String idCarita;

  public fac_TableBeanBinding_Baja_Caritas_Suministro() {}

  public fac_TableBeanBinding_Baja_Caritas_SuministroPK getCaritasSuministroPK() {
    return caritasSuministroPK;
  }

  public void setCaritasSuministroPK(
      fac_TableBeanBinding_Baja_Caritas_SuministroPK caritasSuministroPK) {
    this.caritasSuministroPK = caritasSuministroPK;
  }

  public String getIdCarita() {
    return idCarita;
  }

  public void setIdCarita(String idCarita) {
    this.idCarita = idCarita;
  }
}
