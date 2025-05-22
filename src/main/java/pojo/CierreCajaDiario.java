/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author pablojesus
 */
public class CierreCajaDiario implements Serializable {

    private Long id_corr_cierre_operador;
    private Recaudador recaudador;
    private Supervisor supervisor;
    private String mensajeError;
    private String mensajeAlert;
    private String fecha;
    private int cantRecibosPensiones;
    private int cantRecibosNotas;
    private int cantRecibosColateralB;
    private int cantRecibosColateralF;
    private int cantRecibosSaneados;
    private int cantNotasCobranza;
    private int cantComprobantesElectronicos;
    private BigDecimal montoRecibosPensiones;
    private BigDecimal montoRecibosNotas;
    private BigDecimal montoRecibosColateralB;
    private BigDecimal montoRecibosColateralF;
    private BigDecimal montoRecibosSaneados;
    private BigDecimal montoNotasCobranza;
    private BigDecimal montoComprobantesElectronicos;
    private BigDecimal subTotalRecibosPensiones;
    private BigDecimal subTotalRecibosNotas;
    private BigDecimal subTotalRecibosColateral;
    private BigDecimal subTotalRecibosSaneados;
    private BigDecimal subTotalNotasCobranza;
    private BigDecimal subTotalComprobantesElectronicos;
    private BigDecimal totalRecaudacion;
    private boolean cerrada;

    public CierreCajaDiario() {
    }

    public int getCantRecibosColateralB() {
        return cantRecibosColateralB;
    }

    public void setCantRecibosColateralB(int cantRecibosColateralB) {
        this.cantRecibosColateralB = cantRecibosColateralB;
    }

    public int getCantRecibosColateralF() {
        return cantRecibosColateralF;
    }

    public void setCantRecibosColateralF(int cantRecibosColateralF) {
        this.cantRecibosColateralF = cantRecibosColateralF;
    }

    public int getCantRecibosNotas() {
        return cantRecibosNotas;
    }

    public void setCantRecibosNotas(int cantRecibosNotas) {
        this.cantRecibosNotas = cantRecibosNotas;
    }

    public int getCantRecibosPensiones() {
        return cantRecibosPensiones;
    }

    public void setCantRecibosPensiones(int cantRecibosPensiones) {
        this.cantRecibosPensiones = cantRecibosPensiones;
    }

    public boolean isCerrada() {
        return cerrada;
    }

    public void setCerrada(boolean cerrada) {
        this.cerrada = cerrada;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Long getId_corr_cierre_operador() {
        return id_corr_cierre_operador;
    }

    public void setId_corr_cierre_operador(Long id_corr_cierre_operador) {
        this.id_corr_cierre_operador = id_corr_cierre_operador;
    }

    public BigDecimal getMontoRecibosColateralB() {
        return montoRecibosColateralB;
    }

    public void setMontoRecibosColateralB(BigDecimal montoRecibosColateralB) {
        this.montoRecibosColateralB = montoRecibosColateralB;
    }

    public BigDecimal getMontoRecibosColateralF() {
        return montoRecibosColateralF;
    }

    public void setMontoRecibosColateralF(BigDecimal montoRecibosColateralF) {
        this.montoRecibosColateralF = montoRecibosColateralF;
    }

    public BigDecimal getMontoRecibosNotas() {
        return montoRecibosNotas;
    }

    public void setMontoRecibosNotas(BigDecimal montoRecibosNotas) {
        this.montoRecibosNotas = montoRecibosNotas;
    }

    public BigDecimal getMontoRecibosPensiones() {
        return montoRecibosPensiones;
    }

    public void setMontoRecibosPensiones(BigDecimal montoRecibosPensiones) {
        this.montoRecibosPensiones = montoRecibosPensiones;
    }

    public Recaudador getRecaudador() {
        return recaudador;
    }

    public void setRecaudador(Recaudador recaudador) {
        this.recaudador = recaudador;
    }

    public BigDecimal getSubTotalRecibosColateral() {
        return subTotalRecibosColateral;
    }

    public void setSubTotalRecibosColateral(BigDecimal subTotalRecibosColateral) {
        this.subTotalRecibosColateral = subTotalRecibosColateral;
    }

    public BigDecimal getSubTotalRecibosNotas() {
        return subTotalRecibosNotas;
    }

    public void setSubTotalRecibosNotas(BigDecimal subTotalRecibosNotas) {
        this.subTotalRecibosNotas = subTotalRecibosNotas;
    }

    public BigDecimal getSubTotalRecibosPensiones() {
        return subTotalRecibosPensiones;
    }

    public void setSubTotalRecibosPensiones(BigDecimal subTotalRecibosPensiones) {
        this.subTotalRecibosPensiones = subTotalRecibosPensiones;
    }

    public BigDecimal getTotalRecaudacion() {
        return totalRecaudacion;
    }

    public void setTotalRecaudacion(BigDecimal totalRecaudacion) {
        this.totalRecaudacion = totalRecaudacion;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) {
        this.mensajeError = mensajeError;
    }

    public String getMensajeAlert() {
        return mensajeAlert;
    }

    public void setMensajeAlert(String mensajeAlert) {
        this.mensajeAlert = mensajeAlert;
    }

    public Supervisor getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(Supervisor supervisor) {
        this.supervisor = supervisor;
    }

    public int getCantRecibosSaneados() {
        return cantRecibosSaneados;
    }

    public void setCantRecibosSaneados(int cantRecibosSaneados) {
        this.cantRecibosSaneados = cantRecibosSaneados;
    }

    public BigDecimal getMontoRecibosSaneados() {
        return montoRecibosSaneados;
    }

    public void setMontoRecibosSaneados(BigDecimal montoRecibosSaneados) {
        this.montoRecibosSaneados = montoRecibosSaneados;
    }

    public BigDecimal getSubTotalRecibosSaneados() {
        return subTotalRecibosSaneados;
    }

    public void setSubTotalRecibosSaneados(BigDecimal subTotalRecibosSaneados) {
        this.subTotalRecibosSaneados = subTotalRecibosSaneados;
    }

    public int getCantNotasCobranza() {
        return cantNotasCobranza;
    }

    public void setCantNotasCobranza(int cantNotasCobranza) {
        this.cantNotasCobranza = cantNotasCobranza;
    }

    public BigDecimal getMontoNotasCobranza() {
        return montoNotasCobranza;
    }

    public void setMontoNotasCobranza(BigDecimal montoNotasCobranza) {
        this.montoNotasCobranza = montoNotasCobranza;
    }

    public BigDecimal getSubTotalNotasCobranza() {
        return subTotalNotasCobranza;
    }

    public void setSubTotalNotasCobranza(BigDecimal subTotalNotasCobranza) {
        this.subTotalNotasCobranza = subTotalNotasCobranza;
    }

    public int getCantComprobantesElectronicos() {
        return cantComprobantesElectronicos;
    }

    public void setCantComprobantesElectronicos(int cantComprobantesElectronicos) {
        this.cantComprobantesElectronicos = cantComprobantesElectronicos;
    }

    public BigDecimal getMontoComprobantesElectronicos() {
        return montoComprobantesElectronicos;
    }

    public void setMontoComprobantesElectronicos(BigDecimal montoComprobantesElectronicos) {
        this.montoComprobantesElectronicos = montoComprobantesElectronicos;
    }

    public BigDecimal getSubTotalComprobantesElectronicos() {
        return subTotalComprobantesElectronicos;
    }

    public void setSubTotalComprobantesElectronicos(BigDecimal subTotalComprobantesElectronicos) {
        this.subTotalComprobantesElectronicos = subTotalComprobantesElectronicos;
    }
    
}
