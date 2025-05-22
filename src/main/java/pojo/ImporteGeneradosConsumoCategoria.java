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
public class ImporteGeneradosConsumoCategoria implements Serializable{
    public ImporteGeneradosConsumoCategoria() {
    }

    public Integer getConsumo() {
        return consumo;
    }

    public void setConsumo(Integer consumo) {
        this.consumo = consumo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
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

    public BigDecimal getCargofijo() {
        return cargofijo;
    }

    public void setCargofijo(BigDecimal cargofijo) {
        this.cargofijo = cargofijo;
    }
    
    
    private Integer consumo;
    private String categoria;
    private BigDecimal importeAguaFacturado;
    private BigDecimal importeDesagueFacturado;
    private BigDecimal cargofijo;
}
