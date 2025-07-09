/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPeriodo;
import org.hibernate.query.Query;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author luico
 */
@Repository("TbPeriodoFacadeComercial")
public class TbPeriodoFacade extends AbstractFacade<TbPeriodo> implements TbPeriodoFacadeLocal {

    public TbPeriodoFacade() {
        super(TbPeriodo.class);
    }

    @Override
    public TbPeriodo buscarPeriodoActual(Session s) throws RuntimeException {
        TbPeriodo tbPeriodo = null;
        
        String hql = """
    		from TbPeriodo as o 
    		where o.flagCerrado=? 
    		order by o.tbPeriodoPK.idPeriodoAnio asc ,o.tbPeriodoPK.idPeriodoMes asc 
    		limit 1
    		""";

        Query query = s.createQuery(hql, TbPeriodo.class)
    		.setParameter(0, Boolean.FALSE)
    		.setMaxResults(1);
        
        if (query.list().size() > 0) {
            tbPeriodo = (TbPeriodo) query.uniqueResult();
        } else {
            tbPeriodo = new TbPeriodo(1900, 13);
        }

        return tbPeriodo;

    }

    @Override
    public TbPeriodo buscarPeriodo(Session s, int anio, int mes, boolean flagCerrado) throws RuntimeException {
        TbPeriodo tbPeriodo = null;
        
        String hql = """
    		from TbPeriodo as o 
    		where o.tbPeriodoPK.idPeriodoAnio=? 
    		and o.tbPeriodoPK.idPeriodoMes=? 
    		and o.flagCerrado=? 
    		order by o.tbPeriodoPK.idPeriodoAnio desc,o.tbPeriodoPK.idPeriodoMes desc 
    		limit 1
    		""";

        Query query = s.createQuery(hql, TbPeriodo.class)
    		.setParameter(0, anio)
    		.setParameter(1, mes)
    		.setParameter(2, false)
    		.setMaxResults(1);
        
        tbPeriodo = (TbPeriodo) query.uniqueResult();
        return tbPeriodo;

    }

	@Override
	public List<TbPeriodo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
