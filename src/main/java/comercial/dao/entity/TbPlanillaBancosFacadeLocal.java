/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Administrador
 */
public interface TbPlanillaBancosFacadeLocal {
    
    void create(Session s,TbPlanillaBancos tbAccion) throws Exception;

    void edit(Session s,TbPlanillaBancos tbAccion) throws Exception;

    void remove(Session s,TbPlanillaBancos tbAccion) throws Exception;

    TbPlanillaBancos find(Session s,Object id);

    List<TbPlanillaBancos> findAll(Session s);

    List<TbPlanillaBancos> findRange(int[] range);

    int count(Session s);
    
    public TbPlanillaBancos buscarXIdEntFinAndNombre(Session s, String idEntFin, String nombre) throws Exception;    
    
    public TbPlanillaBancosDetalle buscarDetallePlanilla(Session s, TbPlanillaBancos planillaBco, Long numInscripcion) throws Exception;    
}
