/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author martin
 */
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
		@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos_Contador.ContarCargos", query = "select count(*) as contador from (select * from a_cmop_baja_recibos_cargos_sector(?,?,?,?,?,?)) f", resultSetMapping = "mapping_ReciboFacturacionRecibosCount"),
		@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos_Contador.ContarCargosPeriodoSuministro", query = "select count(*) as contador from (select * from a_cmop_baja_recibos_cargos_periodo_suministros(?,?,?)) f;", resultSetMapping = "mapping_ReciboFacturacionRecibosCount") })
@SqlResultSetMapping(name = "mapping_ReciboFacturacionRecibosCount", entities = {
		@EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_ContadorCargos.class, fields = {
				@FieldResult(name = "contador", column = "contador") }) })

public class fac_TableBeanBinding_Baja_Recibo_ContadorCargos extends fac_TableBeanBinding_Baja_Recibo_Contadores {

	private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibo_ContadorCargos.class);

	public fac_TableBeanBinding_Baja_Recibo_ContadorCargos() {
	}
}
