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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Bienes_Servicios_Metas.sp_otass_bienes_servicios_metas", query = "select * from sp_ota_bienes_servicios_metas()", resultSetMapping = "Ota_TableBeanBinding_getBienesServiciosMetas"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Bienes_Servicios_Metas.sp_ota_bienes_servicios_metas_parametros", query = "select * from sp_ota_bienes_servicios_metas(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getBienesServiciosMetas")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getBienesServiciosMetas", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Bienes_Servicios_Metas.class)})

public class Ota_TableBeanBinding_Bienes_Servicios_Metas implements Serializable {          
    
    @Id
    private Long idBienServicio;            
    private String idBienServicioAux;            
    private String descripcion;     
    private String desTipoBienServcioT;  
    private String nombreProyectoOtass;
    private String desProvincia;
    private String desDistrito;    
    private Integer totalMetaFisica;
    private BigDecimal totalMetaFinanciera;
    private Boolean flagHabilitado;

    public Ota_TableBeanBinding_Bienes_Servicios_Metas() {
    }

    public Long getIdBienServicio() {
        return idBienServicio;
    }

    public void setIdBienServicio(Long idBienServicio) {
        this.idBienServicio = idBienServicio;
    }

    public String getIdBienServicioAux() {
        return idBienServicioAux;
    }

    public void setIdBienServicioAux(String idBienServicioAux) {
        this.idBienServicioAux = idBienServicioAux;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDesTipoBienServcioT() {
        return desTipoBienServcioT;
    }

    public void setDesTipoBienServcioT(String desTipoBienServcioT) {
        this.desTipoBienServcioT = desTipoBienServcioT;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }

    public Integer getTotalMetaFisica() {
        return totalMetaFisica;
    }

    public void setTotalMetaFisica(Integer totalMetaFisica) {
        this.totalMetaFisica = totalMetaFisica;
    }

    public BigDecimal getTotalMetaFinanciera() {
        return totalMetaFinanciera;
    }

    public void setTotalMetaFinanciera(BigDecimal totalMetaFinanciera) {
        this.totalMetaFinanciera = totalMetaFinanciera;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
    
    
    
}
