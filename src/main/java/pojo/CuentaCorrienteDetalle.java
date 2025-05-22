/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import comercial.entity.TbConvenio;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class CuentaCorrienteDetalle implements Serializable{
    
    private Long idCorrTbCuentaCorrienteDetalle;
    private Date fecha;
    private Date hora;
    private long idCorrConceptoCuentaCorriente;
    private BigDecimal montoCargo;
    private BigDecimal montoAbono;
    private BigDecimal montoSaldo;
    private Integer numCuota;
    private TbReciboFacturacion tbReciboFacturacion;
    private TbReciboColateral tbReciboColateral;
    private TbNota tbNota;    
    private TbNotaCobranza tbNotaCobranza;    
    private TbCuentaCorriente tbCuentaCorriente;    
    private TbConvenio tbConvenio;
    private Long idCorrTicket;
    //private Collection<TbPagoDoble> tbPagoDobleCollection;    

    public CuentaCorrienteDetalle() {
    }

    public Long getIdCorrTbCuentaCorrienteDetalle() {
        return idCorrTbCuentaCorrienteDetalle;
    }

    public void setIdCorrTbCuentaCorrienteDetalle(Long idCorrTbCuentaCorrienteDetalle) {
        this.idCorrTbCuentaCorrienteDetalle = idCorrTbCuentaCorrienteDetalle;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }
    
    public long getIdCorrConceptoCuentaCorriente() {
        return idCorrConceptoCuentaCorriente;
    }

    public void setIdCorrConceptoCuentaCorriente(long idCorrConceptoCuentaCorriente) {
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
    }

    public BigDecimal getMontoCargo() {
        return montoCargo;
    }

    public void setMontoCargo(BigDecimal montoCargo) {
        this.montoCargo = montoCargo;
    }

    public BigDecimal getMontoAbono() {
        return montoAbono;
    }

    public void setMontoAbono(BigDecimal montoAbono) {
        this.montoAbono = montoAbono;
    }

    public BigDecimal getMontoSaldo() {
        return montoSaldo;
    }

    public void setMontoSaldo(BigDecimal montoSaldo) {
        this.montoSaldo = montoSaldo;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }
    
    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }
    
    public TbReciboColateral getTbReciboColateral() {
        return tbReciboColateral;
    }

    public void setTbReciboColateral(TbReciboColateral tbReciboColateral) {
        this.tbReciboColateral = tbReciboColateral;
    }

    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }

    public TbNotaCobranza getTbNotaCobranza() {
        return tbNotaCobranza;
    }

    public void setTbNotaCobranza(TbNotaCobranza tbNotaCobranza) {
        this.tbNotaCobranza = tbNotaCobranza;
    }
    
    public TbCuentaCorriente getTbCuentaCorriente() {
        return tbCuentaCorriente;
    }

    public void setTbCuentaCorriente(TbCuentaCorriente tbCuentaCorriente) {
        this.tbCuentaCorriente = tbCuentaCorriente;
    }
    
    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }   
    /*
    public Collection<TbPagoDoble> getTbPagoDobleCollection() {
        return tbPagoDobleCollection;
    }

    public void setTbPagoDobleCollection(Collection<TbPagoDoble> tbPagoDobleCollection) {
        this.tbPagoDobleCollection = tbPagoDobleCollection;
    }
    */ 

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }
}
