/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Administrador
 */
public class TO_ResultadoArchivoCobradoEntidadFinanciera {
    
    private List<TO_ReciboCobradoEntidadFinanciera> listRecibosPorPagar;
    private List<TO_ReciboCobradoEntidadFinanciera> listRecibosPagosDobles;
    private List<TO_ReciboCobradoEntidadFinanciera> listRecibosYaProcesados;            
    private List<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado> listRecibosNoEncontrados;
    private BigDecimal montoPorPagar;
    private BigDecimal montoPagosDobles;
    private BigDecimal montoNoEncontrados;
    private BigDecimal montoYaProcesados;
    private BigDecimal totalPlanilla;
    private BigDecimal montoRedondeoNoPagado;

    public TO_ResultadoArchivoCobradoEntidadFinanciera() {
        listRecibosPorPagar = new ArrayList<TO_ReciboCobradoEntidadFinanciera>();
        listRecibosPagosDobles = new ArrayList<TO_ReciboCobradoEntidadFinanciera>();
        listRecibosYaProcesados = new ArrayList<TO_ReciboCobradoEntidadFinanciera>();
        listRecibosNoEncontrados = new ArrayList<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado>();
    }

    public List<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado> getListRecibosNoEncontrados() {
        return listRecibosNoEncontrados;
    }

    public void setListRecibosNoEncontrados(List<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado> listRecibosNoEncontrados) {
        this.listRecibosNoEncontrados = listRecibosNoEncontrados;
    }

    public List<TO_ReciboCobradoEntidadFinanciera> getListRecibosPagosDobles() {
        return listRecibosPagosDobles;
    }

    public void setListRecibosPagosDobles(List<TO_ReciboCobradoEntidadFinanciera> listRecibosPagosDobles) {
        this.listRecibosPagosDobles = listRecibosPagosDobles;
    }

    public List<TO_ReciboCobradoEntidadFinanciera> getListRecibosPorPagar() {
        return listRecibosPorPagar;
    }

    public void setListRecibosPorPagar(List<TO_ReciboCobradoEntidadFinanciera> listRecibosPorPagar) {
        this.listRecibosPorPagar = listRecibosPorPagar;
    }

    public List<TO_ReciboCobradoEntidadFinanciera> getListRecibosYaProcesados() {
        return listRecibosYaProcesados;
    }

    public void setListRecibosYaProcesados(List<TO_ReciboCobradoEntidadFinanciera> listRecibosYaProcesados) {
        this.listRecibosYaProcesados = listRecibosYaProcesados;
    }

    public BigDecimal getMontoPorPagar() {
        return montoPorPagar;
    }

    public void setMontoPorPagar(BigDecimal montoPorPagar) {
        this.montoPorPagar = montoPorPagar;
    }

    public BigDecimal getMontoPagosDobles() {
        return montoPagosDobles;
    }

    public void setMontoPagosDobles(BigDecimal montoPagosDobles) {
        this.montoPagosDobles = montoPagosDobles;
    }

    public BigDecimal getMontoNoEncontrados() {
        return montoNoEncontrados;
    }

    public void setMontoNoEncontrados(BigDecimal montoNoEncontrados) {
        this.montoNoEncontrados = montoNoEncontrados;
    }

    public BigDecimal getMontoYaProcesados() {
        return montoYaProcesados;
    }

    public void setMontoYaProcesados(BigDecimal montoYaProcesados) {
        this.montoYaProcesados = montoYaProcesados;
    }
    
    public BigDecimal getTotalPlanilla() {
        return totalPlanilla;
    }

    public void setTotalPlanilla(BigDecimal totalPlanilla) {
        this.totalPlanilla = totalPlanilla;
    }

    public BigDecimal getMontoRedondeoNoPagado() {
        return montoRedondeoNoPagado;
    }

    public void setMontoRedondeoNoPagado(BigDecimal montoRedondeoNoPagado) {
        this.montoRedondeoNoPagado = montoRedondeoNoPagado;
    }
    
}
