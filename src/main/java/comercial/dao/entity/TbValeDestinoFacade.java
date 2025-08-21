package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbValeDestino;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbValeDestinoFacade extends AbstractFacade<TbValeDestino> implements TbValeDestinoFacadeLocal {
    
    public TbValeDestinoFacade() {
        super(TbValeDestino.class);
    }

	@Override
	public List<TbValeDestino> findRange(int[] range) {
		return null;
	}
}
