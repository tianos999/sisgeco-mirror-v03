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
public class Grupo implements Serializable {

    private String descripcionGrupo;
    private int numGrupo;
    private int numGrupoAntes;

    public Grupo() {
    }

    public String getDescripcionGrupo() {
        return descripcionGrupo;
    }

    public void setDescripcionGrupo(String descripcionGrupo) {
        this.descripcionGrupo = descripcionGrupo;
    }

    public int getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(int numGrupo) {
        this.numGrupo = numGrupo;
    }

    public int getNumGrupoAntes() {
        return numGrupoAntes;
    }

    public void setNumGrupoAntes(int numGrupoAntes) {
        this.numGrupoAntes = numGrupoAntes;
    }
}
