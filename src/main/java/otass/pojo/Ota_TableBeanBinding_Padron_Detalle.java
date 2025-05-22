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
import javax.persistence.Transient;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Detalle.sp_ota_padron_detalles", query = "select * from sp_ota_padron_detalles(?)", resultSetMapping = "Ota_TableBeanBinding_getPadronDetalles"),       
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Detalle.sp_ota_padron_detalle", query = "select * from sp_ota_padron_detalle(?)", resultSetMapping = "Ota_TableBeanBinding_getPadronDetalles")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPadronDetalles", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Padron_Detalle.class)})

public class Ota_TableBeanBinding_Padron_Detalle implements Serializable {       
    
    @Id
    private Long idPadronDetalle;    
    private Long numInscripcion;
    private String nombreTitular;  
    private String direccionPredio;  
    private String provincia;  
    private String distrito;      
    private String descCategoria;  
    private Integer numMesesDeuda;  
    private BigDecimal montoMesesDeuda;  
    private BigDecimal saldoCtaCte;
    private String desSituacionConaguaT;  

    public Ota_TableBeanBinding_Padron_Detalle() {
    }

    public Long getIdPadronDetalle() {
        return idPadronDetalle;
    }

    public void setIdPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

//    public Integer getIdCorrCategoria() {
//        return idCorrCategoria;
//    }
//
//    public void setIdCorrCategoria(Integer idCorrCategoria) {
//        this.idCorrCategoria = idCorrCategoria;
//    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public Integer getNumMesesDeuda() {
        return numMesesDeuda;
    }

    public void setNumMesesDeuda(Integer numMesesDeuda) {
        this.numMesesDeuda = numMesesDeuda;
    }

    public BigDecimal getMontoMesesDeuda() {
        return montoMesesDeuda;
    }

    public void setMontoMesesDeuda(BigDecimal montoMesesDeuda) {
        this.montoMesesDeuda = montoMesesDeuda;
    }

    public BigDecimal getSaldoCtaCte() {
        return saldoCtaCte;
    }

    public void setSaldoCtaCte(BigDecimal saldoCtaCte) {
        this.saldoCtaCte = saldoCtaCte;
    }

    public String getDesSituacionConaguaT() {
        return desSituacionConaguaT;
    }

    public void setDesSituacionConaguaT(String desSituacionConaguaT) {
        this.desSituacionConaguaT = desSituacionConaguaT;
    }
}
