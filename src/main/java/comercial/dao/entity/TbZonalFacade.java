package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbZonal;

@Repository
public class TbZonalFacade extends AbstractFacade<TbZonal> implements TbZonalFacadeLocal {

    public TbZonalFacade() {
        super( TbZonal.class );
    }

}