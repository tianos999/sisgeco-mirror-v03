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
public class LevantaResultadoAccionesRechazo implements Serializable{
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
