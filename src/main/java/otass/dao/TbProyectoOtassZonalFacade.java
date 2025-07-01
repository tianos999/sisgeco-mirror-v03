/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassZonal;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbProyectoOtassZonalFacade extends AbstractFacade<TbProyectoOtassZonal>
		implements TbProyectoOtassZonalFacadeLocal {

	public TbProyectoOtassZonalFacade() {
		super(TbProyectoOtassZonal.class);
	}
}
