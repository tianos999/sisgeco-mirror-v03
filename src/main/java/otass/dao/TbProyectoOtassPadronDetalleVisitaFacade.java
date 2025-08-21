package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassPadronDetalleVisita;

/**
 *
 * @author USUARIO
 */

@Repository
public class TbProyectoOtassPadronDetalleVisitaFacade extends AbstractFacade<TbProyectoOtassPadronDetalleVisita>
		implements TbProyectoOtassPadronDetalleVisitaFacadeLocal {

	public TbProyectoOtassPadronDetalleVisitaFacade() {
		super(TbProyectoOtassPadronDetalleVisita.class);
	}

	@Override
	public List<TbProyectoOtassPadronDetalleVisita> findRange(int[] range) {
		return null;
	}
}
