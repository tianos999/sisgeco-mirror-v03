/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOrdenTrabajo;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbOrdenTrabajoFacade extends AbstractFacade<TbOrdenTrabajo> implements TbOrdenTrabajoFacadeLocal {

    public TbOrdenTrabajoFacade() {
        super(TbOrdenTrabajo.class);
    }

    @Override
    public TbOrdenTrabajo findByProblema(Session s, long idCorrProblema) {
        TbOrdenTrabajo tbOrdenTrabajo = null;
        Object uniqueResult = s.createQuery("SELECT t FROM TbOrdenTrabajo t WHERE t.tbProblema.idCorrTbProblemas = :idCorrTbProblemas").setParameter("idCorrTbProblemas", idCorrProblema).uniqueResult();
        if (uniqueResult != null) {
            tbOrdenTrabajo = (TbOrdenTrabajo) uniqueResult;
        }
        return tbOrdenTrabajo;
    }

	@Override
	public List<TbOrdenTrabajo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
