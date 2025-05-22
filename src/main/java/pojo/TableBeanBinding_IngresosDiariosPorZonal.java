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
 * @author jacos
 */

@Entity
@NamedNativeQuery(name = "TableBeanBinding_IngresosDiariosPorZonal.spIngresosDiariosPorZonalDiaAnterior",
        query = "select * from sp_obtener_ingresos_diarios_service_sisgea();",
        resultSetMapping = "mappingIngresosDiariosPorZonal")
@SqlResultSetMapping(name = "mappingIngresosDiariosPorZonal", entities = {
	    @EntityResult(entityClass = TableBeanBinding_IngresosDiariosPorZonal.class, fields = {
	        @FieldResult(name = "idZonal", column = "id_zonal"),
	        @FieldResult(name = "descZonal", column = "desc_zonal"),
	        @FieldResult(name = "montoRecaudado", column = "monto"),
                @FieldResult(name = "fechaRecaudacion", column = "dia")
            }) })
public class TableBeanBinding_IngresosDiariosPorZonal  implements Serializable {
    @Id
    private Long idZonal;
    private String descZonal;
    private BigDecimal montoRecaudado;
    private String fechaRecaudacion;

    public TableBeanBinding_IngresosDiariosPorZonal() {
    }
    
    public Long getIdZonal() {
        return idZonal;
    }

    public void setIdZonal(Long idZonal) {
        this.idZonal = idZonal;
    }

    public String getDescZonal() {
        return descZonal;
    }

    public void setDescZonal(String descZonal) {
        this.descZonal = descZonal;
    }

    public BigDecimal getMontoRecaudado() {
        return montoRecaudado;
    }

    public void setMontoRecaudado(BigDecimal montoRecaudado) {
        this.montoRecaudado = montoRecaudado;
    }

    public String getFechaRecaudacion() {
        return fechaRecaudacion;
    }

    public void setFechaRecaudacion(String fechaRecaudacion) {
        this.fechaRecaudacion = fechaRecaudacion;
    }
}
