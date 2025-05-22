/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMantenimiento;
import java.util.List;
import org.hibernate.Session;

public interface TbMantenimientoFacadeLocal {

    public void create(Session s, TbMantenimiento tbMantenimiento) throws RuntimeException;

    public void edit(Session s, TbMantenimiento tbMantenimiento) throws RuntimeException;

    public void remove(Session s, TbMantenimiento tbMantenimiento) throws RuntimeException;

    public TbMantenimiento find(Session s, Object id);

    public List<TbMantenimiento> findAll(Session s);

    public int count(Session s);
}
