/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioCuotas;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author jacosta
 */
public class TbConvenioCuotasFacade extends AbstractFacade<TbConvenioCuotas> implements TbConvenioCuotasFacadeLocal {

    public TbConvenioCuotasFacade() {
        super(TbConvenioCuotas.class);
    }

    @Override
    public int countByTbConvenio(Session s, long idCorrConvenio) {
        int count = 0;
        Criteria criteria = s.createCriteria(TbConvenioCuotas.class);
        criteria.add(Expression.eq("tbConvenio.idCorrConvenios", idCorrConvenio)).add(Expression.eq("flagCuotaInicial", false));
        criteria.setProjection(Projections.rowCount());
        count = ((Long)(criteria.list().get(0))).intValue();
        return count;
    }
    
    @Override
    public TbConvenioCuotas getCuotaConvenioXNumCuotaAndIdConvenio(Session s, Integer numCuota, Long idCorrConvenio){
        return 
            (TbConvenioCuotas)s.createCriteria(TbConvenioCuotas.class)
                        .add(Restrictions.eq("tbConvenioCuotasPK.numCuota", numCuota))
                        .add(Restrictions.eq("tbConvenioCuotasPK.idCorrConvenios", idCorrConvenio)).uniqueResult();
    }
}
