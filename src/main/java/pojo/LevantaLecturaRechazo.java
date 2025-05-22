/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import exceptions.ParseExcelException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author pablojesus
 */
public class LevantaLecturaRechazo implements Serializable {

    private ArrayList<LecturaSuministroError> lecturas;
    private ArrayList<String> mapaMensajes;
    private ArrayList<ParseExcelException> parseExcelExceptions;
    private HashMap<String, String> mapNombreColumnas;

    public LevantaLecturaRechazo() {
    }

    public ArrayList<LecturaSuministroError> getLecturas() {
        return lecturas;
    }

    public void setLecturas(ArrayList<LecturaSuministroError> lecturas) {
        this.lecturas = lecturas;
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
