/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import java.util.List;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public interface ApelacionBusinessLocal {

    public ReclamoAtencion buscarDatosApelacionAtencion(int idArea, long numApelacion);
    
    public ReclamoAtencion buscarDatosApelacionParaDerivarASunass(Long numApelacion);
    
    public TbSeguimientoRecursoApelacion enviarRecursoApelacionASunass(DatosDerivarReclamo ddr)throws Exception;    
    
    public void notificarEnvioDeApelacionesASunass()throws Exception;    

    public void registrarRecursoApelacion(TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebases, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass);

    public TbSeguimientoRecursoApelacion derivarRecursoApelacion(DatosDerivarReclamo ddr);

    public TO_SeguimientoReclamo buscarSeguimientoRecursoApelacion(long numApelacion);
    
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByNumeroAnio(String numero, int anio);
    
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByApelacion(long idCorrRecursoApelacion);       
    
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByReclamo(long idCorrReclamo);
     
}
