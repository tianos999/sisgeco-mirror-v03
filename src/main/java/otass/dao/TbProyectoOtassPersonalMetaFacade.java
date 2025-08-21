package otass.dao;

import java.util.List;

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

	@Override
	public List<TbProyectoOtassPersonalMeta> findRange(int[] range) {
		return null;
	}
}
