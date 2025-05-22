/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author aandres
 */
public class CuotaPagoCredito implements Serializable {

    private Integer numCouta;
    private BigDecimal montoCuota;
    private String fechaCuota;

    public Integer getNumCouta() {
        return numCouta;
    }

    public void setNumCouta(Integer numCouta) {
        this.numCouta = numCouta;
    }

    public BigDecimal getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(BigDecimal montoCuota) {
        this.montoCuota = montoCuota;
    }

    public String getFechaCuota() {
        return fechaCuota;
    }

    public void setFechaCuota(String fechaCuota) {
        this.fechaCuota = fechaCuota;
    }

}
