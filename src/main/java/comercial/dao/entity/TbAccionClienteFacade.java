/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAccionCliente;

/**
 *
 * @author jacosta
 */
@Repository
public class TbAccionClienteFacade extends AbstractFacade<TbAccionCliente> implements TbAccionClienteFacadeLocal{

    public TbAccionClienteFacade() {
        super(TbAccionCliente.class);
    }

	@Override
	public List<TbAccionCliente> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
