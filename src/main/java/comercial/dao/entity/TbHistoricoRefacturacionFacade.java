package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoRefacturacion;

/**
 *
 * @author jacostap
 */
@Repository
public class TbHistoricoRefacturacionFacade extends AbstractFacade<TbHistoricoRefacturacion> implements TbHistoricoRefacturacionFacadeLocal{
    public TbHistoricoRefacturacionFacade(){
        super(TbHistoricoRefacturacion.class);
    }

	@Override
	public List<TbHistoricoRefacturacion> findRange(int[] range) {
		return null;
	}
}
