/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao.modelo;

import java.util.List;

import org.springframework.stereotype.Service;

import comercial.entity.TbPeriodo;

/**
 *
 * @author vanessa
 */
@Service
public class TbPeriodoFacade extends AbstractFacade<TbPeriodo> implements TbPeriodoFacadeLocal {

	public TbPeriodoFacade() {
		super(TbPeriodo.class);
	}

	@Override
	public List<TbPeriodo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}

}
