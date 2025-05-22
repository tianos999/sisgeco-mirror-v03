/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacostap
 */
public class TO_Periodo implements Serializable{
    private int idPeriodoAnio;
    private int idPeriodoMes;
    private String periodo;
    private BigDecimal tasaInteres;
    private Boolean flagCerrado;

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public BigDecimal getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(BigDecimal tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public Boolean getFlagCerrado() {
        return flagCerrado;
    }

    public void setFlagCerrado(Boolean flagCerrado) {
        this.flagCerrado = flagCerrado;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
    
}
