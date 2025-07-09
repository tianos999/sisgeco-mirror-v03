/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbSeguimientoRecursoReconsideracion;

/**
 *
 * @author pjatoche
 */
public class TbSeguimientoRecursoReconsideracionFacade extends AbstractFacade<TbSeguimientoRecursoReconsideracion> implements TbSeguimientoRecursoReconsideracionFacadeLocal {
    
    public TbSeguimientoRecursoReconsideracionFacade() {
        super(TbSeguimientoRecursoReconsideracion.class);
    }

	@Override
	public List<TbSeguimientoRecursoReconsideracion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
