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
 * @author denyl
 */

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Excel.sp_ota_cargar_datos_suministros_desde_excel", query = "select * from sp_ota_cargar_datos_suministros_desde_excel(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getDatosSuministrosDesdeExcel"),    
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_getDatosSuministrosDesdeExcel", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Excel.class)}) 

public class Ota_TableBeanBinding_Excel implements Serializable{
    
    @Id
    private Long numInscripcion;            
    private String nombreTitular;  
    private String direccionPredio;  
    private String provincia;  
    private String distrito;  
    private Integer idCorrCategoria;
    private String descCategoria;      
    private Integer numMesesDeuda;  
    private BigDecimal montoMesesDeuda;      
    private BigDecimal saldoCtaCte;
    private String idSituacionConaguaT;  
    private String desSituacionConaguaT;  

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

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getDesSituacionConaguaT() {
        return desSituacionConaguaT;
    }

    public void setDesSituacionConaguaT(String desSituacionConaguaT) {
        this.desSituacionConaguaT = desSituacionConaguaT;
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
}
