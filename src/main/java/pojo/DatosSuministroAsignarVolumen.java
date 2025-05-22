/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import to.TO_SuministroHeader;

/**
 *
 * @author jacosta
 */
public class DatosSuministroAsignarVolumen implements Serializable{
    private TO_SuministroHeader suministroHeader;
    private Integer volumenPromedioUlt;
    private String idTipoVolumenPromedio;
    private Integer volumenPromedioAsignadoDuracion;
    public DatosSuministroAsignarVolumen() {
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public String getIdTipoVolumenPromedio() {
        return idTipoVolumenPromedio;
    }

    public void setIdTipoVolumenPromedio(String idTipoVolumenPromedio) {
        this.idTipoVolumenPromedio = idTipoVolumenPromedio;
    }

    public Integer getVolumenPromedioAsignadoDuracion() {
        return volumenPromedioAsignadoDuracion;
    }

    public void setVolumenPromedioAsignadoDuracion(Integer volumenPromedioAsignadoDuracion) {
        this.volumenPromedioAsignadoDuracion = volumenPromedioAsignadoDuracion;
    }

    public Integer getVolumenPromedioUlt() {
        return volumenPromedioUlt;
    }

    public void setVolumenPromedioUlt(Integer volumenPromedioUlt) {
        this.volumenPromedioUlt = volumenPromedioUlt;
    }
    
}
