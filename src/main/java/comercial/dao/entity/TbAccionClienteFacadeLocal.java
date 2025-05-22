/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAccionCliente;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbAccionClienteFacadeLocal {
    void create(Session s,TbAccionCliente tbAccionCliente) throws Exception;

    void edit(Session s,TbAccionCliente tbAccionCliente) throws Exception;

    void remove(Session s,TbAccionCliente tbAccionCliente) throws Exception;

    TbAccionCliente find(Session s,Object id);

    List<TbAccionCliente> findAll(Session s);

    List<TbAccionCliente> findRange(int[] range);

    int count(Session s);
}
