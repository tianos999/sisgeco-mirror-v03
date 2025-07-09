/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSeguimientoProblema;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbSeguimientoProblemaFacade extends AbstractFacade<TbSeguimientoProblema> implements TbSeguimientoProblemaFacadeLocal {

    public TbSeguimientoProblemaFacade() {
        super(TbSeguimientoProblema.class);
    }

	@Override
	public List<TbSeguimientoProblema> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
