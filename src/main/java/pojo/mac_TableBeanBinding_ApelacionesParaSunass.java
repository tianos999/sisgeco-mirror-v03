/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author christian
 */
@Entity
@NamedNativeQuery(name="mac_TableBeanBinding_ApelacionesParaSunass.getApelaciones",
        query="select * from sp_obtener_apelaciones_para_sunass(?,?)",
        resultSetMapping="mappingApelacionParaSunass")
@SqlResultSetMapping(name="mappingApelacionParaSunass",entities={
    @EntityResult(entityClass=mac_TableBeanBinding_ApelacionesParaSunass.class, fields={
        @FieldResult(name="numApelacion",column="num_apelacion"),
        @FieldResult(name="diasTranscurridos",column="dias_transcurridos"),
        @FieldResult(name="fechaApelacion",column="fec_apelacion")
    })
})
public class mac_TableBeanBinding_ApelacionesParaSunass implements Serializable{
    @Id
    private Long numApelacion;
    private Integer diasTranscurridos;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaApelacion;

    public mac_TableBeanBinding_ApelacionesParaSunass() {
    }

    public mac_TableBeanBinding_ApelacionesParaSunass(Long numApelacion, Integer diasTranscurridos, Date fechaApelacion) {
        this.numApelacion = numApelacion;
        this.diasTranscurridos = diasTranscurridos;
        this.fechaApelacion = fechaApelacion;
    }

    public Integer getDiasTranscurridos() {
        return diasTranscurridos;
    }

    public void setDiasTranscurridos(Integer diasTranscurridos) {
        this.diasTranscurridos = diasTranscurridos;
    }

    public Date getFechaApelacion() {
        return fechaApelacion;
    }

    public void setFechaApelacion(Date fechaApelacion) {
        this.fechaApelacion = fechaApelacion;
    }

    public Long getNumApelacion() {
        return numApelacion;
    }

    public void setNumApelacion(Long numApelacion) {
        this.numApelacion = numApelacion;
    }
    
    
}
