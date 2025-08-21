package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbComportamientoComercial;

/**
 *
 * @author cesar
 */
@Repository
public class TbComportamientoComercialFacade extends AbstractFacade<TbComportamientoComercial> implements TbComportamientoComercialFacadeLocal {

    public TbComportamientoComercialFacade() {
        super(TbComportamientoComercial.class);
    }
}
