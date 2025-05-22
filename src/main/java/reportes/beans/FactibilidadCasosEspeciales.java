/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author test
 */
public class FactibilidadCasosEspeciales implements Serializable{
    
    private BigInteger numFactibilidad;
    private Boolean flagConjuntoHabitacional;//antes flagDomestico
    private Boolean flagPotencialUsuarioNoDomestico;//antes flagNoDomestico
    private Boolean flagEdificioMultifamiliar;//antes flagEdificacionPropiedadHorizontal
    private Boolean flagIndependizacion;
    private Boolean flagSubdivisionPropiedad;
    private Boolean flagAcumulacionPredios;
    private Boolean flagConexionesAdicionalesALasExistentes;//antes flagSolicitaMultipleConexiones
    private Boolean flagAmpliacionDiametro;
    private Boolean flagReubicacionConexion;
    private Boolean flagHabilitacionUrbana;//antes flagNuevasHabilitacionesUrbanas
    private Boolean flagPiletasPublicas;
    private Boolean flagServicioTemporal;
    
    public FactibilidadCasosEspeciales(){
        
    }

    public BigInteger getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(BigInteger numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }
    
    public Boolean getFlagConjuntoHabitacional() {
        return flagConjuntoHabitacional;
    }

    public void setConjuntoHabitacional(Boolean flagConjuntoHabitacional) {
        this.flagConjuntoHabitacional = flagConjuntoHabitacional;
    }

    public Boolean getFlagAcumulacionPredios() {
        return flagAcumulacionPredios;
    }

    public void setFlagAcumulacionPredios(Boolean flagAcumulacionPredios) {
        this.flagAcumulacionPredios = flagAcumulacionPredios;
    }

    public Boolean getFlagAmpliacionDiametro() {
        return flagAmpliacionDiametro;
    }

    public void setFlagAmpliacionDiametro(Boolean flagAmpliacionDiametro) {
        this.flagAmpliacionDiametro = flagAmpliacionDiametro;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public Boolean getFlagPotencialUsuarioNoDomestico() {
        return flagPotencialUsuarioNoDomestico;
    }

    public void setFlagPotencialUsuarioNoDomestico(Boolean flagPotencialUsuarioNoDomestico) {
        this.flagPotencialUsuarioNoDomestico = flagPotencialUsuarioNoDomestico;
    }

    public Boolean getFlagHabilitacionUrbana() {
        return flagHabilitacionUrbana;
    }

    public void setFlagHabilitacionUrbana(Boolean flagHabilitacionUrbana) {
        this.flagHabilitacionUrbana = flagHabilitacionUrbana;
    }

    public Boolean getFlagReubicacionConexion() {
        return flagReubicacionConexion;
    }

    public void setFlagReubicacionConexion(Boolean flagReubicacionConexion) {
        this.flagReubicacionConexion = flagReubicacionConexion;
    }

    public Boolean getFlagSubdivisionPropiedad() {
        return flagSubdivisionPropiedad;
    }

    public void setFlagSubdivisionPropiedad(Boolean flagSubdivisionPropiedad) {
        this.flagSubdivisionPropiedad = flagSubdivisionPropiedad;
    }

    public Boolean getFlagEdificioMultifamiliar() {
        return flagEdificioMultifamiliar;
    }

    public void setFlagEdificioMultifamiliar(Boolean flagEdificioMultifamiliar) {
        this.flagEdificioMultifamiliar = flagEdificioMultifamiliar;
    }

    public Boolean getFlagConexionesAdicionalesALasExistentes() {
        return flagConexionesAdicionalesALasExistentes;
    }

    public void setFlagConexionesAdicionalesALasExistentes(Boolean flagConexionesAdicionalesALasExistentes) {
        this.flagConexionesAdicionalesALasExistentes = flagConexionesAdicionalesALasExistentes;
    }

    public Boolean getFlagPiletasPublicas() {
        return flagPiletasPublicas;
    }

    public void setFlagPiletasPublicas(Boolean flagPiletasPublicas) {
        this.flagPiletasPublicas = flagPiletasPublicas;
    }

    public Boolean getFlagServicioTemporal() {
        return flagServicioTemporal;
    }

    public void setFlagServicioTemporal(Boolean flagServicioTemporal) {
        this.flagServicioTemporal = flagServicioTemporal;
    }
    
}
