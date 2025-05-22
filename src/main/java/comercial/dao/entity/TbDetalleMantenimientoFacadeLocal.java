/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDetalleMantenimiento;
import java.util.List;
import org.hibernate.Session;

public interface TbDetalleMantenimientoFacadeLocal {

    public void create(Session s, TbDetalleMantenimiento tbDetalleMantenimiento) throws RuntimeException;

    public void edit(Session s, TbDetalleMantenimiento tbDetalleMantenimiento) throws RuntimeException;

    public void remove(Session s, TbDetalleMantenimiento tbDetalleMantenimiento) throws RuntimeException;

    public TbDetalleMantenimiento find(Session s, Object id);

    public List<TbDetalleMantenimiento> findAll(Session s);

    public int count(Session s);
}
