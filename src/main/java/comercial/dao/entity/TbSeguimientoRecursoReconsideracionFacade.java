package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSeguimientoRecursoReconsideracion;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbSeguimientoRecursoReconsideracionFacade extends AbstractFacade<TbSeguimientoRecursoReconsideracion> implements TbSeguimientoRecursoReconsideracionFacadeLocal {
    
    public TbSeguimientoRecursoReconsideracionFacade() {
        super(TbSeguimientoRecursoReconsideracion.class);
    }

	@Override
	public List<TbSeguimientoRecursoReconsideracion> findRange(int[] range) {
		return null;
	}
}
