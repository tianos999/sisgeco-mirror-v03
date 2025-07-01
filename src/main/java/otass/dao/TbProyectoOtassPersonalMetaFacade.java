/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPersonalMeta;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbProyectoOtassPersonalMetaFacade extends AbstractFacade<TbProyectoOtassPersonalMeta>
		implements TbProyectoOtassPersonalMetaFacadeLocal {

	public TbProyectoOtassPersonalMetaFacade() {
		super(TbProyectoOtassPersonalMeta.class);
	}
}
