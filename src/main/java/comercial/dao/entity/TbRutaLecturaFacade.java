/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaLectura;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author cesar
 */
public class TbRutaLecturaFacade extends AbstractFacade<TbRutaLectura> implements TbRutaLecturaFacadeLocal {

    public TbRutaLecturaFacade() {
        super(TbRutaLectura.class);
    }

    @Override
    public List<TbRutaLectura> buscaRutasLectura(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbRutaLectura> lista = null;
        Criteria criteria = null;
        if (idProvincia != 0) {
            criteria = s.createCriteria(TbRutaLectura.class).
                    add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                    add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                    addOrder(Order.asc("numCorrRutaLectura"));
        } else {
            criteria = s.createCriteria(TbRutaLectura.class).addOrder(Order.asc("numCorrRutaLectura"));
        }

        lista = criteria.list();
        return lista;

    }

    @Override
    public List<TbRutaLectura> buscaRutasLectura(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        List<TbRutaLectura> lista = null;


        Order o = Order.asc("numCorrRutaLectura");
        Criteria cq = s.createCriteria(TbRutaLectura.class);
        cq = cq.add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia));
        cq = cq.add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito));
        cq = cq.add(Expression.eq("flagHabilitado", true));
        if (idSectorComercial != -1) {
            cq = cq.add(Expression.eq("idSectorComercial", idSectorComercial));
        }

        cq.addOrder(o);
        lista = cq.list();

        return lista;
    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia, Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
        List<TbRutaLectura> lista = null;
        Criteria criteria = s.createCriteria(TbRutaLectura.class).
                add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                add(Restrictions.between("numCorrRutaLectura", idCorrRutaIni, idCorrRutaFin));
        lista = criteria.list();
        return lista;

    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaHabilitadas(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbRutaLectura> lista = null;
        Criteria criteria = null;
        criteria = s.createCriteria(TbRutaLectura.class).
                add(Expression.eq("tbDistrito.tbDistritoPK.idProvincia", idProvincia)).
                add(Expression.eq("tbDistrito.tbDistritoPK.idDistrito", idDistrito)).
                add(Expression.eq("flagHabilitado", true));
        lista = criteria.list();
        return lista;
    }
}
