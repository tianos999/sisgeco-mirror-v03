/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoLecturas;

/**
 *
 * @author jacosta
 */
@Repository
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
