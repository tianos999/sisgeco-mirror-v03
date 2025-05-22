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
    @NamedNativeQuery(name = "SuministroParaEnvioReciboDigital.getSuministrosAfiliadosParaElEnvioReciboDigital",
       query = "select * from sp_fac_info_para_envio_recibo_digital(?,?);", resultSetMapping = "mappingSuministroParaEnvioReciboDigital"),
    @NamedNativeQuery(name = "SuministroParaEnvioReciboDigital.getSuministrosNOAfiliadosParaElEnvioReciboDigital",
       query = "select * from sp_fac_info_para_envio_recibo_pensiones_correo_electronico(?,?);", resultSetMapping = "mappingSuministroParaEnvioReciboDigital"),
})
@SqlResultSetMapping(name = "mappingSuministroParaEnvioReciboDigital", entities = {
    @EntityResult(entityClass = SuministroParaEnvioReciboDigital.class, fields = {
        @FieldResult(name = "idReciboFacturacion", column = "v_id_corr_recfac"),
        @FieldResult(name = "fechaVencimientoRecibo", column = "v_fecha_vencimiento"),
        @FieldResult(name = "totalPendienteRecibo", column = "v_total_pendiente"),
        @FieldResult(name = "idSuministroReciboDigital", column = "v_id_suministros_recibo_digital"),
        @FieldResult(name = "correoElectronico", column = "v_correo_electronico"),
        @FieldResult(name = "anioFacturacion", column = "v_anio_facturacion"),
        @FieldResult(name = "mesFacturacion", column = "v_mes_facturacion"),
        @FieldResult(name = "numSuministro", column = "v_num_sumininstro"),
        @FieldResult(name = "esTrabajadorDeEPS", column = "v_es_trabajador_de_eps")
    })})
public class SuministroParaEnvioReciboDigital implements Serializable{
    @Id
    private Long idReciboFacturacion;
    private String fechaVencimientoRecibo;
    private BigDecimal totalPendienteRecibo;
    private Long idSuministroReciboDigital;
    private String correoElectronico;
    private int anioFacturacion;
    private int mesFacturacion;
    private Long numSuministro;
    private Boolean esTrabajadorDeEPS;

    public SuministroParaEnvioReciboDigital() {
    }

    public Long getIdReciboFacturacion() {
        return idReciboFacturacion;
    }

    public void setIdReciboFacturacion(Long idReciboFacturacion) {
        this.idReciboFacturacion = idReciboFacturacion;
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

    public Long getIdSuministroReciboDigital() {
        return idSuministroReciboDigital;
    }

    public void setIdSuministroReciboDigital(Long idSuministroReciboDigital) {
        this.idSuministroReciboDigital = idSuministroReciboDigital;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public int getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(int anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public int getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(int mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public Boolean getEsTrabajadorDeEPS() {
        return esTrabajadorDeEPS;
    }

    public void setEsTrabajadorDeEPS(Boolean esTrabajadorDeEPS) {
        this.esTrabajadorDeEPS = esTrabajadorDeEPS;
    }
}
