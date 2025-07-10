/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMantenimiento;

@Repository
public class TbMantenimientoFacade extends AbstractFacade<TbMantenimiento> implements TbMantenimientoFacadeLocal {

    public TbMantenimientoFacade() {
        super( TbMantenimiento.class);
    }
}
