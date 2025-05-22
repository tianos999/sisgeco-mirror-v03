/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.io.Serializable;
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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron.sp_ota_padrones", query = "select * from sp_ota_padrones(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getPadron"),       
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Padron.sp_ota_padron", query = "select * from sp_ota_padron(?)", resultSetMapping = "Ota_TableBeanBinding_getPadron")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPadron", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Padron.class)})

public class Ota_TableBeanBinding_Padron implements Serializable {      
    
    @Id
    private Long idPadron;
    private String idPadronAux;
    private String proyectoOtass;
    private String proyectoOtassZonal;        
    private String nombrePadron;
    private String personaAsignada;
    private String fechaRegistro;
    private Integer totalSuministros;    

    public Ota_TableBeanBinding_Padron() {
    }

    public Long getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Long idPadron) {
        this.idPadron = idPadron;
    }

    public String getIdPadronAux() {
        return idPadronAux;
    }

    public void setIdPadronAux(String idPadronAux) {
        this.idPadronAux = idPadronAux;
    }

    public String getProyectoOtass() {
        return proyectoOtass;
    }

    public void setProyectoOtass(String proyectoOtass) {
        this.proyectoOtass = proyectoOtass;
    }

    public String getProyectoOtassZonal() {
        return proyectoOtassZonal;
    }

    public void setProyectoOtassZonal(String proyectoOtassZonal) {
        this.proyectoOtassZonal = proyectoOtassZonal;
    }

    public String getNombrePadron() {
        return nombrePadron;
    }

    public void setNombrePadron(String nombrePadron) {
        this.nombrePadron = nombrePadron;
    }

    public String getPersonaAsignada() {
        return personaAsignada;
    }

    public void setPersonaAsignada(String personaAsignada) {
        this.personaAsignada = personaAsignada;
    }
    
    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public Integer getTotalSuministros() {
        return totalSuministros;
    }

    public void setTotalSuministros(Integer totalSuministros) {
        this.totalSuministros = totalSuministros;
    }

    
}
