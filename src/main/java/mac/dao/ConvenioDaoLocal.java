/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;
import java.util.Map;

import org.hibernate.Session;

import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioDeclaracionJurada01;
import comercial.entity.TbConvenioDeclaracionJurada02;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbConvenioSolicitante;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author pablojesus
 */
public interface ConvenioDaoLocal {

	public List<TbConveniosSuministro> buscarConveniosPendientes(Session s, long numInscripcion)
			throws RuntimeException;

	public List<TbReciboFacturacion> buscarRecibosFacturacionPorEstado(Session s, long numInscripcion,
			Parametro... estadoRecibo) throws RuntimeException;

	public List<TbReciboColateral> buscarRecibosColateralPorEstado(Session s, long numInscripcion,
			Parametro... estadoRecibo) throws RuntimeException;

	public List<TbNota> buscarNotasPorEstado(Session s, long numInscripcion, Parametro... estadoNota)
			throws RuntimeException;

	public void registrarConvenio(Session s, TbConvenio tbConvenio, TbConvenioSolicitante tbConvenioSolicitante,
			List<TbConvenioCuotas> listConvenioCuotases, TbNota tbNota, TbNotaDetalleCargos tbNotaDetalleCargosInicial,
			List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota,
			List<TbReciboColateral> listaTbReciboColateral,
			Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
			TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01,
			TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02, TbCuentaCorrienteDetalle corrienteDetalle,
			TbConvenioDeudaParametrosAutorizados tcdpa, List<TbNotaCobranza> listaTbNotaCobranza) throws Exception;

	public void registrarConvenioRefinanciar(Session s, TbConvenio tbConvenio,
			TbConvenioSolicitante tbConvenioSolicitante, List<TbConvenioCuotas> listConvenioCuotases, TbNota tbNota,
			TbNotaDetalleCargos tbNotaDetalleCargosInicial, List<TbReciboFacturacion> listaTbReciboFacturacion,
			List<TbNota> listaTbNota, List<TbReciboColateral> listaTbReciboColateral,
			Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
			TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01,
			TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02, TbCuentaCorrienteDetalle corrienteDetalle,
			TbConvenioDeudaParametrosAutorizados tcdpa, List<TbNotaCobranza> listaTbNotaCobranza,
			TbSuministro tbSuministro, TbUsuario usuario) throws Exception;

	public TbCarteraDetalle buscarTbCarteraDetalle(Session s, long idCategoria, int nroRecibos) throws Exception;

	public TbCarteraDetalle buscarTbCarteraDetalle(Session s, Long idCorrCarteraDetalle) throws Exception;

	public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Session s, Long idCartera) throws Exception;

	public TbCartera buscarTbCarteraXIdCartera(Session s, Long idCartera) throws Exception;

	public List<TbNotaCobranza> buscarNotasCobranzaPorEstado(Session s, long numInscripcion, Parametro... estadoRecibo);

	public void registrarConvenioPorDecretoUrgencia(Session s, TbConvenio tbConvenio,
			TbConvenioSolicitante tbConvenioSolicitante, List<TbConvenioCuotas> listConvenioCuotases,
			List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota,
			Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
			TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01, TbCuentaCorrienteDetalle corrienteDetalle,
			TbSuministro tbSuministro) throws Exception;

	public void agregandoReciboNotasAFraccionamientoPorDU(Session s, TbConvenio tbConvenio,
			List<TbConvenioCuotas> listConvenioCuotases, List<TbReciboFacturacion> listaTbReciboFacturacion,
			List<TbNota> listaTbNota, List<TbConvenioRecibos> listaTbConvenioRecibos,
			Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
			TbCuentaCorrienteDetalle corrienteDetalle, TbSuministro tbSuministro) throws Exception;
}
