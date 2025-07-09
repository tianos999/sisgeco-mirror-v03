/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbCuentaBancaria;

/**
 *
 * @author USUARIO
 */

public class TbCuentaBancariaFacade extends AbstractFacade<TbCuentaBancaria> implements TbCuentaBancariaFacadeLocal {
    
    public TbCuentaBancariaFacade() {
        super(TbCuentaBancaria.class);
    }

	@Override
	public List<TbCuentaBancaria> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
 
}
