/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author pablojesus
 */
public class TO_Cuota {

    private int numero;
    private BigDecimal saldo;
    private BigDecimal amortizado;
    private BigDecimal interes;
    private BigDecimal cuotas;
    private BigDecimal igv;
    private String fechaVencimiento;
    private TO_ObjetoTipo estadoCuota;
    private String recibo;
    private String estadoRecibo;
    private Boolean esCuotaInicial;

    public TO_Cuota() {
    }

    public String getRecibo() {
        return recibo;
    }

    public void setRecibo(String recibo) {
        this.recibo = recibo;
    }

    public BigDecimal getAmortizado() {
        return amortizado;
    }

    public void setAmortizado(BigDecimal amortizado) {
        this.amortizado = amortizado;
    }

    public BigDecimal getCuotas() {
        return cuotas;
    }

    public void setCuotas(BigDecimal cuotas) {
        this.cuotas = cuotas;
    }

    public TO_ObjetoTipo getEstadoCuota() {
        return estadoCuota;
    }

    public void setEstadoCuota(TO_ObjetoTipo estadoCuota) {
        this.estadoCuota = estadoCuota;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getInteres() {
        return interes;
    }

    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public String getEstadoRecibo() {
        return estadoRecibo;
    }

    public void setEstadoRecibo(String estadoRecibo) {
        this.estadoRecibo = estadoRecibo;
    }

    public Boolean getEsCuotaInicial() {
        return esCuotaInicial;
    }

    public void setEsCuotaInicial(Boolean esCuotaInicial) {
        this.esCuotaInicial = esCuotaInicial;
    }
}
