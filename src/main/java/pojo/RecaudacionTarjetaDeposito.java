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
 * @author Matrix
 */
@Entity
@NamedNativeQuery(name = "RecaudacionTarjetaDeposito.getDetallesRecaudacionTarjetaDeposito",
query = "select * from sp_getdetallesrecaudacionportarjetasdeposito(:p_dni_recaudador, :p_fecha, :p_id_tarjeta);",
resultSetMapping = "mappingRecaudacionTarjetaDeposito")
@SqlResultSetMapping(name = "mappingRecaudacionTarjetaDeposito", entities = {
    @EntityResult(entityClass = RecaudacionTarjetaDeposito.class, fields = {
        @FieldResult(name = "numeroOperacionPos", column = "numero_operacion_pos"),
        @FieldResult(name = "suministros", column = "suministros"), 
        @FieldResult(name = "ticketsPagos", column = "tickets_pagos"), 
        @FieldResult(name = "monto", column = "monto") 
    })})
public class RecaudacionTarjetaDeposito implements Serializable{
    @Id
    private Long numeroOperacionPos;
    private String suministros;
    private String ticketsPagos;
    private BigDecimal monto;

    public Long getNumeroOperacionPos() {
        return numeroOperacionPos;
    }

    public void setNumeroOperacionPos(Long numeroOperacionPos) {
        this.numeroOperacionPos = numeroOperacionPos;
    }

    public String getSuministros() {
        return suministros;
    }

    public void setSuministros(String suministros) {
        this.suministros = suministros;
    }

    public String getTicketsPagos() {
        return ticketsPagos;
    }

    public void setTicketsPagos(String ticketsPagos) {
        this.ticketsPagos = ticketsPagos;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
    
}
