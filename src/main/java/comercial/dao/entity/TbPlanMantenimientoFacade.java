/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbPlanMantenimiento;

@Repository
public class TbPlanMantenimientoFacade extends AbstractFacade<TbPlanMantenimiento> implements TbPlanMantenimientoFacadeLocal {

    public TbPlanMantenimientoFacade() {
        super(TbPlanMantenimiento.class);
    }
}
