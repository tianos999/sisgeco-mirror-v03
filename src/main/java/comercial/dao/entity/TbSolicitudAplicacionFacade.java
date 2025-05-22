/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudAplicacion;

/**
 *
 * @author cesar
 */
public class TbSolicitudAplicacionFacade extends AbstractFacade<TbSolicitudAplicacion> implements TbSolicitudAplicacionFacadeLocal {

    public TbSolicitudAplicacionFacade() {
        super(TbSolicitudAplicacion.class);
    }
}
