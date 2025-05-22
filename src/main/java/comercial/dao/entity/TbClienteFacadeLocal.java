/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbCliente;
import java.util.List;
import org.hibernate.Session;



public interface TbClienteFacadeLocal {

    void create(Session s,TbCliente tbCliente) throws Exception;

    void edit(Session s,TbCliente tbCliente) throws Exception;

    void remove(Session s,TbCliente tbCliente) throws Exception;

    TbCliente find(Session s,Object id);

    List<TbCliente> findAll(Session s);
    
    List<TbCliente> findAllByRegCod(Session s, String idCliente )throws Exception;
    
    int count(Session s);
}
