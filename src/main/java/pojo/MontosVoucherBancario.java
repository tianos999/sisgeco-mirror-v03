/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;

/**
 *
 * @author LuisGabriel
 */
public class MontosVoucherBancario {
    private BigDecimal montoRecaudadoEfectivo;
    private BigDecimal montoRecaudadoCheque;
    private BigDecimal montoDepositadoEfectivo;
    private BigDecimal montoDepositadoCheque;

    public MontosVoucherBancario() {
    }

    public BigDecimal getMontoRecaudadoEfectivo() {
        return montoRecaudadoEfectivo;
    }

    public void setMontoRecaudadoEfectivo(BigDecimal montoRecaudadoEfectivo) {
        this.montoRecaudadoEfectivo = montoRecaudadoEfectivo;
    }

    public BigDecimal getMontoRecaudadoCheque() {
        return montoRecaudadoCheque;
    }

    public void setMontoRecaudadoCheque(BigDecimal montoRecaudadoCheque) {
        this.montoRecaudadoCheque = montoRecaudadoCheque;
    }

    public BigDecimal getMontoDepositadoEfectivo() {
        return montoDepositadoEfectivo;
    }

    public void setMontoDepositadoEfectivo(BigDecimal montoDepositadoEfectivo) {
        this.montoDepositadoEfectivo = montoDepositadoEfectivo;
    }

    public BigDecimal getMontoDepositadoCheque() {
        return montoDepositadoCheque;
    }

    public void setMontoDepositadoCheque(BigDecimal montoDepositadoCheque) {
        this.montoDepositadoCheque = montoDepositadoCheque;
    }
    
    
}
