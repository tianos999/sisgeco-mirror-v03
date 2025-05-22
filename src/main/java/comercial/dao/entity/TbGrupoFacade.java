/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbGrupo;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

public class TbGrupoFacade extends AbstractFacade<TbGrupo> implements TbGrupoFacadeLocal {

    public TbGrupoFacade() {
        super(TbGrupo.class);
    }

    @Override
    public List<TbGrupo> findAll(Session s) {
        List<TbGrupo> lista = null;
        Order o = Order.asc("numGrupo");
        Criteria cq = s.createCriteria(TbGrupo.class).addOrder(o);
        lista = cq.list();
        return lista;
    }

    @Override
    public List<TbGrupo> findAllByRegCod(Session s,int regcod) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
