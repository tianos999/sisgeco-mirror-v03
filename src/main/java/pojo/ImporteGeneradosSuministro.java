/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacosta
 */
public class ImporteGeneradosSuministro implements Serializable{

    public ImporteGeneradosSuministro() {
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Integer getConsumoProrrateado() {
        return consumoProrrateado;
    }

    public void setConsumoProrrateado(Integer consumoProrrateado) {
        this.consumoProrrateado = consumoProrrateado;
    }

    public BigDecimal getImporteAguaFacturado() {
        return importeAguaFacturado;
    }

    public void setImporteAguaFacturado(BigDecimal importeAguaFacturado) {
        this.importeAguaFacturado = importeAguaFacturado;
    }

    public BigDecimal getImporteDesagueFacturado() {
        return importeDesagueFacturado;
    }

    public void setImporteDesagueFacturado(BigDecimal importeDesagueFacturado) {
        this.importeDesagueFacturado = importeDesagueFacturado;
    }

    public Long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public BigDecimal getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(BigDecimal cargoFijo) {
        this.cargoFijo = cargoFijo;
    }
    
    private Long numUnidadUso;
    private Integer consumoProrrateado;
    private String categoria;
    private BigDecimal importeAguaFacturado;
    private BigDecimal importeDesagueFacturado;
    private BigDecimal cargoFijo;
}
