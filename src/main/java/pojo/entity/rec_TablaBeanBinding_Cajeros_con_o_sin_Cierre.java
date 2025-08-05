/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package pojo.entity;

/**
 *
 * @author pk
 */
import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre.getCajeros_CS_Cierre",
        query = " select * from sp_rec_cajeros_con_sin_cierre(:idOficina,:fechaAutorizada)",
        resultSetMapping = "mappingCajerosCierres"), // Se
                                                     // usa
                                                     // para
                                                     // autorizar
                                                     // Recaudadores
                                                     // Sin
                                                     // Cierre
    @NamedNativeQuery(
        name = "rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre.getCajeros_CS_CierreTodos",
        query = " select * from sp_rec_cajeros_con_sin_cierre_todos(:idOficina,:fechaAutorizada)",
        resultSetMapping = "mappingCajerosCierres")// Se
                                                   // usa
                                                   // para
                                                   // ver
                                                   // Cierre
                                                   // de
                                                   // Cajas
                                                   // (Recaudacion->Cierre
                                                   // de
                                                   // Cajas)
})
@SqlResultSetMapping(name = "mappingCajerosCierres",
    entities = {@EntityResult(entityClass = rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre.class,
        fields = {@FieldResult(name = "tipo", column = "tipo"),
            @FieldResult(name = "dni_recaudador", column = "dni_recaudador"),
            @FieldResult(name = "recaudador", column = "recaudador"),
            @FieldResult(name = "monto", column = "monto"),
            @FieldResult(name = "grupo", column = "grupo")})})
public class rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre implements Serializable {

  Integer tipo;
  @Id
  String dni_recaudador;
  String recaudador;
  Double monto;
  String grupo;

  public rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre(Integer tipo, String dni_recaudador,
      String recaudador, Double monto) {
    this.tipo = tipo;
    this.dni_recaudador = dni_recaudador;
    this.recaudador = recaudador;
    this.monto = monto;
  }

  public Integer getTipo() {
    return tipo;
  }

  public void setTipo(Integer tipo) {
    this.tipo = tipo;
  }

  public rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre() {}

  public String getDni_recaudador() {
    return dni_recaudador;
  }

  public void setDni_recaudador(String dni_recaudador) {
    this.dni_recaudador = dni_recaudador;
  }

  public Double getMonto() {
    return monto;
  }

  public void setMonto(Double monto) {
    this.monto = monto;
  }

  public String getRecaudador() {
    return recaudador;
  }

  public void setRecaudador(String recaudador) {
    this.recaudador = recaudador;
  }

  public String getGrupo() {
    return grupo;
  }

  public void setGrupo(String grupo) {
    this.grupo = grupo;
  }

}
