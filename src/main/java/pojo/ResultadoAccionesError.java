package pojo;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class ResultadoAccionesError implements Serializable {
	
  private Long id;
  private Long numInscripcion;
  private Integer codTipoAccion;
  private int error;

  public ResultadoAccionesError() {}

  public ResultadoAccionesError(Long id, Long numInscripcion, Integer codTipoAccion, int error) {
    this.id = id;
    this.numInscripcion = numInscripcion;
    this.codTipoAccion = codTipoAccion;
    this.error = error;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public int getError() {
    return error;
  }

  public void setError(int error) {
    this.error = error;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public Integer getCodTipoAccion() {
    return codTipoAccion;
  }

  public void setCodTipoAccion(Integer codTipoAccion) {
    this.codTipoAccion = codTipoAccion;
  }

}
