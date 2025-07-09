/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbChoferCisterna;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbChoferCisternaFacade extends AbstractFacade<TbChoferCisterna> implements TbChoferCisternaFacadeLocal {
    
    public TbChoferCisternaFacade() {
        super(TbChoferCisterna.class);
    }
    
    @Override
    public List<TbChoferCisterna> findAll(Session s) {
    	
    	String hql = """
				FROM TbChoferCisterna 
				WHERE flagVigente = :flagVigente
				ORDER BY apellidoPaterno, apellidoMaterno, nombreChofer""";
    	
        return s.createQuery(hql, TbChoferCisterna.class).list();
    }

	@Override
	public List<TbChoferCisterna> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}