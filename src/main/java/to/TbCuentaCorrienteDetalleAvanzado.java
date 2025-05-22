/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;

/**
 *
 * @author cmop
 */
public class TbCuentaCorrienteDetalleAvanzado implements Serializable {

    private java.lang.String oficinarecauda;
    private java.sql.Date fecha;
    private java.lang.String codigorecaudador;
    private java.lang.String nombrerecaudador;
    private java.math.BigInteger numinscripcion;
    private java.lang.String banco;
    private java.math.BigInteger ticket;
    private Integer idtipopago;
    private String tipopago;
    private String codigocheque;
    private BigInteger numoperacionpos;
    private BigInteger ticketdeposito;
    private BigDecimal montoticket;
    private String numoperacion;
    private java.lang.String mediopago;

    public TbCuentaCorrienteDetalleAvanzado() {
    }

    public String getOficinarecauda() {
        return oficinarecauda;
    }

    public void setOficinarecauda(String oficinarecauda) {
        this.oficinarecauda = oficinarecauda;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getCodigorecaudador() {
        return codigorecaudador;
    }

    public void setCodigorecaudador(String codigorecaudador) {
        this.codigorecaudador = codigorecaudador;
    }

    public String getNombrerecaudador() {
        return nombrerecaudador;
    }

    public void setNombrerecaudador(String nombrerecaudador) {
        this.nombrerecaudador = nombrerecaudador;
    }

    public BigInteger getNuminscripcion() {
        return numinscripcion;
    }

    public void setNuminscripcion(BigInteger numinscripcion) {
        this.numinscripcion = numinscripcion;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public BigInteger getTicket() {
        return ticket;
    }

    public void setTicket(BigInteger ticket) {
        this.ticket = ticket;
    }

    public Integer getIdtipopago() {
        return idtipopago;
    }

    public void setIdtipopago(Integer idtipopago) {
        this.idtipopago = idtipopago;
    }

    public String getTipopago() {
        return tipopago;
    }

    public void setTipopago(String tipopago) {
        this.tipopago = tipopago;
    }

    public TbCuentaCorrienteDetalleAvanzado(String oficinarecauda, Date fecha, String codigorecaudador, String nombrerecaudador, BigInteger numinscripcion, String banco, BigInteger ticket) {
        this.oficinarecauda = oficinarecauda;
        this.fecha = fecha;
        this.codigorecaudador = codigorecaudador;
        this.nombrerecaudador = nombrerecaudador;
        this.numinscripcion = numinscripcion;
        this.banco = banco;
        this.ticket = ticket;
    }

    public String getCodigocheque() {
        return codigocheque;
    }

    public void setCodigocheque(String codigocheque) {
        this.codigocheque = codigocheque;
    }

    public BigInteger getNumoperacionpos() {
        return numoperacionpos;
    }

    public void setNumoperacionpos(BigInteger numoperacionpos) {
        this.numoperacionpos = numoperacionpos;
    }

    public BigInteger getTicketdeposito() {
        return ticketdeposito;
    }

    public void setTicketdeposito(BigInteger ticketdeposito) {
        this.ticketdeposito = ticketdeposito;
    }


    public BigDecimal getMontoticket() {
        return montoticket;
    }

    public void setMontoticket(BigDecimal montoticket) {
        this.montoticket = montoticket;
    }

    public String getNumoperacion() {
        return numoperacion;
    }

    public void setNumoperacion(String numoperacion) {
        this.numoperacion = numoperacion;
    }

    public String getMediopago() {
        return mediopago;
    }

    public void setMediopago(String mediopago) {
        this.mediopago = mediopago;
    }
    
    
}
