package pojo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.springframework.stereotype.Component;
import exceptions.ParseExcelException;

/**
 *
 * @author jacostap
 */
@Component
public class SuministrosProgramaCortesRechazo implements Serializable {

  private ArrayList<SuministroProgramaCortesError> suministros;
  private ArrayList<String> mapaMensajes;
  private ArrayList<ParseExcelException> parseExcelExceptions;
  private HashMap<String, String> mapNombreColumnas;

  public SuministrosProgramaCortesRechazo() {}

  public ArrayList<SuministroProgramaCortesError> getSuministros() {
    return suministros;
  }

  public void setSuministros(ArrayList<SuministroProgramaCortesError> suministros) {
    this.suministros = suministros;
  }

  public ArrayList<String> getMapaMensajes() {
    return mapaMensajes;
  }

  public void setMapaMensajes(ArrayList<String> mapaMensajes) {
    this.mapaMensajes = mapaMensajes;
  }

  public ArrayList<ParseExcelException> getParseExcelExceptions() {
    return parseExcelExceptions;
  }

  public void setParseExcelExceptions(ArrayList<ParseExcelException> parseExcelExceptions) {
    this.parseExcelExceptions = parseExcelExceptions;
  }

  public HashMap<String, String> getMapNombreColumnas() {
    return mapNombreColumnas;
  }

  public void setMapNombreColumnas(HashMap<String, String> mapNombreColumnas) {
    this.mapNombreColumnas = mapNombreColumnas;
  }
}
