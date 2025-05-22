/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMedidoresInoperativos;
import java.util.List;
import org.hibernate.Session;

public interface TbMedidoresInoperativosFacadeLocal {

    public void create(Session s, TbMedidoresInoperativos tbMedidoresInoperativos) throws RuntimeException;

    public void edit(Session s, TbMedidoresInoperativos tbMedidoresInoperativos) throws RuntimeException;

    public void remove(Session s, TbMedidoresInoperativos tbMedidoresInoperativos) throws RuntimeException;

    public TbMedidoresInoperativos find(Session s, Object id);

    public List<TbMedidoresInoperativos> findAll(Session s);

    public int count(Session s);
}
