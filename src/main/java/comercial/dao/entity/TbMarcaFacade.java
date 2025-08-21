package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMarca;

@Repository
public class TbMarcaFacade extends AbstractFacade<TbMarca> implements TbMarcaFacadeLocal {

    public TbMarcaFacade() {
        super(TbMarca.class);
    }
}
