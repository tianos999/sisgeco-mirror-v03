package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDepositosComerciales;

@Repository
public class TbDepositosComercialesFacade extends AbstractFacade<TbDepositosComerciales> implements TbDepositosComercialesFacadeLocal {

   public TbDepositosComercialesFacade() {
        super(TbDepositosComerciales.class);
    }
    
}
