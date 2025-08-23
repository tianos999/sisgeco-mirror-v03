package pojo;

import java.io.Serializable;
import java.util.ArrayList;

import to.TO_SuministroDatos;

/**
 *
 * @author Roberto Carlos
 */
public class SuministrosAceptados implements Serializable {

  private ArrayList<TO_SuministroDatos> listaTOSuministroDatos;

  public SuministrosAceptados() {}

  public ArrayList<TO_SuministroDatos> getListaTOSuministroDatos() {
    return listaTOSuministroDatos;
  }

  public void setListaTOSuministroDatos(ArrayList<TO_SuministroDatos> listaTOSuministroDatos) {
    this.listaTOSuministroDatos = listaTOSuministroDatos;
  }

  @Override
  public String toString() {
    return "SuministrosAceptados{" + "listaTOSuministroDatos=" + listaTOSuministroDatos + '}';
  }
}
