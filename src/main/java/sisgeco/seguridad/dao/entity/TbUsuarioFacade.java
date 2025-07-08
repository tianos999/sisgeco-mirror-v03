/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author cristina
 */
@Component
public class TbUsuarioFacade extends AbstractFacade<TbUsuario> implements TbUsuarioFacadeLocal {

    public TbUsuarioFacade(){
        super(TbUsuario.class);
    }
    
}

