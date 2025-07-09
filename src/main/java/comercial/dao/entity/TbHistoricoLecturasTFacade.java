/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbHistoricoLecturas;

/**
 *
 * @author jacosta
 */
public class TbHistoricoLecturasTFacade extends AbstractFacade<TbHistoricoLecturas> implements TbHistoricoLecturasTFacadeLocal{
    
    public TbHistoricoLecturasTFacade() {
        super(TbHistoricoLecturas.class);
    }

	@Override
	public List<TbHistoricoLecturas> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
