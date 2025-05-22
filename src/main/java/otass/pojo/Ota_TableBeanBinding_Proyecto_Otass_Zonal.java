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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Proyecto_Otass_Zonal.sp_ota_proyectos_zonal", query = "select * from sp_ota_proyectos_zonal()", resultSetMapping = "Ota_TableBeanBinding_Proyecto_Otass_Zonal_getProyectoZonal"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Proyecto_Otass_Zonal.sp_ota_proyecto_zonal", query = "select * from sp_ota_proyecto_zonal(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_Otass_Zonal_getProyectoZonal")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_Otass_Zonal_getProyectoZonal", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Proyecto_Otass_Zonal.class)})

public class Ota_TableBeanBinding_Proyecto_Otass_Zonal implements Serializable {          
    
    @Id
    private Long idProyectoOtassZonal;            
    private String idProyectoOtassZonalAux;            
    private Long idProyectoOtass;
    private String descripcionCorta;
    private String idProvincia;
    private String desProvincia;
    private String idDistrito;
    private String desDistrito;      

    public Ota_TableBeanBinding_Proyecto_Otass_Zonal() {
    }

    public Long getIdProyectoOtassZonal() {
        return idProyectoOtassZonal;
    }

    public void setIdProyectoOtassZonal(Long idProyectoOtassZonal) {
        this.idProyectoOtassZonal = idProyectoOtassZonal;
    }

    public String getIdProyectoOtassZonalAux() {
        return idProyectoOtassZonalAux;
    }

    public void setIdProyectoOtassZonalAux(String idProyectoOtassZonalAux) {
        this.idProyectoOtassZonalAux = idProyectoOtassZonalAux;
    }

    public Long getIdProyectoOtass() {
        return idProyectoOtass;
    }

    public void setIdProyectoOtass(Long idProyectoOtass) {
        this.idProyectoOtass = idProyectoOtass;
    }

    public String getDescripcionCorta() {
        return descripcionCorta;
    }

    public void setDescripcionCorta(String descripcionCorta) {
        this.descripcionCorta = descripcionCorta;
    }

    public String getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(String idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public String getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(String idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }
}
