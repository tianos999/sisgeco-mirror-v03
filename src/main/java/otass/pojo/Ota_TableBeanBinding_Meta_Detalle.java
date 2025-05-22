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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Meta_Detalle.sp_ota_meta_detalles", query = "select * from sp_ota_meta_detalles(?)", resultSetMapping = "Ota_TableBeanBinding_getMetaDetalle"),    
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Meta_Detalle.sp_ota_meta_detalle", query = "select * from sp_ota_meta_detalle(?)", resultSetMapping = "Ota_TableBeanBinding_getMetaDetalle")    
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getMetaDetalle", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Meta_Detalle.class)})

public class Ota_TableBeanBinding_Meta_Detalle implements Serializable {          
    
    @Id // NO HAY PORBLEMA SI EL SP TIENE MÁS COLUMNAS.
    private Long idMetaDetalle;            
    private Integer entregable;
    private Integer metaFisica;
    private Integer avanceFisico;
    private BigDecimal metaFinanciera;
    private BigDecimal avanceFinanciero;
    private String porcentajeAvance;  
    private Integer diasPlazo;    
    private String fechaInicio;    
    private String fechaFin;    
    private BigDecimal montoPago;
    private String url;

    public Ota_TableBeanBinding_Meta_Detalle() {
    }

    public Long getIdMetaDetalle() {
        return idMetaDetalle;
    }

    public void setIdMetaDetalle(Long idMetaDetalle) {
        this.idMetaDetalle = idMetaDetalle;
    }

    public Integer getEntregable() {
        return entregable;
    }

    public void setEntregable(Integer entregable) {
        this.entregable = entregable;
    }
    
    public Integer getMetaFisica() {
        return metaFisica;
    }

    public void setMetaFisica(Integer metaFisica) {
        this.metaFisica = metaFisica;
    }

    public BigDecimal getMetaFinanciera() {
        return metaFinanciera;
    }

    public void setMetaFinanciera(BigDecimal metaFinanciera) {
        this.metaFinanciera = metaFinanciera;
    }

    public Integer getDiasPlazo() {
        return diasPlazo;
    }

    public void setDiasPlazo(Integer diasPlazo) {
        this.diasPlazo = diasPlazo;
    }

    public Integer getAvanceFisico() {
        return avanceFisico;
    }

    public void setAvanceFisico(Integer avanceFisico) {
        this.avanceFisico = avanceFisico;
    }

    public BigDecimal getAvanceFinanciero() {
        return avanceFinanciero;
    }

    public void setAvanceFinanciero(BigDecimal avanceFinanciero) {
        this.avanceFinanciero = avanceFinanciero;
    } 

    public String getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void setPorcentajeAvance(String porcentajeAvance) {
        this.porcentajeAvance = porcentajeAvance;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BigDecimal getMontoPago() {
        return montoPago;
    }

    public void setMontoPago(BigDecimal montoPago) {
        this.montoPago = montoPago;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
    
}
