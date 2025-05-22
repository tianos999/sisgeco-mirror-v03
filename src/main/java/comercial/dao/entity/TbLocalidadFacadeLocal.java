/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbLocalidad;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbLocalidadFacadeLocal {
    public void create(Session s, TbLocalidad tbDistrito) throws Exception;

    public void edit(Session s, TbLocalidad tbDistrito) throws Exception;

    public void remove(Session s, TbLocalidad tbDistrito) throws Exception;

    public TbLocalidad find(Session s, Object id);

    public List<TbLocalidad> findAll(Session s);

    public int count(Session s);
}
