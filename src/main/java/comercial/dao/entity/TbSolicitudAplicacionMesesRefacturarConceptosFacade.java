/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbSolicitudAplicacionMesesRefacturarConceptos;

/**
 *
 * @author jacosta
 */
public class TbSolicitudAplicacionMesesRefacturarConceptosFacade extends AbstractFacade<TbSolicitudAplicacionMesesRefacturarConceptos> implements TbSolicitudAplicacionMesesRefacturarConceptosFacadeLocal{
    
    public TbSolicitudAplicacionMesesRefacturarConceptosFacade(){
        super(TbSolicitudAplicacionMesesRefacturarConceptos.class);
    }

	@Override
	public List<TbSolicitudAplicacionMesesRefacturarConceptos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
