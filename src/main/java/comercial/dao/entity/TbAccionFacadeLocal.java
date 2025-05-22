/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAccion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbAccionFacadeLocal {
    
    void create(Session s,TbAccion tbAccion) throws Exception;

    void edit(Session s,TbAccion tbAccion) throws Exception;

    void remove(Session s,TbAccion tbAccion) throws Exception;

    TbAccion find(Session s,Object id);

    List<TbAccion> findAll(Session s);

    List<TbAccion> findRange(int[] range);

    int count(Session s);
}
