/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajeroAutorizado;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author pablojesus
 */
public class TbCierreCajeroAutorizadoFacade extends AbstractFacade<TbCierreCajeroAutorizado> implements TbCierreCajeroAutorizadoFacadeLocal {

    public TbCierreCajeroAutorizadoFacade() {
        super(TbCierreCajeroAutorizado.class);
    }

    @Override
    public TbCierreCajeroAutorizado buscarRecaudadorPendiente(Session s, String dniRecaudador) throws RuntimeException {
        //DEBE VERIFICARSE LA AUTORIZACION DE CIERRE PARA QUE OFICINA FUE AUTORIZADA.
        TbCierreCajeroAutorizado tbCierreCajeroAutorizado = (TbCierreCajeroAutorizado) s.createCriteria(TbCierreCajeroAutorizado.class).
                add(Expression.eq("dniRecaudador", dniRecaudador)).
                add(Expression.eq("flagPendiente", true)).
                setMaxResults(1).uniqueResult();
        return tbCierreCajeroAutorizado;
    }
}
