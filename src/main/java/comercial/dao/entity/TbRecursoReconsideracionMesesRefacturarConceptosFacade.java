package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbRecursoReconsideracionMesesRefacturarConceptos;

/**
 *
 * @author jacosta
 */
@Repository
public class TbRecursoReconsideracionMesesRefacturarConceptosFacade extends AbstractFacade<TbRecursoReconsideracionMesesRefacturarConceptos> implements TbRecursoReconsideracionMesesRefacturarConceptosFacadeLocal{

    public TbRecursoReconsideracionMesesRefacturarConceptosFacade() {
        super(TbRecursoReconsideracionMesesRefacturarConceptos.class);
    }

	@Override
	public List<TbRecursoReconsideracionMesesRefacturarConceptos> findRange(int[] range) {
		return null;
	}
    
}
