package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProgramaMantenimientoObrasActividades;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbProgramaMantenimientoObrasActividadesFacade extends AbstractFacade<TbProgramaMantenimientoObrasActividades> implements TbProgramaMantenimientoObrasActividadesFacadeLocal{
    
    public TbProgramaMantenimientoObrasActividadesFacade() {
        super(TbProgramaMantenimientoObrasActividades.class);
    }

	@Override
	public List<TbProgramaMantenimientoObrasActividades> findRange(int[] range) {
		return null;
	}
}
