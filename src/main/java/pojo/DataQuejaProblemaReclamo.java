package pojo;

import pojo.entity.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.entity.ca_TableBeanBinding_BuscarProblemaReclamo;

/**
 *
 * @author EYLER CRUZ
 */
public class DataQuejaProblemaReclamo {

  private TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro;
  private ca_TableBeanBinding_BuscarProblemaReclamo dataProblemaReclamo;
  private String mensaje;

  public TableBeanBinding_BuscarPredioPorNumInscripcion getPredioSuministro() {
    return predioSuministro;
  }

  public void setPredioSuministro(TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro) {
    this.predioSuministro = predioSuministro;
  }

  public ca_TableBeanBinding_BuscarProblemaReclamo getDataProblemaReclamo() {
    return dataProblemaReclamo;
  }

  public void setDataProblemaReclamo(
      ca_TableBeanBinding_BuscarProblemaReclamo dataProblemaReclamo) {
    this.dataProblemaReclamo = dataProblemaReclamo;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }
}
