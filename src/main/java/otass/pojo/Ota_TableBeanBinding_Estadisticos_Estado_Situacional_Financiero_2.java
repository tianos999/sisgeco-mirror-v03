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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2.sp_ota_estadisticos_estado_situacional_financiero_2", query = "select * from sp_ota_estadisticos_estado_situacional_financiero_2(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getEstadisticosEstadoSituacionalFinanciero2")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getEstadisticosEstadoSituacionalFinanciero2", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2.class)})

public class Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2 implements Serializable {          

    @Id
    private Long idProyectoOtass;
    private String nombreProyectoOtass;
    private String descripcion;
    private Integer metaFisicaProgramada;            
    private Integer metaFisicaEjecutada;
    private BigDecimal metaFinancieraProgramada;  
    private BigDecimal metaFinancieraTransferida;  
    
    private BigDecimal saldo;  
    /*
    private BigDecimal metaFinanciera;      
    private BigDecimal metaFinancieraEjecutada;      
    private String porcentajeAvance;      
    */    
    private BigDecimal metaFinancieraProgramadaSeptiembre;  
    private BigDecimal metaFinancieraEjecutadaSeptiembre;  
    private BigDecimal porcentajeAvanceSeptiembre;  
    private BigDecimal avanceAcumuladoSeptiembre;  
    private BigDecimal porcentajeAvanceAcumuladoSeptiembre;  
    
    private BigDecimal metaFinancieraProgramadaOctubre;  
    private BigDecimal metaFinancieraEjecutadaOctubre;  
    private BigDecimal porcentajeAvanceOctubre;  
    private BigDecimal avanceAcumuladoOctubre;  
    private BigDecimal porcentajeAvanceAcumuladoOctubre;  
    
    private BigDecimal metaFinancieraProgramadaNoviembre;  
    private BigDecimal metaFinancieraEjecutadaNoviembre;  
    private BigDecimal porcentajeAvanceNoviembre;  
    private BigDecimal avanceAcumuladoNoviembre;  
    private BigDecimal porcentajeAvanceAcumuladoNoviembre;  
    
    private BigDecimal metaFinancieraProgramadaDiciembre;  
    private BigDecimal metaFinancieraEjecutadaDiciembre;  
    private BigDecimal porcentajeAvanceDiciembre;  
    private BigDecimal avanceAcumuladoDiciembre;  
    private BigDecimal porcentajeAvanceAcumuladoDiciembre;  
    
    private BigDecimal totalFinancieroEjecutado;  
    private BigDecimal totalPorcentajeAvanceFinancieroEjecutado;  
    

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

    public BigDecimal getMetaFinancieraTransferida() {
        return metaFinancieraTransferida;
    }

