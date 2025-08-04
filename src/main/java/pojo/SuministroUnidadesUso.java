package pojo;

import java.io.Serializable;
import java.util.List;

import comercial.entity.TbSuministro;
import pojo.entity.ca_TableBeanBinding_UnidadUso_Suministro;

/**
 *
 * @author pablojesus
 */
public class SuministroUnidadesUso implements Serializable {

  private TbSuministro tbSuministro;
  private List<ca_TableBeanBinding_UnidadUso_Suministro> listaUnidadesUso;

  public SuministroUnidadesUso() {}

  public void setListaUnidadesUso(List<ca_TableBeanBinding_UnidadUso_Suministro> listaUnidadesUso) {
    this.listaUnidadesUso = listaUnidadesUso;
  }

  public List<ca_TableBeanBinding_UnidadUso_Suministro> getListaUnidadesUso() {
    return listaUnidadesUso;
  }

  public TbSuministro getTbSuministro() {
    return tbSuministro;
  }

  public void setTbSuministro(TbSuministro tbSuministro) {
    this.tbSuministro = tbSuministro;
  }
}
