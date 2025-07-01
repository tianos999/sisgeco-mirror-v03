/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import java.text.ParseException;
import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import comercial.entity.TbComprobantePago;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import pojo.RecaudacionDeposito;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;

/**
 *
 * @author jacosta
 */
@Repository
public interface BeanBindingRecaudacionDAOLocal {

	public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(
			Session sesion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote,
			boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception;

	public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(
			Session sesion, Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception;

	public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(
			Session sesion, int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o,
			int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes,
			int idCiclo) throws Exception;

	public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Session sesion, Long num_inscripcion)
			throws Exception;

	public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(Session sesion,
			int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo,
			boolean islimitado) throws Exception;

	public List<TbReciboFacturacion> buscarRecibos_del_SuministrosSinReclamo(Session sesion, long num_inscripcion,
			int idTipoPlataformaT) throws ParseException;

	public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual(Session sesion) throws Exception;

	public List<TbReciboFacturacion> buscarRecibos_del_SuministroPendiente(Session sesion, Long num_inscripcion)
			throws Exception;

	public List<TbReciboColateral> buscarColaterales_del_SuministroPendiente(Session sesion, Long num_inscripcion)
			throws Exception;

	public long obtenerCantidadRecibosPendientes(Session sesion, Long num_inscripcion) throws Exception;

	public List<TbNota> buscarNotas_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception;

	public List<TbNotaCobranza> buscarNotasCobranza_del_SuministroPendiente(Session sesion, Long num_inscripcion)
			throws Exception;

	public List<TbComprobantePago> buscarRecibosElectronicos_del_SuministroPendiente(Session sesion,
			Long num_inscripcion) throws Exception;

	public String obtenerCategoriasAbreviatVigenteSuministro(Session sesion, Long num_inscripcion) throws Exception;

	public List<RecaudacionDeposito> obtenerDepositosPendientesRecaudador(Session s, String dniRecaudador)
			throws Exception;

	public TbSuministroAutorizacionPagoEspecial getTbSuministroAutorizacionPagoEspecial(Session sesion,
			Long num_inscripcion) throws Exception;

	public Boolean ultimoCorteSuministroEsCorteDrastico(Session sesion, Long num_inscripcion) throws Exception;

	public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Session sesion, Long num_inscripcion)
			throws Exception;

}
