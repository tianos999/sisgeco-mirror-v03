package pojo;

import java.io.Serializable;
import java.util.ArrayList;
import org.springframework.stereotype.Component;
import to.TO_SuministroGrupo;

/**
 *
 * @author jacostap
 */
@Component
public class SuministrosAptosProgramaCortesArchivo implements Serializable {

  private ArrayList<TO_SuministroGrupo> suministrosAptosCorte;

  public SuministrosAptosProgramaCortesArchivo() {}

  public ArrayList<TO_SuministroGrupo> getSuministrosAptosCorte() {
    return suministrosAptosCorte;
  }

  public void setSuministrosAptosCorte(ArrayList<TO_SuministroGrupo> suministrosAptosCorte) {
    this.suministrosAptosCorte = suministrosAptosCorte;
  }
}
