package reclamos.dao;

import org.hibernate.Session;

import comercial.entity.TbProblema;
import comercial.entity.TbProblemaConformidadRealizada;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbSeguimientoProblema;
import pojo.RespuestaData;

/**
 *
 * @author pjatoche
 */
public interface ProblemaDaoLocal {

	public void registrarProblema(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante,
			TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception;

	public void derivarProblema(Session s, TbSeguimientoProblema tbSeguimientoProblema);

	public TbProblema buscarProblemaParaRegistrarReclamo(Session s, Long numProblema);

	public void enviarEmailNotificacionAtencionProblema(Session s, TbProblema tbProblema,
			TbProblemaSolicitante tbProblemaSolicitante, TbProblemaConformidadRealizada tbProblemaConformidadRealizada)
			throws Exception;

	public RespuestaData respuestaClienteNotificacionAtencionProblema(Session s, String token,
			Boolean conformeInconforme, String observacion) throws Exception;

}
