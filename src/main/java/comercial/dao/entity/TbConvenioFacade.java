package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbConvenio;

/**
 *
 * @author jacosta
 */
@Repository
public class TbConvenioFacade extends AbstractFacade<TbConvenio> implements TbConvenioFacadeLocal{
    
    public TbConvenioFacade(){
        super(TbConvenio.class);
    }

	@Override
	public List<TbConvenio> findRange(int[] range) {
		return null;
	}
}
