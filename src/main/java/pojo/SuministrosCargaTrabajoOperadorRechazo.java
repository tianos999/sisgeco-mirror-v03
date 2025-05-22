/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
public class SuministrosCargaTrabajoOperadorRechazo implements Serializable{
    private ArrayList<SuministrosCargaTrabajoOperadorError> suministros;
    private ArrayList<String> mapaMensajes;
    private ArrayList<ParseExcelException> parseExcelExceptions;
    private HashMap<String, String> mapNombreColumnas;
    
    public SuministrosCargaTrabajoOperadorRechazo() {
    }

    public ArrayList<SuministrosCargaTrabajoOperadorError> getSuministros() {
        return suministros;
    }

    public void setSuministros(ArrayList<SuministrosCargaTrabajoOperadorError> suministros) {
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
