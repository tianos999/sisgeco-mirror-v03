package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMetas;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbMetasFacade extends AbstractFacade<TbMetas> implements TbMetasFacadeLocal {
    
    public TbMetasFacade(){
        super(TbMetas.class);
    }

	@Override
	public List<TbMetas> findRange(int[] range) {
		return null;
	}
}
