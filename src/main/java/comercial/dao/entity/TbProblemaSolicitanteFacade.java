package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProblemaSolicitante;

/**
 *
 * @author pk
 */
@Repository
public class TbProblemaSolicitanteFacade extends AbstractFacade<TbProblemaSolicitante> implements TbProblemaSolicitanteFacadeLocal{

    public TbProblemaSolicitanteFacade() {
        super(TbProblemaSolicitante.class);
    }

	@Override
	public List<TbProblemaSolicitante> findRange(int[] range) {
		return null;
	}
    
}

