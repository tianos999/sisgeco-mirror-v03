/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbLocalidad;

/**
 *
 * @author cesar
 */
public class TbLocalidadFacade extends AbstractFacade<TbLocalidad> implements TbLocalidadFacadeLocal {

    public TbLocalidadFacade() {
        super(TbLocalidad.class);
    }
}
