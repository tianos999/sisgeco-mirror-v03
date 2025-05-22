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
public class TO_SuministroGrupo implements Serializable {

    private Long numInscripcion;
    private Integer numGrupo;
    private String nombre;
    private Integer numGrupoControl;

    public TO_SuministroGrupo() {
    }

    public TO_SuministroGrupo(Long numInscripcion, Integer numGrupo) {
        this.numInscripcion = numInscripcion;
        this.numGrupo = numGrupo;
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNumGrupoControl() {
        return numGrupoControl;
    }

    public void setNumGrupoControl(Integer numGrupoControl) {
        this.numGrupoControl = numGrupoControl;
    }
}
