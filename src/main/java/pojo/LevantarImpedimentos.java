/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;

/**
 *
 * @author denyl
 */
public class LevantarImpedimentos {
    
    private Long numInscripcion;            
    private String fechaSubsanacion;
    private String observacionSubsanacion;
    private String observacion;
    

    public LevantarImpedimentos() {
    }

    public LevantarImpedimentos(Long numInscripcion, String fechaSubsanacion, String observacionSubsanacion) {
        this.numInscripcion = numInscripcion;
        this.fechaSubsanacion = fechaSubsanacion;
        this.observacionSubsanacion = observacionSubsanacion;
    }

    public LevantarImpedimentos(Long numInscripcion, String fechaSubsanacion, String observacionSubsanacion, String observacion) {
        this.numInscripcion = numInscripcion;
        this.fechaSubsanacion = fechaSubsanacion;
        this.observacionSubsanacion = observacionSubsanacion;
        this.observacion = observacion;
    }
    
    public LevantarImpedimentos(String observacion) {
        this.observacion = observacion;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }        

    public String getFechaSubsanacion() {
        return fechaSubsanacion;
    }

    public void setFechaSubsanacion(String fechaSubsanacion) {
        this.fechaSubsanacion = fechaSubsanacion;
    }

    public String getObservacionSubsanacion() {
        return observacionSubsanacion;
    }

    public void setObservacionSubsanacion(String observacionSubsanacion) {
        this.observacionSubsanacion = observacionSubsanacion;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
}
