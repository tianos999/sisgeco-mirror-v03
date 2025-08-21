package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAmbitoTarifario;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbAmbitoTarifarioFacade extends AbstractFacade<TbAmbitoTarifario> implements TbAmbitoTarifarioFacadeLocal {

    public TbAmbitoTarifarioFacade() {
        super(TbAmbitoTarifario.class);
    }

	@Override
	public List<TbAmbitoTarifario> findRange(int[] range) {
		return null;
	}
}
