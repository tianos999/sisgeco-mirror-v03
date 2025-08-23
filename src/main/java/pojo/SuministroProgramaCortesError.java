package pojo;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class SuministroProgramaCortesError implements Serializable {

  private Long numInscripcion;
  private int error;

  public SuministroProgramaCortesError() {}

  public SuministroProgramaCortesError(Long numInscripcion, int error) {
    this.numInscripcion = numInscripcion;
    this.error = error;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public int getError() {
    return error;
  }

  public void setError(int error) {
    this.error = error;
  }
}
