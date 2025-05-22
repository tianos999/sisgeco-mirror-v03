/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import comercial.entity.TbProblema;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbSeguimientoProblema;
import java.text.ParseException;
import java.util.Date;
import pojo.DataSuministroProblema;
import pojo.DatosDerivarReclamo;
import pojo.ProblemaDatos;
import pojo.ReclamoAtencion;
import pojo.RespuestaData;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pablojesus
 */
public interface ProblemasBusinessLocal {

    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion, String numOrdenServicio, String causaIncumplimentoPlazo, String justificacionIncumplimentoPlazo,String placaHidrojet,Double metraje,Integer tipoConducto, Integer diametroRed,Integer numBuzon,String materialRed) throws Exception;

    public ProblemaDatos buscarDatosProblemaParaConformidad(long numProblema);

    public ProblemaDatos buscarDatosProblema(int tipoDocumento, long numDocumento);

    public DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(long numProblema) throws ParseException;

    public void registrarProblema(TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante,TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception;

    public TO_SeguimientoReclamo buscarSeguimientoProblema(long numProblema);

    public ReclamoAtencion buscarDatosProblemaParaDerivar(int idArea, long numProblema);

    public ReclamoAtencion buscarDatosProblemaParaDerivarDesdeCualquierArea(int idArea, long numProblema);

    public TbSeguimientoProblema derivarProblema(DatosDerivarReclamo ddr) throws Exception;

    public void registrarResultadoOrdenTrabajo(long numOrden, String resultado);
    
    public RespuestaData respuestaClienteNotificacionAtencionProblema(String token, Boolean conformeInconforme, String observacion) throws Exception;
    
    public void confirmaClienteConformidadProblema(String tokenParaConfirmacion) throws Exception;
    
//    public void evaluarProblema(TbProblema tbProblema);
    
//    public void derivarProblemaDespuesDeDarConformidadProblema(Session s, TbProblema tbProblema);
    
//    public void registrarComportamientoComercialConformidadProblema(Session s, TbProblema tbProblema, int codAccion);
    
//    public void derivarProblemaDespuesDeNotificarPorEmail(Session s, TbProblema tbProblema);
    
//    public TbSeguimientoProblema buscarUltimoSeguimientoProblema(Session s, long numProblema);
    
    public String finalizarProcesoProblemaAutomatico() throws Exception;
}
