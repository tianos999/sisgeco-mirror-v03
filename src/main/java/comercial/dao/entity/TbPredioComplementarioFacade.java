/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor. 
 */

package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPredioComplementario;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbPredioComplementarioFacade extends AbstractFacade<TbPredioComplementario> implements TbPredioComplementarioFacadeLocal {
    
    public TbPredioComplementarioFacade() {
        super(TbPredioComplementario.class);
    }

	@Override
	public List<TbPredioComplementario> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}

}
