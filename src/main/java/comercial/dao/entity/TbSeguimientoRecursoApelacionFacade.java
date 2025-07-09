/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSeguimientoRecursoApelacion;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbSeguimientoRecursoApelacionFacade extends AbstractFacade<TbSeguimientoRecursoApelacion> implements TbSeguimientoRecursoApelacionFacadeLocal {
    
    public TbSeguimientoRecursoApelacionFacade() {
        super(TbSeguimientoRecursoApelacion.class);
    }

	@Override
	public List<TbSeguimientoRecursoApelacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
