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
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatos",
        query = "select * from a_cmop_baja_recibos_datos2_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos2"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosDirecto",
        query = "select * from a_cmop_baja_recibos_datos2_sector(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:idSector);",
        resultSetMapping = "mapping_ReciboDatos2"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosPeriodoSuministro",
        query = "select * from a_cmop_baja_recibos_periodo_suministros_datos2(:anio,:mes,:suministros) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos2"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosPeriodoSuministroEspecial",
        query = "select * from a_cmop_baja_recibos_especial_suministros_datos2(:anio,:mes,:suministros) offset :offset limit :limit;",
        resultSetMapping = "mapping_ReciboDatos2")})
@SqlResultSetMapping(name = "mapping_ReciboDatos2",
    entities = {@EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Datos2.class,
        fields = {@FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
            @FieldResult(name = "fGetcodigocatastral", column = "f_getcodigocatastral"),
            @FieldResult(name = "numGrupo", column = "v_num_grupo"),
            @FieldResult(name = "idCorrRutaReparto", column = "v_id__corr_ruta_reparto"),
            @FieldResult(name = "numSecuenciaReparto", column = "v_num_secuencia_reparto"),
            @FieldResult(name = "rutacon", column = "v_rutacon")})})
public class fac_TableBeanBinding_Baja_Recibos_Datos2 implements Serializable {

  private static final long serialVersionUID = 1L;
  @Id
  @Column(name = "v_num_inscripcion")
  private BigInteger numInscripcion;
  @Column(name = "f_getcodigocatastral")
  private String fGetcodigocatastral;
  @Column(name = "v_num_grupo")
  private Integer numGrupo;
  @Column(name = "v_id__corr_ruta_reparto")
  private Integer idCorrRutaReparto;
  @Column(name = "v_num_secuencia_reparto")
  private Integer numSecuenciaReparto;
  @Column(name = "v_rutacon")
  private String rutacon;

  public fac_TableBeanBinding_Baja_Recibos_Datos2() {}

  public BigInteger getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(BigInteger numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getFGetcodigocatastral() {
    return fGetcodigocatastral;
  }

  public void setFGetcodigocatastral(String fGetcodigocatastral) {
    this.fGetcodigocatastral = fGetcodigocatastral;
  }

  public Integer getNumGrupo() {
    return numGrupo;
  }

  public void setNumGrupo(Integer numGrupo) {
    this.numGrupo = numGrupo;
  }

  public Integer getIdCorrRutaReparto() {
    return idCorrRutaReparto;
  }

  public void setIdCorrRutaReparto(Integer idCorrRutaReparto) {
    this.idCorrRutaReparto = idCorrRutaReparto;
  }

  public Integer getNumSecuenciaReparto() {
    return numSecuenciaReparto;
  }

  public void setNumSecuenciaReparto(Integer numSecuenciaReparto) {
    this.numSecuenciaReparto = numSecuenciaReparto;
  }

  public String getRutacon() {
    return rutacon;
  }

  public void setRutacon(String rutacon) {
    this.rutacon = rutacon;
  }
}
