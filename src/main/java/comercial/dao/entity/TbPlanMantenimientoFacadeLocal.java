/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPlanMantenimiento;
import java.util.List;
import org.hibernate.Session;



public interface TbPlanMantenimientoFacadeLocal {

    void create(Session s,TbPlanMantenimiento tbPlanMantenimiento)throws RuntimeException;

    void edit(Session s,TbPlanMantenimiento tbPlanMantenimiento)throws RuntimeException;

    void remove(Session s,TbPlanMantenimiento tbPlanMantenimiento)throws RuntimeException;

    TbPlanMantenimiento find(Session s,Object id)throws RuntimeException;

    List<TbPlanMantenimiento> findAll(Session s)throws RuntimeException;

    int count(Session s)throws RuntimeException;
}
