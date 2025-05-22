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
import javax.persistence.Transient;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.sp_med_padron_detalles_suministros_toma_lectura", query = "select * from sp_med_padron_detalles_suministros_toma_lectura(?)", resultSetMapping = "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura_getPadronDetallesSuministrosTomaLectura"),       
    @NamedNativeQuery(name = "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.sp_med_padron_detalle_suministros_toma_lectura", query = "select * from sp_med_padron_detalle_suministros_toma_lectura(?)", resultSetMapping = "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura_getPadronDetallesSuministrosTomaLectura")
})
@SqlResultSetMapping(name = "TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura_getPadronDetallesSuministrosTomaLectura", entities = {@EntityResult(entityClass = TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura.class)})

public class TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura implements Serializable {       
    
    @Id
    private Long idPadronDetalle;    
    private Long numInscripcion;
    private String nombreTitular;  
    private String direccionPredio;  
    private String provincia;  
    private String distrito;      
    private String personaAsignada;      
    
    public TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura() {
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

    public String getPersonaAsignada() {
        return personaAsignada;
    }

    public void setPersonaAsignada(String personaAsignada) {
        this.personaAsignada = personaAsignada;
    }    
  
}
