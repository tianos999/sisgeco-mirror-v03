package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPadronDetalle;

/**
 *
 * @author USUARIO
 */

@Repository
public class TbProyectoOtassPadronDetalleFacade extends AbstractFacade<TbProyectoOtassPadronDetalle>
		implements TbProyectoOtassPadronDetalleFacadeLocal {

	public TbProyectoOtassPadronDetalleFacade() {
		super(TbProyectoOtassPadronDetalle.class);
	}

	@Override
	public List<TbProyectoOtassPadronDetalle> findRange(int[] range) {
		return null;
	}
}
