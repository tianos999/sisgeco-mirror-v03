/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMetas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbMetasFacadeLocal {
    
    void create(Session s,TbMetas tbMetas) throws Exception;

    void edit(Session s,TbMetas tbMetas) throws Exception;

    void remove(Session s,TbMetas tbMetas) throws Exception;

    TbMetas find(Session s,Object id);

    List<TbMetas> findAll(Session s);

    List<TbMetas> findRange(int[] range);

    int count(Session s);
}
