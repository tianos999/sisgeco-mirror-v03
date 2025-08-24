package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class TableBeanBinding_SecuenciaLecturaPK implements Serializable {
	
  private Integer numSecLectura;
  private long numInscripcion;

  public TableBeanBinding_SecuenciaLecturaPK() {}

  public Integer getNumSecLectura() {
    return numSecLectura;
  }

  public void setNumSecLectura(Integer numSecLectura) {
    this.numSecLectura = numSecLectura;
  }

  public long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  @Override
  public boolean equals(Object o) {
  	if (this == o) {
  		return true;
  	}
  	
  	if (o == null || getClass() != o.getClass()) {
  		return false;
  	}
  	
  	TableBeanBinding_SecuenciaLecturaPK that = (TableBeanBinding_SecuenciaLecturaPK) o;
  	
  	boolean condition01 = Objects.equals(numSecLectura, that.numSecLectura);
  	boolean condition02 = Objects.equals(numInscripcion, that.numInscripcion);
  	
  	return condition01 && condition02;
  }

  @Override
  public int hashCode() {
  	return Objects.hash(numSecLectura, numInscripcion);
  }
}
