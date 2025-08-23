package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialUnd;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialUndFacade extends AbstractFacade<TbUsuarioPotencialUnd> implements TbUsuarioPotencialUndFacadeLocal{

    public TbUsuarioPotencialUndFacade() {
        super(TbUsuarioPotencialUnd.class);
    }

	@Override
	public List<TbUsuarioPotencialUnd> findRange(int[] range) {
		return null;
	}
    
}
