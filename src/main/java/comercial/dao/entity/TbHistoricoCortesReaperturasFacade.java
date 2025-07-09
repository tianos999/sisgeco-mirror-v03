/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoCortesReaperturas;

/**
 *
 * @author jacostap
 */
@Repository
public class TbHistoricoCortesReaperturasFacade extends AbstractFacade<TbHistoricoCortesReaperturas> implements TbHistoricoCortesReaperturasFacadeLocal{

    public TbHistoricoCortesReaperturasFacade() {
        super(TbHistoricoCortesReaperturas.class);
    }

	@Override
	public List<TbHistoricoCortesReaperturas> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
