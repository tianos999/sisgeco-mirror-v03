/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author LuisGabriel
 */
@Entity
@NamedNativeQuery(name = "DatosPedidoPagoQR.getDatosPedidoPagoQR",
        query = "select * from sp_rec_getdatospagoqr(:v_num_pedido);",
        resultSetMapping = "mappingDatosPedidoPagoQR")
@SqlResultSetMapping(name = "mappingDatosPedidoPagoQR", entities = {
    @EntityResult(entityClass = DatosPedidoPagoQR.class, fields = {
        @FieldResult(name = "numPedido", column = "num_pedido"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "recibo", column = "recibo"),
        @FieldResult(name = "fechaEmisionRecibo", column = "fecha_emision_recibo"),
        @FieldResult(name = "deuda", column = "deuda"),
        @FieldResult(name = "pagoRealizado", column = "pago_realizado"),
        @FieldResult(name = "fechaPago", column = "fecha_pago"),
        @FieldResult(name = "ticketPago", column = "ticket_pago"),
        @FieldResult(name = "recaudador", column = "recaudador"),
        @FieldResult(name = "tipoPago", column = "tipo_pago"),})})
public class DatosPedidoPagoQR implements Serializable{
    @Id
    private Long numPedido;
    private Long numInscripcion;
    private String recibo;
    private String fechaEmisionRecibo;
    private BigDecimal deuda;
    private String pagoRealizado;
    private String fechaPago;
    private Long ticketPago;
    private String recaudador;
    private String tipoPago;

    public DatosPedidoPagoQR() {
    }

    public Long getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(Long numPedido) {
        this.numPedido = numPedido;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getDeuda() {
        return deuda;
    }

    public void setDeuda(BigDecimal deuda) {
        this.deuda = deuda;
    }

    public String getPagoRealizado() {
        return pagoRealizado;
    }

    public void setPagoRealizado(String pagoRealizado) {
        this.pagoRealizado = pagoRealizado;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Long getTicketPago() {
        return ticketPago;
    }

    public void setTicketPago(Long ticketPago) {
        this.ticketPago = ticketPago;
    }

    public String getRecaudador() {
        return recaudador;
    }

    public void setRecaudador(String recaudador) {
        this.recaudador = recaudador;
    }

    public String getRecibo() {
        return recibo;
    }

    public void setRecibo(String recibo) {
        this.recibo = recibo;
    }

    public String getFechaEmisionRecibo() {
        return fechaEmisionRecibo;
    }

    public void setFechaEmisionRecibo(String fechaEmisionRecibo) {
        this.fechaEmisionRecibo = fechaEmisionRecibo;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }
    
    
}
