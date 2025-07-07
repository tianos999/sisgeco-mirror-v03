/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author martin
 */
import java.math.BigInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_ContadorDatos2.ContarDatos", query = "select count(*) as contador from (select * from a_cmop_baja_recibos_datos2(?,?,?,?,?)) f ", resultSetMapping = "mapping_ReciboFacturacionDatos2")
@SqlResultSetMapping(name = "mapping_ReciboFacturacionDatos2", entities = {
		@EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_ContadorDatos2.class, fields = {
				@FieldResult(name = "contador", column = "contador") }) })

public class fac_TableBeanBinding_Baja_Recibo_ContadorDatos2 {

	private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibo_ContadorDatos2.class);

	public fac_TableBeanBinding_Baja_Recibo_ContadorDatos2() {
	}

	public BigInteger getContador() {
		return contador;
	}

	public void setContador(BigInteger contador) {
		this.contador = contador;
	}

	@Id
	private BigInteger contador;
}
