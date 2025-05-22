/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;

/**
 *
 * @author pablojesus
 */
public class ConvenioCuota {

    private BigDecimal cuotaInicial;
    private BigDecimal montoPlazo;
    private BigDecimal cuotaMensual;
    private int cantidadCuotas;
    private long idCorrConvenios;
    private BigDecimal tasaInteresContrato;
    public ConvenioCuota() {
    }

    public ConvenioCuota(long idCorrConvenios, BigDecimal cuotaInicial, BigDecimal cuotaMensual, BigDecimal montoPlazo, int cantidadCuotas, BigDecimal tasaInteresContrato) {
        this.idCorrConvenios = idCorrConvenios;
        this.cuotaInicial = cuotaInicial;
        this.cuotaMensual = cuotaMensual;
        this.montoPlazo = montoPlazo;
        this.cantidadCuotas = cantidadCuotas;
        this.tasaInteresContrato = tasaInteresContrato;
    }

    public int getCantidadCuotas() {
        return cantidadCuotas;
    }

    public BigDecimal getCuotaInicial() {
        return cuotaInicial;
    }

    public BigDecimal getCuotaMensual() {
        return cuotaMensual;
    }

    public long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public BigDecimal getMontoPlazo() {
        return montoPlazo;
    }

    public void setCantidadCuotas(int cantidadCuotas) {
        this.cantidadCuotas = cantidadCuotas;
    }

    public void setCuotaInicial(BigDecimal cuotaInicial) {
        this.cuotaInicial = cuotaInicial;
    }

    public void setCuotaMensual(BigDecimal cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    public void setIdCorrConvenios(long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public void setMontoPlazo(BigDecimal montoPlazo) {
        this.montoPlazo = montoPlazo;
    }

    public BigDecimal getTasaInteresContrato() {
        return tasaInteresContrato;
    }

    public void setTasaInteresContrato(BigDecimal tasaInteresContrato) {
        this.tasaInteresContrato = tasaInteresContrato;
    }

    @Override
    public String toString() {
        return "ConvenioCuota{" + "cuotaInicial=" + cuotaInicial + ", montoPlazo=" + montoPlazo + ", cuotaMensual=" + cuotaMensual + ", cantidadCuotas=" + cantidadCuotas + ", idCorrConvenios=" + idCorrConvenios + ", tasaInteresContrato=" + tasaInteresContrato + '}';
    }    
}
