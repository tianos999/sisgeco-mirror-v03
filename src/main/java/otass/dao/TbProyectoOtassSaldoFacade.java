package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassSaldo;

@Repository
public class TbProyectoOtassSaldoFacade extends AbstractFacade<TbProyectoOtassSaldo>
		implements TbProyectoOtassSaldoFacadeLocal {

	public TbProyectoOtassSaldoFacade() {
		super(TbProyectoOtassSaldo.class);
	}

	@Override
	public List<TbProyectoOtassSaldo> findRange(int[] range) {
		return null;
	}
}