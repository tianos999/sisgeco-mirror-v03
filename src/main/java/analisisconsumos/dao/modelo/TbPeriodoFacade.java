package analisisconsumos.dao.modelo;

import java.util.List;
import org.springframework.stereotype.Repository;
import comercial.entity.TbPeriodo;

/**
 *
 * @author vanessa
 */
@Repository("TbPeriodoFacadeAnalisisConsumos")
public class TbPeriodoFacade extends AbstractFacade<TbPeriodo> implements TbPeriodoFacadeLocal {

	public TbPeriodoFacade() {
		super(TbPeriodo.class);
	}

	@Override
	public List<TbPeriodo> findRange(int[] range) {
		return null;
	}

}
