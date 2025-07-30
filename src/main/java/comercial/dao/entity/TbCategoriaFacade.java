package comercial.dao.entity;

import comercial.entity.TbCategoria;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbCategoriaFacade extends AbstractFacade<TbCategoria> implements TbCategoriaFacadeLocal {

    public TbCategoriaFacade() {
        super(TbCategoria.class);
    }

    @Override
    public List<TbCategoria> buscarCategoriaPorAmbito(Session s, int idAmbito) throws RuntimeException {

        List l1 = null;
        
        String hql = """
    		FROM TbCategoria o WHERE o.tbCategoriaPK.idAmbitoT = :idAmbito
    		""";
        
        Query q = s.createQuery(hql, TbCategoria.class)
			.setParameter("idAmbito", idAmbito);
        
        l1 = q.list();
        
        return l1;
    }

    @Override
    public List<TbCategoria> buscarPorCategoriaYAmbito(Session s, int idCategoria, int idAmbito) throws RuntimeException {
        List l1 = null;
        
        String hql = """
    		FROM TbCategoria o 
    		WHERE o.tbCategoriaPK.idCategoriaT = :idCategoria 
    		and o.tbCategoriaPK.idAmbitoT = :idAmbito
    		""";
        
        Query<TbCategoria> q = s.createQuery(hql, TbCategoria.class)
    		.setParameter("idCategoria", idCategoria)
    		.setParameter("idAmbito", idAmbito);
        
        l1 = q.list();
        
        return l1;
    }

    @Override
    public boolean buscarCategoriaPorDescripcion(Session s, String descripcion) throws RuntimeException {
        boolean result = false;
        List l1 = null;
        Query q = s.createQuery("FROM TbCategoria o WHERE trim(o.descripcionCategoria) = :descripcion")
    		.setParameter("descripcion", descripcion.trim());
        
        if (q.list().size() > 0) {
            result = true;
        }
        return result;
    }

	@Override
	public List<TbCategoria> findRange(int[] range) {
		return null;
	}
}