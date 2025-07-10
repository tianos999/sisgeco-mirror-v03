/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbBancoEmpresa;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author Christian Pulache
 */
@Repository
public class TbBancoEmpresaFacade extends AbstractFacade<TbBancoEmpresa> implements TbBancoEmpresaFacadeLocal{

    public TbBancoEmpresaFacade() {
        super(TbBancoEmpresa.class);
    }    
    
}
