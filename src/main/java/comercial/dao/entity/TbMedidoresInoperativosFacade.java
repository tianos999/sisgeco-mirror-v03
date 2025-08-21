package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMedidoresInoperativos;

@Repository
public class TbMedidoresInoperativosFacade extends AbstractFacade<TbMedidoresInoperativos> implements TbMedidoresInoperativosFacadeLocal {

    public TbMedidoresInoperativosFacade() {
        super(TbMedidoresInoperativos.class);
    }

}
