package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDescuentoPlanilla;

/**
 *
 * @author cesar
 */
@Repository
public class TbDescuentoPlanillaFacade extends AbstractFacade<TbDescuentoPlanilla> implements TbDescuentoPlanillaFacadeLocal {

    public TbDescuentoPlanillaFacade() {
        super(TbDescuentoPlanilla.class);
    }

	@Override
	public List<TbDescuentoPlanilla> findRange(int[] range) {
		return null;
	}
}
