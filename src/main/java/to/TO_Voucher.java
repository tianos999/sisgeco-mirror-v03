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
 * @author Christian Pulache
 */
public class TO_Voucher implements Serializable{
    
    private Long idCorrTicket;
    private Long idCorrCheque;
    private String numOperacion;
    private String fechaDeposito;
    private String horaDeposito;
    private Long idCorrBanco;
    private String numCtaCte;
    private BigDecimal montoDeposito;
    private BigDecimal diferencialDeposito;
    private BigDecimal montoTicket;
    private String observaciones;
    private Long idCorrVoucher;
    private String descBanco;
    private String codigoCheque;
    private String descOficinaCars;
    private String idEstadoVoucherT;
    private String descEstadoVoucherT;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }

    public String getFechaDeposito() {
        return fechaDeposito;
    }

    public void setFechaDeposito(String fechaDeposito) {
        this.fechaDeposito = fechaDeposito;
    }

    public Long getIdCorrBanco() {
        return idCorrBanco;
    }

    public void setIdCorrBanco(Long idCorrBanco) {
        this.idCorrBanco = idCorrBanco;
    }

    public String getNumCtaCte() {
        return numCtaCte;
    }

    public void setNumCtaCte(String numCtaCte) {
        this.numCtaCte = numCtaCte;
    }

    public BigDecimal getMontoDeposito() {
        return montoDeposito;
    }

    public void setMontoDeposito(BigDecimal montoDeposito) {
        this.montoDeposito = montoDeposito;
    }

    public void setHoraDeposito(String horaDeposito) {
        this.horaDeposito = horaDeposito;
    }

    public String getHoraDeposito() {
        return horaDeposito;
    }

    public BigDecimal getDiferencialDeposito() {
        return diferencialDeposito;
    }

    public void setDiferencialDeposito(BigDecimal diferencialDeposito) {
        this.diferencialDeposito = diferencialDeposito;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Long getIdCorrVoucher() {
        return idCorrVoucher;
    }

    public void setIdCorrVoucher(Long idCorrVoucher) {
        this.idCorrVoucher = idCorrVoucher;
    }

    public String getDescBanco() {
        return descBanco;
    }

    public void setDescBanco(String descBanco) {
        this.descBanco = descBanco;
    }

    public String getCodigoCheque() {
        return codigoCheque;
    }

    public void setCodigoCheque(String codigoCheque) {
        this.codigoCheque = codigoCheque;
    }

    public String getDescOficinaCars() {
        return descOficinaCars;
    }

    public void setDescOficinaCars(String descOficinaCars) {
        this.descOficinaCars = descOficinaCars;
    }

    public String getIdEstadoVoucherT() {
        return idEstadoVoucherT;
    }

    public void setIdEstadoVoucherT(String idEstadoVoucherT) {
        this.idEstadoVoucherT = idEstadoVoucherT;
    }

    public String getDescEstadoVoucherT() {
        return descEstadoVoucherT;
    }

    public void setDescEstadoVoucherT(String descEstadoVoucherT) {
        this.descEstadoVoucherT = descEstadoVoucherT;
    }

    public BigDecimal getMontoTicket() {
        return montoTicket;
    }

    public void setMontoTicket(BigDecimal montoTicket) {
        this.montoTicket = montoTicket;
    }
        
}
