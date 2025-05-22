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
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Bienes_Servicios.sp_ota_bienes_servicios", query = "select * from sp_ota_bienes_servicios()", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getBienesServicios"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Bienes_Servicios.sp_ota_bien_servicio", query = "select * from sp_ota_bien_servicio(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getBienesServicios")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_getBienesServicios", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Bienes_Servicios.class)})

public class Ota_TableBeanBinding_Bienes_Servicios implements Serializable {

    @Id
    private Long idBienServicio;
    private String idBienServicioAux;
    private String idTipoBienServcioT;
    private String descripcion;
    private String nombreProyectoOtass;
    private String totalMetaFisica;
    private String totalMetaFinanciera;

    public Ota_TableBeanBinding_Bienes_Servicios() {
    }

    public Long getIdBienServicio() {
        return idBienServicio;
    }

    public void setIdBienServicio(Long idBienServicio) {
        this.idBienServicio = idBienServicio;
    }

    public String getIdBienServicioAux() {
        return idBienServicioAux;
    }

    public void setIdBienServicioAux(String idBienServicioAux) {
        this.idBienServicioAux = idBienServicioAux;
    }

    public String getIdTipoBienServcioT() {
        return idTipoBienServcioT;
    }

    public void setIdTipoBienServcioT(String idTipoBienServcioT) {
        this.idTipoBienServcioT = idTipoBienServcioT;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void seDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }
    
    public String getTotalMetaFisica() {
        return totalMetaFisica;
    }

    public void setTotalMetaFisica(String totalMetaFisica) {
        this.totalMetaFisica = totalMetaFisica;
    }

    public String getTotalMetaFinanciera() {
        return totalMetaFinanciera;
    }

    public void setTotalMetaFinanciera(String totalMetaFinanciera) {
        this.totalMetaFinanciera = totalMetaFinanciera;
    }

}
