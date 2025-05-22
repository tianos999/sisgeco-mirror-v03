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
 * @author LuisGabriel
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "QrReciboFacturacion.getQrReciboFacturacion",
            query = "SELECT * FROM tb_codigo_qr_visanet WHERE fecha_emision = ? AND id_estado_imagen_codigo_qr_t = ? ORDER BY id_provincia, id_distrito, id_ciclo",
            resultSetMapping = "mappingQrRecibo"),
    @NamedNativeQuery(name = "QrReciboFacturacion.getQrReciboFacturacionPaginado",
            query = "SELECT * FROM tb_codigo_qr_visanet WHERE fecha_emision = ? AND id_estado_imagen_codigo_qr_t = ? ORDER BY id_provincia, id_distrito, id_ciclo offset ? limit ?",
            resultSetMapping = "mappingQrRecibo")
})
@SqlResultSetMapping(name = "mappingQrRecibo", entities = {
    @EntityResult(entityClass = QrReciboFacturacion.class, fields = {
        @FieldResult(name = "idCorrCodigoQr", column = "id_corr_codigo_qr"),
        @FieldResult(name = "idCorrRecfac", column = "id_corr_recfac"),
        @FieldResult(name = "totalPendiente", column = "total_pendiente"),
        @FieldResult(name = "saldoReciboAnteriores", column = "saldo_recibos_anteriores"),
        @FieldResult(name = "fechaVencimiento", column = "fecha_vencimiento"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "recibo", column = "recibo")
    })})
public class QrReciboFacturacion implements Serializable {
 
    @Id
    private Long idCorrCodigoQr;
    private Long idCorrRecfac;
    private BigDecimal totalPendiente;
    private BigDecimal saldoReciboAnteriores;
    private String fechaVencimiento;
    private Long numInscripcion;
    private String recibo;

    public QrReciboFacturacion() {
    }

    public Long getIdCorrCodigoQr() {
        return idCorrCodigoQr;
    }

    public void setIdCorrCodigoQr(Long idCorrCodigoQr) {
        this.idCorrCodigoQr = idCorrCodigoQr;
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public BigDecimal getSaldoReciboAnteriores() {
        return saldoReciboAnteriores;
    }

    public void setSaldoReciboAnteriores(BigDecimal saldoReciboAnteriores) {
        this.saldoReciboAnteriores = saldoReciboAnteriores;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getRecibo() {
        return recibo;
    }

    public void setRecibo(String recibo) {
        this.recibo = recibo;
    }
    
    
    
}
