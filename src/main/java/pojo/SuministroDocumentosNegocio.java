/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;

/**
 *
 * @author jestrada
 */
public class SuministroDocumentosNegocio {
    private Long num_inscripcion;
    private Long idCorr;
    private String serie;
    private String numero;
    private String verificacion;
    private Integer tipoDocumentoSustento;
    private BigDecimal monto;
    private BigDecimal igv;
    private BigDecimal redondeo;
    private Integer mes;
    private Integer anio;
    private String fechaEmision;
    private String fechaVencimiento;

    public SuministroDocumentosNegocio() {
    }

    public SuministroDocumentosNegocio(Long num_inscripcion, Long idCorr, String serie, String numero, String verificacion, Integer tipoDocumentoSustento, BigDecimal monto, BigDecimal igv, BigDecimal redondeo, Integer mes, Integer anio, String fechaEmision, String fechaVencimiento) {
        this.num_inscripcion = num_inscripcion;
        this.idCorr = idCorr;
        this.serie = serie;
        this.numero = numero;
        this.verificacion = verificacion;
        this.tipoDocumentoSustento = tipoDocumentoSustento;
        this.monto = monto;
        this.igv = igv;
        this.redondeo = redondeo;
        this.mes = mes;
        this.anio = anio;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
    }

    public SuministroDocumentosNegocio(BigDecimal monto, Integer mes, Integer anio) {
        this.monto = monto;
        this.mes = mes;
        this.anio = anio;
    }    

    public Long getIdCorr() {
        return idCorr;
    }

    public void setIdCorr(Long idCorr) {
        this.idCorr = idCorr;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getVerificacion() {
        return verificacion;
    }

    public void setVerificacion(String verificacion) {
        this.verificacion = verificacion;
    }

    public Integer getTipoDocumentoSustento() {
        return tipoDocumentoSustento;
    }

    /**
     *
     * @param tipoDocumentoSustento Acepta: IdTipoDocumentoSustento_RF
     * IdTipoDocumentoSustento_RC IdTipoDocumentoSustento_NC
     * IdTipoDocumentoSustento_ND IdTipoDocumentoSustento_NP
     * IdTipoDocumentoSustento_NCOB
     */
    public void setTipoDocumentoSustento(Integer tipoDocumentoSustento) {
        this.tipoDocumentoSustento = tipoDocumentoSustento;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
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

}
