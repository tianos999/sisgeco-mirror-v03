package pojo;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class SuministrosCargaTrabajoOperadorError implements Serializable {
	
  private Long numInscripcion;
  private int error;

  public SuministrosCargaTrabajoOperadorError() {}

  public SuministrosCargaTrabajoOperadorError(Long numInscripcion, int error) {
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
