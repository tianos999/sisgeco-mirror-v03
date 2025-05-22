/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbClienteRucEstablecimiento;
import java.util.List;
import org.hibernate.Session;

public interface TbClienteRucEstablecimientoFacadeLocal {

    public void create(Session s, TbClienteRucEstablecimiento tbClienteRucEstablecimiento) throws RuntimeException;

    public void edit(Session s, TbClienteRucEstablecimiento tbClienteRucEstablecimiento) throws RuntimeException;

    public void remove(Session s, TbClienteRucEstablecimiento tbClienteRucEstablecimiento) throws RuntimeException;

    public TbClienteRucEstablecimiento find(Session s, Object id);

    public List<TbClienteRucEstablecimiento> findAll(Session s);

    public int count(Session s);
}
