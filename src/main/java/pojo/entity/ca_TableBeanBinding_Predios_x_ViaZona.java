package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author USUARIO
 */

@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "ca_TableBeanBinding_Predios_x_ViaZona.getPredios_x_ViaZona",
    query = "select * from sp_ca_buscarpredios_SinSumin_regsumin(:id_provincia,:id_distrito,:num_via,:num_zona,:id_manzana,:id_lote,:id_subLote);",
    resultSetMapping = "mappingCatastro2"),
    @NamedNativeQuery(name = "ca_TableBeanBinding_Predios_x_ViaZona.getTodosPredios_Direccion",
        query = "select * from sp_ca_buscarTodospredios_direccion(:id_provincia,:id_distrito,:num_via,:num_zona,:id_manzana,:id_lote,:id_subLote);",
        resultSetMapping = "mappingCatastro2")

})
@SqlResultSetMapping(name = "mappingCatastro2",
    entities = {@EntityResult(entityClass = ca_TableBeanBinding_Predios_x_ViaZona.class,
        fields = {@FieldResult(name = "num_predio", column = "num_predio"),
            @FieldResult(name = "direccion", column = "direccion")})})
public class ca_TableBeanBinding_Predios_x_ViaZona implements Serializable {

  @Id
  private int num_predio;
  private String direccion;

  public ca_TableBeanBinding_Predios_x_ViaZona() {}

  public ca_TableBeanBinding_Predios_x_ViaZona(int num_predio, String direccion) {
    this.num_predio = num_predio;
    this.direccion = direccion;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public int getNum_predio() {
    return num_predio;
  }

  public void setNum_predio(int num_predio) {
    this.num_predio = num_predio;
  }

}
