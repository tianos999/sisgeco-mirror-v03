package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "TableBeanBinding_PredioPorSuministro.getPredioPorSuministro",
    query = "select * from sp_ca_buscarprediopordireccion(:idProvincia,:idDistrito,:numZona,:numVia,:manzana,:lote,:numero);",
    resultSetMapping = "mappingPredioPorSuministro")
@SqlResultSetMapping(name = "mappingPredioPorSuministro",
    entities = {@EntityResult(entityClass = ca_TableBeanBinding_PredioPorSuministro.class,
        fields = {@FieldResult(name = "predio", column = "predio"),
            @FieldResult(name = "referencia", column = "ref"),
            @FieldResult(name = "vecino", column = "vecino"),
            @FieldResult(name = "codCatastral", column = "codcatastral")})})
public class ca_TableBeanBinding_PredioPorSuministro implements Serializable {

  @Id
  private long predio;
  private String referencia;
  private boolean vecino;
  private String codCatastral;

  public ca_TableBeanBinding_PredioPorSuministro(Long predio, String referencia, boolean vecino) {
    this.predio = predio;
    this.referencia = referencia;
    this.vecino = vecino;
  }

  public ca_TableBeanBinding_PredioPorSuministro() {}

  public Long getPredio() {
    return predio;
  }

  public void setPredio(Long predio) {
    this.predio = predio;
  }

  public String getReferencia() {
    return referencia;
  }

  public void setReferencia(String referencia) {
    this.referencia = referencia;
  }

  public boolean isVecino() {
    return vecino;
  }

  public void setVecino(boolean vecino) {
    this.vecino = vecino;
  }

  public String getCodCatastral() {
    return codCatastral;
  }

  public void setCodCatastral(String codCatastral) {
    this.codCatastral = codCatastral;
  }

}
