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
 * @author pjatoche
 */
@Entity
@NamedNativeQuery(name = "MontosSuministro.getMontosCtaCte",
query = "select * from sp_mac_getmontosctacte(?);",
resultSetMapping = "mappingMontosSuministro")
@SqlResultSetMapping(name = "mappingMontosSuministro", entities = {
    @EntityResult(entityClass = MontosSuministro.class, fields = {
        @FieldResult(name = "recibosFacturacion", column = "recibos_facturacion"),
        @FieldResult(name = "recibosNota", column = "recibos_nota"),
        @FieldResult(name = "recibosJudicial", column = "recibos_judicial"),
        @FieldResult(name = "recibosReclamo", column = "recibos_reclamo"),
        @FieldResult(name = "recibosSaneamiento", column = "recibos_saneamiento"),
        @FieldResult(name = "cargosPorFacturar", column = "cargos_por_facturar"),
        @FieldResult(name = "cuotasFacturadas", column = "cuotas_facturadas"),
        @FieldResult(name = "cuotasPendientesConvConexion", column = "cuotas_pendientes_conv_conexion"),
        @FieldResult(name = "cuotasPendientesConvDeuda", column = "cuotas_pendientes_conv_deuda"),
        @FieldResult(name = "cuotasPendientesConvDecreto", column = "cuotas_pendientes_conv_decreto"),
        @FieldResult(name = "notasCobranza", column = "notas_cobranza"),  
        @FieldResult(name = "total", column = "total"),
        @FieldResult(name = "recibosResponsabilidadPago", column = "recibos_responsabilidad_pago"),
        @FieldResult(name = "facturasBoletasElectronicas", column = "facturas_boletas_electronicas"),
        @FieldResult(name = "notasElectronicas", column = "notas_electronicas")
    })})
public class MontosSuministro implements Serializable {
    
    @Id
    private BigDecimal recibosFacturacion;
    private BigDecimal recibosNota;
    private BigDecimal recibosJudicial;
    private BigDecimal recibosReclamo;
    private BigDecimal recibosSaneamiento;
    private BigDecimal recibosResponsabilidadPago;
    private BigDecimal cargosPorFacturar;
    private BigDecimal cuotasFacturadas;
    private BigDecimal cuotasPendientesConvConexion;
    private BigDecimal cuotasPendientesConvDeuda;
    private BigDecimal cuotasPendientesConvDecreto;
    private BigDecimal notasCobranza;
    private BigDecimal total;
    private BigDecimal facturasBoletasElectronicas;
    private BigDecimal notasElectronicas;
    
    public BigDecimal getCargosPorFacturar() {
        return cargosPorFacturar;
    }

    public void setCargosPorFacturar(BigDecimal cargosPorFacturar) {
        this.cargosPorFacturar = cargosPorFacturar;
    }

    public BigDecimal getRecibosFacturacion() {
        return recibosFacturacion;
    }

    public void setRecibosFacturacion(BigDecimal recibosFacturacion) {
        this.recibosFacturacion = recibosFacturacion;
    }

    public BigDecimal getRecibosJudicial() {
        return recibosJudicial;
    }

    public void setRecibosJudicial(BigDecimal recibosJudicial) {
        this.recibosJudicial = recibosJudicial;
    }

    public BigDecimal getRecibosNota() {
        return recibosNota;
    }

    public void setRecibosNota(BigDecimal recibosNota) {
        this.recibosNota = recibosNota;
    }

    public BigDecimal getRecibosReclamo() {
        return recibosReclamo;
    }

    public void setRecibosReclamo(BigDecimal recibosReclamo) {
        this.recibosReclamo = recibosReclamo;
    }

    public BigDecimal getRecibosSaneamiento() {
        return recibosSaneamiento;
    }

    public void setRecibosSaneamiento(BigDecimal recibosSaneamiento) {
        this.recibosSaneamiento = recibosSaneamiento;
    }

    public BigDecimal getCuotasFacturadas() {
        return cuotasFacturadas;
    }

    public void setCuotasFacturadas(BigDecimal cuotasFacturadas) {
        this.cuotasFacturadas = cuotasFacturadas;
    }

    public BigDecimal getCuotasPendientesConvConexion() {
        return cuotasPendientesConvConexion;
    }

    public void setCuotasPendientesConvConexion(BigDecimal cuotasPendientesConvConexion) {
        this.cuotasPendientesConvConexion = cuotasPendientesConvConexion;
    }

    public BigDecimal getCuotasPendientesConvDeuda() {
        return cuotasPendientesConvDeuda;
    }

    public void setCuotasPendientesConvDeuda(BigDecimal cuotasPendientesConvDeuda) {
        this.cuotasPendientesConvDeuda = cuotasPendientesConvDeuda;
    }

    public BigDecimal getCuotasPendientesConvDecreto() {
        return cuotasPendientesConvDecreto;
    }

    public void setCuotasPendientesConvDecreto(BigDecimal cuotasPendientesConvDecreto) {
        this.cuotasPendientesConvDecreto = cuotasPendientesConvDecreto;
    }
    
    public BigDecimal getNotasCobranza() {
        return notasCobranza;
    }

    public void setNotasCobranza(BigDecimal notasCobranza) {
        this.notasCobranza = notasCobranza;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getRecibosResponsabilidadPago() {
        return recibosResponsabilidadPago;
    }

    public void setRecibosResponsabilidadPago(BigDecimal recibosResponsabilidadPago) {
        this.recibosResponsabilidadPago = recibosResponsabilidadPago;
    }

    public BigDecimal getFacturasBoletasElectronicas() {
        return facturasBoletasElectronicas;
    }

    public void setFacturasBoletasElectronicas(BigDecimal facturasBoletasElectronicas) {
        this.facturasBoletasElectronicas = facturasBoletasElectronicas;
    }

    public BigDecimal getNotasElectronicas() {
        return notasElectronicas;
    }

    public void setNotasElectronicas(BigDecimal notasElectronicas) {
        this.notasElectronicas = notasElectronicas;
    }
}
