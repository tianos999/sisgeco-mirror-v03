/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import comercial.entity.TbReclamo;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import java.util.List;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaReconsideracion;
import to.TO_ReciboFacturacion;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public interface ReconsideracionBusinessLocal {

    public TO_SeguimientoReclamo buscarSeguimientoRecursoReconsideracion(long numReconsideracion);

    public void registrarRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas);

    public ReclamoAtencion buscarDatosReconsideracionAtencion(int idArea, long numReconsideracion)throws Exception, ExceptionReclamos;

    public TbSeguimientoRecursoReconsideracion derivarRecursoReconsideracion(DatosDerivarReclamo ddr);

    public ReclamoParaReconsideracion buscarDatosReclamoParaReconsideracion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial,Exception;

    public TbRecursoReconsideracion buscarTbRecursoReconsideracion(long numRecurso);
    
    public TbRecursoApelacion buscarTbRecursoApelacion(long numRecurso);
    
    public List<TO_ReciboFacturacion> obtenerListaRecibosDeReclamo(TbReclamo tbReclamo);
    
    public Integer obtenerNumDiasTranscurridosToPresentarReconsideracion(TbReclamo tbReclamo);
}
