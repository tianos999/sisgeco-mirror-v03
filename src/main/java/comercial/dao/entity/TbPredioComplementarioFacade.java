package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPredioComplementario;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbPredioComplementarioFacade extends AbstractFacade<TbPredioComplementario> implements TbPredioComplementarioFacadeLocal {
    
    public TbPredioComplementarioFacade() {
        super(TbPredioComplementario.class);
    }

	@Override
	public List<TbPredioComplementario> findRange(int[] range) {
		return null;
	}

}
