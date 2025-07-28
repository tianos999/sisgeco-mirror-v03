/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNegociacion;
import comercial.entity.TbQueja;
import comercial.entity.TbReclamo;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSolicitudAplicacion;
import comercial.helper.Parametro;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.TableBeanBinding_Reclamo;
import pojo.entity.TableBeanBinding_Reclamos_Para_Finalizar;
import pojo.entity.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;

/**
 *
 * @author pablojesus
 */
public interface TbReclamoFacadeLocal {
    
    public void create(Session s, TbReclamo tbReclamo) throws RuntimeException;
    
    public void edit(Session s, TbReclamo tbReclamo) throws RuntimeException;
    
    public void remove(Session s, TbReclamo tbReclamo) throws RuntimeException;
    
    public TbReclamo find(Session s, Object id) throws RuntimeException;
    
    public List<TbReclamo> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
    
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(Session s, long numReclamo);
    
    public TbSeguimientoRecursoReconsideracion buscarUltimoSeguimientoRecursoReconsideracion(Session s, long numRecursoReconsideracion);
    
    public TbSeguimientoRecursoApelacion buscarUltimoSeguimientoRecursoApelacion(Session s, long numRecursoApelacion);
            
//    public TbSeguimientoQuejas buscarUltimoSeguimientoQueja(Session s, long numQueja);

    public void revertirEstadoOriginalRecibosEnReclamo(Session s, TbReclamo tbReclamo, Boolean reintegroReclamo) throws RuntimeException;
    
    public void derivarReclamoFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) throws RuntimeException;
    
    public void derivarReconsideracionFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha) throws RuntimeException;
    
    public void derivarApelacionFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha) throws RuntimeException;
    
    public void finalizarProcesoReclamo(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibos, String recibosRefacturados, String numDocumentoFinalizacion, Boolean reintegroReclamo, Integer numDiasTrancurridosDesdeUltimaNotificacionResolucion, Boolean finalizacionAutomatica) throws Exception;        
    
    public void verificarAreaReclamoReconsideracionApelacion(Session s, Parametro area, Object recRecApe) throws RuntimeException;
    
    public TbNegociacion obtenerTbNegociacionParaGenerarRecibosRefacturados(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, TbSolicitudAplicacion tbSolicitudAplicacion) throws RuntimeException;
    
    public void verificarNotificacionResolucion(Session s, TbReclamo tbReclamo) throws Exception;
    
    public void derivarReclamoReconsideracionApelacion(Session s, Object reclamoReconsideracionApelacion, Parametro areaDerivar, String tareaAreaActual, String tareaAreaSiguiente) throws Exception;
    
    public TableBeanBinding_Reclamo buscarReclamo(Session s, Long numReclamo) throws Exception;
    
    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoIO(Session s,Long numReclamo) throws Exception;
    
    public List<TableBeanBinding_Reclamos_Para_Finalizar> buscarReclamosParaFinalizar(Session s) throws Exception; 
    
    public String finalizarProcesoReclamoAutomatico(Session s) throws Exception;
    
    public void verificarTieneQueja(TbReclamo tbReclamo);
    
//    public void finalizarProcesoQueja(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja) throws Exception;        

}
