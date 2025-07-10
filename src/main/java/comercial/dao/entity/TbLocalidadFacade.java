/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbLocalidad;

/**
 *
 * @author cesar
 */
@Repository
public class TbLocalidadFacade extends AbstractFacade<TbLocalidad> implements TbLocalidadFacadeLocal {

    public TbLocalidadFacade() {
        super(TbLocalidad.class);
    }
}
