/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import java.util.List;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import pojo.entity.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.entity.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.entity.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;

/**
 *
 * @author test
 */
@Repository
public class BeanBindingBusquedaAvanzadaRecaudacionDAO implements BeanBindingBusquedaAvanzadaRecaudacionDAOLocal {

	private static Logger verlog = LoggerFactory.getLogger(BeanBindingBusquedaAvanzadaRecaudacionDAO.class);

	@Override
	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(
			Session s, long num_inscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception {
		List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> lista = null;
		try {
			lista = s.createNamedQuery(
					"rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada.getRecibosFacturacion_x_numInscripcion", rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada.class)
					.setParameter("num_inscripcion", num_inscripcion)
					.setParameter("anulados", anulados)
					.setParameter("soloRecibosPendientes", soloRecibosPendientes)
					.getResultList();
		} catch (Exception e) {
			verlog.warn("buscarReciboFacturacion_x_numInscripcion-------->" + e.getMessage());
			throw e;
		}
		return lista;
	}

	@Override
	public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(
			Session s, int opcion, long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc,
			String nombre, String direccion, Boolean anulados) throws Exception {
		List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> lista = null;
		try {
			lista = s
					.createNamedQuery("rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada.getRecibosColaterales", rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada.class)
					.setParameter("opcion", opcion)
					.setParameter("numSolicitud", numSolicitud)
					.setParameter("numInscripcion", numInscripcion)
					.setParameter("idTipoDoc", idTipoDoc)
					.setParameter("numDoc", numDoc)
					.setParameter("nombre", nombre)
					.setParameter("direccion", direccion)
					.setParameter("anulados", anulados)
					.getResultList();
		} catch (Exception e) {
			verlog.warn("buscarReciboColateralBusquedaAvanzada-------->" + e.getMessage());
			throw e;
		}
		return lista;
	}

	@Override
	public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(Session s, int opcion,
			long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion,
			Boolean anulados) throws Exception {
		List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> lista = null;
		try {
			lista = s.createNamedQuery("rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada.getNotasPago", rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada.class)
					.setParameter("opcion", opcion)
					.setParameter("numSolicitud", numSolicitud)
					.setParameter("numInscripcion", numInscripcion)
					.setParameter("idTipoDoc", idTipoDoc)
					.setParameter("numDoc", numDoc)
					.setParameter("nombre", nombre)
					.setParameter("direccion", direccion)
					.setParameter("anulados", anulados)
					.getResultList();
		} catch (Exception e) {
			verlog.warn("buscarNotaPagoBusquedaAvanzada-------->" + e.getMessage());
			throw e;
		}
		return lista;
	}

	@Override
	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_codCatasral(
			Session sesion, int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o,
			int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes,
			int idCiclo) throws Exception {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_nombreDireccion(
			Session sesion, String nombreDireccion) throws Exception {
		throw new UnsupportedOperationException("Not supported yet.");
	}
}
