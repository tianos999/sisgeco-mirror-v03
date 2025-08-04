package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_ObjetoTipo.getSituacionConexion",
    query = "select * from f_getdescobjetos_desccampo(:nombreColumna)",
    resultSetMapping = "mappingObjetoTipo")
@SqlResultSetMapping(name = "mappingObjetoTipo",
    entities = {@EntityResult(entityClass = ca_TableBeanBinding_ObjetoTipo.class,
        fields = {@FieldResult(name = "idObjetoTipo", column = "id_objeto_tipo"),
            @FieldResult(name = "descripcion", column = "descripcion")})})
public class ca_TableBeanBinding_ObjetoTipo implements Serializable {
  @Id
  private String idObjetoTipo;
  private String descripcion;

  public ca_TableBeanBinding_ObjetoTipo() {}

  public ca_TableBeanBinding_ObjetoTipo(String idObjetoTipo, String descripcion) {
    this.idObjetoTipo = idObjetoTipo;
    this.descripcion = descripcion;
  }

  public String getIdObjetoTipo() {
    return idObjetoTipo;
  }

  public void setObjetoTipo(String idObjetoTipo) {
    this.idObjetoTipo = idObjetoTipo;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

}
