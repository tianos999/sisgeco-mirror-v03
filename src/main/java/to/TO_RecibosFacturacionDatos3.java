/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_RecibosFacturacionDatos3 implements Serializable{
    private Long numInscripcion;
    private Integer idPeriodoAnio;
    private Integer idPeriodoMes;
    private Long consumoFacturadoPeriodo;

    public TO_RecibosFacturacionDatos3() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Long getConsumoFacturadoPeriodo() {
        return consumoFacturadoPeriodo;
    }

    public void setConsumoFacturadoPeriodo(Long consumoFacturadoPeriodo) {
        this.consumoFacturadoPeriodo = consumoFacturadoPeriodo;
    }
}
