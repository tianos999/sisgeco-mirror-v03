/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMarca;
import java.util.List;
import org.hibernate.Session;

public interface TbMarcaFacadeLocal {

    public void create(Session s, TbMarca tbMarca) throws RuntimeException;

    public void edit(Session s, TbMarca tbMarca) throws RuntimeException;

    public void remove(Session s, TbMarca tbMarca) throws RuntimeException;

    public TbMarca find(Session s, Object id);

    public List<TbMarca> findAll(Session s);

    public int count(Session s);
}
