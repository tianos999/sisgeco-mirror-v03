/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class OficinaRecaudacion implements Serializable{

    private long idOficinaRecaudacion;
    private int idProvincia;
    private String descProvincia;
    private int idDistrito;
    private String descDistrito;
    private String descirpcion;
    private boolean habilitado;

    public OficinaRecaudacion() {
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescirpcion() {
        return descirpcion;
    }

    public void setDescirpcion(String descirpcion) {
        this.descirpcion = descirpcion;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public long getIdOficinaRecaudacion() {
        return idOficinaRecaudacion;
    }

    public void setIdOficinaRecaudacion(long idOficinaRecaudacion) {
        this.idOficinaRecaudacion = idOficinaRecaudacion;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean isHabilitado() {
        return habilitado;
    }
}
