package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbBasesEnVenta;

/**
 *
 * @author jacosta
 */
@Repository
public class TbBasesEnVentaFacade extends AbstractFacade<TbBasesEnVenta> implements TbBasesEnVentaFacadeLocal {

    public TbBasesEnVentaFacade() {
        super(TbBasesEnVenta.class);
    }

	@Override
	public List<TbBasesEnVenta> findRange(int[] range) {
		return null;
	}
}
