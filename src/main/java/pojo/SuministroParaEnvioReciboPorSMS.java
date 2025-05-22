/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "SuministroParaEnvioReciboPorSMS.getSuministroParaEnvioReciboPorSMS",
            query = "select * from sp_fac_info_para_envio_recibo_digital_sms(?,?);",
            resultSetMapping = "mappingSuministroParaEnvioReciboPorSMS"),
    @NamedNativeQuery(name = "SuministroParaEnvioReciboPorSMS.getSuministroParaEnvioReciboPorSMS_Individual",
            query = "select * from sp_fac_info_para_envio_recibo_digital_sms_suministro(?,?,?);",
            resultSetMapping = "mappingSuministroParaEnvioReciboPorSMS")
})
@SqlResultSetMapping(name = "mappingSuministroParaEnvioReciboPorSMS", entities = {
    @EntityResult(entityClass = SuministroParaEnvioReciboPorSMS.class, fields = {
        @FieldResult(name = "suministroParaEnvioReciboPorSMSPK.idReciboFacturacion", column = "v_id_corr_recfac"),
        @FieldResult(name = "fechaEmisionRecibo", column = "v_fecha_emision"),
        @FieldResult(name = "fechaVencimientoRecibo", column = "v_fecha_vencimiento"),
        @FieldResult(name = "totalPendienteRecibo", column = "v_total_pendiente"),
        @FieldResult(name = "numSuministro", column = "v_num_inscripcion"),
        @FieldResult(name = "nombreCliente", column = "v_nombre_cliente"),
        @FieldResult(name = "tipoDocumentoCliente", column = "v_tipo_documento_cliente"),
        @FieldResult(name = "numeroDocumentoCliente", column = "v_numero_documento_cliente"),
        @FieldResult(name = "suministroParaEnvioReciboPorSMSPK.celularCliente", column = "v_celular_cliente")
    })})
public class SuministroParaEnvioReciboPorSMS implements Serializable{
    @EmbeddedId
    private SuministroParaEnvioReciboPorSMSPK suministroParaEnvioReciboPorSMSPK;
    private String fechaEmisionRecibo;
    private String fechaVencimientoRecibo;
    private BigDecimal totalPendienteRecibo;
    private Long numSuministro;
    private String nombreCliente;
    private String tipoDocumentoCliente;
    private String numeroDocumentoCliente;

    public SuministroParaEnvioReciboPorSMS() {
    }
    
    public String getFechaEmisionRecibo() {
        return fechaEmisionRecibo;
    }

    public void setFechaEmisionRecibo(String fechaEmisionRecibo) {
        this.fechaEmisionRecibo = fechaEmisionRecibo;
    }

    public String getFechaVencimientoRecibo() {
        return fechaVencimientoRecibo;
    }

    public void setFechaVencimientoRecibo(String fechaVencimientoRecibo) {
        this.fechaVencimientoRecibo = fechaVencimientoRecibo;
    }

    public BigDecimal getTotalPendienteRecibo() {
        return totalPendienteRecibo;
    }

    public void setTotalPendienteRecibo(BigDecimal totalPendienteRecibo) {
        this.totalPendienteRecibo = totalPendienteRecibo;
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTipoDocumentoCliente() {
        return tipoDocumentoCliente;
    }

    public void setTipoDocumentoCliente(String tipoDocumentoCliente) {
        this.tipoDocumentoCliente = tipoDocumentoCliente;
    }

    public String getNumeroDocumentoCliente() {
        return numeroDocumentoCliente;
    }

    public void setNumeroDocumentoCliente(String numeroDocumentoCliente) {
        this.numeroDocumentoCliente = numeroDocumentoCliente;
    }

    public SuministroParaEnvioReciboPorSMSPK getSuministroParaEnvioReciboPorSMSPK() {
        return suministroParaEnvioReciboPorSMSPK;
    }

    public void setSuministroParaEnvioReciboPorSMSPK(SuministroParaEnvioReciboPorSMSPK suministroParaEnvioReciboPorSMSPK) {
        this.suministroParaEnvioReciboPorSMSPK = suministroParaEnvioReciboPorSMSPK;
    }
}
