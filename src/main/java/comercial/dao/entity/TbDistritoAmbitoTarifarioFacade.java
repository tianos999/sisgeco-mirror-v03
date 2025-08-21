package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDistritoAmbitoTarifario;

@Repository
public class TbDistritoAmbitoTarifarioFacade extends AbstractFacade<TbDistritoAmbitoTarifario> implements TbDistritoAmbitoTarifarioFacadeLocal {

    public TbDistritoAmbitoTarifarioFacade() {
        super(TbDistritoAmbitoTarifario.class);
    }

	@Override
	public List<TbDistritoAmbitoTarifario> findRange(int[] range) {
		return null;
	}
}
