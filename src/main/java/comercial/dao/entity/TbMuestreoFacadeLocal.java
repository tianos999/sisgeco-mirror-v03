/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMuestreo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbMuestreoFacadeLocal {
    
    void create(Session s,TbMuestreo tbMuestreo) throws Exception;

    void edit(Session s,TbMuestreo tbMuestreo) throws Exception;

    void remove(Session s,TbMuestreo tbMuestreo) throws Exception;

    TbMuestreo find(Session s,Object id);

    List<TbMuestreo> findAll(Session s);

    List<TbMuestreo> findRange(int[] range);

    int count(Session s);
}
