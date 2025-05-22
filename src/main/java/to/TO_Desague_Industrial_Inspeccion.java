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
 * @author jacos
 */
public class TO_Desague_Industrial_Inspeccion implements Serializable{
    private Long idCorrDesagueIndustrialInspeccion;
    private String fechaInspeccion;
    private String horaInspeccion;
    private String fechaComunicacionResultados;
    private BigDecimal dbo;
    private BigDecimal dqo;
    private BigDecimal ayg;
    private BigDecimal sst;
    private BigDecimal factorAjusteInspeccion;
    private String idEstadoDesagueIndustrial;
    private String descripcionEstadoDesagueIndustrial;
    private String fechaRegistro;
    private String idTipoTomaMuestra;
    private String dniOperador;
    private String nombreOperador;
    private Long idCorrUsuarioPotencialUnd;
    private String laboratorioAcreditado;
    private String numInformeEnsayo;
    private BigDecimal factorAjusteInspeccionDbo;
    private BigDecimal factorAjusteInspeccionDqo;
    private BigDecimal factorAjusteInspeccionSst;
    private BigDecimal factorAjusteInspeccionAyg;
    private String urlArchivo;

    public TO_Desague_Industrial_Inspeccion() {
    }

    public Long getIdCorrDesagueIndustrialInspeccion() {
        return idCorrDesagueIndustrialInspeccion;
    }

    public void setIdCorrDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public String getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(String fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public String getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(String horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public String getFechaComunicacionResultados() {
        return fechaComunicacionResultados;
    }

    public void setFechaComunicacionResultados(String fechaComunicacionResultados) {
        this.fechaComunicacionResultados = fechaComunicacionResultados;
    }
    
    

    public BigDecimal getDbo() {
        return dbo;
    }

    public void setDbo(BigDecimal dbo) {
        this.dbo = dbo;
    }

    public BigDecimal getDqo() {
        return dqo;
    }

    public void setDqo(BigDecimal dqo) {
        this.dqo = dqo;
    }

    public BigDecimal getAyg() {
        return ayg;
    }

    public void setAyg(BigDecimal ayg) {
        this.ayg = ayg;
    }

    public BigDecimal getSst() {
        return sst;
    }

    public void setSst(BigDecimal sst) {
        this.sst = sst;
    }

    public BigDecimal getFactorAjusteInspeccion() {
        return factorAjusteInspeccion;
    }

    public void setFactorAjusteInspeccion(BigDecimal factorAjusteInspeccion) {
        this.factorAjusteInspeccion = factorAjusteInspeccion;
    }

    public String getIdEstadoDesagueIndustrial() {
        return idEstadoDesagueIndustrial;
    }

    public void setIdEstadoDesagueIndustrial(String idEstadoDesagueIndustrial) {
        this.idEstadoDesagueIndustrial = idEstadoDesagueIndustrial;
    }

    public String getDescripcionEstadoDesagueIndustrial() {
        return descripcionEstadoDesagueIndustrial;
    }

    public void setDescripcionEstadoDesagueIndustrial(String descripcionEstadoDesagueIndustrial) {
        this.descripcionEstadoDesagueIndustrial = descripcionEstadoDesagueIndustrial;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdTipoTomaMuestra() {
        return idTipoTomaMuestra;
    }

    public void setIdTipoTomaMuestra(String idTipoTomaMuestra) {
        this.idTipoTomaMuestra = idTipoTomaMuestra;
    }

    public String getDniOperador() {
        return dniOperador;
    }

    public void setDniOperador(String dniOperador) {
        this.dniOperador = dniOperador;
    }

    public String getNombreOperador() {
        return nombreOperador;
    }

    public void setNombreOperador(String nombreOperador) {
        this.nombreOperador = nombreOperador;
    }

    public Long getIdCorrUsuarioPotencialUnd() {
        return idCorrUsuarioPotencialUnd;
    }

    public void setIdCorrUsuarioPotencialUnd(Long idCorrUsuarioPotencialUnd) {
        this.idCorrUsuarioPotencialUnd = idCorrUsuarioPotencialUnd;
    }

    public String getLaboratorioAcreditado() {
        return laboratorioAcreditado;
    }

    public void setLaboratorioAcreditado(String laboratorioAcreditado) {
        this.laboratorioAcreditado = laboratorioAcreditado;
    }

    public String getNumInformeEnsayo() {
        return numInformeEnsayo;
    }

    public void setNumInformeEnsayo(String numInformeEnsayo) {
        this.numInformeEnsayo = numInformeEnsayo;
    }

    public BigDecimal getFactorAjusteInspeccionDbo() {
        return factorAjusteInspeccionDbo;
    }

    public void setFactorAjusteInspeccionDbo(BigDecimal factorAjusteInspeccionDbo) {
        this.factorAjusteInspeccionDbo = factorAjusteInspeccionDbo;
    }

    public BigDecimal getFactorAjusteInspeccionDqo() {
        return factorAjusteInspeccionDqo;
    }

    public void setFactorAjusteInspeccionDqo(BigDecimal factorAjusteInspeccionDqo) {
        this.factorAjusteInspeccionDqo = factorAjusteInspeccionDqo;
    }

    public BigDecimal getFactorAjusteInspeccionSst() {
        return factorAjusteInspeccionSst;
    }

    public void setFactorAjusteInspeccionSst(BigDecimal factorAjusteInspeccionSst) {
        this.factorAjusteInspeccionSst = factorAjusteInspeccionSst;
    }

    public BigDecimal getFactorAjusteInspeccionAyg() {
        return factorAjusteInspeccionAyg;
    }

    public void setFactorAjusteInspeccionAyg(BigDecimal factorAjusteInspeccionAyg) {
        this.factorAjusteInspeccionAyg = factorAjusteInspeccionAyg;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }
}
