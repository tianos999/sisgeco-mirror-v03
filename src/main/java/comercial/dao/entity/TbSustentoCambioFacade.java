package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSustentoCambio;

@Repository
public class TbSustentoCambioFacade extends AbstractFacade<TbSustentoCambio> implements TbSustentoCambioFacadeLocal {
    
    public TbSustentoCambioFacade() {
        super(TbSustentoCambio.class);
    }

	@Override
	public List<TbSustentoCambio> findRange(int[] range) {
		return null;
	}
    
}
