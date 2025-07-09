/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialUnd;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialUndFacade extends AbstractFacade<TbUsuarioPotencialUnd> implements TbUsuarioPotencialUndFacadeLocal{

    public TbUsuarioPotencialUndFacade() {
        super(TbUsuarioPotencialUnd.class);
    }

	@Override
	public List<TbUsuarioPotencialUnd> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
