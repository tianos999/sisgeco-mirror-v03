package pojo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.stereotype.Service;

import exceptions.ParseExcelException;

/**
 *
 * @author jacostap
 */
@Service
public class LevantaResultadoAccionesRechazo implements Serializable {

  private static final long serialVersionUID = 7659827838440370351L;

  private ArrayList<ResultadoAccionesError> acciones;
  private ArrayList<String> mapaMensajes;
  private ArrayList<ParseExcelException> parseExcelExceptions;
  private HashMap<Character, String> mapNombreColumnas;

  public LevantaResultadoAccionesRechazo() {

  }

  public ArrayList<ResultadoAccionesError> getAcciones() {
    return acciones;
  }

  public void setAcciones(ArrayList<ResultadoAccionesError> acciones) {
    this.acciones = acciones;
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

  public HashMap<Character, String> getMapNombreColumnas() {
    return mapNombreColumnas;
  }

  public void setMapNombreColumnas(HashMap<Character, String> mapNombreColumnas) {
    this.mapNombreColumnas = mapNombreColumnas;
  }
}
