package pojo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author Administrador
 */
public class RecibosFacturacionCobradosPorEntidadesFinancierasObservados implements Serializable {

  private ArrayList<RecibosFacturacionCobradosPorEntidadesFinancierasRechazados> listaRecibosObservados;

  public RecibosFacturacionCobradosPorEntidadesFinancierasObservados() {}

  public ArrayList<RecibosFacturacionCobradosPorEntidadesFinancierasRechazados> getListaRecibosObservados() {
    return listaRecibosObservados;
  }

  public void setListaRecibosObservados(
      ArrayList<RecibosFacturacionCobradosPorEntidadesFinancierasRechazados> listaRecibosObservados) {
    this.listaRecibosObservados = listaRecibosObservados;
  }

}
