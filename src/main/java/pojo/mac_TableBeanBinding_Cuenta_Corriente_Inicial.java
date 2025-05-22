

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Cuenta_Corriente_Inicial.getCuentaCorrienteInicial",
query = "select * from sp_mac_registrar_cuentra_corriente_inicial(?)",
resultSetMapping = "mappingCuentaCorrientelInicial")
@SqlResultSetMapping(name = "mappingCuentaCorrientelInicial", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Cuenta_Corriente_Inicial.class, fields = {
        @FieldResult(name = "num_correlativo", column = "num_correlativo"),
        @FieldResult(name = "fec_proceso", column = "fec_proceso"),
        @FieldResult(name = "hora_proceso", column = "hora_proceso"),
        @FieldResult(name = "id_concepto_corriente", column = "id_concepto_corriente"),
        @FieldResult(name = "cargo", column = "cargo"),
        @FieldResult(name = "abono", column = "abono"),
        @FieldResult(name = "saldo", column = "saldo"),
        @FieldResult(name = "corr_recfac", column = "corr_recfac"),
        @FieldResult(name = "corr_reccol", column = "corr_reccol"),
        @FieldResult(name = "corr_convenios", column = "corr_convenios"),
        @FieldResult(name = "corr_tb_nota", column = "corr_tb_nota"),
        @FieldResult(name = "corr_tb_comprobante", column = "corr_tb_comprobante"),
        @FieldResult(name = "cuota", column = "cuota")
    })})
public class mac_TableBeanBinding_Cuenta_Corriente_Inicial implements Serializable {

    @Id
    Integer num_correlativo;
    @Temporal(javax.persistence.TemporalType.DATE)
    Date fec_proceso;
    @Temporal(javax.persistence.TemporalType.DATE)
    Date hora_proceso;
    Integer id_concepto_corriente;
    Double cargo;
    Double abono;
    Double saldo;
    Long corr_recfac;
    Long corr_reccol;
    Long corr_convenios;
    Long corr_tb_nota;
    Long corr_tb_comprobante;
    Integer cuota;

    public mac_TableBeanBinding_Cuenta_Corriente_Inicial(Integer num_correlativo, Date fec_proceso, Date hora_proceso, Integer id_concepto_corriente, Double cargo, Double abono, Double saldo, Long corr_recfac, Long corr_reccol, Long corr_convenios, Long corr_tb_nota, Integer cuota) {
        this.num_correlativo = num_correlativo;
        this.fec_proceso = fec_proceso;
        this.hora_proceso = hora_proceso;
        this.id_concepto_corriente = id_concepto_corriente;
        this.cargo = cargo;
        this.abono = abono;
        this.saldo = saldo;
        this.corr_recfac = corr_recfac;
        this.corr_reccol = corr_reccol;
        this.corr_convenios = corr_convenios;
        this.corr_tb_nota = corr_tb_nota;
        this.cuota = cuota;
    }

    public mac_TableBeanBinding_Cuenta_Corriente_Inicial() {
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

    public Long getCorr_convenios() {
        return corr_convenios;
    }

    public void setCorr_convenios(Long corr_convenios) {
        this.corr_convenios = corr_convenios;
    }

    public Long getCorr_reccol() {
        return corr_reccol;
    }

    public void setCorr_reccol(Long corr_reccol) {
        this.corr_reccol = corr_reccol;
    }

    public Long getCorr_recfac() {
        return corr_recfac;
    }

    public void setCorr_recfac(Long corr_recfac) {
        this.corr_recfac = corr_recfac;
    }

    public Long getCorr_tb_nota() {
        return corr_tb_nota;
    }

    public void setCorr_tb_nota(Long corr_tb_nota) {
        this.corr_tb_nota = corr_tb_nota;
    }

    public Long getCorr_tb_comprobante() {
        return corr_tb_comprobante;
    }

    public void setCorr_tb_comprobante(Long corr_tb_comprobante) {
        this.corr_tb_comprobante = corr_tb_comprobante;
    }

    public Integer getCuota() {
        return cuota;
    }

    public void setCuota(Integer cuota) {
        this.cuota = cuota;
    }

    public Date getFec_proceso() {
        return fec_proceso;
    }

    public void setFec_proceso(Date fec_proceso) {
        this.fec_proceso = fec_proceso;
    }

    public Date getHora_proceso() {
        return hora_proceso;
    }

    public void setHora_proceso(Date hora_proceso) {
        this.hora_proceso = hora_proceso;
    }

    public Integer getId_concepto_corriente() {
        return id_concepto_corriente;
    }

    public void setId_concepto_corriente(Integer id_concepto_corriente) {
        this.id_concepto_corriente = id_concepto_corriente;
    }

    public Integer getNum_correlativo() {
        return num_correlativo;
    }

    public void setNum_correlativo(Integer num_correlativo) {
        this.num_correlativo = num_correlativo;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }
}
