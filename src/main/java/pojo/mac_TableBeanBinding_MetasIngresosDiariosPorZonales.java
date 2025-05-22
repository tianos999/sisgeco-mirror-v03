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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_MetasIngresosDiariosPorZonales.getMetasIngresosDiariosPorZonales",
query = "select * from sp_ofin_consultar_metas_ingresos_diarios_x_zonales(?,?)",
resultSetMapping = "mappingMac_MetasIngresosDiariosPorZonales")
@SqlResultSetMapping(name = "mappingMac_MetasIngresosDiariosPorZonales", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_MetasIngresosDiariosPorZonales.class, fields = {
        @FieldResult(name = "nombreZonal", column = "v_desc_zonal"),
        @FieldResult(name = "montoRecaudadoZonal", column = "v_realizado"),
        @FieldResult(name = "metaMensualRecaudacionZonal", column = "v_meta_mes"),
        @FieldResult(name = "logroAlcanzadoRecaudacionZonal", column = "v_logrado")
    })})
public class mac_TableBeanBinding_MetasIngresosDiariosPorZonales implements Serializable{
    @Id
    private String nombreZonal;
    private BigDecimal montoRecaudadoZonal;
    private BigDecimal metaMensualRecaudacionZonal;
    private BigDecimal logroAlcanzadoRecaudacionZonal;

    public mac_TableBeanBinding_MetasIngresosDiariosPorZonales() {
    }

    public String getNombreZonal() {
        return nombreZonal;
    }

    public void setNombreZonal(String nombreZonal) {
        this.nombreZonal = nombreZonal;
    }

    public BigDecimal getMontoRecaudadoZonal() {
        return montoRecaudadoZonal;
    }

    public void setMontoRecaudadoZonal(BigDecimal montoRecaudadoZonal) {
        this.montoRecaudadoZonal = montoRecaudadoZonal;
    }

    public BigDecimal getMetaMensualRecaudacionZonal() {
        return metaMensualRecaudacionZonal;
    }

    public void setMetaMensualRecaudacionZonal(BigDecimal metaMensualRecaudacionZonal) {
        this.metaMensualRecaudacionZonal = metaMensualRecaudacionZonal;
    }

    public BigDecimal getLogroAlcanzadoRecaudacionZonal() {
        return logroAlcanzadoRecaudacionZonal;
    }

    public void setLogroAlcanzadoRecaudacionZonal(BigDecimal logroAlcanzadoRecaudacionZonal) {
        this.logroAlcanzadoRecaudacionZonal = logroAlcanzadoRecaudacionZonal;
    }
}
