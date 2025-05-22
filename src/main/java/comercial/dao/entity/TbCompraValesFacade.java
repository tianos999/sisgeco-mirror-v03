/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCompraVales;
import comercial.helper.Parametro;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author jacosta
 */
public class TbCompraValesFacade extends AbstractFacade<TbCompraVales> implements TbCompraValesFacadeLocal {

    public TbCompraValesFacade() {
        super(TbCompraVales.class);
    }

    @Override
    public TbCompraVales buscarPorSolicitud(Session s, long numSolicitud) throws RuntimeException {
        TbCompraVales tbCompraVales = null;
        Object uniqueResult = s.createCriteria(TbCompraVales.class).add(Expression.eq("tbSolicitudServicio.numSolicitud", numSolicitud)).uniqueResult();
        if (uniqueResult != null) {
            tbCompraVales = (TbCompraVales) uniqueResult;
        }
        return tbCompraVales;
    }

    @Override
    public List<TbCompraVales> buscarPorNumInscripcionSinRecuperar(Session s, long numInscripcion) throws RuntimeException {
        List<TbCompraVales> lista;
        boolean flagRecupero = true;
        boolean flagRecuperoRecuperado = false;
        Criteria criteria = s.createCriteria(TbCompraVales.class);
        criteria.setFetchMode("tbSolicitudServicio", FetchMode.JOIN);
        criteria.add(Expression.eq("numInscripcion", BigInteger.valueOf(numInscripcion)));
        criteria.add(Expression.eq("flagRecupero", flagRecupero));
        criteria.add(Expression.eq("flagRecuperoRecuperado", flagRecuperoRecuperado));
        lista = criteria.list();
        Iterator<TbCompraVales> itVales = lista.iterator();
        while(itVales.hasNext()){
            TbCompraVales compraVale = itVales.next();
            if(Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(compraVale.getTbSolicitudServicio().getIdEstadoAtencionT())){
                itVales.remove();
            }
        }
        return lista;
    }
}
