/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Eyler Cruz
 */
@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Presion_Continuidad.getPresionContinuidad",
query = "select * from gis.f_get_presion_continuidad_usuario(?)",
resultSetMapping = "mac_TableBeanBinding_getPresionContinuidad")
@SqlResultSetMapping(name = "mac_TableBeanBinding_getPresionContinuidad", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Presion_Continuidad.class)})

public class mac_TableBeanBinding_Presion_Continuidad implements Serializable {
       
    @Id
    private Integer id_corr_presion_continuidad_s;
    private BigInteger suministro_s;
    private Date fecha_presion_s;
    private String hora_s;
    private Float presion_s;
    private Float continuidad_s;

    public mac_TableBeanBinding_Presion_Continuidad() {
    }

    public Integer getId_corr_presion_continuidad_s() {
        return id_corr_presion_continuidad_s;
    }

    public void setId_corr_presion_continuidad_s(Integer id_corr_presion_continuidad_s) {
        this.id_corr_presion_continuidad_s = id_corr_presion_continuidad_s;
    }

    public BigInteger getSuministro_s() {
        return suministro_s;
    }

    public void setSuministro_s(BigInteger suministro_s) {
        this.suministro_s = suministro_s;
    }

    public Date getFecha_presion_s() {
        return fecha_presion_s;
    }

    public void setFecha_presion_s(Date fecha_presion_s) {
        this.fecha_presion_s = fecha_presion_s;
    }

    public String getHora_s() {
        return hora_s;
    }

    public void setHora_s(String hora_s) {
        this.hora_s = hora_s;
    }

    public Float getPresion_s() {
        return presion_s;
    }

    public void setPresion_s(Float presion_s) {
        this.presion_s = presion_s;
    }

    public Float getContinuidad_s() {
        return continuidad_s;
    }

    public void setContinuidad_s(Float continuidad_s) {
        this.continuidad_s = continuidad_s;
    }

    
    
}
