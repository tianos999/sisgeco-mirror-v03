package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAccion;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbAccionFacade extends AbstractFacade<TbAccion> implements TbAccionFacadeLocal {

    public TbAccionFacade() {
        super(TbAccion.class);
    }

	@Override
	public List<TbAccion> findRange(int[] range) {
		return null;
	}
    
}