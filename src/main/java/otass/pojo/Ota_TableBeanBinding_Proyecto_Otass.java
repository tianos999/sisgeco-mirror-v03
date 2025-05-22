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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Proyecto_Otass.sp_ota_proyectos", query = "select * from sp_ota_proyectos()", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getProyecto"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Proyecto_Otass.sp_ota_proyecto", query = "select * from sp_ota_proyecto(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getProyecto")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_getProyecto", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Proyecto_Otass.class)})

public class Ota_TableBeanBinding_Proyecto_Otass implements Serializable {          
    
    @Id
    private Long idProyectoOtass;            
    private String idProyectoOtassAux;            
    private String nombreProyectoOtass;
    private String abreviatura;  
    private String descripcion;  
    private String descripcionCorta;  

    public Ota_TableBeanBinding_Proyecto_Otass() {
    }

    public Long getIdProyectoOtass() {
        return idProyectoOtass;
    }

    public void setIdProyectoOtass(Long idProyectoOtass) {
        this.idProyectoOtass = idProyectoOtass;
    }

    public String getIdProyectoOtassAux() {
        return idProyectoOtassAux;
    }

    public void setIdProyectoOtassAux(String idProyectoOtassAux) {
        this.idProyectoOtassAux = idProyectoOtassAux;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcionCorta() {
        return descripcionCorta;
    }

    public void setDescripcionCorta(String descripcionCorta) {
        this.descripcionCorta = descripcionCorta;
    }
    
}
