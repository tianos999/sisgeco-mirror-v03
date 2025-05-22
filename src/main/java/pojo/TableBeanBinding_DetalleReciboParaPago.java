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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_DetalleReciboParaPago.getDetalleRecibosParaPagoPorCantidadRecibosConsultar",
    query = "select * from sp_cob_get_detalle_recibos_para_pago_cantidad_recibos_consultar(?,?);", resultSetMapping = "mappingTableBeanBinding_DetalleReciboParaPago"),
    @NamedNativeQuery(name = "TableBeanBinding_DetalleReciboParaPago.getDetalleRecibosParaPagoPorCantidadRecibosConsultarBCP",
    query = "select * from sp_cob_get_detalle_recibos_para_pago_bcp_recibos_consultar(?);", resultSetMapping = "mappingTableBeanBinding_DetalleReciboParaPago")
})

@SqlResultSetMapping(name = "mappingTableBeanBinding_DetalleReciboParaPago", entities = {
    @EntityResult(entityClass = TableBeanBinding_DetalleReciboParaPago.class, fields = {
        @FieldResult(name = "idCorr_Recfac", column = "v_id_corr_recfac"),
        @FieldResult(name = "numeroRecibo", column = "v_numero_recibo"),
        @FieldResult(name = "fechaVencimiento", column = "v_fecha_vencimiento"),
        @FieldResult(name = "montoTotalFinal", column = "v_monto_total_final"),
        @FieldResult(name = "descripcionDocumento", column = "v_descripcion_documento"),
        @FieldResult(name = "fechaEmisionRecibo", column = "v_fecha_emision"),
        @FieldResult(name = "tipoDocumento", column = "v_tipo_documento"),
        @FieldResult(name = "comprobanteVencido", column = "v_comprobante_vencido")
    })})
public class TableBeanBinding_DetalleReciboParaPago implements Serializable{
    @Id
    private Long idCorr_Recfac;
    private String numeroRecibo;
    private String fechaEmisionRecibo;
    private String fechaVencimiento;
    private BigDecimal montoTotalFinal;
    private String descripcionDocumento;
    private Integer tipoDocumento;
    private Boolean comprobanteVencido;

    public TableBeanBinding_DetalleReciboParaPago() {
    }

    public Long getIdCorr_Recfac() {
        return idCorr_Recfac;
    }

    public void setIdCorr_Recfac(Long idCorr_Recfac) {
        this.idCorr_Recfac = idCorr_Recfac;
    }

    public String getNumeroRecibo() {
        return numeroRecibo;
    }

    public void setNumeroRecibo(String numeroRecibo) {
        this.numeroRecibo = numeroRecibo;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public BigDecimal getMontoTotalFinal() {
        return montoTotalFinal;
    }

    public void setMontoTotalFinal(BigDecimal montoTotalFinal) {
        this.montoTotalFinal = montoTotalFinal;
    }

    public String getDescripcionDocumento() {
        return descripcionDocumento;
    }

    public void setDescripcionDocumento(String descripcionDocumento) {
        this.descripcionDocumento = descripcionDocumento;
    }

    public String getFechaEmisionRecibo() {
        return fechaEmisionRecibo;
    }

    public void setFechaEmisionRecibo(String fechaEmisionRecibo) {
        this.fechaEmisionRecibo = fechaEmisionRecibo;
    }

    public Integer getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(Integer tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Boolean getComprobanteVencido() {
        return comprobanteVencido;
    }

    public void setComprobanteVencido(Boolean comprobanteVencido) {
        this.comprobanteVencido = comprobanteVencido;
    }
}
