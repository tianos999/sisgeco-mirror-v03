/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPadron;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbProyectoOtassPadronFacade extends AbstractFacade<TbProyectoOtassPadron>
		implements TbProyectoOtassPadronFacadeLocal {

	public TbProyectoOtassPadronFacade() {
		super(TbProyectoOtassPadron.class);
	}

	@Override
	public List<TbProyectoOtassPadron> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
