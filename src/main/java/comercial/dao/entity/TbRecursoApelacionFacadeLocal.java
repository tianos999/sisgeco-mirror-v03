/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbRecursoApelacionFacadeLocal {
    
    public void create(Session s, TbRecursoApelacion tbRecursoApelacion) throws RuntimeException;
    
    public void edit(Session s, TbRecursoApelacion tbRecursoApelacion) throws RuntimeException;
    
    public void remove(Session s, TbRecursoApelacion TbRecursoApelacion) throws RuntimeException;
    
    public TbRecursoApelacion find(Session s, Object id) throws RuntimeException;
    
    public List<TbRecursoApelacion> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;

    public void registrarRecursoApelacion(Session s, TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass, TbReclamo tbReclamo);
    
    public void derivarRecursoApelacion(Session s, TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion);
}
