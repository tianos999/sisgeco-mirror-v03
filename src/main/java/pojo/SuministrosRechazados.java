
package pojo;

import exceptions.ParseExcelException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author jacostap
 */
public class SuministrosRechazados implements Serializable{
    
    public ArrayList<SuministroRechazadoInconsistencia> listaSuministroRechazadoInconsistencia;
    public ArrayList<ParseExcelException> listaSuministroRechazadoConMalFormato;
    public HashMap<String, String> mapaColumnaNombre;
    public ArrayList<String> listaMensajesErrorSuministroRechazado;        
    
    public SuministrosRechazados() {
    }       

    public ArrayList<SuministroRechazadoInconsistencia> getListaSuministroRechazadoInconsistencia() {
        return listaSuministroRechazadoInconsistencia;
    }

    public void setListaSuministroRechazadoInconsistencia(ArrayList<SuministroRechazadoInconsistencia> listaSuministroRechazadoInconsistencia) {
        this.listaSuministroRechazadoInconsistencia = listaSuministroRechazadoInconsistencia;
    }

    public ArrayList<ParseExcelException> getListaSuministroRechazadoConMalFormato() {
        return listaSuministroRechazadoConMalFormato;
    }

    public void setListaSuministroRechazadoConMalFormato(ArrayList<ParseExcelException> listaSuministroRechazadoConMalFormato) {
        this.listaSuministroRechazadoConMalFormato = listaSuministroRechazadoConMalFormato;
    }

    public HashMap<String, String> getMapaColumnaNombre() {
        return mapaColumnaNombre;
    }

    public void setMapaColumnaNombre(HashMap<String, String> mapaColumnaNombre) {
        this.mapaColumnaNombre = mapaColumnaNombre;
    }

    public ArrayList<String> getListaMensajesErrorSuministroRechazado() {
        return listaMensajesErrorSuministroRechazado;
    }

    public void setListaMensajesErrorSuministroRechazado(ArrayList<String> listaMensajesErrorSuministroRechazado) {
        this.listaMensajesErrorSuministroRechazado = listaMensajesErrorSuministroRechazado;
    }

    @Override
    public String toString() {
        return "SuministrosRechazados{" + "listaSuministroRechazadoInconsistencia=" + listaSuministroRechazadoInconsistencia + ", listaSuministroRechazadoConMalFormato=" + listaSuministroRechazadoConMalFormato + ", mapaColumnaNombre=" + mapaColumnaNombre + ", listaMensajesErrorSuministroRechazado=" + listaMensajesErrorSuministroRechazado + '}';
    }    
}
