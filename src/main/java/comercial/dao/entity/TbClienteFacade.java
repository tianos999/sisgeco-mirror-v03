/*
 * To change tbCliente template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCliente;
import java.util.List;
import org.hibernate.Session;

public class TbClienteFacade extends AbstractFacade<TbCliente> implements TbClienteFacadeLocal {

    public TbClienteFacade() {
        super(TbCliente.class);
    }

    @Override
    public List<TbCliente> findAllByRegCod(Session s,String idCliente) throws Exception {
        List<TbCliente> lista = null;
        lista = s.createQuery("from TbCliente as o where o.tbClientePK.idCliente =?").setParameter(0, idCliente).list();
        return lista;
    }
}
