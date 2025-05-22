/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbValeDestino;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbValeDestinoFacadeLocal {
    
    public void create(Session s, TbValeDestino tbValeDestino) throws RuntimeException;
    
    public void edit(Session s, TbValeDestino tbValeDestino) throws RuntimeException;
    
    public void remove(Session s, TbValeDestino tbValeDestino) throws RuntimeException;
    
    public TbValeDestino find(Session s, Object id);
    
    public List<TbValeDestino> findAll(Session s);
    
    public List<TbValeDestino> findRange(int[] range);
    
    public int count(Session s);
}
