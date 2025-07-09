/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCompraVales;
import comercial.entity.TbVale;
import comercial.helper.Parametro;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbValeFacade extends AbstractFacade<TbVale> implements TbValeFacadeLocal {
    
    public TbValeFacade() {
        super(TbVale.class);
    }
    
    @Override
    public List<TbVale> obtenerValesADespachar(Session s,Long idCorrPozo,String dniDespachador)throws HibernateException{
        List<TbVale> listVales = null;
        
        String hql = """
    		select v from TbVale v
			where v.tbPozo.idCorrPozo = :idCorrPozo
			and v.tbCompraVales.despachadorDni = :despachadorDni
			and (v.flagLiquidado is null or v.flagLiquidado = false)
			order by v.despachoFecha asc, v.despachoHoraInicio asc
		""";
        
        listVales = s.createNamedQuery(hql, TbVale.class)
    		.setParameter("despachadorDni", dniDespachador)
    		.setParameter("tbPozo.idCorrPozo", idCorrPozo)
    		.list();
        
        return listVales;
    }
    
    @Override
    public Boolean todosValesAguaDespachados(Session s, Long idCorrCompraVale)throws HibernateException{
        
        String hql = """
			from TbVale v
			where v.idCorrCompraVales = :idCorrCompraVales
			and v.idEstadoValeT = :idEstadoValeT
		""";
    	
    	List<TbVale> listVales = s.createNamedQuery(hql, TbVale.class)
			.setParameter("idEstadoValeT", Parametro.idEstadoVale_CANJEADO.getVal())
			.setParameter("idCorrCompraVales", idCorrCompraVale)
			.list();
    	
        System.out.println("VALES_NO_DESPACHADOS: "  + listVales.size());
        return (listVales.isEmpty());
    }
    
    @Override
    public Long obtenerNumeroSolicitudDesdeVale(Session s, Long idCorrCompraVale)throws HibernateException{
        TbVale tbVale = (TbVale) s.get(TbVale.class, idCorrCompraVale);
        TbCompraVales tbCompraVales = tbVale.getTbCompraVales();
        Long numSolicitud = tbCompraVales.getTbSolicitudServicio().getNumSolicitud();
        return numSolicitud;
    }

	@Override
	public List<TbVale> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
