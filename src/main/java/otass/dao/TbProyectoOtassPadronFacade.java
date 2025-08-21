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
		return null;
	}
}
