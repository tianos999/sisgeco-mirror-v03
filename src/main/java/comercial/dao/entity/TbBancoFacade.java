package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbBanco;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbBancoFacade extends AbstractFacade<TbBanco> implements TbBancoFacadeLocal {
    
    public TbBancoFacade() {
        super(TbBanco.class);
    }

	@Override
	public List<TbBanco> findRange(int[] range) {
		return null;
	}    
}
