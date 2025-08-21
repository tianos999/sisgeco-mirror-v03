package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPredioTitular;

/**
 *
 * @author cesar
 */
@Repository
public class TbPredioTitularFacade extends AbstractFacade<TbPredioTitular> implements TbPredioTitularFacadeLocal{

    public TbPredioTitularFacade() {
        super(TbPredioTitular.class);
    }

	@Override
	public List<TbPredioTitular> findRange(int[] range) {
		return null;
	}
    
}
