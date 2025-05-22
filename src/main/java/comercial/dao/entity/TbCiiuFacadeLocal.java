/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCiiu;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbCiiuFacadeLocal {
    
    void create(Session s,TbCiiu tbCiiu) throws Exception;

    void edit(Session s,TbCiiu tbCiiu) throws Exception;

    void remove(Session s,TbCiiu tbCiiu) throws Exception;

    TbCiiu find(Session s,Object id);

    List<TbCiiu> findAll(Session s);

    List<TbCiiu> findRange(int[] range);

    int count(Session s);
}
