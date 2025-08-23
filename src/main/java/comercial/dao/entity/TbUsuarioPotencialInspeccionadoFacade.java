package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialInspeccionado;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialInspeccionadoFacade extends AbstractFacade<TbUsuarioPotencialInspeccionado> implements TbUsuarioPotencialInspeccionadoFacadeLocal{
    public TbUsuarioPotencialInspeccionadoFacade() {
        super(TbUsuarioPotencialInspeccionado.class);
    }

	@Override
	public List<TbUsuarioPotencialInspeccionado> findRange(int[] range) {
		return null;
	}
}
