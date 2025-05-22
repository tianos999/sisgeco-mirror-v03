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
public class TO_LevantaLecturaRechazo {
    
    private List<TO_LecturaMalFormato> lecturasMalFormato;
    private List<TO_LecturaSuministroError> lecturasRechazadas;
    private List<String> mapaMensajes;
    private HashMap<String, String> mapNombreColumnas;
    
    public TO_LevantaLecturaRechazo() {
    }

    public List<TO_LecturaMalFormato> getLecturasMalFormato() {
        return lecturasMalFormato;
    }

    public void setLecturasMalFormato(List<TO_LecturaMalFormato> lecturasMalFormato) {
        this.lecturasMalFormato = lecturasMalFormato;
    }

    public List<TO_LecturaSuministroError> getLecturasRechazadas() {
        return lecturasRechazadas;
    }

    public void setLecturasRechazadas(List<TO_LecturaSuministroError> lecturasRechazadas) {
        this.lecturasRechazadas = lecturasRechazadas;
    }

    public HashMap<String, String> getMapNombreColumnas() {
        return mapNombreColumnas;
    }

    public void setMapNombreColumnas(HashMap<String, String> mapNombreColumnas) {
        this.mapNombreColumnas = mapNombreColumnas;
    }

    public List<String> getMapaMensajes() {
        return mapaMensajes;
    }

    public void setMapaMensajes(List<String> mapaMensajes) {
        this.mapaMensajes = mapaMensajes;
    }
    
}
