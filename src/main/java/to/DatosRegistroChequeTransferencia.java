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
public class DatosRegistroChequeTransferencia implements Serializable{

    public DatosRegistroChequeTransferencia() {
    }
    
    public Long getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Long idBanco) {
        this.idBanco = idBanco;
    }

    public String getNumCheque() {
        return numCheque;
    }

    public void setNumCheque(String numCheque) {
        this.numCheque = numCheque;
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

    public BigDecimal getMontoChequeTransferencia() {
        return montoChequeTransferencia;
    }

    public void setMontoChequeTransferencia(BigDecimal montoChequeTransferencia) {
        this.montoChequeTransferencia = montoChequeTransferencia;
    }

    public String getNumCuentaBancoCtaCte() {
        return numCuentaBancoCtaCte;
    }

    public void setNumCuentaBancoCtaCte(String numCuentaBancoCtaCte) {
        this.numCuentaBancoCtaCte = numCuentaBancoCtaCte;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getIdTipoRegimenT() {
        return idTipoRegimenT;
    }

    public void setIdTipoRegimenT(String idTipoRegimenT) {
        this.idTipoRegimenT = idTipoRegimenT;
    }

    public String getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(String numExpediente) {
        this.numExpediente = numExpediente;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public String getCuentaContable() {
        return cuentaContable;
    }

    public void setCuentaContable(String cuentaContable) {
        this.cuentaContable = cuentaContable;
    }

    public Long getIdCorrBancoEmpresaCTACTE() {
        return idCorrBancoEmpresaCTACTE;
    }

    public void setIdCorrBancoEmpresaCTACTE(Long idCorrBancoEmpresaCTACTE) {
        this.idCorrBancoEmpresaCTACTE = idCorrBancoEmpresaCTACTE;
    }
    
    private Long idBanco;
    private String numCheque;
    private String idTipoChequeTransferencia;
    private String fechaEmision;
    private BigDecimal montoChequeTransferencia;
    private Long idCorrBancoEmpresaCTACTE;
    private String numCuentaBancoCtaCte;
    private String numOperacion;
    private String observaciones;
    private String numDocumento;
    private String idTipoRegimenT;
    private String numExpediente;
    private Boolean flagJudicial;
    private String cuentaContable;
}
