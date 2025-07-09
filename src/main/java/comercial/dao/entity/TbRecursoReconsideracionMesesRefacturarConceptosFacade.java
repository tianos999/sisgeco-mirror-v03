/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
		// TODO Auto-generated method stub
		return null;
	}
    
}
