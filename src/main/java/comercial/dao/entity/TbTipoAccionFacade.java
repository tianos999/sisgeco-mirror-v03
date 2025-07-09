/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbTipoAccion;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbTipoAccionFacade extends AbstractFacade<TbTipoAccion> implements TbTipoAccionFacadeLocal {
    
    public TbTipoAccionFacade(){
        super(TbTipoAccion.class);
    }

	@Override
	public List<TbTipoAccion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
