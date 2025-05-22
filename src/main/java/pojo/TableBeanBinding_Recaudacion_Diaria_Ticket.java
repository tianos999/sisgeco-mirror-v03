/*
 * To change this template, choose Tools | Templates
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
 * @author pk
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_Recaudacion_Diaria_Ticket.recaudacionDiariaTicket",
query = "select * from sp_rec_recaudacion_diaria_ticket(?) ",
resultSetMapping = "mappingTablaBeanBinding_Recaudacion_Diaria_Ticket")
@SqlResultSetMapping(name = "mappingTablaBeanBinding_Recaudacion_Diaria_Ticket", entities = {
    @EntityResult(entityClass = TableBeanBinding_Recaudacion_Diaria_Ticket.class, fields = {
        @FieldResult(name = "idCorrTicket", column = "id_corr_ticket"),
        @FieldResult(name = "idCorrOficinaRecaudacion", column = "id_corr_oficina_opecaudacion"),
        @FieldResult(name = "descOficinaRecaudacion", column = "desc_oficina_recaudacion"),
        @FieldResult(name = "documentoSerie", column = "documento_serie"),
        @FieldResult(name = "documentoCodigo", column = "documento_codigo"),
        @FieldResult(name = "documentoVerificacion", column = "documento_verificacion"),
        @FieldResult(name = "nombreRecaudador", column = "nombre_recaudador"),
        @FieldResult(name = "idCliente", column = "id_cliente"),
        @FieldResult(name = "nombreCompletoCliente", column = "nombre_completo_cliente"),
        @FieldResult(name = "idCorrTipoPagoRecibo", column = "id_corr_tipo_pago_recibo"),
        @FieldResult(name = "descTipoPagoRecibo", column = "desc_tipo_pago_recibo"),
        @FieldResult(name = "idTipoDocumentoPagado", column = "id_tipo_documento_pagado"),
        @FieldResult(name = "descTipoDocumentoPagado", column = "desc_tipo_documento_pagado"),
        @FieldResult(name = "montoEntregado", column = "monto_entregado"),
        @FieldResult(name = "montoRecaudado", column = "monto_recaudado"),
        @FieldResult(name = "montoVuelto", column = "monto_vuelto"),
        @FieldResult(name = "direccionZonal", column = "direccion_zonal"),
        @FieldResult(name = "direccionCliente", column = "direccion_cliente"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "periodoRecibo", column = "periodo_recibo")
    })})
public class TableBeanBinding_Recaudacion_Diaria_Ticket implements Serializable{
    @Id
    private Long idCorrTicket;
    private Long idCorrOficinaRecaudacion;
    private String descOficinaRecaudacion ;
    private String documentoSerie;
    private String documentoCodigo;
    private String documentoVerificacion;
    private String nombreRecaudador;
    private String idCliente;
    private String nombreCompletoCliente;
    private Integer idCorrTipoPagoRecibo;
    private String descTipoPagoRecibo;
    private Integer idTipoDocumentoPagado;    
    private String descTipoDocumentoPagado;
    private BigDecimal montoEntregado;
    private BigDecimal montoRecaudado;
    private BigDecimal montoVuelto;
    private String direccionZonal;
    private String direccionCliente;
    private Long numInscripcion;
    private String periodoRecibo;

    public TableBeanBinding_Recaudacion_Diaria_Ticket() {
    }

    public String getDescOficinaRecaudacion() {
        return descOficinaRecaudacion;
    }

    public void setDescOficinaRecaudacion(String descOficinaRecaudacion) {
        this.descOficinaRecaudacion = descOficinaRecaudacion;
    }

    public String getDescTipoDocumentoPagado() {
        return descTipoDocumentoPagado;
    }

    public void setDescTipoDocumentoPagado(String descTipoDocumentoPagado) {
        this.descTipoDocumentoPagado = descTipoDocumentoPagado;
    }

    public String getDescTipoPagoRecibo() {
        return descTipoPagoRecibo;
    }

    public void setDescTipoPagoRecibo(String descTipoPagoRecibo) {
        this.descTipoPagoRecibo = descTipoPagoRecibo;
    }

    public String getNombreRecaudador() {
        return nombreRecaudador;
    }

    public void setNombreRecaudador(String nombreRecaudador) {
        this.nombreRecaudador = nombreRecaudador;
    }

    public String getDocumentoCodigo() {
        return documentoCodigo;
    }

    public void setDocumentoCodigo(String documentoCodigo) {
        this.documentoCodigo = documentoCodigo;
    }

    public String getDocumentoSerie() {
        return documentoSerie;
    }

    public void setDocumentoSerie(String documentoSerie) {
        this.documentoSerie = documentoSerie;
    }

    public String getDocumentoVerificacion() {
        return documentoVerificacion;
    }

    public void setDocumentoVerificacion(String documentoVerificacion) {
        this.documentoVerificacion = documentoVerificacion;
    }

    public long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Integer getIdCTipoDocumentoPagado() {
        return idTipoDocumentoPagado;
    }

    public void setIdTipoDocumentoPagado(Integer idTipoDocumentoPagado) {
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
    }

    public Integer getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(Integer idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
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

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public String getDireccionZonal() {
        return direccionZonal;
    }

    public void setDireccionZonal(String direccionZonal) {
        this.direccionZonal = direccionZonal;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getPeriodoRecibo() {
        return periodoRecibo;
    }

    public void setPeriodoRecibo(String periodoRecibo) {
        this.periodoRecibo = periodoRecibo;
    }
                    
}