package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.TableBeanBinding_SecuenciaRepartoPK;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_SecuenciaReparto.getListaSecuenciaReparto",
    query = "select * from f_getsecuenciareparto(:numCorrRuta);",
    resultSetMapping = "mappingTableBeanBinding_SecuenciaReparto")
@SqlResultSetMapping(name = "mappingTableBeanBinding_SecuenciaReparto",
    entities = {@EntityResult(entityClass = TableBeanBinding_SecuenciaReparto.class,
        fields = {
            @FieldResult(name = "pkTableBeanBindingSecuencia_reparto.numSecReparto",
                column = "num_sec_reparto"),
            @FieldResult(name = "pkTableBeanBindingSecuencia_reparto.numInscripcion",
                column = "num_inscripcion"),
            @FieldResult(name = "codCatastral", column = "cod_catastral"),
            @FieldResult(name = "habilitado", column = "habilitada")})})
public class TableBeanBinding_SecuenciaReparto implements Serializable {

  @EmbeddedId
  TableBeanBinding_SecuenciaRepartoPK pkTableBeanBindingSecuencia_reparto;
  private String codCatastral;
  private boolean habilitado;

  public TableBeanBinding_SecuenciaReparto() {}

  public boolean isHabilitado() {
    return habilitado;
  }

  public void setHabilitado(boolean habilitado) {
    this.habilitado = habilitado;
  }

  public TableBeanBinding_SecuenciaRepartoPK getPkTableBeanBindingSecuencia_reparto() {
    return pkTableBeanBindingSecuencia_reparto;
  }

  public void setPkTableBeanBindingSecuencia_reparto(
      TableBeanBinding_SecuenciaRepartoPK pkTableBeanBindingSecuencia_reparto) {
    this.pkTableBeanBindingSecuencia_reparto = pkTableBeanBindingSecuencia_reparto;
  }

  public String getCodCatastral() {
    return codCatastral;
  }

  public void setCodCatastral(String codCatastral) {
    this.codCatastral = codCatastral;
  }

}
