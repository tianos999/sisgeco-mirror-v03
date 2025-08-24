package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author Luis Gabriel
 */
@Embeddable
public class Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK implements Serializable {
	
  private Integer cod_concepto;
  private String descripcion;

  public Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK() {}

  public Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK(Integer cod_concepto,
      String descripcion) {
    this.cod_concepto = cod_concepto;
    this.descripcion = descripcion;
  }

  public Integer getCod_concepto() {
    return cod_concepto;
  }

  public void setCod_concepto(Integer cod_concepto) {
    this.cod_concepto = cod_concepto;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  @Override
  public boolean equals(Object o) {
  	if (this == o) {
  		return true;
  	}
  	
  	if (o == null || getClass() != o.getClass()) {
  		return false;
  	}
  	
  	Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK that = (Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK) o;
  	
  	boolean condition01 = Objects.equals(cod_concepto, that.cod_concepto);
  	boolean condition02 = Objects.equals(descripcion, that.descripcion);
  	
  	return condition01 && condition02;
  }

  @Override
  public int hashCode() {
  	return Objects.hash(cod_concepto, descripcion);
  }
}
