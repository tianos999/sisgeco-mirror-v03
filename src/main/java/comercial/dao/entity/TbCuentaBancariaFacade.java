package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbCuentaBancaria;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbCuentaBancariaFacade extends AbstractFacade<TbCuentaBancaria> implements TbCuentaBancariaFacadeLocal {
    
    public TbCuentaBancariaFacade() {
        super(TbCuentaBancaria.class);
    }

	@Override
	public List<TbCuentaBancaria> findRange(int[] range) {
		return null;
	}
 
}
