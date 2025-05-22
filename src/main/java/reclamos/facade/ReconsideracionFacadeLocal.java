/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import java.util.List;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaReconsideracion;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public interface ReconsideracionFacadeLocal {

    public TO_SeguimientoReclamo buscarSeguimientoRecursoReconsideracion(long numReconsideracion);

    public void registrarRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas);

    public ReclamoAtencion buscarDatosReconsideracionAtencion(int idArea, long numReconsideracion)throws Exception, ExceptionReclamos;

    public TbSeguimientoRecursoReconsideracion derivarRecursoReconsideracion(DatosDerivarReclamo ddr);

    public ReclamoParaReconsideracion buscarDatosReclamoParaReconsideracion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial,Exception;

    public TbRecursoReconsideracion buscarTbRecursoReconsideracion(long numRecurso);
    
    public TbRecursoApelacion buscarTbRecursoApelacion(long numRecurso);

    public ReclamoAtencion buscarDatosApelacionAtencion(int idArea, long numApelacion);
    
    public ReclamoAtencion buscarDatosApelacionParaDerivarASunass(Long numApelacion);
    
    public TbSeguimientoRecursoApelacion enviarRecursoApelacionASunass(DatosDerivarReclamo ddr) throws Exception;
    
    public void notificarEnvioDeApelacionesASunass() throws Exception;

    public void registrarRecursoApelacion(TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebases,TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass);

    public TbSeguimientoRecursoApelacion derivarRecursoApelacion(DatosDerivarReclamo ddr);

    public TO_SeguimientoReclamo buscarSeguimientoRecursoApelacion(long numApelacion);
}
