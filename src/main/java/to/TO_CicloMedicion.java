/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_CicloMedicion implements Serializable{

    public TO_CicloMedicion() {
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(String fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(String fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public boolean isFlagCierre() {
        return flagCierre;
    }

    public void setFlagCierre(boolean flagCierre) {
        this.flagCierre = flagCierre;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getNumAtipicas() {
        return numAtipicas;
    }

    public void setNumAtipicas(Integer numAtipicas) {
        this.numAtipicas = numAtipicas;
    }

    public Integer getNumAtipicasLevantadas() {
        return numAtipicasLevantadas;
    }

    public void setNumAtipicasLevantadas(Integer numAtipicasLevantadas) {
        this.numAtipicasLevantadas = numAtipicasLevantadas;
    }

    public Integer getNumCriticas() {
        return numCriticas;
    }

    public void setNumCriticas(Integer numCriticas) {
        this.numCriticas = numCriticas;
    }

    public Integer getNumCriticasLevantadas() {
        return numCriticasLevantadas;
    }

    public void setNumCriticasLevantadas(Integer numCriticasLevantadas) {
        this.numCriticasLevantadas = numCriticasLevantadas;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getIdCicloMediCompleto() {
        return idCicloMediCompleto;
    }

    public void setIdCicloMediCompleto(String idCicloMediCompleto) {
        this.idCicloMediCompleto = idCicloMediCompleto;
    }
    
    private Integer idCiclo;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer mes;
    private Integer anio;
    private String descripcion;
    private String periodo;
    private String lugar;
    private String fechaApertura;
    private String fechaCierre;
    private Integer numCriticas;
    private Integer numAtipicas;
    private Integer numCriticasLevantadas;
    private Integer numAtipicasLevantadas;
    private boolean flagCierre;
    private String idCicloMediCompleto;
}
