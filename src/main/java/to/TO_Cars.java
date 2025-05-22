/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Matrix
 */
public class TO_Cars implements Serializable{
    
    private Long idCorrCars;
    private String nombre;
    private String habilitado;
    private String descOficina;
    private Boolean flagHabilitado;
    private Long idCorrOficina;

    public TO_Cars(Long idCorrCars, String nombre, String habilitado, String descOficina) {
        this.idCorrCars = idCorrCars;
        this.nombre = nombre;
        this.habilitado = habilitado;
        this.descOficina = descOficina;
    }

    public TO_Cars(Long idCorrCars, String nombre, Boolean flagHabilitado, Long idCorrOficina) {
        this.idCorrCars = idCorrCars;
        this.nombre = nombre;
        this.flagHabilitado = flagHabilitado;
        this.idCorrOficina = idCorrOficina;
    }    

    public TO_Cars() {
    }
    
    public Long getIdCorrCars() {
        return idCorrCars;
    }

    public void setIdCorrCars(Long idCorrCars) {
        this.idCorrCars = idCorrCars;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(String habilitado) {
        this.habilitado = habilitado;
    }

    public String getDescOficina() {
        return descOficina;
    }

    public void setDescOficina(String descOficina) {
        this.descOficina = descOficina;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrOficina() {
        return idCorrOficina;
    }

    public void setIdCorrOficina(Long idCorrOficina) {
        this.idCorrOficina = idCorrOficina;
    }
    
}
