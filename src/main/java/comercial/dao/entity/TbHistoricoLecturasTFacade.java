package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoLecturas;

/**
 *
 * @author jacosta
 */
@Repository
public class TbHistoricoLecturasTFacade extends AbstractFacade<TbHistoricoLecturas> implements TbHistoricoLecturasTFacadeLocal{
    
    public TbHistoricoLecturasTFacade() {
        super(TbHistoricoLecturas.class);
    }

	@Override
	public List<TbHistoricoLecturas> findRange(int[] range) {
		return null;
	}
}
