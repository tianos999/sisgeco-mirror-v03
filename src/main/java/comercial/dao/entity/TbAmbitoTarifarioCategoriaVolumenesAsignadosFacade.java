package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;

/**
 *
 * @author kelly
 */
public class TbAmbitoTarifarioCategoriaVolumenesAsignadosFacade extends AbstractFacade<TbAmbitoTarifarioCategoriaVolumenesAsignados> implements TbAmbitoTarifarioCategoriaVolumenesAsignadosFacadeLocal {
    
    public TbAmbitoTarifarioCategoriaVolumenesAsignadosFacade(){
        super(TbAmbitoTarifarioCategoriaVolumenesAsignados.class);
    }

	@Override
	public List<TbAmbitoTarifarioCategoriaVolumenesAsignados> findRange(int[] range) {
		return null;
	}
}
