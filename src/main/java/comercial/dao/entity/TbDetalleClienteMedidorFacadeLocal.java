/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDetalleClienteMedidorHistorico;
import java.util.List;
import org.hibernate.Session;

public interface TbDetalleClienteMedidorFacadeLocal {

    public void create(Session s, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws RuntimeException;

    public void edit(Session s, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws RuntimeException;

    public void remove(Session s, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws RuntimeException;

    public TbDetalleClienteMedidorHistorico find(Session s, Object id);

    public List<TbDetalleClienteMedidorHistorico> findAll(Session s);

    public int count(Session s);
}
