/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbParametros;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author pablojesus
 */
public class TbParametrosFacade extends AbstractFacade<TbParametros> implements TbParametrosFacadeLocal {

    public TbParametrosFacade() {
        super(TbParametros.class);
    }

    @Override
    public TbParametros buscarParametro(Session s,String id) throws Exception {
        TbParametros obj = null;
        try {
            
            Criteria add = s.createCriteria(TbParametros.class).add(Expression.eq("idParametro", id));
            obj = (TbParametros) add.uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return obj;
    }
}
