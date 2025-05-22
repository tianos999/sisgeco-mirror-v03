/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Administrador
 */
public class TO_TicketCabecera {
    
    private BigInteger idCorrTicket;
    private String nombreRecaudador;
    private String idCliente;
    private String nombreCompletoCliente;
    private String descTipoPagoRecibo;
    private BigDecimal montoRecaudado;
    private BigDecimal montoEntregado;    
    private BigDecimal montoVuelto;
    private String direccionZonal;
    private String direccionCliente;
    private BigInteger numInscripcion;
    private Boolean estaProgramaCortes;
    private Date fechaTransaccion;

    public String getDescTipoPagoRecibo() {
        return descTipoPagoRecibo;
    }

    public void setDescTipoPagoRecibo(String descTipoPagoRecibo) {
        this.descTipoPagoRecibo = descTipoPagoRecibo;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public String getDireccionZonal() {
        return direccionZonal;
    }

    public void setDireccionZonal(String direccionZonal) {
        this.direccionZonal = direccionZonal;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public BigInteger getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(BigInteger idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public BigDecimal getMontoEntregado() {
        return montoEntregado;
    }

    public void setMontoEntregado(BigDecimal montoEntregado) {
        this.montoEntregado = montoEntregado;
    }

    public BigDecimal getMontoRecaudado() {
        return montoRecaudado;
    }

    public void setMontoRecaudado(BigDecimal montoRecaudado) {
        this.montoRecaudado = montoRecaudado;
    }

    public BigDecimal getMontoVuelto() {
        return montoVuelto;
    }

    public void setMontoVuelto(BigDecimal montoVuelto) {
        this.montoVuelto = montoVuelto;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public String getNombreRecaudador() {
        return nombreRecaudador;
    }

    public void setNombreRecaudador(String nombreRecaudador) {
        this.nombreRecaudador = nombreRecaudador;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Boolean getEstaProgramaCortes() {
        return estaProgramaCortes;
    }

    public void setEstaProgramaCortes(Boolean estaProgramaCortes) {
        this.estaProgramaCortes = estaProgramaCortes;
    }

    public Date getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(Date fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }
    
}
