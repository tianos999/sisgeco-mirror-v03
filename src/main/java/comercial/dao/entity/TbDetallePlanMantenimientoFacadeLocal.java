/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDetallePlanMantenimiento;
import java.util.List;
import org.hibernate.Session;

public interface TbDetallePlanMantenimientoFacadeLocal {

    void create(Session s, TbDetallePlanMantenimiento tbDetallePlanMantenimiento) throws Exception;

    void edit(Session s, TbDetallePlanMantenimiento tbDetallePlanMantenimiento) throws Exception;

    void remove(Session s, TbDetallePlanMantenimiento tbDetallePlanMantenimiento) throws Exception;

    TbDetallePlanMantenimiento find(Session s, Object id);

    List<TbDetallePlanMantenimiento> findAll(Session s);

    int count(Session s);

    public void actualizarEjecucion_DetallePlan(Session s, int num_plan, String cod_medidor, int num_movimiento) throws Exception;
}
