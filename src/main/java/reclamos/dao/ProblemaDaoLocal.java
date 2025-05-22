/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import comercial.entity.TbProblema;
import comercial.entity.TbProblemaConformidadRealizada;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbSeguimientoProblema;
import org.hibernate.Session;
import pojo.RespuestaData;

/**
 *
 * @author pjatoche
 */
public interface ProblemaDaoLocal {

    public void registrarProblema(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante, TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception;

    public void derivarProblema(Session s, TbSeguimientoProblema tbSeguimientoProblema);
    
    public TbProblema buscarProblemaParaRegistrarReclamo(Session s, Long numProblema);
        
//    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion) throws Exception;
    
    public void enviarEmailNotificacionAtencionProblema(Session s, TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante, TbProblemaConformidadRealizada tbProblemaConformidadRealizada) throws Exception;
        
    public RespuestaData respuestaClienteNotificacionAtencionProblema(Session s, String token, Boolean conformeInconforme, String observacion) throws Exception;
        
}
