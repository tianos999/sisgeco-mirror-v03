/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDepositosComerciales;

@Repository
public class TbDepositosComercialesFacade extends AbstractFacade<TbDepositosComerciales> implements TbDepositosComercialesFacadeLocal {

   public TbDepositosComercialesFacade() {
        super(TbDepositosComerciales.class);
    }
    
}
