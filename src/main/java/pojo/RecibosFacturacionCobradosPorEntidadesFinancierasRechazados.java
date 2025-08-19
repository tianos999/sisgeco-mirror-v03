package pojo;

/**
 *
 * @author Administrador
 */
public class RecibosFacturacionCobradosPorEntidadesFinancierasRechazados
    extends RecibosFacturacionCobradosPorEntidadesFinancieras {

  private String motivoObservacion;

  public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados() {}

  public String getMotivoObservacion() {
    return motivoObservacion;
  }

  public void setMotivoObservacion(String motivoObservacion) {
    this.motivoObservacion = motivoObservacion;
  }

}
