/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
