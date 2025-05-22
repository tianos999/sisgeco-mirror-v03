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
public class LecturaSuministroError implements Serializable {

    private Long id;
    private Long numInscripcion;
    private int error;

    public LecturaSuministroError() {
    }

    public LecturaSuministroError(Long id, Long numInscripcion, int error) {
        this.id = id;
        this.numInscripcion = numInscripcion;
        this.error = error;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getError() {
        return error;
    }

    public void setError(int error) {
        this.error = error;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
}
