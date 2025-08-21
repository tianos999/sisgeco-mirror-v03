package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPrecinto;

@Repository
public class TbPrecintoFacade extends AbstractFacade<TbPrecinto> implements TbPrecintoFacadeLocal {

    public TbPrecintoFacade() {
        super(TbPrecinto.class);
    }
}
