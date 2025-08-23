package pojo;

/**
 *
 * @author Roberto Carlos
 */
public class DatosDocumentoNotificar {

  ObjetoNegociacion objetoNegociacion;

  public DatosDocumentoNotificar() {}

  public DatosDocumentoNotificar(ObjetoNegociacion objetoNegociacion) {
    this.objetoNegociacion = objetoNegociacion;
  }

  public ObjetoNegociacion getObjetoNegociacion() {
    return objetoNegociacion;
  }

  public void setObjetoNegociacion(ObjetoNegociacion objetoNegociacion) {
    this.objetoNegociacion = objetoNegociacion;
  }
}
