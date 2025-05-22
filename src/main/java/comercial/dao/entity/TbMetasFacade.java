/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMetas;

/**
 *
 * @author JACOSTA
 */
public class TbMetasFacade extends AbstractFacade<TbMetas> implements TbMetasFacadeLocal {
    
    public TbMetasFacade(){
        super(TbMetas.class);
    }
}
