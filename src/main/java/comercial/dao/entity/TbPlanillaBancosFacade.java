package comercial.dao.entity;

import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Administrador
 */
@Repository
public class TbPlanillaBancosFacade extends AbstractFacade<TbPlanillaBancos> implements TbPlanillaBancosFacadeLocal{
    
    public TbPlanillaBancosFacade() {
        super(TbPlanillaBancos.class);
    }
    
    @Override
    public TbPlanillaBancos buscarXIdEntFinAndNombre(Session s, String idEntFin, String nombre) throws Exception{
        
    	String hql = """
			FROM TbPlanillaBancos p 
			WHERE p.idEntidadFinancieraT = :idEntidadFinancieraT 
			AND p.nombrePlanilla = :nombrePlanilla""";
    	
    	return (TbPlanillaBancos) s.createQuery(hql, TbPlanillaBancos.class)
    		.setParameter("idEntidadFinancieraT",idEntFin)
            .setParameter("nombrePlanilla", nombre)
			.uniqueResult();
    }    
    
    @Override
    public TbPlanillaBancosDetalle buscarDetallePlanilla(Session s, TbPlanillaBancos planillaBco, Long numInscripcion) throws Exception {
    	
    	String hql = """
			FROM TbPlanillaBancosDetalle d 
			WHERE d.tbPlanillaBancos = :tbPlanillaBancos
			AND d.numInscripcion = :numInscripcion
			""";
    	
        return (TbPlanillaBancosDetalle) s.createQuery(hql, TbPlanillaBancosDetalle.class)
    		.setParameter("tbPlanillaBancos",planillaBco)
    		.setParameter("numInscripcion", numInscripcion)
    		.uniqueResult();
    }

	@Override
	public List<TbPlanillaBancos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}    
}
