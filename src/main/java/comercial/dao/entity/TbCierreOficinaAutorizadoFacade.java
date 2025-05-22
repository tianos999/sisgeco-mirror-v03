/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreOficinaAutorizado;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author pablojesus
 */
public class TbCierreOficinaAutorizadoFacade extends AbstractFacade<TbCierreOficinaAutorizado> implements TbCierreOficinaAutorizadoFacadeLocal {
    
    public TbCierreOficinaAutorizadoFacade() {
        super(TbCierreOficinaAutorizado.class);
    }

    @Override
    public TbCierreOficinaAutorizado buscarOficinaPendiente(Session s, long idOficina) {
        TbCierreOficinaAutorizado tbCierreCajeroAutorizado = (TbCierreOficinaAutorizado) s.createCriteria(TbCierreOficinaAutorizado.class).
                add(Expression.eq("idCorrOficinaRecaudacion", idOficina)).
                add(Expression.eq("flagPendiente", true)).
                setMaxResults(1).uniqueResult();
        return tbCierreCajeroAutorizado;
    }
}
