/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbZonal;
import java.util.List;
import org.hibernate.Session;

public interface TbZonalFacadeLocal {

    public void create(Session s, TbZonal tbZona) throws Exception;

    public void edit(Session s, TbZonal tbZona) throws Exception;

    public void remove(Session s, TbZonal tbZona) throws Exception;

    public TbZonal find(Session s, Object id) throws Exception;

    public List<TbZonal> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;

}