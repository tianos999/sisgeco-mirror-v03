/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author aandres
 */
public class TO_SeguimientoIncidencia implements Serializable {

    private Long numSeguimientoIncidencia;
    private String fecha;
    private String tareaAreaActual;

    public Long getNumSeguimientoIncidencia() {
        return numSeguimientoIncidencia;
    }

    public void setNumSeguimientoIncidencia(Long numSeguimientoIncidencia) {
        this.numSeguimientoIncidencia = numSeguimientoIncidencia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTareaAreaActual() {
        return tareaAreaActual;
    }

    public void setTareaAreaActual(String tareaAreaActual) {
        this.tareaAreaActual = tareaAreaActual;
    }
    
}
