package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMovimientoMedidor;

@Repository
public class TbMovimientoMedidorFacade extends AbstractFacade<TbMovimientoMedidor> implements TbMovimientoMedidorFacadeLocal {

    public TbMovimientoMedidorFacade() {
        super(TbMovimientoMedidor.class);
    }
}
