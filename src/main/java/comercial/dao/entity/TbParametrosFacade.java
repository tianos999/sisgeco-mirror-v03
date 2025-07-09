package comercial.dao.entity;

import comercial.entity.TbParametros;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbParametrosFacade extends AbstractFacade<TbParametros> implements TbParametrosFacadeLocal {

    public TbParametrosFacade() {
        super(TbParametros.class);
    }

    @Override
    public TbParametros buscarParametro(Session s,String id) throws Exception {
        TbParametros obj = null;
        try {
        	
        	String hql = """
        			FROM TbParametros p 
        			WHERE p.idParametro = :idParametro""";
            
            Query add = s.createQuery(hql, TbParametros.class)
            		.setParameter("idParametro", id);
            
            obj = (TbParametros) add.uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return obj;
    }

	@Override
	public List<TbParametros> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
