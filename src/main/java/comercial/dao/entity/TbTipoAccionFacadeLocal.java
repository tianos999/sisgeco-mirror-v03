/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoAccion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbTipoAccionFacadeLocal {
    
    void create(Session s,TbTipoAccion tbTipoAccion) throws Exception;

    void edit(Session s,TbTipoAccion tbTipoAccion) throws Exception;

    void remove(Session s,TbTipoAccion tbTipoAccion) throws Exception;

    TbTipoAccion find(Session s,Object id);

    List<TbTipoAccion> findAll(Session s);

    List<TbTipoAccion> findRange(int[] range);

    int count(Session s);
}
