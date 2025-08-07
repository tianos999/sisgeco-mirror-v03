package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPeriodoEstadoDistrito;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbPeriodoEstadoDistritoFacade extends AbstractFacade<TbPeriodoEstadoDistrito> implements TbPeriodoEstadoDistritoFacadeLocal {

    public TbPeriodoEstadoDistritoFacade() {
        super(TbPeriodoEstadoDistrito.class);
    }
}
