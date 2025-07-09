/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSustentoCambio;

@Repository
public class TbSustentoCambioFacade extends AbstractFacade<TbSustentoCambio> implements TbSustentoCambioFacadeLocal {
    
    public TbSustentoCambioFacade() {
        super(TbSustentoCambio.class);
    }

	@Override
	public List<TbSustentoCambio> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
