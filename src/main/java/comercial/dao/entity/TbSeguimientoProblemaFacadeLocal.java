/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSeguimientoProblema;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbSeguimientoProblemaFacadeLocal {
    
    public void create(Session s, TbSeguimientoProblema tbSeguimientoProblema) throws Exception;
    
    public void edit(Session s, TbSeguimientoProblema tbSeguimientoProblema) throws Exception;
    
    public void remove(Session s, TbSeguimientoProblema tbSeguimientoProblema) throws Exception;
    
    public TbSeguimientoProblema find(Session s, Object id);
    
    public List<TbSeguimientoProblema> findAll(Session s);
    
    public List<TbSeguimientoProblema> findRange(int[] range);
    
    public int count(Session s);
}
