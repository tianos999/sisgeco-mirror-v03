package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo;

/**
 *
 * @author kelly
 */
@Repository
public class TbAmbitoTarifarioCategoriaVolumenMinimoFacade extends AbstractFacade<TbAmbitoTarifarioCategoriaVolumenMinimo> implements TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal {

    public TbAmbitoTarifarioCategoriaVolumenMinimoFacade() {
        super(TbAmbitoTarifarioCategoriaVolumenMinimo.class);
    }

	@Override
	public List<TbAmbitoTarifarioCategoriaVolumenMinimo> findRange(int[] range) {
		return null;
	}
}
