/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCars;

/**
 *
 * @author Matrix
 */
public class TbCarsFacade extends AbstractFacade<TbCars> implements TbCarsFacadeLocal{

    public TbCarsFacade() {
        super(TbCars.class);
    }
        
}
