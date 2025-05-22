/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Administrador
 */
public class TbPlanillaBancosFacade extends AbstractFacade<TbPlanillaBancos> implements TbPlanillaBancosFacadeLocal{
    
    public TbPlanillaBancosFacade() {
        super(TbPlanillaBancos.class);
    }
    
    @Override
    public TbPlanillaBancos buscarXIdEntFinAndNombre(Session s, String idEntFin, String nombre) throws Exception{
        return (TbPlanillaBancos)s.createCriteria(TbPlanillaBancos.class).add(Restrictions.eq("idEntidadFinancieraT",idEntFin))
                .add(Restrictions.eq("nombrePlanilla", nombre)).uniqueResult();
    }    
    
    @Override
    public TbPlanillaBancosDetalle buscarDetallePlanilla(Session s, TbPlanillaBancos planillaBco, Long numInscripcion) throws Exception{    
        return (TbPlanillaBancosDetalle)s.createCriteria(TbPlanillaBancosDetalle.class).add(Restrictions.eq("tbPlanillaBancos",planillaBco))
                .add(Restrictions.eq("numInscripcion", numInscripcion)).uniqueResult();
    }    
}
