package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbCars;

/**
 *
 * @author Matrix
 */
@Repository
public class TbCarsFacade extends AbstractFacade<TbCars> implements TbCarsFacadeLocal{

    public TbCarsFacade() {
        super(TbCars.class);
    }

	@Override
	public List<TbCars> findRange(int[] range) {
		return null;
	}
}
