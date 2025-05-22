/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbClienteDireccion;
import javax.ejb.Stateless;

/**
 *
 * @author pablojesus
 */
@Stateless
public class TbClienteDireccionFacade extends AbstractFacade<TbClienteDireccion> implements TbClienteDireccionFacadeLocal {

    public TbClienteDireccionFacade() {
        super(TbClienteDireccion.class);
    }
}
