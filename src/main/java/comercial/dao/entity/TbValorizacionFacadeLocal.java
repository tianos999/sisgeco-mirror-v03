/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbValorizacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbValorizacionFacadeLocal {
    
    void create(Session s,TbValorizacion tbValorizacion) throws Exception;

    void edit(Session s,TbValorizacion tbValorizacion) throws Exception;

    void remove(Session s,TbValorizacion tbValorizacion) throws Exception;

    TbValorizacion find(Session s,Object id);

    List<TbValorizacion> findAll(Session s);

    List<TbValorizacion> findRange(int[] range);

    int count(Session s);
}
