package comercial.dao.entity;

import comercial.entity.TbPeriodo;
import org.hibernate.query.Query;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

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
    		where o.flagCerrado=:flagCerrado 
    		order by o.tbPeriodoPK.idPeriodoAnio asc ,o.tbPeriodoPK.idPeriodoMes asc 
    		limit 1
    		""";

        Query<TbPeriodo> query = s.createQuery(hql, TbPeriodo.class)
    		.setParameter("flagCerrado", Boolean.FALSE)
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
    		where o.tbPeriodoPK.idPeriodoAnio = :anio 
    		and o.tbPeriodoPK.idPeriodoMes = :mes 
    		and o.flagCerrado = .param01 
    		order by o.tbPeriodoPK.idPeriodoAnio desc,o.tbPeriodoPK.idPeriodoMes desc 
    		limit 1""";

        Query<TbPeriodo> query = s.createQuery(hql, TbPeriodo.class)
    		.setParameter("anio", anio)
    		.setParameter("mes", mes)
    		.setParameter("param01", false)
    		.setMaxResults(1);
        
        tbPeriodo = query.uniqueResult();
        return tbPeriodo;
    }

	@Override
	public List<TbPeriodo> findRange(int[] range) {
		return null;
	}
}