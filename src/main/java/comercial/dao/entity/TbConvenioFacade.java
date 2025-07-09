/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbConvenio;

/**
 *
 * @author jacosta
 */
@Repository
public class TbConvenioFacade extends AbstractFacade<TbConvenio> implements TbConvenioFacadeLocal{
    
    public TbConvenioFacade(){
        super(TbConvenio.class);
    }

	@Override
	public List<TbConvenio> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
