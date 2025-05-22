/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author Pk
 */
public class ParametrosFormularioOficinaVirtual implements Serializable{
    
    private int maximoTamanoArchivoSubirMB;
    private Double costoFactibilidadAgua;
    private Double costoFactibilidadDesague;

    public ParametrosFormularioOficinaVirtual() {
    }

    public ParametrosFormularioOficinaVirtual(int maximoTamanoArchivoSubirMB, Double costoFactibilidadAgua, Double costoFactibilidadDesague) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
        this.costoFactibilidadAgua = costoFactibilidadAgua;
        this.costoFactibilidadDesague = costoFactibilidadDesague;
    }
    
    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    }

    public Double getCostoFactibilidadAgua() {
        return costoFactibilidadAgua;
    }

    public void setCostoFactibilidadAgua(Double costoFactibilidadAgua) {
        this.costoFactibilidadAgua = costoFactibilidadAgua;
    }

    public Double getCostoFactibilidadDesague() {
        return costoFactibilidadDesague;
    }

    public void setCostoFactibilidadDesague(Double costoFactibilidadDesague) {
        this.costoFactibilidadDesague = costoFactibilidadDesague;
    }            
}
