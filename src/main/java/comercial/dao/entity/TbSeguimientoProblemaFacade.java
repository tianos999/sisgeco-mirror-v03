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
		return null;
	}
}
