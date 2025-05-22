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
public class TO_InfoDeudaTotalSuministro implements Serializable{
    private Long numSuministro;
    private String nombreTitularSuministro;
    private String direccionPredio;
    private BigDecimal deudaTotalSuministroParaPago;
    private String numeroUltimoReciboPendientePago;
    private String fechaVencimientoUltimoReciboPendientePago;

    public TO_InfoDeudaTotalSuministro() {
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public BigDecimal getDeudaTotalSuministroParaPago() {
        return deudaTotalSuministroParaPago;
    }

    public void setDeudaTotalSuministroParaPago(BigDecimal deudaTotalSuministroParaPago) {
        this.deudaTotalSuministroParaPago = deudaTotalSuministroParaPago;
    }

    public String getNumeroUltimoReciboPendientePago() {
        return numeroUltimoReciboPendientePago;
    }

    public void setNumeroUltimoReciboPendientePago(String numeroUltimoReciboPendientePago) {
        this.numeroUltimoReciboPendientePago = numeroUltimoReciboPendientePago;
    }

    public String getFechaVencimientoUltimoReciboPendientePago() {
        return fechaVencimientoUltimoReciboPendientePago;
    }

    public void setFechaVencimientoUltimoReciboPendientePago(String fechaVencimientoUltimoReciboPendientePago) {
        this.fechaVencimientoUltimoReciboPendientePago = fechaVencimientoUltimoReciboPendientePago;
    }
}
