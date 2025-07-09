/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbValeDestino;

/**
 *
 * @author pjatoche
 */
public class TbValeDestinoFacade extends AbstractFacade<TbValeDestino> implements TbValeDestinoFacadeLocal {
    
    public TbValeDestinoFacade() {
        super(TbValeDestino.class);
    }

	@Override
	public List<TbValeDestino> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
