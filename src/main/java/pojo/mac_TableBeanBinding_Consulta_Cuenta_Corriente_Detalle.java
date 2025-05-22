/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.getDetalleCuentaCorriente",
query = "select * from sp_mac_consulta_cuenta_corriente_detalle(?)",
resultSetMapping = "mappingConsultaCuentaCorrDetalle")
@SqlResultSetMapping(name = "mappingConsultaCuentaCorrDetalle", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.class, fields = {
        @FieldResult(name = "id_corr", column = "id_corr"),
        @FieldResult(name = "fecha", column = "fecha"),
        @FieldResult(name = "id_anexo", column = "id_anexo"),
        @FieldResult(name = "idProceso", column = "id_proceso"),
        @FieldResult(name = "flagSaneado", column = "flag_saneado"),
        @FieldResult(name = "estadoProceso", column = "estado_proceso"),
        @FieldResult(name = "concepto_cuenta", column = "concepto_cuenta"),
        @FieldResult(name = "estado_anexo", column = "estado_anexo"),
        @FieldResult(name = "tipoAnexo", column = "tipo_anexo"),
        @FieldResult(name = "idCorrAnexo", column = "id_corr_anexo"),
        @FieldResult(name = "cargo", column = "cargo"),
        @FieldResult(name = "abono", column = "abono"),
        @FieldResult(name = "saldo", column = "saldo"),
        @FieldResult(name = "flagJudicial", column = "flag_judicial"),
        @FieldResult(name = "flagResponsabilidadPago", column = "flag_responsabilidad_pago")
    })})
public class mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle implements Serializable {

    @Id
    private Long id_corr;
    private String fecha;
    private String id_anexo;
    private Long idProceso;
    private Boolean flagSaneado;
    private String estadoProceso;
    private String concepto_cuenta;
    private String estado_anexo;
    private int tipoAnexo;
    private long idCorrAnexo;
    private Double cargo;
    private Double abono;
    private Double saldo;
    private Boolean flagJudicial;
    private Boolean flagResponsabilidadPago;
    
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle(Long id_corr, String fecha, String id_anexo, Long idProceso, Boolean flagSaneado, String estadoProceso, String concepto_cuenta, String estado_anexo, int tipoAnexo, long idCorrAnexo, Double cargo, Double abono, Double saldo) {
        this.id_corr = id_corr;
        this.fecha = fecha;
        this.id_anexo = id_anexo;
        this.idProceso = idProceso;
        this.flagSaneado = flagSaneado;
        this.estadoProceso = estadoProceso;
        this.concepto_cuenta = concepto_cuenta;
        this.estado_anexo = estado_anexo;
        this.tipoAnexo = tipoAnexo;
        this.idCorrAnexo = idCorrAnexo;
        this.cargo = cargo;
        this.abono = abono;
        this.saldo = saldo;
    }

    public long getIdCorrAnexo() {
        return idCorrAnexo;
    }

    public void setIdCorrAnexo(long idCorrAnexo) {
        this.idCorrAnexo = idCorrAnexo;
    }

    public int getTipoAnexo() {
        return tipoAnexo;
    }

    public void setTipoAnexo(int tipoAnexo) {
        this.tipoAnexo = tipoAnexo;
    }

    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle() {
    }

    public Double getAbono() {
        return abono;
    }

    public void setAbono(Double abono) {
        this.abono = abono;
    }

    public Double getCargo() {
        return cargo;
    }

    public void setCargo(Double cargo) {
        this.cargo = cargo;
    }

    public String getConcepto_cuenta() {
        return concepto_cuenta;
    }

    public void setConcepto_cuenta(String concepto_cuenta) {
        this.concepto_cuenta = concepto_cuenta;
    }

    public String getEstadoProceso() {
        return estadoProceso;
    }

    public void setEstadoProceso(String estadoProceso) {
        this.estadoProceso = estadoProceso;
    }

    public String getEstado_anexo() {
        return estado_anexo;
    }

    public void setEstado_anexo(String estado_anexo) {
        this.estado_anexo = estado_anexo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Boolean getFlagSaneado() {
        return flagSaneado;
    }

    public void setFlagSaneado(Boolean flagSaneado) {
        this.flagSaneado = flagSaneado;
    }

    public Long getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(Long idProceso) {
        this.idProceso = idProceso;
    }

    public String getId_anexo() {
        return id_anexo;
    }

    public void setId_anexo(String id_anexo) {
        this.id_anexo = id_anexo;
    }

    public Long getId_corr() {
        return id_corr;
    }

    public void setId_corr(Long id_corr) {
        this.id_corr = id_corr;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public Boolean getFlagResponsabilidadPago() {
        return flagResponsabilidadPago;
    }

    public void setFlagResponsabilidadPago(Boolean flagResponsabilidadPago) {
        this.flagResponsabilidadPago = flagResponsabilidadPago;
    }
}
