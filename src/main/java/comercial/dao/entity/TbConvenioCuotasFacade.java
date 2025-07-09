/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioCuotas;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbConvenioCuotasFacade extends AbstractFacade<TbConvenioCuotas> implements TbConvenioCuotasFacadeLocal {

    public TbConvenioCuotasFacade() {
        super(TbConvenioCuotas.class);
    }

    @Override
    public int countByTbConvenio(Session s, long idCorrConvenio) {
        int count = 0;
        
        String hql = """
			SELECT COUNT(*) 
			FROM TbConvenioCuotas tcc 
			WHERE tcc.tbConvenio.idCorrConvenios = :tbConvenio.idCorrConvenios 
			AND tcc.flagCuotaInicial = :flagCuotaInicial""";
        
        Query criteria = s.createQuery(hql, TbConvenioCuotas.class);
        criteria.setParameter("tbConvenio.idCorrConvenios", idCorrConvenio);
        criteria.setParameter("flagCuotaInicial", false);
        //criteria.setProjection(Projections.rowCount()); // TODO JAFETH
        
        count = ((Long) (criteria.list().get(0))).intValue();
        
        return count;
    }
    
    @Override
    public TbConvenioCuotas getCuotaConvenioXNumCuotaAndIdConvenio(Session s, Integer numCuota, Long idCorrConvenio) {
        
        String hql = """
			FROM TbConvenioCuotas tcc 
			WHERE tcc.numCuota = :tbConvenioCuotasPK.numCuota 
    		AND tcc.idCorrConvenios = :tbConvenioCuotasPK.idCorrConvenios
			""";
    	
    	Query q = s.createQuery(hql, TbConvenioCuotas.class)
            	.setParameter("tbConvenioCuotasPK.numCuota", numCuota)
				.setParameter("tbConvenioCuotasPK.idCorrConvenios", idCorrConvenio);
    	
    	return (TbConvenioCuotas) q.uniqueResult();
    }

	@Override
	public List<TbConvenioCuotas> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
