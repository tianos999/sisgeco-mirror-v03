/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author jacostap
 */
public class TO_ChequeTransferencia {

    public TO_ChequeTransferencia() {
    }

    public Long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public Long getIdCorrBancoEmpresa() {
        return idCorrBancoEmpresa;
    }

    public void setIdCorrBancoEmpresa(Long idCorrBancoEmpresa) {
        this.idCorrBancoEmpresa = idCorrBancoEmpresa;
    }

    public String getCodigoCheque() {
        return codigoCheque;
    }

    public void setCodigoCheque(String codigoCheque) {
        this.codigoCheque = codigoCheque;
    }

    public String getCodigoGenerado() {
        return codigoGenerado;
    }

    public void setCodigoGenerado(String codigoGenerado) {
        this.codigoGenerado = codigoGenerado;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getIdTipoChequeTransferencia() {
        return idTipoChequeTransferencia;
    }

    public void setIdTipoChequeTransferencia(String idTipoChequeTransferencia) {
        this.idTipoChequeTransferencia = idTipoChequeTransferencia;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDniUsuarioRegistro() {
        return dniUsuarioRegistro;
    }

    public void setDniUsuarioRegistro(String dniUsuarioRegistro) {
        this.dniUsuarioRegistro = dniUsuarioRegistro;
    }

    public String getDatosUsuarioRegistro() {
        return datosUsuarioRegistro;
    }

    public void setDatosUsuarioRegistro(String datosUsuarioRegistro) {
        this.datosUsuarioRegistro = datosUsuarioRegistro;
    }

    public String getNumCuentaBancoCtaCte() {
        return numCuentaBancoCtaCte;
    }

    public void setNumCuentaBancoCtaCte(String numCuentaBancoCtaCte) {
        this.numCuentaBancoCtaCte = numCuentaBancoCtaCte;
    }

    public BigDecimal getMontoUtilizado() {
        return montoUtilizado;
    }

    public void setMontoUtilizado(BigDecimal montoUtilizado) {
        this.montoUtilizado = montoUtilizado;
    }

    public BigDecimal getMontoDisponible() {
        return montoDisponible;
    }

    public void setMontoDisponible(BigDecimal montoDisponible) {
        this.montoDisponible = montoDisponible;
    }

    public String getDescBanco() {
        return descBanco;
    }

    public void setDescBanco(String descBanco) {
        this.descBanco = descBanco;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }

    public String getDescTipoChtT() {
        return descTipoChtT;
    }

    public void setDescTipoChtT(String descTipoChtT) {
        this.descTipoChtT = descTipoChtT;
    }

    public Short getIdEstadoChequeT() {
        return idEstadoChequeT;
    }

    public void setIdEstadoChequeT(Short idEstadoChequeT) {
        this.idEstadoChequeT = idEstadoChequeT;
    }

    public String getDescEstadoChequeT() {
        return descEstadoChequeT;
    }

    public void setDescEstadoChequeT(String descEstadoChequeT) {
        this.descEstadoChequeT = descEstadoChequeT;
    }

    private Long idCorrCheque;
    private Long idCorrBancoEmpresa;
    private String descBanco;
    private String codigoCheque;
    private String codigoGenerado;
    private BigDecimal monto;
    private String idTipoChequeTransferencia;
    private String fechaEmision;
    private String fechaRegistro;
    private String dniUsuarioRegistro;
    private String datosUsuarioRegistro;
    private String numCuentaBancoCtaCte;
    private BigDecimal montoUtilizado;
    private BigDecimal montoDisponible;
    private String numOperacion;
    private String descTipoChtT;
    private Short idEstadoChequeT;
    private String descEstadoChequeT;

}
