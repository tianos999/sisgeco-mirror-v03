/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDetallePlanMantenimiento;
import comercial.entity.TbDetallePlanMantenimientoPK;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbDetallePlanMantenimientoFacade extends AbstractFacade<TbDetallePlanMantenimiento> implements TbDetallePlanMantenimientoFacadeLocal {

    public TbDetallePlanMantenimientoFacade() {
        super(TbDetallePlanMantenimiento.class);
    }

    @Override
    public void actualizarEjecucion_DetallePlan(Session s, int num_plan, String cod_medidor, int num_movimiento) throws Exception {
        TbDetallePlanMantenimiento detalle = (TbDetallePlanMantenimiento) s.get(TbDetallePlanMantenimiento.class, new TbDetallePlanMantenimientoPK(num_plan, cod_medidor));
        detalle.setEjecutado(true);
        detalle.setNumMovimiento(num_movimiento);
        s.merge(detalle);
        s.flush();
    }
}
