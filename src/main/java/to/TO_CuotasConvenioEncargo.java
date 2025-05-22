/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

/**
 *
 * @author pablojesus
 */
public class TO_CuotasConvenioEncargo extends TO_Respuesta implements Serializable {

    private JSONArray lecturasRechazadas;
    private ArrayList<String> mapaMensajes;
    //private JSONArray lecturasObviadas;

    public TO_CuotasConvenioEncargo() {
    }

    public JSONArray getLecturasRechazadas() {
        return lecturasRechazadas;
    }

    public ArrayList<String> getMapaMensajes() {
        return mapaMensajes;
    }

    public void setLecturasRechazadas(Map<Long, Integer> lecturasRechazadas) {
        this.lecturasRechazadas = new JSONArray();
        Set<Entry<Long, Integer>> entrySet = lecturasRechazadas.entrySet();
        for (Entry<Long, Integer> entry : entrySet) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", entry.getKey());
            jsono.put("ms", entry.getValue());
            this.lecturasRechazadas.add(jsono);
        }
    }

    public void setLecturasRechazadas(JSONArray lecturasRechazadas) {
        this.lecturasRechazadas = lecturasRechazadas;
    }

//    public JSONArray getLecturasObviadas() {
//        return lecturasObviadas;
//    }
//
//    public void setLecturasObviadas(Map<Long, Integer> lecturasObviadas) {
//        this.lecturasObviadas = new JSONArray();
//        Set<Entry<Long, Integer>> entrySet = lecturasObviadas.entrySet();
//        for (Entry<Long, Integer> entry : entrySet) {
//            JSONObject jsono = new JSONObject();
//            jsono.put("id", entry.getKey());
//            jsono.put("ms", entry.getValue());
//            this.lecturasObviadas.add(jsono);
//        }
//    }

    public void setMapaMensajes(ArrayList<String> mapaMensajes) {
        this.mapaMensajes = mapaMensajes;
    }

    @Override
    public String toString() {
        return "TO_CriticasLecturasMasivo{" + "lecturasRechazadas=" + lecturasRechazadas + ", mapaMensajes=" + mapaMensajes + '}';
    }
}
