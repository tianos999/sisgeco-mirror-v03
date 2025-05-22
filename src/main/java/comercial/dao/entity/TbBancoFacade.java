/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbBanco;

/**
 *
 * @author USUARIO
 */

public class TbBancoFacade extends AbstractFacade<TbBanco> implements TbBancoFacadeLocal {
    
    public TbBancoFacade() {
        super(TbBanco.class);
    }    
}
