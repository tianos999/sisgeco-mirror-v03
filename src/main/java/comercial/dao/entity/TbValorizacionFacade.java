package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbValorizacion;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbValorizacionFacade extends AbstractFacade<TbValorizacion> implements TbValorizacionFacadeLocal{
    
    public TbValorizacionFacade(){
        super(TbValorizacion.class);
    }

	@Override
	public List<TbValorizacion> findRange(int[] range) {
		return null;
	}
}
