/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbReclamoInspeccionInterna;

/**
 *
 * @author test
 */
@Repository
public class TbReclamoInspeccionInternaFacade extends AbstractFacade<TbReclamoInspeccionInterna> implements TbReclamoInspeccionInternaFacadeLocal{
    
    public TbReclamoInspeccionInternaFacade() {
        super(TbReclamoInspeccionInterna.class);
    }
    
}