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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Metas_Total.sp_ota_metas_total", query = "select * from sp_ota_metas_total(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getMetasTotal")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getMetasTotal", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Metas_Total.class)})

public class Ota_TableBeanBinding_Metas_Total implements Serializable {          

    @Id
    private Long id;
    private Integer metaFisicaProgramada;            
    private Integer metaFisicaEjecutada;
    private BigDecimal metaFinancieraProgramada;  
    private BigDecimal metaFinanciera;      
    private BigDecimal metaFinancieraEjecutada;      

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
    
    
}
