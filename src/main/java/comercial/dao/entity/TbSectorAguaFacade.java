/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

public class TbSectorAguaFacade extends AbstractFacade<TbSectorAgua> implements TbSectorAguaFacadeLocal {

    public TbSectorAguaFacade() {
        super(TbSectorAgua.class);
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        lista = s.createCriteria(TbSectorAgua.class).add(Expression.eq("tbSectorAguaPK.idProvincia", idProvincia)).add(Expression.eq("tbSectorAguaPK.idDistrito", idDistrito)).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        lista = s.createCriteria(TbSectorAgua.class).add(Expression.eq("tbSectorAguaPK.idProvincia", idProvincia)).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        lista = s.createCriteria(TbSectorAgua.class).setFetchMode("tbDistrito", FetchMode.JOIN).list();
        return lista;
    }

    @Override
    public TbSectorAgua buscarSectorAgua(Session s, int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException {
        TbSectorAgua tbSectorAgua = null;
        tbSectorAgua = (TbSectorAgua) s.createCriteria(TbSectorAgua.class).add(Expression.eq("tbSectorAguaPK.idProvincia", idProvincia)).add(Expression.eq("tbSectorAguaPK.idDistrito", idDistrito)).add(Expression.eq("tbSectorAguaPK.numSectorAgua", numSectorAgua)).setFetchMode("tbDistrito", FetchMode.JOIN).uniqueResult();
        return tbSectorAgua;
    }
    
    @Override
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        Map condiciones = new HashMap();
        condiciones.put("tbSectorCalidadAgua", new TbSectorCalidadAgua(idSectorCalidadAgua));
        lista = s.createCriteria(TbSectorAgua.class).add(Restrictions.allEq(condiciones)).addOrder(Order.asc("tbSectorAguaPK.numSectorAgua")).list();
        return lista;
    }
    
}
