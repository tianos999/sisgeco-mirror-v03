/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSeguimientoRecursoApelacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbSeguimientoRecursoApelacionFacadeLocal {
    
    public void create(Session s, TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion) throws Exception;
    
    public void edit(Session s, TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion) throws Exception;
    
    public void remove(Session s, TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion) throws Exception;
    
    public TbSeguimientoRecursoApelacion find(Session s, Object id);
    
    public List<TbSeguimientoRecursoApelacion> findAll(Session s);
    
    public List<TbSeguimientoRecursoApelacion> findRange(int[] range);
    
    public int count(Session s);
}
