/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class MuestreoSuministroError implements Serializable{
    private Long id;
    private Long numInscripcion;
    private int error;

    public MuestreoSuministroError() {
    }

    public MuestreoSuministroError(Long id, Long numInscripcion, int error) {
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

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getError() {
        return error;
    }

    public void setError(int error) {
        this.error = error;
    }
    
}
