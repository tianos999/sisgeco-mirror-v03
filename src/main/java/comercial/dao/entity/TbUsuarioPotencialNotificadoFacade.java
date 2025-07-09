/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialNotificado;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialNotificadoFacade extends AbstractFacade<TbUsuarioPotencialNotificado> implements TbUsuarioPotencialNotificadoFacadeLocal{
    
    public TbUsuarioPotencialNotificadoFacade() {
        super(TbUsuarioPotencialNotificado.class);
    }

	@Override
	public List<TbUsuarioPotencialNotificado> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
