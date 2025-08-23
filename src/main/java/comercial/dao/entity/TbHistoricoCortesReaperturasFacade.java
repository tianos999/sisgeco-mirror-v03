package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoCortesReaperturas;

/**
 *
 * @author jacostap
 */
@Repository
public class TbHistoricoCortesReaperturasFacade extends AbstractFacade<TbHistoricoCortesReaperturas> implements TbHistoricoCortesReaperturasFacadeLocal{

    public TbHistoricoCortesReaperturasFacade() {
        super(TbHistoricoCortesReaperturas.class);
    }

	@Override
	public List<TbHistoricoCortesReaperturas> findRange(int[] range) {
		return null;
	}
    
}
