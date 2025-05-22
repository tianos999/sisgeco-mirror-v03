/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPozo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbPozoFacadeLocal {
    
    public void create(Session s, TbPozo tbPozo) throws Exception;
    
    public void edit(Session s, TbPozo tbPozo) throws Exception;
    
    public List<TbPozo> buscarPorLocalidadHabilitados(Session s, int idProvincia, int idDistrito) throws RuntimeException;
    
    public void remove(Session s, TbPozo tbPozo) throws Exception;
    
    public TbPozo find(Session s, Object id);
    
    public List<TbPozo> findAll(Session s);
    
    public List<TbPozo> findRange(int[] range);
    
    public int count(Session s);
}
