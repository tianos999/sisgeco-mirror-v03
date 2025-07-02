/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtass;

/**
 *
 * @author USUARIO
 */

@Repository
public class TbProyectoOtassFacade extends AbstractFacade<TbProyectoOtass> implements TbProyectoOtassFacadeLocal {

	public TbProyectoOtassFacade() {
		super(TbProyectoOtass.class);
	}
}
