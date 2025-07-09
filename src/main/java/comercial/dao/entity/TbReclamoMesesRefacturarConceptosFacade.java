/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
		// TODO Auto-generated method stub
		return null;
	}
}
