/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTablaTipo;
import java.util.List;
import org.hibernate.Session;

public interface TbTablaTipoFacadeLocal {

    public void create(Session s, TbTablaTipo tbTablaTipo) throws RuntimeException;

    public void edit(Session s, TbTablaTipo tbTablaTipo) throws RuntimeException;

    public void remove(Session s, TbTablaTipo tbTablaTipo) throws RuntimeException;

    public TbTablaTipo find(Session s, Object id) throws RuntimeException;

    public List<TbTablaTipo> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;
}
