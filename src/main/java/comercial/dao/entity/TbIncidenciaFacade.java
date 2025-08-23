package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbIncidencia;

/**
 *
 * @author aandres
 */
@Repository
public class TbIncidenciaFacade extends AbstractFacade<TbIncidencia> implements TbIncidenciaFacadeLocal {

    public TbIncidenciaFacade() {
        super(TbIncidencia.class);
    }

	@Override
	public List<TbIncidencia> findRange(int[] range) {
		return null;
	}
}
