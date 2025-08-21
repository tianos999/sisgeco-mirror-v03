package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbReclamoMesesRefacturarConceptos;

/**
 *
 * @author jacosta
 */
@Repository
public class TbReclamoMesesRefacturarConceptosFacade extends AbstractFacade<TbReclamoMesesRefacturarConceptos> implements TbReclamoMesesRefacturarConceptosFacadeLocal{
    
    public TbReclamoMesesRefacturarConceptosFacade(){
        super(TbReclamoMesesRefacturarConceptos.class);
    }

	@Override
	public List<TbReclamoMesesRefacturarConceptos> findRange(int[] range) {
		return null;
	}
}
