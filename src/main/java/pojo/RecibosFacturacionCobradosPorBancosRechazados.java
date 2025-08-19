package pojo;

/**
 *
 * @author jacosta
 */
public class RecibosFacturacionCobradosPorBancosRechazados
    extends RecibosFacturacionCobradosPorBancos {

  public RecibosFacturacionCobradosPorBancosRechazados() {}

  public String getMotivoObservacion() {
    return motivoObservacion;
  }

  public void setMotivoObservacion(String motivoObservacion) {
    this.motivoObservacion = motivoObservacion;
  }

  private String motivoObservacion;
}
