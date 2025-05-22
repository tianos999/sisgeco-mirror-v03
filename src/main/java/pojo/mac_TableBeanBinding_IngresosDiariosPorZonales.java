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
@NamedNativeQuery(name = "mac_TableBeanBinding_IngresosDiariosPorZonales.getIngresosDiariosPorZonales",
query = "select * from sp_ofin_consulta_ingresos_diarios_por_zonales(?,?)",
resultSetMapping = "mappingMac_IngresosDiariosPorZonales")
@SqlResultSetMapping(name = "mappingMac_IngresosDiariosPorZonales", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_IngresosDiariosPorZonales.class, fields = {
        @FieldResult(name = "dia", column = "v_dia"),
        @FieldResult(name = "montoRecaudadoZonalPiura", column = "v_zonal_piura"),
        @FieldResult(name = "montoRecaudadoZonalChulucanas", column = "v_zonal_chulucanas"),
        @FieldResult(name = "montoRecaudadoZonalPaita", column = "v_zonal_paita"),
        @FieldResult(name = "montoRecaudadoZonalSullana", column = "v_zonal_sullana"),
        @FieldResult(name = "montoRecaudadoZonalTalara", column = "v_zonal_talara"),
        @FieldResult(name = "montoRecaudadoTotalEmpresa", column = "v_total")
    })})
public class mac_TableBeanBinding_IngresosDiariosPorZonales implements Serializable{
    @Id
    private String dia;
    private BigDecimal montoRecaudadoZonalPiura;
    private BigDecimal montoRecaudadoZonalChulucanas;
    private BigDecimal montoRecaudadoZonalPaita;
    private BigDecimal montoRecaudadoZonalSullana;
    private BigDecimal montoRecaudadoZonalTalara;
    private BigDecimal montoRecaudadoTotalEmpresa;

    public mac_TableBeanBinding_IngresosDiariosPorZonales() {
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public BigDecimal getMontoRecaudadoZonalPiura() {
        return montoRecaudadoZonalPiura;
    }

    public void setMontoRecaudadoZonalPiura(BigDecimal montoRecaudadoZonalPiura) {
        this.montoRecaudadoZonalPiura = montoRecaudadoZonalPiura;
    }

    public BigDecimal getMontoRecaudadoZonalChulucanas() {
        return montoRecaudadoZonalChulucanas;
    }

    public void setMontoRecaudadoZonalChulucanas(BigDecimal montoRecaudadoZonalChulucanas) {
        this.montoRecaudadoZonalChulucanas = montoRecaudadoZonalChulucanas;
    }

    public BigDecimal getMontoRecaudadoZonalPaita() {
        return montoRecaudadoZonalPaita;
    }

    public void setMontoRecaudadoZonalPaita(BigDecimal montoRecaudadoZonalPaita) {
        this.montoRecaudadoZonalPaita = montoRecaudadoZonalPaita;
    }

    public BigDecimal getMontoRecaudadoZonalSullana() {
        return montoRecaudadoZonalSullana;
    }

    public void setMontoRecaudadoZonalSullana(BigDecimal montoRecaudadoZonalSullana) {
        this.montoRecaudadoZonalSullana = montoRecaudadoZonalSullana;
    }

    public BigDecimal getMontoRecaudadoZonalTalara() {
        return montoRecaudadoZonalTalara;
    }

    public void setMontoRecaudadoZonalTalara(BigDecimal montoRecaudadoZonalTalara) {
        this.montoRecaudadoZonalTalara = montoRecaudadoZonalTalara;
    }

    public BigDecimal getMontoRecaudadoTotalEmpresa() {
        return montoRecaudadoTotalEmpresa;
    }

    public void setMontoRecaudadoTotalEmpresa(BigDecimal montoRecaudadoTotalEmpresa) {
        this.montoRecaudadoTotalEmpresa = montoRecaudadoTotalEmpresa;
    }
}
