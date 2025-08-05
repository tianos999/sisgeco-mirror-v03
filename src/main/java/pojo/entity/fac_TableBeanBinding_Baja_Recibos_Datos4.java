package pojo.entity;

import java.io.Serializable;
import java.math.BigInteger;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacosta
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatos",
        query = "select * from a_cmop_baja_recibos_datos4_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos4"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosDirecto",
        query = "select * from a_cmop_baja_recibos_datos4_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector);",
        resultSetMapping = "mapping_ReciboDatos4"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosPeriodoSuministro",
        query = "select * from a_cmop_baja_recibos_periodo_suministros_datos4(:anio,:mes,:suministros) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos4"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosPeriodoSuministroEspecial",
        query = "select * from a_cmop_baja_recibos_especial_suministros_datos4(:anio,:mes,:suministros) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos4")})
@SqlResultSetMapping(name = "mapping_ReciboDatos4",
    entities = {@EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Datos4.class,
        fields = {@FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
            @FieldResult(name = "nuu", column = "v_nuu"),
            @FieldResult(name = "horario", column = "v_horario"),
            @FieldResult(name = "cuu", column = "v_cuu"),
            @FieldResult(name = "tarifa", column = "v_tarifa")})})
public class fac_TableBeanBinding_Baja_Recibos_Datos4 implements Serializable {

  public String getCuu() {
    return cuu;
  }

  public void setCuu(String cuu) {
    this.cuu = cuu;
  }

  public String getHorario() {
    return horario;
  }

  public void setHorario(String horario) {
    this.horario = horario;
  }

  public BigInteger getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(BigInteger numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getNuu() {
    return nuu;
  }

  public void setNuu(String nuu) {
    this.nuu = nuu;
  }

  public String getTarifa() {
    return tarifa;
  }

  public void setTarifa(String tarifa) {
    this.tarifa = tarifa;
  }

  @Id
  @Column(name = "v_num_inscripcion")
  private BigInteger numInscripcion;
  private String nuu;
  private String horario;
  private String cuu;
  private String tarifa;
}
