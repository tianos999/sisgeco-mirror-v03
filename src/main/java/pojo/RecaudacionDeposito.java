/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Temporal;

/**
 *
 * @author Christian Pulache
 */
@Entity
@NamedNativeQueries({
		@NamedNativeQuery(name = "RecaudacionDeposito.getRecaudacionPendienteDeposito", query = "select * from sp_rec_getrecaudacionpendientedeposito(:v_dni_recaudador, :v_solo_efectivo);", resultSetMapping = "mappingRecaudacionDeposito"),
		@NamedNativeQuery(name = "RecaudacionDeposito.getDepositosPendientesRecaudador", query = "select * from sp_rec_getdepositospendientesrecaudador(:p_dni_recaudador);", resultSetMapping = "mappingRecaudacionDeposito") })
@SqlResultSetMapping(name = "mappingRecaudacionDeposito", entities = {
		@EntityResult(entityClass = RecaudacionDeposito.class, fields = {
				@FieldResult(name = "fecha", column = "fecha"), @FieldResult(name = "monto", column = "monto") }) })
public class RecaudacionDeposito implements Serializable {

	@Id
	@Temporal(jakarta.persistence.TemporalType.DATE)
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
