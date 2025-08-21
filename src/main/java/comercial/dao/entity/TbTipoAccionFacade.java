package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbTipoAccion;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbTipoAccionFacade extends AbstractFacade<TbTipoAccion> implements TbTipoAccionFacadeLocal {
    
    public TbTipoAccionFacade(){
        super(TbTipoAccion.class);
    }

	@Override
	public List<TbTipoAccion> findRange(int[] range) {
		return null;
	}
}
