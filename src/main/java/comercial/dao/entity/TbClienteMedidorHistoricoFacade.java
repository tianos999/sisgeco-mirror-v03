package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbClienteMedidorHistorico;

/**
 *
 * @author jacosta
 */
@Repository
public class TbClienteMedidorHistoricoFacade extends AbstractFacade<TbClienteMedidorHistorico> implements TbClienteMedidorHistoricoFacadeLocal{

    public TbClienteMedidorHistoricoFacade() {
        super(TbClienteMedidorHistorico.class);
    }
    
}
