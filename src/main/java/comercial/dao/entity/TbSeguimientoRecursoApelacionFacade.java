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
		return null;
	}
}
