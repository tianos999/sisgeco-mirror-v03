/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Transient;
import to.TO_TicketDetalle;

 /**
 *
 * @author Matrix
 */
@Entity
@NamedNativeQuery(name = "DatosTicketPago.getDatosTicketPagoCorregir",
query = "select * from sp_rec_getdatosticketpagocorregir(:v_id_corr_ticket);",
resultSetMapping = "mappingDatosTicketPago")
@SqlResultSetMapping(name = "mappingDatosTicketPago", entities = {
    @EntityResult(entityClass = DatosTicketPago.class, fields = {
        @FieldResult(name = "idCorrTicket", column = "id_corr_ticket"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"), 
        @FieldResult(name = "nombreCliente", column = "nombre_cliente"), 
        @FieldResult(name = "idCliente", column = "id_cliente"), 
        @FieldResult(name = "monto", column = "monto"), 
        @FieldResult(name = "idTipoPago", column = "id_tipo_pago"), 
        @FieldResult(name = "descTipoPago", column = "desc_tipo_pago"), 
        @FieldResult(name = "dniRecaudador", column = "dni_recaudador"), 
        @FieldResult(name = "nombreRecaudador", column = "nombre_recaudador"),
        @FieldResult(name = "idCorrOficina", column = "id_corr_oficina"), 
        @FieldResult(name = "descOficina", column = "desc_oficina"), 
        @FieldResult(name = "fechaHora", column = "fecha_hora"),     
        @FieldResult(name = "idDeposito", column = "v_id_corr_deposito_comercial") ,     
        @FieldResult(name = "idCierreCajero", column = "v_id_cierre_cajero"),
        @FieldResult(name = "montoRedondeoCobranza", column = "monto_redondeo_cobranza"),
        
    })})
public class DatosTicketPago implements Serializable{
    
    @Id
    private Long idCorrTicket;
    private Long numInscripcion;
    private BigDecimal monto;
    private BigDecimal montoRedondeoCobranza;
    private String idCliente;
    private String nombreCliente;
    private Integer idTipoPago;
    private String descTipoPago;
    private String dniRecaudador;
    private String nombreRecaudador;
    private Long idCorrOficina;
    private String descOficina;
    private String fechaHora;
    private Long idDeposito;
    private Long idCierreCajero;
    @Transient
    private PagoRecibo pagoRecibo;
    @Transient
    List<TO_TicketDetalle> listRecibosPagados;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public BigDecimal getMontoRedondeoCobranza() {
        return montoRedondeoCobranza;
    }

    public void setMontoRedondeoCobranza(BigDecimal montoRedondeoCobranza) {
        this.montoRedondeoCobranza = montoRedondeoCobranza;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Integer getIdTipoPago() {
        return idTipoPago;
    }

    public void setIdTipoPago(Integer idTipoPago) {
        this.idTipoPago = idTipoPago;
    }

    public String getDescTipoPago() {
        return descTipoPago;
    }

    public void setDescTipoPago(String descTipoPago) {
        this.descTipoPago = descTipoPago;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getNombreRecaudador() {
        return nombreRecaudador;
    }

    public void setNombreRecaudador(String nombreRecaudador) {
        this.nombreRecaudador = nombreRecaudador;
    }

    public Long getIdCorrOficina() {
        return idCorrOficina;
    }

    public void setIdCorrOficina(Long idCorrOficina) {
        this.idCorrOficina = idCorrOficina;
    }

    public String getDescOficina() {
        return descOficina;
    }

    public void setDescOficina(String descOficina) {
        this.descOficina = descOficina;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public PagoRecibo getPagoRecibo() {
        return pagoRecibo;
    }

    public void setPagoRecibo(PagoRecibo pagoRecibo) {
        this.pagoRecibo = pagoRecibo;
    }

    public Long getIdDeposito() {
        return idDeposito;
    }

    public void setIdDeposito(Long idDeposito) {
        this.idDeposito = idDeposito;
    }

    public Long getIdCierreCajero() {
        return idCierreCajero;
    }

    public void setIdCierreCajero(Long idCierreCajero) {
        this.idCierreCajero = idCierreCajero;
    }

    public List<TO_TicketDetalle> getListRecibosPagados() {
        return listRecibosPagados;
    }

    public void setListRecibosPagados(List<TO_TicketDetalle> listRecibosPagados) {
        this.listRecibosPagados = listRecibosPagados;
    }
    
}
