/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPersonalMetaDetalle;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbProyectoOtassPersonalMetaDetalleFacade extends AbstractFacade<TbProyectoOtassPersonalMetaDetalle>
		implements TbProyectoOtassPersonalMetaDetalleFacadeLocal {

	public TbProyectoOtassPersonalMetaDetalleFacade() {
		super(TbProyectoOtassPersonalMetaDetalle.class);
	}

	@Override
	public List<TbProyectoOtassPersonalMetaDetalle> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
