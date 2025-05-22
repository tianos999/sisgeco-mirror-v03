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
@NamedNativeQuery(name = "DatosPedidoPagoWeb.getDatosPedidoPagoWeb",
        query = "select * from sp_rec_getdatospagoweb(:v_num_pedido);",
        resultSetMapping = "mappingDatosPedidoPagoWeb")
@SqlResultSetMapping(name = "mappingDatosPedidoPagoWeb", entities = {
    @EntityResult(entityClass = DatosPedidoPagoWeb.class, fields = {
        @FieldResult(name = "numPedido", column = "num_pedido"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "deuda", column = "deuda"),
        @FieldResult(name = "fechaInicioSesion", column = "fecha_inicio_sesion"),
        @FieldResult(name = "sesionFinalizada", column = "sesion_finalizada"),
        @FieldResult(name = "pagoRealizado", column = "pago_realizado"),
        @FieldResult(name = "fechaPago", column = "fecha_pago"),})})
public class DatosPedidoPagoWeb implements Serializable {

    @Id
    private Long numPedido;
    private Long numInscripcion;
    private BigDecimal deuda;
    private String fechaInicioSesion;
    private String sesionFinalizada;
    private String pagoRealizado;
    private String fechaPago;

    public DatosPedidoPagoWeb() {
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

    public String getFechaInicioSesion() {
        return fechaInicioSesion;
    }

    public void setFechaInicioSesion(String fechaInicioSesion) {
        this.fechaInicioSesion = fechaInicioSesion;
    }

    public String getSesionFinalizada() {
        return sesionFinalizada;
    }

    public void setSesionFinalizada(String sesionFinalizada) {
        this.sesionFinalizada = sesionFinalizada;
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

}
