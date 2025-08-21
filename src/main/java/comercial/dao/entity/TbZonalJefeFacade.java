package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbZonalJefe;

/**
 *
 * @author test
 */
@Repository
public class TbZonalJefeFacade extends AbstractFacade<TbZonalJefe> implements TbZonalJefeFacadeLocal{        
    
    public TbZonalJefeFacade(){
        super(TbZonalJefe.class);
    }
}
