/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecursoReconsideracion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbRecursoReconsideracionFacadeLocal {

    public void create(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) throws RuntimeException;

    public void edit(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) throws RuntimeException;

    public void remove(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) throws RuntimeException;

    public TbRecursoReconsideracion find(Session s, Object id) throws RuntimeException;

    public List<TbRecursoReconsideracion> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
}
