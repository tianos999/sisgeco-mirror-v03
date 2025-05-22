/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbClienteMedidorHistorico;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbClienteMedidorHistoricoFacadeLocal {

    public void create(Session s, TbClienteMedidorHistorico tbClienteMedidorHistorico) throws RuntimeException;

    public void edit(Session s, TbClienteMedidorHistorico tbClienteMedidorHistorico) throws RuntimeException;

    public void remove(Session s, TbClienteMedidorHistorico tbClienteMedidorHistorico) throws RuntimeException;

    public TbClienteMedidorHistorico find(Session s, Object id);

    public List<TbClienteMedidorHistorico> findAll(Session s);

    public int count(Session s);
}
