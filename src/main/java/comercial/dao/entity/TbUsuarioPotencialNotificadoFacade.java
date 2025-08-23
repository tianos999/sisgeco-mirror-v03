package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUsuarioPotencialNotificado;

/**
 *
 * @author jacos
 */
@Repository
public class TbUsuarioPotencialNotificadoFacade extends AbstractFacade<TbUsuarioPotencialNotificado> implements TbUsuarioPotencialNotificadoFacadeLocal{
    
    public TbUsuarioPotencialNotificadoFacade() {
        super(TbUsuarioPotencialNotificado.class);
    }

	@Override
	public List<TbUsuarioPotencialNotificado> findRange(int[] range) {
		return null;
	}
}
