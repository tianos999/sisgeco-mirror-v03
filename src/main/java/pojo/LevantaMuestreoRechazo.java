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
 * @author jacostap
 */
public class LevantaMuestreoRechazo implements Serializable{
    private ArrayList<MuestreoSuministroError> muestreos;
    private ArrayList<String> mapaMensajes;
    private ArrayList<ParseExcelException> parseExcelExceptions;
    private HashMap<Character, String> mapNombreColumnas;

    public LevantaMuestreoRechazo() {
    }

    public ArrayList<MuestreoSuministroError> getMuestreos() {
        return muestreos;
    }

    public void setMuestreos(ArrayList<MuestreoSuministroError> muestreos) {
        this.muestreos = muestreos;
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
