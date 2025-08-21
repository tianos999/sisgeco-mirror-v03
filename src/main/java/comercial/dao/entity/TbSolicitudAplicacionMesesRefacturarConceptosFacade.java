package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudAplicacionMesesRefacturarConceptos;

/**
 *
 * @author jacosta
 */
@Repository
public class TbSolicitudAplicacionMesesRefacturarConceptosFacade extends AbstractFacade<TbSolicitudAplicacionMesesRefacturarConceptos> implements TbSolicitudAplicacionMesesRefacturarConceptosFacadeLocal{
    
    public TbSolicitudAplicacionMesesRefacturarConceptosFacade(){
        super(TbSolicitudAplicacionMesesRefacturarConceptos.class);
    }

	@Override
	public List<TbSolicitudAplicacionMesesRefacturarConceptos> findRange(int[] range) {
		return null;
	}
    
}
