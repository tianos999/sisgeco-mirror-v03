/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author jacostap
 */
public class FactibilidadPredio implements Serializable{
    private BigInteger numFactibilidad;
    private Boolean flagHabilitado;
    private Boolean flagDeshabilitado;
    private Boolean flagConstruirSegundoNivel;
    private Boolean flagConstruccionParalizada;
    private Boolean flagTerrenoConstruir;
    private Boolean flagPuntoAgua;
    private Boolean flagAguaCajaTapa;
    private Boolean flagDesagueCajaTapa;

    public FactibilidadPredio() {
    }

    public BigInteger getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(BigInteger numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Boolean getFlagDeshabilitado() {
        return flagDeshabilitado;
    }

    public void setFlagDeshabilitado(Boolean flagDeshabilitado) {
        this.flagDeshabilitado = flagDeshabilitado;
    }

    public Boolean getFlagConstruirSegundoNivel() {
        return flagConstruirSegundoNivel;
    }

    public void setFlagConstruirSegundoNivel(Boolean flagConstruirSegundoNivel) {
        this.flagConstruirSegundoNivel = flagConstruirSegundoNivel;
    }

    public Boolean getFlagConstruccionParalizada() {
        return flagConstruccionParalizada;
    }

    public void setFlagConstruccionParalizada(Boolean flagConstruccionParalizada) {
        this.flagConstruccionParalizada = flagConstruccionParalizada;
    }

    public Boolean getFlagTerrenoConstruir() {
        return flagTerrenoConstruir;
    }

    public void setFlagTerrenoConstruir(Boolean flagTerrenoConstruir) {
        this.flagTerrenoConstruir = flagTerrenoConstruir;
    }

    public Boolean getFlagPuntoAgua() {
        return flagPuntoAgua;
    }

    public void setFlagPuntoAgua(Boolean flagPuntoAgua) {
        this.flagPuntoAgua = flagPuntoAgua;
    }

    public Boolean getFlagAguaCajaTapa() {
        return flagAguaCajaTapa;
    }

    public void setFlagAguaCajaTapa(Boolean flagAguaCajaTapa) {
        this.flagAguaCajaTapa = flagAguaCajaTapa;
    }

    public Boolean getFlagDesagueCajaTapa() {
        return flagDesagueCajaTapa;
    }

    public void setFlagDesagueCajaTapa(Boolean flagDesagueCajaTapa) {
        this.flagDesagueCajaTapa = flagDesagueCajaTapa;
    }
    
    
}
