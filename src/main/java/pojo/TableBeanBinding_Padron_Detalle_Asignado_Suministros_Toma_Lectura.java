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
    @NamedNativeQuery(name = "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_padron_detalle_asignado_suministros_toma_lectura", query = "select * from sp_med_padron_detalle_asignado_suministros_toma_lectura(?)", resultSetMapping = "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura_getPadronDetalleAsignado"),
    @NamedNativeQuery(name = "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.sp_med_suministros_asiganados_toma_lectura", query = "select * from sp_med_suministros_asiganados_toma_lectura(?)", resultSetMapping = "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura_getPadronDetalleAsignado")
})
@SqlResultSetMapping(name = "TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura_getPadronDetalleAsignado", entities = {@EntityResult(entityClass = TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura.class)})

public class TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura implements Serializable {       
    
    private Long idPadron;
    @Id
    private Long idPadronDetalle;            
    private Long numInscripcion;
    private String direccionPredio;
    private String numMedidor;

    public TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura() {
    }

    public Long getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Long idPadron) {
        this.idPadron = idPadron;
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

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getNumMedidor() {
        return numMedidor;
    }

    public void setNumMedidor(String numMedidor) {
        this.numMedidor = numMedidor;
    }
    
}
