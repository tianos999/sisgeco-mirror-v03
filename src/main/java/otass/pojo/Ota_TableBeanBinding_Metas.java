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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Metas.sp_ota_metas", query = "select * from sp_ota_metas()", resultSetMapping = "Ota_TableBeanBinding_getMetas"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Metas.sp_ota_metas_parametros", query = "select * from sp_ota_metas(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getMetas")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getMetas", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Metas.class)})

public class Ota_TableBeanBinding_Metas implements Serializable {          
    
    @Id
    private Long idMeta;            
    private String idMetaAux;            
    private String idPersona;
    private String nombreCompleto;  
    private String desTipoPersonalT;  
    private String nombreProyectoOtass;
    private String desProvincia;
    private String desDistrito;
    private String idSuperior;
    private Integer totalMetaFisica;
    private BigDecimal totalMetaFinanciera;
    private Boolean flagHabilitado;

    public Ota_TableBeanBinding_Metas() {
    }

    public Long getIdMeta() {
        return idMeta;
    }

    public void setIdMeta(Long idMeta) {
        this.idMeta = idMeta;
    }

    public String getIdMetaAux() {
        return idMetaAux;
    }

    public void setIdMetaAux(String idMetaAux) {
        this.idMetaAux = idMetaAux;
    }
    
    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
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

    public String getIdSuperior() {
        return idSuperior;
    }

    public void setIdSuperior(String idSuperior) {
        this.idSuperior = idSuperior;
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
