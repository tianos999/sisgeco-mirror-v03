/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaReparto;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author kelly
 */
public class TbRutaRepartoFacade extends AbstractFacade<TbRutaReparto> implements TbRutaRepartoFacadeLocal {

    public TbRutaRepartoFacade() {
        super(TbRutaReparto.class);
    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito) throws Exception {
        List<TbRutaReparto> lista = null;
        try {

            Criteria criteria = s.createCriteria(TbRutaReparto.class).
                    add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                    add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                    addOrder(Order.asc("idCorrRutaReparto"));
            lista = criteria.list();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        }
        
        return lista;

    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        List<TbRutaReparto> lista = null;
        Order o = Order.asc("idCorrRutaReparto");
        Criteria cq = s.createCriteria(TbRutaReparto.class).
                add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                add(Expression.eq("idSectorComercial", idSectorComercial)).
                add(Expression.eq("flagHabilitado", Boolean.TRUE)).
                addOrder(Order.asc("idCorrRutaReparto"));
        cq.addOrder(o);
        lista = cq.list();


        return lista;
    }

    @Override
    public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbRutaReparto> lista = null;
        Criteria criteria = s.createCriteria(TbRutaReparto.class).
                add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                add(Expression.eq("flagHabilitado", true));
        lista = criteria.list();
        return lista;
    }
}
