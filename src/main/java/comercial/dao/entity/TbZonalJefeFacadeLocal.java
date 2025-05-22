/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbZonalJefe;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author test
 */
public interface TbZonalJefeFacadeLocal {
    
    public void create(Session s, TbZonalJefe tbZonalJefe) throws Exception;

    public void edit(Session s, TbZonalJefe tbZonalJefe) throws Exception;

    public void remove(Session s, TbZonalJefe tbZonalJefe) throws Exception;

    public TbZonalJefe find(Session s, Object id) throws Exception;

    public List<TbZonalJefe> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;
    
}
