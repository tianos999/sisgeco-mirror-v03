/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbRoles;


/**
 *
 * @author cristina
 */
@Component
public class TbRolesFacade extends AbstractFacade<TbRoles> implements TbRolesFacadeLocal {

    public TbRolesFacade() {
        super(TbRoles.class);
    }

  
}