    public void setMetaFinancieraTransferida(BigDecimal metaFinancieraTransferida) {
        this.metaFinancieraTransferida = metaFinancieraTransferida;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
    
    public BigDecimal getMetaFinancieraProgramadaSeptiembre() {
        return metaFinancieraProgramadaSeptiembre;
    }

    public void setMetaFinancieraProgramadaSeptiembre(BigDecimal metaFinancieraProgramadaSeptiembre) {
        this.metaFinancieraProgramadaSeptiembre = metaFinancieraProgramadaSeptiembre;
    }
    
    public BigDecimal getMetaFinancieraEjecutadaSeptiembre() {
        return metaFinancieraEjecutadaSeptiembre;
    }

    public void setMetaFinancieraEjecutadaSeptiembre(BigDecimal metaFinancieraEjecutadaSeptiembre) {
        this.metaFinancieraEjecutadaSeptiembre = metaFinancieraEjecutadaSeptiembre;
    }

    public BigDecimal getPorcentajeAvanceSeptiembre() {
        return porcentajeAvanceSeptiembre;
    }

    public void setPorcentajeAvanceSeptiembre(BigDecimal porcentajeAvanceSeptiembre) {
        this.porcentajeAvanceSeptiembre = porcentajeAvanceSeptiembre;
    }

    public BigDecimal getAvanceAcumuladoSeptiembre() {
        return avanceAcumuladoSeptiembre;
    }

    public void setAvanceAcumuladoSeptiembre(BigDecimal avanceAcumuladoSeptiembre) {
        this.avanceAcumuladoSeptiembre = avanceAcumuladoSeptiembre;
    }

    public BigDecimal getPorcentajeAvanceAcumuladoSeptiembre() {
        return porcentajeAvanceAcumuladoSeptiembre;
    }

    public void setPorcentajeAvanceAcumuladoSeptiembre(BigDecimal porcentajeAvanceAcumuladoSeptiembre) {
        this.porcentajeAvanceAcumuladoSeptiembre = porcentajeAvanceAcumuladoSeptiembre;
    }

    public BigDecimal getMetaFinancieraProgramadaOctubre() {
        return metaFinancieraProgramadaOctubre;
    }

    public void setMetaFinancieraProgramadaOctubre(BigDecimal metaFinancieraProgramadaOctubre) {
        this.metaFinancieraProgramadaOctubre = metaFinancieraProgramadaOctubre;
    }
    
    public BigDecimal getMetaFinancieraEjecutadaOctubre() {
        return metaFinancieraEjecutadaOctubre;
    }

    public void setMetaFinancieraEjecutadaOctubre(BigDecimal metaFinancieraEjecutadaOctubre) {
        this.metaFinancieraEjecutadaOctubre = metaFinancieraEjecutadaOctubre;
    }

    public BigDecimal getPorcentajeAvanceOctubre() {
        return porcentajeAvanceOctubre;
    }

    public void setPorcentajeAvanceOctubre(BigDecimal porcentajeAvanceOctubre) {
        this.porcentajeAvanceOctubre = porcentajeAvanceOctubre;
    }

    public BigDecimal getAvanceAcumuladoOctubre() {
        return avanceAcumuladoOctubre;
    }

    public void setAvanceAcumuladoOctubre(BigDecimal avanceAcumuladoOctubre) {
        this.avanceAcumuladoOctubre = avanceAcumuladoOctubre;
    }

    public BigDecimal getPorcentajeAvanceAcumuladoOctubre() {
        return porcentajeAvanceAcumuladoOctubre;
    }

    public void setPorcentajeAvanceAcumuladoOctubre(BigDecimal porcentajeAvanceAcumuladoOctubre) {
        this.porcentajeAvanceAcumuladoOctubre = porcentajeAvanceAcumuladoOctubre;
    }

    public BigDecimal getMetaFinancieraProgramadaNoviembre() {
        return metaFinancieraProgramadaNoviembre;
    }

    public void setMetaFinancieraProgramadaNoviembre(BigDecimal metaFinancieraProgramadaNoviembre) {
        this.metaFinancieraProgramadaNoviembre = metaFinancieraProgramadaNoviembre;
    }
    
    public BigDecimal getMetaFinancieraEjecutadaNoviembre() {
        return metaFinancieraEjecutadaNoviembre;
    }

    public void setMetaFinancieraEjecutadaNoviembre(BigDecimal metaFinancieraEjecutadaNoviembre) {
        this.metaFinancieraEjecutadaNoviembre = metaFinancieraEjecutadaNoviembre;
    }

    public BigDecimal getPorcentajeAvanceNoviembre() {
        return porcentajeAvanceNoviembre;
    }

    public void setPorcentajeAvanceNoviembre(BigDecimal porcentajeAvanceNoviembre) {
        this.porcentajeAvanceNoviembre = porcentajeAvanceNoviembre;
    }

    public BigDecimal getAvanceAcumuladoNoviembre() {
        return avanceAcumuladoNoviembre;
    }

    public void setAvanceAcumuladoNoviembre(BigDecimal avanceAcumuladoNoviembre) {
        this.avanceAcumuladoNoviembre = avanceAcumuladoNoviembre;
    }

    public BigDecimal getPorcentajeAvanceAcumuladoNoviembre() {
        return porcentajeAvanceAcumuladoNoviembre;
    }

    public void setPorcentajeAvanceAcumuladoNoviembre(BigDecimal porcentajeAvanceAcumuladoNoviembre) {
        this.porcentajeAvanceAcumuladoNoviembre = porcentajeAvanceAcumuladoNoviembre;
    }

    public BigDecimal getMetaFinancieraProgramadaDiciembre() {
        return metaFinancieraProgramadaDiciembre;
    }

    public void setMetaFinancieraProgramadaDiciembre(BigDecimal metaFinancieraProgramadaDiciembre) {
        this.metaFinancieraProgramadaDiciembre = metaFinancieraProgramadaDiciembre;
    }
    
    public BigDecimal getMetaFinancieraEjecutadaDiciembre() {
        return metaFinancieraEjecutadaDiciembre;
    }

    public void setMetaFinancieraEjecutadaDiciembre(BigDecimal metaFinancieraEjecutadaDiciembre) {
        this.metaFinancieraEjecutadaDiciembre = metaFinancieraEjecutadaDiciembre;
    }

    public BigDecimal getPorcentajeAvanceDiciembre() {
        return porcentajeAvanceDiciembre;
    }

    public void setPorcentajeAvanceDiciembre(BigDecimal porcentajeAvanceDiciembre) {
        this.porcentajeAvanceDiciembre = porcentajeAvanceDiciembre;
    }

    public BigDecimal getAvanceAcumuladoDiciembre() {
        return avanceAcumuladoDiciembre;
    }

    public void setAvanceAcumuladoDiciembre(BigDecimal avanceAcumuladoDiciembre) {
        this.avanceAcumuladoDiciembre = avanceAcumuladoDiciembre;
    }

    public BigDecimal getPorcentajeAvanceAcumuladoDiciembre() {
        return porcentajeAvanceAcumuladoDiciembre;
    }

    public void setPorcentajeAvanceAcumuladoDiciembre(BigDecimal porcentajeAvanceAcumuladoDiciembre) {
        this.porcentajeAvanceAcumuladoDiciembre = porcentajeAvanceAcumuladoDiciembre;
    }
        
    /*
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

    public BigDecimal getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void setPorcentajeAvance(BigDecimal porcentajeAvance) {
        this.porcentajeAvance = porcentajeAvance;
    }
    */

    public BigDecimal getTotalFinancieroEjecutado() {
        return totalFinancieroEjecutado;
    }

    public void setTotalFinancieroEjecutado(BigDecimal totalFinancieroEjecutado) {
        this.totalFinancieroEjecutado = totalFinancieroEjecutado;
    }

    public BigDecimal getTotalPorcentajeAvanceFinancieroEjecutado() {
        return totalPorcentajeAvanceFinancieroEjecutado;
    }

    public void setTotalPorcentajeAvance(BigDecimal totalPorcentajeAvanceFinancieroEjecutado) {
        this.totalPorcentajeAvanceFinancieroEjecutado = totalPorcentajeAvanceFinancieroEjecutado;
    }
}
