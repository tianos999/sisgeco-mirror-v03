/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import pojo.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;

/**
 *
 * @author test
 */
@Repository
public interface BeanBindingBusquedaAvanzadaRecaudacionDAOLocal {

	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(
			Session sesion, long num_inscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception;

	public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(
			Session sesion, int opcion, long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc,
			String nombre, String direccion, Boolean anulados) throws Exception;

	public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(Session sesion,
			int opcion, long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre,
			String direccion, Boolean anulados) throws Exception;

	// No solicitado
	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_codCatasral(
			Session sesion, int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o,
			int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes,
			int idCiclo) throws Exception;

	// No solicitado
	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_nombreDireccion(
			Session sesion, String nombreDireccion) throws Exception;

}
