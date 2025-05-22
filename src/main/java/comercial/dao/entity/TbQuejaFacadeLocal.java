/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbQueja;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.helper.Parametro;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Pk
 */
public interface TbQuejaFacadeLocal {
    
    public void create(Session s, TbQueja tbQueja) throws RuntimeException;
    
    public void edit(Session s, TbQueja tbQueja) throws RuntimeException;
    
    public void remove(Session s, TbQueja tbQueja) throws RuntimeException;
    
    public TbQueja find(Session s, Object id) throws RuntimeException;
    
    public List<TbQueja> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
    
    public TbSeguimientoQuejas buscarUltimoSeguimientoQueja(Session s, long idCorrQueja);
    
    public void finalizarProcesoQueja(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Boolean finalizacionAutomatica) throws Exception;        
    
    public void revertirFlagRecibosEnQueja(Session s, TbQueja tbQueja) throws RuntimeException;
    
    public void derivarQuejaFinalizada(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica);
        
}
