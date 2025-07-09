package comercial.dao.entity;

import comercial.entity.TbPozo;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbPozoFacade extends AbstractFacade<TbPozo> implements TbPozoFacadeLocal {

    public TbPozoFacade() {
        super(TbPozo.class);
    }

    @Override
    public List<TbPozo> buscarPorLocalidadHabilitados(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbPozo> lista = null;
        
        String hql = """
			FROM TbPozo p 
			WHERE p.idProvincia = :idProvincia 
			AND p.idDistrito = :idDistrito 
			AND p.habilitado = true""";
        
        List list = s.createQuery(hql, TbPozo.class)
    		.setParameter("idProvincia", idProvincia)
    		.setParameter("idDistrito", idDistrito)
    		.setParameter("habilitado", true)
    		.list();
        
        if (list != null) {
            lista = list;
        }
        return lista;
    }

	@Override
	public List<TbPozo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
