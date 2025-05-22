/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoAccion;

/**
 *
 * @author JACOSTA
 */
public class TbTipoAccionFacade extends AbstractFacade<TbTipoAccion> implements TbTipoAccionFacadeLocal {
    
    public TbTipoAccionFacade(){
        super(TbTipoAccion.class);
    }
}
