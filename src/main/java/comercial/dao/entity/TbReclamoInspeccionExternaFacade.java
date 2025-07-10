/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbReclamoInspeccionExterna;

/**
 *
 * @author test
 */
@Repository
public class TbReclamoInspeccionExternaFacade extends AbstractFacade<TbReclamoInspeccionExterna> implements TbReclamoInspeccionExternaFacadeLocal{
    //no usado
    public TbReclamoInspeccionExternaFacade() {
        super(TbReclamoInspeccionExterna.class);
    }
    
}
