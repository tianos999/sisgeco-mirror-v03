/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author cristina
 */
public class TbUsuarioFacade extends AbstractFacade<TbUsuario> implements TbUsuarioFacadeLocal {

    public TbUsuarioFacade(){
        super(TbUsuario.class);
    }
    
}

