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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Detalle_Asignado.sp_ota_padron_detalle_asignado", query = "select * from sp_ota_padron_detalle_asignado(?,?)", resultSetMapping = "Ota_TableBeanBinding_getPadronDetalleAsignado")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPadronDetalleAsignado", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Padron_Detalle_Asignado.class)})

public class Ota_TableBeanBinding_Padron_Detalle_Asignado implements Serializable {       
    
    private Long idPadron;
    @Id
    private Long idPadronDetalle;            
    private Long numInscripcion;

    public Ota_TableBeanBinding_Padron_Detalle_Asignado() {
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
}
