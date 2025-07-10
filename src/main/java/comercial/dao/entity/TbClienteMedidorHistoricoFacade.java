/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
