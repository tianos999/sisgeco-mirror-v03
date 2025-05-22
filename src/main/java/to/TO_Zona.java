/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbZona;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_Zona implements Serializable {

    private Integer numZona;
    private int idZona;
    private String idTipoZonaT;
    private String descripcionZona;

    public TO_Zona() {
    }

    public TO_Zona(TbZona tbZona) {
        this.numZona = tbZona.getNumZona();
        this.idZona = tbZona.getIdZona();
        this.idTipoZonaT = tbZona.getIdTipoZonaT();
        this.descripcionZona = tbZona.getDescripcionZona();
    }

    public String getDescripcionZona() {
        return descripcionZona;
    }

    public void setDescripcionZona(String descripcionZona) {
        this.descripcionZona = descripcionZona;
    }

    public String getIdTipoZonaT() {
        return idTipoZonaT;
    }

    public void setIdTipoZonaT(String idTipoZonaT) {
        this.idTipoZonaT = idTipoZonaT;
    }

    public int getIdZona() {
        return idZona;
    }

    public void setIdZona(int idZona) {
        this.idZona = idZona;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }
}
