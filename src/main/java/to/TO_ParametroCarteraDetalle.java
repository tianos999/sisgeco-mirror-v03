/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author pjatoche
 */
public class TO_ParametroCarteraDetalle {

    private BigDecimal tasa;
    private BigDecimal tam;
    private BigDecimal porcentajeCuotaInicialMinima;
    private BigDecimal montoCuotaInicialMinima;
    private int numeroCuotasMaximo;
    private int numeroMinimoRecibos;

    public TO_ParametroCarteraDetalle() {
    }

    public BigDecimal getPorcentajeCuotaInicialMinima() {
        return porcentajeCuotaInicialMinima;
    }

    public void setPorcentajeCuotaInicialMinima(BigDecimal porcentajeCuotaInicialMinima) {
        this.porcentajeCuotaInicialMinima = porcentajeCuotaInicialMinima;
    }

    public BigDecimal getMontoCuotaInicialMinima() {
        return montoCuotaInicialMinima;
    }

    public void setMontoCuotaInicialMinima(BigDecimal montoCuotaInicialMinima) {
        this.montoCuotaInicialMinima = montoCuotaInicialMinima;
    }
    
    public int getNumeroCuotasMaximo() {
        return numeroCuotasMaximo;
    }

    public void setNumeroCuotasMaximo(int numeroCuotasMaximo) {
        this.numeroCuotasMaximo = numeroCuotasMaximo;
    }

    public int getNumeroMinimoRecibos() {
        return numeroMinimoRecibos;
    }

    public void setNumeroMinimoRecibos(int numeroMinimoRecibos) {
        this.numeroMinimoRecibos = numeroMinimoRecibos;
    }

    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public BigDecimal getTam() {
        return tam;
    }

    public void setTam(BigDecimal tam) {
        this.tam = tam;
    }        
}
