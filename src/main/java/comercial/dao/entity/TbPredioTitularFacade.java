/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPredioTitular;

/**
 *
 * @author cesar
 */
@Repository
public class TbPredioTitularFacade extends AbstractFacade<TbPredioTitular> implements TbPredioTitularFacadeLocal{

    public TbPredioTitularFacade() {
        super(TbPredioTitular.class);
    }

	@Override
	public List<TbPredioTitular> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}  
    
    
}
