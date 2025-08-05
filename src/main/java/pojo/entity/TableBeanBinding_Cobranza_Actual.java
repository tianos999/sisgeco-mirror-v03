package pojo.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.TableBeanBinding_Cobranza_ActualPK;

@Entity
// @IdClass(TableBeanBinding_Cobranza_Actual_IdCompuesto.class)
@NamedNativeQuery(name = "TableBeanBinding_Cobranza_Actual.consultar_cobranza_actual",
    query = "select * from sp_ger_consultar_cobranza_actual(:fechaHora)",
    resultSetMapping = "mappingTablaBeanBinding_Cobranza_Actual")
@SqlResultSetMapping(name = "mappingTablaBeanBinding_Cobranza_Actual",
    entities = {@EntityResult(entityClass = TableBeanBinding_Cobranza_Actual.class,
        fields = {@FieldResult(name = "tableBeanBinding_Cobranza_ActualPK.nivel", column = "nivel"),
            @FieldResult(name = "tableBeanBinding_Cobranza_ActualPK.posicion", column = "posicion"),
            @FieldResult(name = "descripcion", column = "descripcion"),
            @FieldResult(name = "montoRecaudado", column = "monto_recaudado")})})
public class TableBeanBinding_Cobranza_Actual implements Serializable {
  /*
   * @Id private Long nivel;
   * 
   * @Id private Long posicion;
   */
  @EmbeddedId
  TableBeanBinding_Cobranza_ActualPK tableBeanBinding_Cobranza_ActualPK;
  private String descripcion;
  private BigDecimal montoRecaudado;

  public TableBeanBinding_Cobranza_Actual() {}

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public BigDecimal getMontoRecaudado() {
    return montoRecaudado;
  }

  public void setMontoRecaudado(BigDecimal montoRecaudado) {
    this.montoRecaudado = montoRecaudado;
  }

  public TableBeanBinding_Cobranza_ActualPK getTableBeanBinding_Cobranza_ActualPK() {
    return tableBeanBinding_Cobranza_ActualPK;
  }

  public void setTableBeanBinding_Cobranza_ActualPK(
      TableBeanBinding_Cobranza_ActualPK tableBeanBinding_Cobranza_ActualPK) {
    this.tableBeanBinding_Cobranza_ActualPK = tableBeanBinding_Cobranza_ActualPK;
  }

  @Override
  public String toString() {
    return "TableBeanBinding_Cobranza_Actual{" + "tableBeanBinding_Cobranza_ActualPK="
        + tableBeanBinding_Cobranza_ActualPK.toString() + ", descripcion=" + descripcion
        + ", montoRecaudado=" + montoRecaudado + '}';
  }

}
