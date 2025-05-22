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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1.sp_ota_estadisticos_estado_situacional_financiero_1", query = "select * from sp_ota_estadisticos_estado_situacional_financiero_1(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getEstadisticosEstadoSituacionalFinanciero1")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getEstadisticosEstadoSituacionalFinanciero1", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1.class)})

public class Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1 implements Serializable {          

    @Id
    private Long idProyectoOtass;
    private String nombreProyectoOtass;
    private String descripcion;
    private Integer metaFisicaProgramada;            
    private Integer metaFisicaEjecutada;
    private BigDecimal metaFinancieraProgramada;  
    private BigDecimal metaFinanciera;      
    private BigDecimal metaFinancieraEjecutada;      
    private String porcentajeAvance;      

    public Long getIdProyectoOtass() {
        return idProyectoOtass;
    }

    public void setIdProyectoOtass(Long idProyectoOtass) {
        this.idProyectoOtass = idProyectoOtass;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
    public Integer getMetaFisicaProgramada() {
        return metaFisicaProgramada;
    }

    public void setMetaFisicaProgramada(Integer metaFisicaProgramada) {
        this.metaFisicaProgramada = metaFisicaProgramada;
    }

    public Integer getMetaFisicaEjecutada() {
        return metaFisicaEjecutada;
    }

    public void setMetaFisicaEjecutada(Integer metaFisicaEjecutada) {
        this.metaFisicaEjecutada = metaFisicaEjecutada;
    }

    public BigDecimal getMetaFinancieraProgramada() {
        return metaFinancieraProgramada;
    }

    public void setMetaFinancieraProgramada(BigDecimal metaFinancieraProgramada) {
        this.metaFinancieraProgramada = metaFinancieraProgramada;
    }

    public BigDecimal getMetaFinanciera() {
        return metaFinanciera;
    }

    public void setMetaFinanciera(BigDecimal metaFinanciera) {
        this.metaFinanciera = metaFinanciera;
    }
    
    public BigDecimal getMetaFinancieraEjecutada() {
        return metaFinancieraEjecutada;
    }

    public void setMetaFinancieraEjecutada(BigDecimal metaFinancieraEjecutada) {
        this.metaFinancieraEjecutada = metaFinancieraEjecutada;
    }

    public String getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void setPorcentajeAvance(String porcentajeAvance) {
        this.porcentajeAvance = porcentajeAvance;
    }
    
}
