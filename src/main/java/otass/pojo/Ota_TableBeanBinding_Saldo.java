/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;


import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Saldo.sp_ota_saldos", query = "select * from sp_ota_saldos()", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getSaldo"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Saldo.sp_ota_saldo", query = "select * from sp_ota_saldo(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getSaldo")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_getSaldo", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Saldo.class)})

public class Ota_TableBeanBinding_Saldo implements Serializable {

    @Id
    private Long idSaldo;
    private String idSaldoAux;
    private Integer idTipoSaldoT;
    private String desTipoSaldoT;
    private Integer idTipoPersonalT;
    private String desTipoPersonalT;
    private Integer idTipoBienServicioT;
    private String desTipoBienServicioT;
    private String nombreProyectoOtass;
    private Integer idProyectoOtassZonal;
    private String descripcion;
    private String totalMetaFisica;
    private Integer idUnidadMedidaMetaFisicaT;
    private String desUnidadMedidaMetaFisicaT;
    private String totalMetaFinanciera;

    public Ota_TableBeanBinding_Saldo() {
    }

    public Long getIdSaldo() {
        return idSaldo;
    }

    public void setIdSaldo(Long idSaldo) {
        this.idSaldo = idSaldo;
    }

    public String getIdSaldoAux() {
        return idSaldoAux;
    }

    public void setIdSaldoAux(String idSaldoAux) {
        this.idSaldoAux = idSaldoAux;
    }

    public Integer getIdTipoSaldoT() {
        return idTipoSaldoT;
    }

    public void setIdTipoSaldoT(Integer idTipoSaldoT) {
        this.idTipoSaldoT = idTipoSaldoT;
    }

    public String getDesTipoSaldoT() {
        return desTipoSaldoT;
    }

    public void setDesTipoSaldoT(String desTipoSaldoT) {
        this.desTipoSaldoT = desTipoSaldoT;
    }

    public Integer getIdTipoPersonalT() {
        return idTipoPersonalT;
    }

    public void setIdTipoPersonalT(Integer idTipoPersonalT) {
        this.idTipoPersonalT = idTipoPersonalT;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
    }

    public Integer getIdTipoBienServicioT() {
        return idTipoBienServicioT;
    }

    public void setIdTipoBienServicioT(Integer idTipoBienServicioT) {
        this.idTipoBienServicioT = idTipoBienServicioT;
    }

    public String getDesTipoBienServicioT() {
        return desTipoBienServicioT;
    }

    public void setDesTipoBienServicioT(String desTipoBienServicioT) {
        this.desTipoBienServicioT = desTipoBienServicioT;
    }   

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }
    
    public Integer getIdProyectoOtassZonal() {
        return idProyectoOtassZonal;
    }

    public void setIdProyectoOtassZonal(Integer idProyectoOtassZonal) {
        this.idProyectoOtassZonal = idProyectoOtassZonal;
    }
    
    public String getDescripcion() {
        return descripcion;
    }

    public void seDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTotalMetaFisica() {
        return totalMetaFisica;
    }

    public void setTotalMetaFisica(String totalMetaFisica) {
        this.totalMetaFisica = totalMetaFisica;
    }

    public Integer getIdUnidadMedidaMetaFisicaT() {
        return idUnidadMedidaMetaFisicaT;
    }

    public void setIdUnidadMedidaMetaFisicaT(Integer idUnidadMedidaMetaFisicaT) {
        this.idUnidadMedidaMetaFisicaT = idUnidadMedidaMetaFisicaT;
    }

    public String getDesUnidadMedidaMetaFisicaT() {
        return desUnidadMedidaMetaFisicaT;
    }

    public void setDesUnidadMedidaMetaFisicaT(String desUnidadMedidaMetaFisicaT) {
        this.desUnidadMedidaMetaFisicaT = desUnidadMedidaMetaFisicaT;
    }
    
    public String getTotalMetaFinanciera() {
        return totalMetaFinanciera;
    }

    public void setTotalMetaFinanciera(String totalMetaFinanciera) {
        this.totalMetaFinanciera = totalMetaFinanciera;
    }

}
