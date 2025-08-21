package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbValeGuiaRemision;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbValeGuiaRemisionFacade extends AbstractFacade<TbValeGuiaRemision> implements TbValeGuiaRemisionFacadeLocal {
    
    public TbValeGuiaRemisionFacade() {
        super(TbValeGuiaRemision.class);
    }
}
