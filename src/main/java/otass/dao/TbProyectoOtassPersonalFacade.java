package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPersonal;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbProyectoOtassPersonalFacade extends AbstractFacade<TbProyectoOtassPersonal>
		implements TbProyectoOtassPersonalFacadeLocal {

	public TbProyectoOtassPersonalFacade() {
		super(TbProyectoOtassPersonal.class);
	}

	@Override
	public List<TbProyectoOtassPersonal> findRange(int[] range) {
		return null;
	}
}
