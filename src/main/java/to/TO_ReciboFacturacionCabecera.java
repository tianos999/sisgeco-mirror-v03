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
public class TO_ReciboFacturacionCabecera implements Serializable{
    private Long idCorrRecfac;
    private String reccolSerie;
    private String reccolCodigo;
    private String reccolVerificacion;
    private String fechaEmision;
    private String fechaVencimiento;
    private BigDecimal montoPendiente;
    private BigDecimal montoPendienteNoImponible;
    private BigDecimal igvCalculado;
    private String igvUtilizado;
    private BigDecimal totalPendiente;
    private BigDecimal redondeo;
    private String idTipoDocumentoT;
    private String idCliente;
    private String nombreCompletoCliente;
    private Integer numMesesAtrasados;
    private Integer anioFacturacion;
    private Integer mesFacturacion;
    private Integer volumenAgua;
    private Integer volumenDesague;
    private String reciboAnterior;
    private BigDecimal saldoRecibosAnteriores;
    private String direccionCompleta;
    private Integer idCiclo;
    private Long numInscripcion;

    public TO_ReciboFacturacionCabecera() {
    }
    
    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public BigDecimal getMontoPendienteNoImponible() {
        return montoPendienteNoImponible;
    }

    public void setMontoPendienteNoImponible(BigDecimal montoPendienteNoImponible) {
        this.montoPendienteNoImponible = montoPendienteNoImponible;
    }

    public BigDecimal getIgvCalculado() {
        return igvCalculado;
    }

    public void setIgvCalculado(BigDecimal igvCalculado) {
        this.igvCalculado = igvCalculado;
    }

    public String getIgvUtilizado() {
        return igvUtilizado;
    }

    public void setIgvUtilizado(String igvUtilizado) {
        this.igvUtilizado = igvUtilizado;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public Integer getNumMesesAtrasados() {
        return numMesesAtrasados;
    }

    public void setNumMesesAtrasados(Integer numMesesAtrasados) {
        this.numMesesAtrasados = numMesesAtrasados;
    }

    public Integer getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(Integer anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public Integer getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(Integer mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public Integer getVolumenAgua() {
        return volumenAgua;
    }

    public void setVolumenAgua(Integer volumenAgua) {
        this.volumenAgua = volumenAgua;
    }

    public Integer getVolumenDesague() {
        return volumenDesague;
    }

    public void setVolumenDesague(Integer volumenDesague) {
        this.volumenDesague = volumenDesague;
    }

    public String getReciboAnterior() {
        return reciboAnterior;
    }

    public void setReciboAnterior(String reciboAnterior) {
        this.reciboAnterior = reciboAnterior;
    }

    public BigDecimal getSaldoRecibosAnteriores() {
        return saldoRecibosAnteriores;
    }

    public void setSaldoRecibosAnteriores(BigDecimal saldoRecibosAnteriores) {
        this.saldoRecibosAnteriores = saldoRecibosAnteriores;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
}
