package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAmbitoTarifarioCategoria;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbAmbitoTarifarioCategoriaFacade extends AbstractFacade<TbAmbitoTarifarioCategoria> implements TbAmbitoTarifarioCategoriaFacadeLocal {

    public TbAmbitoTarifarioCategoriaFacade() {
        super(TbAmbitoTarifarioCategoria.class);
    }

	@Override
	public List<TbAmbitoTarifarioCategoria> findRange(int[] range) {
		return null;
	}
}
