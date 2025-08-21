package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbTablaTipo;

@Repository
public class TbTablaTipoFacade extends AbstractFacade<TbTablaTipo> implements TbTablaTipoFacadeLocal {

    public TbTablaTipoFacade() {
        super(TbTablaTipo.class);
    }
}
