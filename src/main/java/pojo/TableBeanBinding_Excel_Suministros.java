/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import otass.pojo.*;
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
    @NamedNativeQuery(name = "TableBeanBinding_Excel_Suministros.sp_cargar_datos_suministros_desde_excel", query = "select * from sp_cargar_datos_suministros_desde_excel(?)", resultSetMapping = "TableBeanBinding_Excel_Suministros_getDatosSuministrosDesdeExcel")
    // @NamedNativeQuery(name = "TableBeanBinding_Excel_Suministros.sp_cargar_datos_suministros_desde_excel", query = "select * from sp_cargar_datos_suministros_desde_excel(?)", resultSetMapping = "TableBeanBinding_Excel_Suministros_getDatosSuministrosDesdeExcel")
})
@SqlResultSetMapping(name = "TableBeanBinding_Excel_Suministros_getDatosSuministrosDesdeExcel", entities = {@EntityResult(entityClass = TableBeanBinding_Excel_Suministros.class)}) 

public class TableBeanBinding_Excel_Suministros implements Serializable{
    
    @Id
    private Long numInscripcion;            
    private String nombreTitular;  
    private String direccionPredio;  
    private String provincia;  
    private String distrito;  
    private String idPersonaAsignada;  
    private String nombrePersonaAsignada;  
    private String observacion;  

    public TableBeanBinding_Excel_Suministros(Long numInscripcion, String nombreTitular, String direccionPredio, String provincia, String distrito, String idPersonaAsignada, String nombrePersonaAsignada) {
        this.numInscripcion = numInscripcion;
        this.nombreTitular = nombreTitular;
        this.direccionPredio = direccionPredio;
        this.provincia = provincia;
        this.distrito = distrito;
        this.idPersonaAsignada = idPersonaAsignada;
        this.nombrePersonaAsignada = nombrePersonaAsignada;
        this.observacion = observacion;
    }
    
    public TableBeanBinding_Excel_Suministros(Long numInscripcion, String idPersonaAsignada, String observacion) {
        this.numInscripcion = numInscripcion;        
        this.idPersonaAsignada = idPersonaAsignada;
        this.observacion = observacion;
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

    public String getIdPersonaAsignada() {
        return idPersonaAsignada;
    }

    public void setIdPersonaAsignada(String iDPersonaAsignada) {
        this.idPersonaAsignada = idPersonaAsignada;
    }

    public String getNombrePersonaAsignada() {
        return nombrePersonaAsignada;
    }

    public void setNombrePersonaAsignada(String nombrePersonaAsignada) {
        this.nombrePersonaAsignada = nombrePersonaAsignada;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
}
