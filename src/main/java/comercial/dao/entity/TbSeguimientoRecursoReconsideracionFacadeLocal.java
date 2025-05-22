/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSeguimientoRecursoReconsideracion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbSeguimientoRecursoReconsideracionFacadeLocal {

    public void create(Session s, TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion) throws Exception;

    public void edit(Session s, TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion) throws Exception;

    public void remove(Session s, TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion) throws Exception;

    public TbSeguimientoRecursoReconsideracion find(Session s, Object id);

    public List<TbSeguimientoRecursoReconsideracion> findAll(Session s);

    public List<TbSeguimientoRecursoReconsideracion> findRange(int[] range);

    public int count(Session s);
}
