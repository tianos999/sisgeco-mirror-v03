/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbProblemaSolicitante;

/**
 *
 * @author pk
 */

public class TbProblemaSolicitanteFacade extends AbstractFacade<TbProblemaSolicitante> implements TbProblemaSolicitanteFacadeLocal{

    public TbProblemaSolicitanteFacade() {
        super(TbProblemaSolicitante.class);
    }

	@Override
	public List<TbProblemaSolicitante> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}

