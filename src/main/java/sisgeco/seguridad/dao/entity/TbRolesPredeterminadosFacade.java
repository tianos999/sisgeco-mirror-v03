/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbRolesPredeterminados;

/**
 *
 * @author cristina
 */
@Component
public class TbRolesPredeterminadosFacade extends AbstractFacade<TbRolesPredeterminados> implements TbRolesPredeterminadosFacadeLocal {

    public TbRolesPredeterminadosFacade() {
        super(TbRolesPredeterminados.class);
    }
}
