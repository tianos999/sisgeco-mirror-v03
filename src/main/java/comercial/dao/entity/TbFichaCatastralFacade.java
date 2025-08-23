package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbFichaCatastral;

/**
 *
 * @author root
 */
@Repository
public class TbFichaCatastralFacade extends AbstractFacade<TbFichaCatastral> implements TbFichaCatastralFacadeLocal{

    public TbFichaCatastralFacade() {
        super(TbFichaCatastral.class);
    }    
    
}
