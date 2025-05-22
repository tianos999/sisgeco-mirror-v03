/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbBancoEmpresa;

/**
 *
 * @author Christian Pulache
 */
public class TbBancoEmpresaFacade extends AbstractFacade<TbBancoEmpresa> implements TbBancoEmpresaFacadeLocal{

    public TbBancoEmpresaFacade() {
        super(TbBancoEmpresa.class);
    }    
    
}
