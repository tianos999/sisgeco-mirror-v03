/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbBasesEnVenta;

/**
 *
 * @author jacosta
 */
public class TbBasesEnVentaFacade extends AbstractFacade<TbBasesEnVenta> implements TbBasesEnVentaFacadeLocal {

    public TbBasesEnVentaFacade() {
        super(TbBasesEnVenta.class);
    }

	@Override
	public List<TbBasesEnVenta> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
