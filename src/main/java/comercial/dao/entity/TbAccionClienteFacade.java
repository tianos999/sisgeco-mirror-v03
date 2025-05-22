/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAccionCliente;

/**
 *
 * @author jacosta
 */
public class TbAccionClienteFacade extends AbstractFacade<TbAccionCliente> implements TbAccionClienteFacadeLocal{

    public TbAccionClienteFacade() {
        super(TbAccionCliente.class);
    }
    
}
