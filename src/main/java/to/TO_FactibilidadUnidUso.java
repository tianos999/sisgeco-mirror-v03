/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_FactibilidadUnidUso implements Serializable {

    private short idCategoria;
    private String idCiiu;
    private boolean flagTemporal;
    private int duracion;

    public TO_FactibilidadUnidUso() {
    }

    public TO_FactibilidadUnidUso(short idCategoria, String idCiiu, boolean flagTemporal, int duracion) {
        this.idCategoria = idCategoria;
        this.idCiiu = idCiiu;
        this.flagTemporal=flagTemporal;
        this.duracion=duracion;
    }

    public void setIdCategoria(short idCategoria) {
        this.idCategoria = idCategoria;
    }

    public void setIdCiiu(String idCiiu) {
        this.idCiiu = idCiiu;
    }

    public short getIdCategoria() {
        return idCategoria;
    }

    public String getIdCiiu() {
        return idCiiu;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }
    
}
