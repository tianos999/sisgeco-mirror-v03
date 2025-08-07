package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_Detalle_PlanMantenimientoPreventivo.getDetalle",
        query = "select * from sp_cmed_previo_Plan_mantenimiento(:param01,:listProvincias,:listDistritos,:cod_sector,:cod_cate,:cod_urba,:cod_calle,:meses,:anio,:id_marca,:id_diametro,:volumen,:id_grupo,:cantTemp);",
        resultSetMapping = "mappingDetalle_PlanPreventivo"),
    @NamedNativeQuery(name = "TableBeanBinding_Detalle_PlanMantenimientoCorrectivo.getDetalle",
        query = "select * from sp_cmed_previo_plan_mantenimiento_correctivo(:listProvincias,:listDistritos,:cod_cate,:num_anios,:reclamo);",
        resultSetMapping = "mappingDetalle_PlanPreventivo")})
@SqlResultSetMapping(name = "mappingDetalle_PlanPreventivo",
    entities = {
        @EntityResult(entityClass = TableBeanBinding_Detalle_PlanMantenimientoPreventivo.class,
            fields = {@FieldResult(name = "id_provincia", column = "id_provincia"),
                @FieldResult(name = "id_distrito", column = "id_distrito"),
                @FieldResult(name = "id_medidor", column = "id_medidor"),
                @FieldResult(name = "num_inscripcion", column = "num_inscripcion")})})
public class TableBeanBinding_Detalle_PlanMantenimientoPreventivo implements Serializable {
  
  // pregi character varying, OUT pzona character varying, OUT pdireccion character varying, OUT
  // psectorcom integer, OUT pdesloca character varying, OUT pdescalle character varying, OUT
  // pdesurba character varying, OUT pdesestado character varying, OUT pdessitu character varying,
  // OUT pflagreclamo

  @Id
  @GeneratedValue
  private Integer num_inscripcion;
  private String id_medidor;
  private Integer id_provincia;
  private Integer id_distrito;

  public TableBeanBinding_Detalle_PlanMantenimientoPreventivo() {}

  public TableBeanBinding_Detalle_PlanMantenimientoPreventivo(Integer num_inscripcion,
      String id_medidor, Integer id_provincia, Integer id_distrito) {
    this.num_inscripcion = num_inscripcion;
    this.id_medidor = id_medidor;
    this.id_provincia = id_provincia;
    this.id_distrito = id_distrito;
  }

  public Integer getId_distrito() {
    return id_distrito;
  }

  public void setId_distrito(Integer id_distrito) {
    this.id_distrito = id_distrito;
  }

  public String getId_medidor() {
    return id_medidor;
  }

  public void setId_medidor(String id_medidor) {
    this.id_medidor = id_medidor;
  }

  public Integer getId_provincia() {
    return id_provincia;
  }

  public void setId_provincia(Integer id_provincia) {
    this.id_provincia = id_provincia;
  }

  public Integer getNum_inscripcion() {
    return num_inscripcion;
  }

  public void setNum_inscripcion(Integer num_inscripcion) {
    this.num_inscripcion = num_inscripcion;
  }

}
