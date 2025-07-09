/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMuestreo;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbMuestreoFacade extends AbstractFacade<TbMuestreo> implements TbMuestreoFacadeLocal{
    
    public TbMuestreoFacade(){
        super(TbMuestreo.class);
    }

	@Override
	public List<TbMuestreo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
