/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author Roberto Carlos
 */
public class SuministroRechazadoInconsistencia implements Serializable{
    
    private Long numInscripcion;
    private int inconsistencia;

    public SuministroRechazadoInconsistencia(Long numInscripcion, int inconsistencia) {
        this.numInscripcion = numInscripcion;
        this.inconsistencia = inconsistencia;
    }        

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getInconsistencia() {
        return inconsistencia;
    }

    public void setInconsistencia(int inconsistencia) {
        this.inconsistencia = inconsistencia;
    }

    @Override
    public String toString() {
        return "SuministroRechazadoInconsistencia{" + "numInscripcion=" + numInscripcion + ", inconsistencia=" + inconsistencia + '}';
    }    
}
