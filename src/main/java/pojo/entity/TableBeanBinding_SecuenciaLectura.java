package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.TableBeanBinding_SecuenciaLecturaPK;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_SecuenciaLectura.getListaSecuenciaLectura",
    query = "select * from f_getSecuenciaLecturas(:numCorrRuta);",
    resultSetMapping = "mappingTableBeanBinding_SecuenciaLectura")
@SqlResultSetMapping(name = "mappingTableBeanBinding_SecuenciaLectura",
    entities = {@EntityResult(entityClass = TableBeanBinding_SecuenciaLectura.class, fields = {
        @FieldResult(name = "codCatastral", column = "cod_catastral"),
        @FieldResult(name = "pkTableBeanBindingSecuencia_lectura.numSecLectura",
            column = "num_sec_lectura"),
        @FieldResult(name = "pkTableBeanBindingSecuencia_lectura.numInscripcion",
            column = "num_inscripcion"),
        @FieldResult(name = "habilitado", column = "habilitada")})})
public class TableBeanBinding_SecuenciaLectura implements Serializable {

  @EmbeddedId
  TableBeanBinding_SecuenciaLecturaPK pkTableBeanBindingSecuencia_lectura;
  private String codCatastral;
  private boolean habilitado;
  public TableBeanBinding_SecuenciaLectura() {}

  public boolean isHabilitado() {
    return habilitado;
  }

  public void setHabilitado(boolean habilitado) {
    this.habilitado = habilitado;
  }

  public TableBeanBinding_SecuenciaLecturaPK getPkTableBeanBindingSecuencia_lectura() {
    return pkTableBeanBindingSecuencia_lectura;
  }

  public void setPkTableBeanBindingSecuencia_lectura(
      TableBeanBinding_SecuenciaLecturaPK pkTableBeanBindingSecuencia_lectura) {
    this.pkTableBeanBindingSecuencia_lectura = pkTableBeanBindingSecuencia_lectura;
  }

  public String getCodCatastral() {
    return codCatastral;
  }

  public void setCodCatastral(String codCatastral) {
    this.codCatastral = codCatastral;
  }

}
