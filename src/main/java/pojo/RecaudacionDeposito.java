/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

/**
 *
 * @author Christian Pulache
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "RecaudacionDeposito.getRecaudacionPendienteDeposito",
    query = "select * from sp_rec_getrecaudacionpendientedeposito(:v_dni_recaudador, :v_solo_efectivo);",
    resultSetMapping = "mappingRecaudacionDeposito"),
    @NamedNativeQuery(name = "RecaudacionDeposito.getDepositosPendientesRecaudador",
    query = "select * from sp_rec_getdepositospendientesrecaudador(:p_dni_recaudador);",
    resultSetMapping = "mappingRecaudacionDeposito")
})
@SqlResultSetMapping(name = "mappingRecaudacionDeposito", entities = {
    @EntityResult(entityClass = RecaudacionDeposito.class, fields = {
        @FieldResult(name = "fecha", column = "fecha"),
        @FieldResult(name = "monto", column = "monto") 
    })})
public class RecaudacionDeposito implements Serializable{
    
    @Id
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fecha;
    private BigDecimal monto;
    
    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
    
}
