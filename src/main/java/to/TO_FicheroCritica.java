/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Administrador
 */
public class TO_FicheroCritica {
    
    private List<TO_LecturaMalFormato> lecturasMalFormato;
    private List<Long> listaRepetidos;
    private TO_CriticasLecturasMasivo criticasLecturasMasivo;
    private HashMap<String, String> mapaMensajesParse;

    public TO_FicheroCritica() {
    }

    public List<TO_LecturaMalFormato> getLecturasMalFormato() {
        return lecturasMalFormato;
    }

    public void setLecturasMalFormato(List<TO_LecturaMalFormato> lecturasMalFormato) {
        this.lecturasMalFormato = lecturasMalFormato;
    }

    public List<Long> getListaRepetidos() {
        return listaRepetidos;
    }

    public void setListaRepetidos(List<Long> listaRepetidos) {
        this.listaRepetidos = listaRepetidos;
    }

    public TO_CriticasLecturasMasivo getCriticasLecturasMasivo() {
        return criticasLecturasMasivo;
    }

    public void setCriticasLecturasMasivo(TO_CriticasLecturasMasivo criticasLecturasMasivo) {
        this.criticasLecturasMasivo = criticasLecturasMasivo;
    }

    public HashMap<String, String> getMapaMensajesParse() {
        return mapaMensajesParse;
    }

    public void setMapaMensajesParse(HashMap<String, String> mapaMensajesParse) {
        this.mapaMensajesParse = mapaMensajesParse;
    }
                
}
