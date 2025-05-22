/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMantenimiento;

public class TbMantenimientoFacade extends AbstractFacade<TbMantenimiento> implements TbMantenimientoFacadeLocal {

    public TbMantenimientoFacade() {
        super( TbMantenimiento.class);
    }
}
