/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCiclo;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author jacosta
 */
public class TbCicloFacade extends AbstractFacade<TbCiclo> implements TbCicloFacadeLocal {

    public TbCicloFacade() {
        super(TbCiclo.class);
    }

    @Override
    public List<TbCiclo> findAll(Session s,int idProvincia, int idDistrito) throws Exception {
        List<TbCiclo> lista = null;
        Order o = Order.asc("tbCicloPK.idCiclo");
        Criteria cq = s.createCriteria(TbCiclo.class).setFetchMode("tbDistrito", FetchMode.JOIN);
        cq = cq.add(Expression.eq("tbCicloPK.idProvinciaCiclo", idProvincia));
        cq = cq.add(Expression.eq("tbCicloPK.idDistritoCiclo", idDistrito));
        cq.addOrder(o);
        lista = cq.list();
        return lista;
    }
    
    @Override
    public int count(Session s, int idProvincia, int idDistrito) throws Exception{
        int cantidadCiclos=0;
        Criteria criteria= s.createCriteria(TbCiclo.class).setFetchMode("tbDistrito", FetchMode.JOIN);
        criteria=criteria.add(Expression.eq("tbCicloPK.idProvinciaCiclo", idProvincia));
        criteria=criteria.add(Expression.eq("tbCicloPK.idDistritoCiclo", idDistrito));
        cantidadCiclos=criteria.list().size();
        return cantidadCiclos;
    }
    
    @Override
    public List<TbCiclo> buscarCiclosVigentes(Session s,int idProvincia, int idDistrito) throws Exception {
        List<TbCiclo> lista = null;
        Order o = Order.asc("tbCicloPK.idCiclo");
        Criteria cq = s.createCriteria(TbCiclo.class).setFetchMode("tbDistrito", FetchMode.JOIN);
        cq = cq.add(Expression.eq("tbCicloPK.idProvinciaCiclo", idProvincia));
        cq = cq.add(Expression.eq("tbCicloPK.idDistritoCiclo", idDistrito));
        cq = cq.add(Expression.eq("vigente", Boolean.TRUE));
        cq.addOrder(o);
        lista = cq.list();
        return lista;
    }
}
