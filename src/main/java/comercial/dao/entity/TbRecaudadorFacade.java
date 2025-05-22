/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecaudador;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pablojesus
 */
public class TbRecaudadorFacade extends AbstractFacade<TbRecaudador> implements TbRecaudadorFacadeLocal {

    public TbRecaudadorFacade() {
        super(TbRecaudador.class);
    }

    @Override
    public TbRecaudador buscar(Session s, String dniRecaudador) throws RuntimeException {
        TbRecaudador tbRecaudador = null;
        Object uniqueResult = s.createCriteria(TbRecaudador.class).add(Restrictions.eq("tbRecaudadorPK.dniRecaudador", dniRecaudador)).uniqueResult();
        if (uniqueResult != null) {
            tbRecaudador = (TbRecaudador) uniqueResult;
        }
        return tbRecaudador;
    }
}
