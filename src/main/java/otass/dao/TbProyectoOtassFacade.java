package otass.dao;

import java.util.List;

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

	@Override
	public List<TbProyectoOtass> findRange(int[] range) {
		return null;
	}
}
