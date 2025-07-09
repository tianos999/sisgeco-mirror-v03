/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialInspeccionado;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialInspeccionadoFacade extends AbstractFacade<TbUsuarioPotencialInspeccionado> implements TbUsuarioPotencialInspeccionadoFacadeLocal{
    public TbUsuarioPotencialInspeccionadoFacade() {
        super(TbUsuarioPotencialInspeccionado.class);
    }

	@Override
	public List<TbUsuarioPotencialInspeccionado> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
