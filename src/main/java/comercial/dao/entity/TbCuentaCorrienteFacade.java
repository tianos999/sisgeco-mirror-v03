package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbCuentaCorriente;

/**
 *
 * @author jacosta
 */
@Repository
public class TbCuentaCorrienteFacade extends AbstractFacade<TbCuentaCorriente> implements TbCuentaCorrienteFacadeLocal{

    public TbCuentaCorrienteFacade() {
        super(TbCuentaCorriente.class);
    }
    
}
